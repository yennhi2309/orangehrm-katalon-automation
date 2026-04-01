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
    employeeId: null,  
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
    stateProvince: state,
    zipPostalCode: postalCode,
    homeTele: homeTele,
    mobileTele: mobileTele,
    workTele: workTele,
    workEmail: workEmail,
    otherEmail: otherEmail,
    country: country
]
    
WebUI.openBrowser(GlobalVariable.loginUrl)
    
'Login with admin account'
CustomKeywords.'LoginLogout.login'(username, password)

'Navigate to PIM → Add Employee'
CustomKeywords.'common.WaitUtils.click'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName': 'PIM']))
CustomKeywords.'common.WaitUtils.click'(findTestObject('Object Repository/PIMPage/a_TabItem_Dynamic', ['itemName': 'Add Employee']))

'Add Employee'
String employeeId = CustomKeywords.'pages.AddEmployeePage.addEmployee'(employeeData)
employeeData.employeeId = employeeId
CustomKeywords.'pages.AddEmployeePage.verifyBasicInfo'(employeeData.firstName, employeeData.middleName, employeeData.lastName, employeeData.employeeId)

'Upload avatar'
if (employeeData.avatarPath) {
	CustomKeywords.'helpers.EmployeeHelper.uploadAvatar'(employeeData.avatarPath)
}

'Logout and Login as employee'
CustomKeywords.'common.LoginLogout.logout'()
CustomKeywords.'common.LoginLogout.login'(employeeData.username, employeeData.password)

'Navigate to My Info'
CustomKeywords.'common.WaitUtils.click'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName' : 'My Info']))

if (personalDetails) {
	CustomKeywords.'pages.MyInfoPage.updatePersonalDetails'(personalDetails)
}

if (contactDetails) {
	CustomKeywords.'pages.MyInfoPage.updatePersonalDetails'(personalDetails)
}

'Logout'
CustomKeywords.'LoginLogout.logout'()

'Login as admin'
CustomKeywords.'LoginLogout.login'(username, password)

'Navigate to PIM'
CustomKeywords.'common.WaitUtils.click'(findTestObject('Object Repository/MainPage/a_MainMenuItem_Dynamic', ['itemName': 'PIM']))

'Search and verify'
String fullName = "${employeeData.firstName} ${employeeData.middleName} ${employeeData.lastName}"
CustomKeywords.'helpers.EmployeeHelper.searchEmployee'(fullName, employeeId)

'Delete employee'
CustomKeywords.'helpers.EmployeeHelper.deleteEmployee'()

'Verify deleted'
CustomKeywords.'helpers.EmployeeHelper.verifyEmployeeDeleted'(fullName, employeeId)

'Verify cannot login'
CustomKeywords.'LoginLogout.logout'()
boolean loginFailed = !CustomKeywords.'LoginLogout.login'(
		employeeData.username,
		employeeData.password
		)
WebUI.verifyEqual(loginFailed, true)

//if (success) {
//    KeywordUtil.markPassed("✓ Employee Lifecycle Test PASSED")
//} else {
//    KeywordUtil.markFailed("✗ Employee Lifecycle Test FAILED")
//}

WebUI.closeBrowser()