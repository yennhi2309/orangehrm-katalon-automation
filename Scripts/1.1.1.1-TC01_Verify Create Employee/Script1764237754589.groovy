import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import helpers.EmployeeHelper
import internal.GlobalVariable
import pages.AddEmployeePage

import org.openqa.selenium.Keys as Keys

HashMap employeeData = [
	firstName: firstName,
	middleName: middleName,
	lastName: lastName,
	username: emUsername,
	password: emPassword,
	enabled: false,
	avatarPath: filePath
]
	
HashMap personalDetails = [
	otherId: otherId,
	licenseDate: licenseDate,
	nationality: nationality,
	maritalStatus: maritalStatusOpt,
	gender: gender,
	bloodType: bloodType,
	testField: textField
]
	
HashMap contactDetails = [
	street1: street1,
	street2: street2,
	city: city,
	state: state,
	postalCode: postalCode,
	homeTele: homeTele,
	mobileTele: mobileTele,
	workTele: workTele,
	workEmail: workEmail,
	otherEmail: otherEmail,
	country: country
]
	
WebUI.openBrowser(GlobalVariable.loginUrl)
	
'Login with admin account'
CustomKeywords.'common.LoginLogout.login'(username, password)

'Verify login successfully'
CustomKeywords.'common.LoginLogout.verifyLoginSuccess'()

'Navigate to PIM'
CustomKeywords.'common.WaitUtils.waitForElementClickableAndClick'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName': 'PIM']))
CustomKeywords.'common.WaitUtils.waitForElementVisible'(findTestObject('Object Repository/EmployeeListPage/btn_Search'))
CustomKeywords.'common.Screenshot.takeScreenshot'()

'Navigate Add Employee'
CustomKeywords.'common.WaitUtils.waitForElementClickableAndClick'(findTestObject('Object Repository/PIMPage/a_TabItem_Dynamic', ['itemName': 'Add Employee']))
CustomKeywords.'common.WaitUtils.waitForElementVisible'(findTestObject('Object Repository/AddEmployee/btn_Save'))
CustomKeywords.'common.Screenshot.takeScreenshot'()

'Add Employee'
String employeeId = CustomKeywords.'pages.AddEmployeePage.addEmployee'(employeeData)
employeeData.employeeId = employeeId

'Verify all fields are saved correctly'
CustomKeywords.'pages.AddEmployeePage.verifyBasicInfo'(employeeData.firstName, employeeData.middleName, employeeData.lastName, employeeData.employeeId)

'Upload avatar'
if (employeeData.avatarPath) {
	CustomKeywords.'helpers.EmployeeHelper.uploadAvatar'(employeeData.avatarPath)
}

'Logout'
CustomKeywords.'common.LoginLogout.logout'()

'Login as employee'
CustomKeywords.'common.LoginLogout.login'(employeeData.username, employeeData.password)

'Verify login successfully'
CustomKeywords.'common.LoginLogout.verifyLoginSuccess'()

'Navigate to My Info'
CustomKeywords.'common.WaitUtils.waitForElementClickableAndClick'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName' : 'My Info']))
CustomKeywords.'common.WaitUtils.waitForElementVisible'(findTestObject('Object Repository/MyInfoPage/btn_Save_Dynamic', ['itemName' : 'Personal Details']))
CustomKeywords.'common.Screenshot.takeScreenshot'()

'Update Personal Details'
if (personalDetails) {
	CustomKeywords.'pages.MyInfoPage.updatePersonalDetails'(personalDetails)
}

'Update Contact Details'
if (contactDetails) {
	CustomKeywords.'pages.MyInfoPage.updateContactDetails'(contactDetails)
}

'Logout'
CustomKeywords.'common.LoginLogout.logout'()

'Login as admin'
CustomKeywords.'common.LoginLogout.login'(username, password)

'Verify login successfully'
CustomKeywords.'common.LoginLogout.verifyLoginSuccess'()

'Navigate to PIM'
CustomKeywords.'common.WaitUtils.waitForElementClickableAndClick'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName': 'PIM']))
CustomKeywords.'common.WaitUtils.waitForElementVisible'(findTestObject('Object Repository/EmployeeListPage/btn_Search'))
CustomKeywords.'common.Screenshot.takeScreenshot'()

String fullName = "${employeeData.firstName} ${employeeData.middleName} ${employeeData.lastName}"
'Search employee'
CustomKeywords.'helpers.EmployeeHelper.searchEmployee'(fullName, employeeData.employeeId)

'Verify employee in search results'
CustomKeywords.'common.HandleTable.verifyEmployeeIsPresent'(findTestObject('Object Repository/EmployeeListPage/table_Employee'), employeeData)

'Click Edit button'
CustomKeywords.'helpers.EmployeeHelper.clickEditEmployee'()

'Verify update Personal details correctly'
CustomKeywords.'pages.MyInfoPage.verifyPersonalDetails'(personalDetails)

'Verify update Contact details correctly'
CustomKeywords.'pages.MyInfoPage.verifyContactDetails'(contactDetails)

'Back to Employee List'
CustomKeywords.'common.WaitUtils.waitForElementClickableAndClick'(findTestObject('Object Repository/PIMPage/a_TabItem_Dynamic', ['itemName': 'Employee List']))
CustomKeywords.'common.WaitUtils.waitForElementVisible'(findTestObject('Object Repository/EmployeeListPage/btn_Search'))
CustomKeywords.'common.Screenshot.takeScreenshot'()

'Search employee'
CustomKeywords.'helpers.EmployeeHelper.searchEmployee'(fullName, employeeData.employeeId)

'Verify employee in search results'
CustomKeywords.'common.HandleTable.verifyEmployeeIsPresent'(findTestObject('Object Repository/EmployeeListPage/table_Employee'), employeeData)

'Delete employee'
CustomKeywords.'helpers.EmployeeHelper.deleteEmployee'()

'Refresh page'
WebUI.refresh()

'Verify deleted'
CustomKeywords.'helpers.EmployeeHelper.verifyEmployeeDeleted'(fullName, employeeData.employeeId)

'Logout admin'
CustomKeywords.'common.LoginLogout.logout'()

'Login by employee'
CustomKeywords.'common.LoginLogout.login'(employeeData.username, employeeData.password)

'Verify cannot login'
CustomKeywords.'common.LoginLogout.verifyLoginFailed'()


WebUI.closeBrowser()



//C:\\Users\\intern.ntynhi1\\Pictures\\Screenshots\\TestImageRobot.png
//C:\\Users\\PC\\Pictures\\Saved Pictures\\tải xuống.jpg