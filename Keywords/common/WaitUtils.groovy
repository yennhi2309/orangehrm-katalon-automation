package common
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.SelectorMethod
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI




public class WaitUtils {
	@Keyword
	static By getByLocator(TestObject obj) {
		def method = obj.getSelectorMethod()
		def selectors = obj.getSelectorCollection()
		def selectorValue = obj.getSelectorCollection()[obj.getSelectorMethod()]
		switch (method) {
			case SelectorMethod.XPATH:
				return By.xpath(selectorValue)
			case SelectorMethod.CSS:
				return By.cssSelector(selectorValue)
			case SelectorMethod.BASIC:
				return By.xpath(selectorValue)
			default:
				throw new IllegalArgumentException("Unsupported selector method: $method")
		}
	}

	@Keyword
	def waitForElementVisible(TestObject obj = null, WebElement e = null, int timeout = 30) {
		WebDriverWait wait = new WebDriverWait(DriverFactory.getWebDriver(), timeout)

		if(obj != null) wait.until(ExpectedConditions.visibilityOfElementLocated(getByLocator(obj)))

		if(e != null) wait.until(ExpectedConditions.visibilityOf(e))

		if (obj != null && e != null) throw new IllegalArgumentException("Need at least one param (TestObject or WebElement)")
	}

	@Keyword
	def waitForElementInvisible(TestObject obj = null, WebElement e = null, int timeout = 20) {
		WebDriverWait wait = new WebDriverWait(DriverFactory.getWebDriver(), timeout)

		if(obj != null) wait.until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(obj)))

		if(e != null) wait.until(ExpectedConditions.invisibilityOf(e))

		if (obj != null && e != null) throw new IllegalArgumentException("Need at least one param (TestObject or WebElement)")
	}

	@Keyword
	def waitForElementClickableAndClick(TestObject obj = null, WebElement e = null, int timeout = 20) {
		WebDriverWait wait = new WebDriverWait(DriverFactory.getWebDriver(), timeout)

		if(obj != null) {
			wait.until(ExpectedConditions.elementToBeClickable(getByLocator(obj))).click()
		}
		if(e != null) {
			wait.until(ExpectedConditions.elementToBeClickable(e)).click()
		}
		if (obj != null && e != null) throw new IllegalArgumentException("Need at least one param (TestObject or WebElement)")
	}

	@Keyword
	def scrollToElement(TestObject obj) {
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()
		WebElement e = WebUI.findWebElement(obj)
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", e)
	}
}
