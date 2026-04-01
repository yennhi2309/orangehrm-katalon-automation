package pages
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import common.WaitUtils
import common.Screenshot
import internal.GlobalVariable

public class AddEmployeePage {

	// ========== ELEMENTS ==========
	private static final String INPUT_FIELD = 'Object Repository/AddEmployee/input_Fields_Dynamic'
	private static final String INPUT_LOGIN_DETAILS = 'Object Repository/AddEmployee/input_LoginDetails_Dynamic'
	private static final String INPUT_EMPLOYEE_ID = 'Object Repository/AddEmployee/input_EmployeeId'
	private static final String CHK_CREATE_LOGIN = 'Object Repository/AddEmployee/chk_CreateLoginDetails'
	private static final String CHK_STATUS = 'Object Repository/AddEmployee/chk_Status'
	private static final String BTN_SAVE = 'Object Repository/AddEmployee/btn_Save'
	private static final String TOAST_SUCCESS = 'Object Repository/PersonalDetailsPage/toast_Message_Dynamic'
	private static final String LOADING_SPINNER = 'Object Repository/Common/loading_Spinner'


	WaitUtils wait = new WaitUtils()
	Screenshot sc = new Screenshot()
	/**
	 * Fill basic employee info
	 */
	@Keyword
	def fillBasicInfo(String firstName, String middleName, String lastName) {
		wait.waitForElementVisible(findTestObject(INPUT_FIELD, ['fieldName': 'firstName']))

		WebUI.setText(findTestObject(INPUT_FIELD, ['fieldName': 'firstName']), firstName)
		WebUI.setText(findTestObject(INPUT_FIELD, ['fieldName': 'middleName']), middleName)
		WebUI.setText(findTestObject(INPUT_FIELD, ['fieldName': 'lastName']), lastName)
	}

	/**
	 * Set Employee ID 
	 */
	@Keyword
	def String setEmployeeId(String employeeId) {
		String lastNum = ''
		
		while(true) {
			WebUI.setText(findTestObject(INPUT_EMPLOYEE_ID), lastNum)
			wait.waitForElementVisible(findTestObject(INPUT_EMPLOYEE_ID))
			boolean isUniqueId = WebUI.verifyElementNotPresent(findTestObject('Object Repository/AddEmployee/span_ErrorMessage'), 10, FailureHandling.OPTIONAL)
			if(isUniqueId) break
			lastNum = 1
			
		}
		
		return WebUI.getAttribute(findTestObject(INPUT_EMPLOYEE_ID), 'value')
	}

	/**
	 * Enable/Disable login details section
	 */
	@Keyword
	def toggleCreateLoginDetails(boolean enable = true) {
		boolean isChecked = WebUI.getAttribute(findTestObject(CHK_CREATE_LOGIN), 'checked')
		if ((enable && !isChecked) || (!enable && isChecked)) {
			wait.waitForElementClickableAndClick(findTestObject(CHK_CREATE_LOGIN))
		}
	}

	/**
	 * Fill login credentials
	 */
	@Keyword
	def fillLoginDetails(String username, String password) {
		toggleCreateLoginDetails(true)

		WebUI.setText(findTestObject(INPUT_LOGIN_DETAILS, ['fieldName': 'Username']),username)
		WebUI.setEncryptedText(findTestObject(INPUT_LOGIN_DETAILS, ['fieldName': 'Password']),password)
		WebUI.setEncryptedText(findTestObject(INPUT_LOGIN_DETAILS, ['fieldName': 'Confirm Password']),password)
	}

	/**
	 * Set status (Enabled/Disabled)
	 */
	@Keyword
	def setStatus(boolean enabled = false) {
		String attr = WebUI.getAttribute(findTestObject(CHK_STATUS), 'outerHTML')
		boolean isActive = attr.contains('active')

		if (enabled == isActive) {
			wait.waitForElementClickableAndClick(findTestObject(CHK_STATUS))
		}
	}

	/**
	 * Save employee
	 */
	@Keyword
	def save() {
		wait.waitForElementClickableAndClick(findTestObject(BTN_SAVE))
		try{
			wait.waitForElementVisible(findTestObject(TOAST_SUCCESS, ['text': 'Successfully']))
			sc.takeScreenshot()
		}catch(Exception e){
			KeywordUtil.markFailed("Create fail")
		}
	}

	/**
	 * Add employee
	 */
	@Keyword
	def String addEmployee(Map employeeData) {
		'Fill basic informations'
		fillBasicInfo(employeeData.firstName, employeeData.middleName, employeeData.lastName)
		sc.takeScreenshot()

		String employeeId = setEmployeeId(employeeData.employeeId)

		'Fill login details'
		fillLoginDetails(employeeData.username, employeeData.password)
		setStatus(employeeData.enabled)
		sc.takeScreenshot()
		save()

		wait.waitForElementInvisible(findTestObject(LOADING_SPINNER))
		wait.waitForElementVisible(findTestObject(BTN_SAVE))
		sc.takeScreenshot()
		return employeeId
	}

	/**
	 * Verify all fields are saved correctly
	 */
	@Keyword
	def verifyBasicInfo(String firstName, String middleName, String lastName, String employeeId) {
		WebUI.verifyElementAttributeValue(findTestObject(INPUT_FIELD, ['fieldName': 'firstName']), 'value', firstName, 10)
		WebUI.verifyElementAttributeValue(findTestObject(INPUT_FIELD, ['fieldName': 'middleName']), 'value', middleName, 10)
		WebUI.verifyElementAttributeValue(findTestObject(INPUT_FIELD, ['fieldName': 'lastName']),'value', lastName, 10)
		WebUI.verifyElementAttributeValue(findTestObject(INPUT_EMPLOYEE_ID),'value', employeeId, 10)
	}
}
