package helpers

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.openqa.selenium.WebElement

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

import common.Screenshot
import common.SetText
import common.WaitUtils
import internal.GlobalVariable

public class EmployeeHelper {

	WaitUtils wait = new WaitUtils()
	SetText set = new SetText()
	Screenshot sc = new Screenshot()
	/**
	 * Upload avatar 
	 */
	@Keyword
	def boolean uploadAvatar(String filePath) {
		KeywordUtil.logInfo("Upload avatar")

		try {			
			wait.waitForElementInvisible(findTestObject('Object Repository/PersonalDetailsPage/loader_Overlay'))
			wait.waitForElementClickableAndClick(findTestObject('Object Repository/PersonalDetailsPage/img_EditAvatar'))
			WebElement avatarEl = WebUI.findWebElement(findTestObject('PersonalDetailsPage/img_Avatar'))
			
			String beforeSRC = WebUI.executeJavaScript(
			    "return arguments[0].getAttribute('src')", Arrays.asList(avatarEl)
			)			
			WebUI.uploadFile(findTestObject('Object Repository/PersonalDetailsPage/input_ProfilePhoto'), filePath)
			wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
			WebUI.delay(1)

//			String afterSRC = WebUI.getAttribute(findTestObject('PersonalDetailsPage/img_Avatar'), 'src')
			String afterSRC = WebUI.executeJavaScript(
				"return arguments[0].getAttribute('src')",
				Arrays.asList(avatarEl)
			)
			boolean changed = !afterSRC.equals(beforeSRC)
			if (changed) {
				KeywordUtil.logInfo("Avatar uploaded successfully")
			} else {
				KeywordUtil.markWarning("Avatar not changed")
			}
			sc.takeScreenshot()
			wait.waitForElementClickableAndClick(findTestObject('Object Repository/AddEmployee/btn_Save'))

			'Verify success message'
			try {
				wait.waitForElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'Successfully']))
			} catch(Exception e) {
				KeywordUtil.markFailed("Upload failed")
			}
			wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
			WebUI.delay(1)
			sc.takeScreenshot()

			return changed
		} catch (Exception e) {
			KeywordUtil.markWarning("Failed to upload avatar: ${e.message}")
			return false
		}
	}

	/**
	 * Search employee in PIM list
	 */
	@Keyword
	def searchEmployee(String employeeName, String employeeId) {
		KeywordUtil.logInfo("Search employee: ${employeeName} (${employeeId})")

		wait.waitForElementVisible(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']))
		set.setText(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']), employeeName)

		wait.waitForElementVisible(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Id']))
		set.setText(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Id']), employeeId)

		wait.waitForElementClickableAndClick(findTestObject('Object Repository/EmployeeListPage/btn_Search'))
		wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
	}
	
	@Keyword
	def searchEmployeeBySelectOpt(String employeeName, String employeeId) {
		KeywordUtil.logInfo("Search employee: ${employeeName} (${employeeId})")
		
		wait.waitForElementVisible(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']))
		set.setText(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']), employeeName)
		if(WebUI.verifyElementNotPresent(findTestObject('Object Repository/EmployeeListPage/lst_FilteredName', ['itemName' : 'No Records Found']), 10, FailureHandling.OPTIONAL)) {
			set.setText(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']), "")
		}
		wait.waitForElementVisible(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Id']))
		set.setText(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Id']), employeeId)
		
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/EmployeeListPage/btn_Search'))
		wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
	}

	/**
	 * Click edit button trong employee list
	 */
	@Keyword
	def clickEditEmployee() {
		KeywordUtil.logInfo("Click edit button")

		wait.waitForElementClickableAndClick(findTestObject('Object Repository/EmployeeListPage/btn_CellAction_Dynamic',['itemName': 'pencil']))
		wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
		wait.waitForElementVisible(findTestObject('Object Repository/MyInfoPage/btn_Save_Dynamic', ['itemName' : 'Personal Details']))
		sc.takeScreenshot()
		KeywordUtil.logInfo("Navigated to Personal Details page")
	}

	/**
	 * Delete employee
	 */
	@Keyword
	def boolean deleteEmployee() {
		KeywordUtil.logInfo("Delete employee")

		try {
			wait.waitForElementClickableAndClick(findTestObject('Object Repository/EmployeeListPage/btn_CellAction_Dynamic', ['itemName' : 'trash']))
			wait.waitForElementClickableAndClick(findTestObject('Object Repository/EmployeeListPage/btn_DeleteEmployee'))
			try {
				wait.waitForElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'Successfully']))
			} catch(Exception e) {
				KeywordUtil.markFailed("Delete failed")
			}
			sc.takeScreenshot()
			wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))

			KeywordUtil.logInfo("Employee deleted successfully")
			return true
		} catch (Exception e) {
			KeywordUtil.markWarning("Failed to delete employee: ${e.message}")
			return false
		}
	}

	/**
	 * Back to Employee List page
	 */
	@Keyword
	def backToEmployeeList() {
		KeywordUtil.logInfo("Go back to Employee List")

		WebUI.back()
		WebUI.refresh()

		// Wait for employee list page to load
		wait.waitForElementVisible(findTestObject('Object Repository/EmployeeListPage/input_SearchFields_Dynamic', ['itemName': 'Employee Name']))
		KeywordUtil.logInfo("Returned to Employee List page")
	}

	/**
	 * Verify employee user was deleted
	 */
	@Keyword
	def boolean verifyEmployeeDeleted(String employeeName, String employeeId) {
		KeywordUtil.logInfo("Verifying employee deleted")

		searchEmployee(employeeName, employeeId)
		boolean noRecords = WebUI.verifyElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'No Records Found']), FailureHandling.OPTIONAL)
		sc.takeScreenshot()
		if (noRecords) {
			KeywordUtil.logInfo("Employee deleted successfully")
		} else {
			KeywordUtil.markWarning("Employee still exists")
		}

		return noRecords
	}
}
