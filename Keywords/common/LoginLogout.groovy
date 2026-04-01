package common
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

import internal.GlobalVariable

public class LoginLogout {
	WaitUtils wait = new WaitUtils()
	Screenshot sc = new Screenshot()

	@Keyword
	def login(String username, String password) {
		wait.waitForElementVisible(findTestObject('Object Repository/LoginPage/input_Username'))

		WebUI.setText(findTestObject('Object Repository/LoginPage/input_Username'), username)
		WebUI.setEncryptedText(findTestObject('Object Repository/LoginPage/input_Password'), password)
		sc.takeScreenshot()
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/LoginPage/btn_Login'))
	}

	@Keyword
	def verifyLoginSuccess() {
		if(WebUI.waitForElementVisible(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName' : 'Dashboard']), 5, FailureHandling.OPTIONAL)) {
			sc.takeScreenshot()
			KeywordUtil.logInfo("Login success")
		}
		else KeywordUtil.markFailed("Login expected to succeed but failed.")
	}

	@Keyword
	def verifyLoginFailed() {
		if(WebUI.waitForElementVisible(findTestObject('Object Repository/LoginPage/div_AlertError'), 5, FailureHandling.OPTIONAL)) {
			sc.takeScreenshot()
			KeywordUtil.logInfo("Login failed as expected")
		}
		else KeywordUtil.markFailed("Login expected to fail but succeeded.")
	}

	@Keyword
	def logout() {
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MainPage/span_UserDropdownTab'))
		wait.waitForElementClickableAndClick(findTestObject('Object Repository/MainPage/a_Logout'))
		wait.waitForElementVisible(findTestObject('Object Repository/LoginPage/btn_Login'))
		KeywordUtil.logInfo('Log out successfully')
	}
}
