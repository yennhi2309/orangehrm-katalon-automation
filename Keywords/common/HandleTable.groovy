package common
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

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
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class HandleTable {
	
	Screenshot sc = new Screenshot()

	/**
	 * Get all header elements from the table
	 * @param table Katalon test object representing the HTML table
	 * @return List of WebElements representing all header cells
	 */
	@Keyword
	def getAllHeaders(TestObject table) {
		WebElement e = WebUI.findWebElement(table, 5)
		List<WebElement> headers = e.findElements(By.xpath(".//div[contains(@class, 'table-header')]//div[@role='columnheader']"))
		return headers
	}

	/**
	 * Get all header labels as text from the table
	 * @param table Katalon test object representing the HTML table
	 * @return List of Strings containing all header labels
	 */
	@Keyword
	def getAllHeaderLabels(TestObject table) {
		List<WebElement> cells = getAllHeaders(table)
		List<String> headers = cells.collect { it.getText().trim() }
		return headers
	}

	/**
	 * Get the column index of a specific header
	 * @param table Katalon test object representing the HTML table
	 * @param columnName Name of the column header
	 * @return Column index (1-based) or -1 if not found
	 */
	@Keyword
	int getHeaderIndex(TestObject table, String columnName) {
		List<String> headers = getAllHeaderLabels(table)
		return headers.indexOf(columnName) == -1 ? -1 : headers.indexOf(columnName) + 1
	}

	/**
	 * Get all cell values in a specific column
	 * @param table Katalon test object representing the HTML table
	 * @param columnName Name of the column header
	 * @return List of Strings containing all values in the specified column
	 */
	@Keyword
	def getAllValuesInHeader(TestObject table, String columnName) {
		int index = getHeaderIndex(table, columnName)
		WebElement t = WebUI.findWebElement(table)
		List<WebElement> cells = t.findElements(By.xpath(String.format(".//div[contains(@class, 'table-body')]//div[@role='row']/div[@role='cell'][%d]", index)))
		List<String> values = cells.collect { it.getText().trim() }
		return values
	}

	/**
	 * Get all table data as a HashMap, where keys are column names and values are Lists of cell values
	 * @param table Katalon test object representing the HTML table
	 * @return HashMap with column names as keys and Lists of cell values as values
	 */
	@Keyword
	def getAllHashMapValuesInTable(TestObject table) {
		HashMap<String, List<String>> results = new HashMap<>()
		List<String> headers = getAllHeaderLabels(table)
		int numberOfColumn = headers.size()
		for(int i = 1; i<=numberOfColumn; i++) {
			List<String> values = getAllValuesInHeader(table, headers[i-1])
			results.put(headers[i-1], values)
		}
		results.each { key, values -> KeywordUtil.logInfo("${key}: ${values}") }
		return results
	}

	/**
	 * Click on a button in the Action column by row index
	 * @param table Katalon test object representing the HTML table
	 * @param rowIndex Index of the row (1-based index)
	 * @param buttonName Name of the button to click (e.g., "edit", "delete")
	 */
	@Keyword
	def clickOnButtonByRowIndex(TestObject table, int rowIndex, String action) {
		WebDriverWait wait = new WebDriverWait(DriverFactory.getWebDriver(), 20)
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()

		int columnIndex = getHeaderIndex(table, "Actions")
		String name =''
		if(action.containsIgnoreCase('edit')) name = 'pencil'
		else if(action.containsIgnoreCase('edit')) name = 'trash'
		else {
			KeywordUtil.markFailed("Action ${action} does not exist")
			return
		}

		WebElement t = WebUI.findWebElement(table)
		WebElement button = t.findElement(By.xpath(String.format(".//div[contains(@class, 'table-body')]/div[%d]/div[@role='row']/div[@role='cell'][%d]//i[contains(@class, %s)]/parent::button[@type='button']", rowIndex, columnIndex, name)))

		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", button)
		wait.until(ExpectedConditions.elementToBeClickable(button)).click()
	}

	/**
	 * Get all cell values in a specific row as a List
	 * @param table Katalon test object representing the HTML table
	 * @param rowIndex Index of the row (1-based index)
	 * @return List of Strings containing all values in the specified row
	 */
	@Keyword
	def getAllListValuesByRowIndex(TestObject table, int rowIndex) {
		WebElement t = WebUI.findWebElement(table)
		List<WebElement> cells = t.findElements(By.xpath(String.format(".//div[contains(@class, 'table-body')]/div[%d]/div[@role='row']/div[@role='cell']", rowIndex)))
		List<String> values = cells.collect { it.getText().trim() }
		return values
	}


	@Keyword
	def List<List<String>> getAllRows(TestObject table) {
		WebElement t = WebUI.findWebElement(table)
		List<WebElement> rows = t.findElements(By.xpath(".//div[contains(@class, 'table-body')]//div[@role='row']"))

		List<List<String>> result = []

		for (int i = 0; i < rows.size(); i++) {
			result.add(getAllListValuesByRowIndex(table, i + 1))
		}

		return result
	}


	/**
	 * Verify employee data in OrangeHRM table
	 * Automatically combines firstName and middleName
	 * @param table Katalon test object representing the HTML table
	 * @param employeeData HashMap containing employee fields
	 */
//	@Keyword
//	def verifyEmployeeIsPresent(TestObject table, HashMap employeeData) {
//
//		List<String> headers = getAllHeaderLabels(table)
//		KeywordUtil.logInfo("Headers: ${headers}")
//
//		// Build dynamic expected row (the same order as headers)
//		List<String> expectedRow = []
//
//		headers.each { h ->
//
//			if (h.containsIgnoreCase("first") && h.containsIgnoreCase("middle")) {
//				expectedRow.add("${employeeData.firstName} ${employeeData.middleName ?: ''}".trim())
//			}
//			else if (h.containsIgnoreCase("last")) {
//				expectedRow.add(employeeData.lastName)
//			}
//			else if (h.containsIgnoreCase("id")) {
//				expectedRow.add(employeeData.employeeId)
//			}
//			else {
//				// map automatically by converting header name → employeeData key
//				String normalizedKey = h.replaceAll("[^a-zA-Z]", "").toLowerCase()				
//
//				String matchKey = employeeData.keySet().find { k ->
//					k.toLowerCase().replaceAll("[^a-zA-Z]", "") == normalizedKey
//				}
//
//				expectedRow.add(matchKey ? employeeData[matchKey] : "")
//			}
//		}
//
//		KeywordUtil.logInfo("Expected row: ${expectedRow}")
//
//		// Get rows and compare
//		List<List<String>> tableRows = getAllRows(table)
//
//		int rowIndex
//		boolean found = tableRows.any { row ->
//			row == expectedRow
//			rowIndex = tableRows.indexOf(row)
//		}
//
//		if (!found) {
//			KeywordUtil.markFailed("Row not found.\nExpected: ${expectedRow}\nActual: ${tableRows}")
//		} else {
//			KeywordUtil.markPassed("Employee found successfully!")
//			return rowIndex
//		}
//	}
	@Keyword
	def verifyEmployeeIsPresent(TestObject table, Map employeeData) {

		List<String> headers = getAllHeaderLabels(table)
		KeywordUtil.logInfo("Headers: ${headers}")

		// Build dynamic expected row (the same order as headers)
		List<String> expectedRow = []

		headers.each { h ->
			String header = h.toLowerCase()

			if (header.contains("first") && header.contains("middle")) {
				expectedRow.add("${employeeData.firstName} ${employeeData.middleName ?: ''}".trim())
			}
			else if (header.contains("last")) {
				expectedRow.add(employeeData.lastName)
			}
			else if (header.contains("id")) {
				expectedRow.add(employeeData.employeeId)
			}
			else {
				// map automatically by converting header name → employeeData key
				String normalizedKey = header.replaceAll("[^a-zA-Z]", "").toLowerCase()

				String matchKey = employeeData.keySet().find { k ->
					k.toLowerCase().replaceAll("[^a-zA-Z]", "") == normalizedKey
				}

				expectedRow.add(matchKey ? employeeData[matchKey] : "")
			}
		}

		KeywordUtil.logInfo("Expected row: ${expectedRow}")

		// Get rows and compare
		List<List<String>> tableRows = getAllRows(table)

		boolean found = tableRows.any { row ->
			row == expectedRow
		}

		if (!found) {
			KeywordUtil.markFailed("Row NOT FOUND.\nExpected: ${expectedRow}\nActual: ${tableRows}")
		} else {
			KeywordUtil.markPassed("Employee found successfully!")
		}
		sc.takeScreenshot()
	}
}
