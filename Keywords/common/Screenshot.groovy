package common

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration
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

public class Screenshot {
	@Keyword
	def takeScreenshot(int delay = 1) {
		Thread.sleep(delay * 1000)
		String reportFolderPath = RunConfiguration.getReportFolder() + '\\Screenshots\\'
		new File(reportFolderPath).mkdirs()
		GlobalVariable.screenshotIndex += 1
		//		String screenshotFile = String.format('%s_%s_SS%02d.png', GlobalVariable.module, GlobalVariable.TCIndex,(int) GlobalVariable.screenshotIndex)
		
		String screenshotFile = String.format('%s_%s_%s_SS%02d.png', GlobalVariable.module, GlobalVariable.subTestSuiteName, GlobalVariable.TCIndex,(int) GlobalVariable.screenshotIndex).replaceAll('__', '_')
		WebUI.takeScreenshot(reportFolderPath + '\\' + screenshotFile)
		KeywordUtil.markPassed(String.format('%s was taken successfully!', screenshotFile))
	}
}
