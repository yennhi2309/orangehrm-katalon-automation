package pages

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.apache.commons.collections.map.HashedMap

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

public class MyInfoPage {

	WaitUtils wait = new WaitUtils()
	SetText set = new SetText()
	Screenshot sc = new Screenshot()

	/**
	 * Update contact details
	 */
	@Keyword
	def updateContactDetails(HashMap contactDetails) {
		KeywordUtil.logInfo("Update Street 1")
		wait.scrollToElement(findTestObject('Object Repository/MyInfoPage/div_MyInfoTab_Dynamic', ['itemName' : 'Contact Details']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_MyInfoTab_Dynamic', ['itemName' : 'Contact Details']))

		KeywordUtil.logInfo("Update Street 1")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Street 1']), contactDetails.street1)
		KeywordUtil.logInfo("Update Street 2")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Street 2']), contactDetails.street2)
		KeywordUtil.logInfo("Update City")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'City']), contactDetails.city)
		KeywordUtil.logInfo("Update State")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'State/Province']), contactDetails.state)
		KeywordUtil.logInfo("Update Zip/Postal Code")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Zip/Postal Code']), contactDetails.postalCode)
		KeywordUtil.logInfo("Update Telephone _ home")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Home']), contactDetails.homeTele)
		KeywordUtil.logInfo("Update Telephone _ Mobile")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Mobile']), contactDetails.mobileTele)
		KeywordUtil.logInfo("Update Telephone _ Work")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Work']), contactDetails.workTele)
		KeywordUtil.logInfo("Update Email _ work")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Work Email']), contactDetails.workEmail)
		KeywordUtil.logInfo("Update Other email")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Other Email']), contactDetails.otherEmail)
		KeywordUtil.logInfo("Select country")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic', ['itemName' : 'Country']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_DdlOption_Dynamic', ['itemName' : contactDetails.country]))
		sc.takeScreenshot()
		KeywordUtil.logInfo("Click button Save")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/btn_Save_Dynamic', ['itemName' : 'Contact Details']))
		try {
			wait.waitForElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'Successfully']))
			sc.takeScreenshot()
		} catch(Exception e) {
			KeywordUtil.markFailed("Update failed")
		}
		wait.waitForElementInvisible(findTestObject('Object Repository/Common/loading_Spinner'))
		sc.takeScreenshot()
	}

	/**
	 * Update Personal Details
	 */
	@Keyword
	def updatePersonalDetails(HashMap personalDetails) {
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName' : 'My Info']))
		wait.waitForElementInvisible(findTestObject('Object Repository/PersonalDetailsPage/loader_Overlay'))
		
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Other Id']))
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Other Id']), personalDetails.otherId)
		KeywordUtil.logInfo("Update License Expiry Date")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'License Expiry Date']), personalDetails.licenseDate)
		KeywordUtil.logInfo("Update Nationality")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic', ['itemName' : 'Nationality']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_DdlOption_Dynamic', ['itemName' : personalDetails.nationality]))
		KeywordUtil.logInfo("Update Marital Status")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic', ['itemName' : 'Marital Status']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_DdlOption_Dynamic', ['itemName' : personalDetails.maritalStatus]))
		KeywordUtil.logInfo("Update Gender")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/chk_Gender_Dynamic', ['gender' : personalDetails.gender]))
		KeywordUtil.logInfo("Click button Save")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/btn_Save_Dynamic', ['itemName' : 'Personal Details']))
		try {
			wait.waitForElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'Successfully']))
			sc.takeScreenshot()
		} catch(Exception e) {
			KeywordUtil.markFailed("Update failed")
		}
		wait.waitForElementInvisible(findTestObject('Object Repository/PersonalDetailsPage/loader_Overlay'))
		
		KeywordUtil.logInfo("Update Blood type")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic', ['itemName' : 'Blood Type']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_DdlOption_Dynamic', ['itemName' : personalDetails.bloodType]))
		KeywordUtil.logInfo("Update Test field")
		set.setText(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Test_Field']), personalDetails.testField)
		sc.takeScreenshot()

		KeywordUtil.logInfo("Click button Save")
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/btn_Save_Dynamic', ['itemName' : 'Custom Fields']))
		try {
			wait.waitForElementVisible(findTestObject('Object Repository/PersonalDetailsPage/toast_Message_Dynamic', ['text' : 'Successfully']))
			sc.takeScreenshot()
		} catch(Exception e) {
			KeywordUtil.markFailed("Update failed")
		}
		wait.waitForElementInvisible(findTestObject('Object Repository/PersonalDetailsPage/loader_Overlay'))
		sc.takeScreenshot()
	}

	/**
	 * Get value from input field 
	 */
	def String getInputValue(String label) {
		TestObject obj = findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic',['itemName' : label])
		return WebUI.getAttribute(obj, 'value').trim()
	}

	/**
	 * Verify update contact details correctly
	 */
	@Keyword
	def verifyContactDetails(HashMap expected) {
		wait.scrollToElement(findTestObject('Object Repository/MyInfoPage/div_MyInfoTab_Dynamic', ['itemName' : 'Contact Details']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/div_MyInfoTab_Dynamic', ['itemName' : 'Contact Details']))

		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Street 1']))

		Map<String, String> actual = [
			street1     : getInputValue('Street 1'),
			street2     : getInputValue('Street 2'),
			city        : getInputValue('City'),
			state       : getInputValue('State/Province'),
			postalCode  : getInputValue('Zip/Postal Code'),
			homeTele    : getInputValue('Home'),
			mobileTele  : getInputValue('Mobile'),
			workTele    : getInputValue('Work'),
			workEmail   : getInputValue('Work Email'),
			otherEmail  : getInputValue('Other Email'),
			country     : WebUI.getText(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic',['itemName' : 'Country']))
		]

		actual.each { key, actualValue ->
			String expectedValue = expected[key]
			assert actualValue == expectedValue : "Mismatch at $key. Expected: $expectedValue | Actual: $actualValue"
		}

		sc.takeScreenshot()
	}

	/**
	 * Verify update Personal details correctly
	 */
	@Keyword
	def verifyPersonalDetails(HashMap expected) {
		wait.waitForElementVisible(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Other Id']))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MyInfoPage/input_PerDetails_Dynamic', ['itemName' : 'Other Id']))

		Map<String, String> actual = [
			otherId       : getInputValue('Other Id'),
			licenseDate   : getInputValue('License Expiry Date'),
			nationality   : WebUI.getText(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic', ['itemName' : 'Nationality'])),
			maritalStatus : WebUI.getText(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic',['itemName' : 'Marital Status'])),
			gender        : WebUI.getAttribute(findTestObject('Object Repository/MyInfoPage/input_Gender_Dynamic',['gender' : expected.gender]), 'checked') ? expected.gender : "",
			bloodType     : WebUI.getText(findTestObject('Object Repository/MyInfoPage/div_PerDetalsItem_Dynamic',['itemName' : 'Blood Type'])),
			testField     : getInputValue('Test_Field')
		]

		actual.each { key, actualValue ->
			String expectedValue = expected[key]
			assert actualValue == expectedValue : "Mismatch at $key. Expected: $expectedValue | Actual: $actualValue"
		}
		sc.takeScreenshot()
	}
}
