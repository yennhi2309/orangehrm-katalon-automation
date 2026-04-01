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
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class SetText {

	WaitUtils wait = new WaitUtils()
	@Keyword
	def setText(TestObject obj, String txt) {
		wait.waitForElementVisible(obj)
		wait.waitForElementClickableAndClick(obj)
		WebUI.setText(obj, txt)
	}
	@Keyword
	def verifyTextCorrect(TestObject obj, String attr = null, String expectedValue) {
		try {
			String actualValue

			if (attr != null) {
				actualValue = WebUI.getAttribute(obj, attr)
			} else {
				actualValue = WebUI.getAttribute(obj, "value")
				if (actualValue == null || actualValue.trim() == "") {
					actualValue = WebUI.getAttribute(obj, "textContent")
				}
			}

			if (actualValue.containsIgnoreCase(expectedValue)) {
				KeywordUtil.markPassed("Correct: actual='$actualValue' | expected='$expectedValue'")
			} else {
				KeywordUtil.markFailedAndStop("Incorrect: actual='$actualValue' | expected='$expectedValue'")
			}
		} catch (Exception e) {
			KeywordUtil.markFailedAndStop("Error verifying text: " + e.message)
		}
	}
}
