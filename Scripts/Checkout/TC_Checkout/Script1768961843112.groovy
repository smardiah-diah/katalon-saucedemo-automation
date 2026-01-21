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
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// LOGIN
WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.maximizeWindow()

WebUI.waitForPageLoad(3)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/Login/txt_user_name'), 'standard_user')

WebUI.setText(findTestObject('Object Repository/Login/txt_password'), 'secret_sauce')

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Login/btn_login'))

WebUI.waitForPageLoad(3)

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/inventory.html', false)

WebUI.waitForPageLoad(3)

WebUI.takeFullPageScreenshot()

// ADD TO CART
WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/Inventory/btn_add_sauce_labs_backpack'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_backpack'), 1)

WebUI.click(findTestObject('Inventory/btn_add_sauce_labs_bike_light'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_bike_light'), 1)

WebUI.click(findTestObject('Inventory/btn_add_sauce_labs_bolt_tshirt'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_bolt_tshirt'), 1)

WebUI.click(findTestObject('Inventory/btn_add_sauce_labs_fleece_jacket'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_fleece_jacket'), 1)

WebUI.click(findTestObject('Inventory/btn_add_sauce_labs_onesie'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_onesie'), 1)

WebUI.click(findTestObject('Inventory/btn_add_sauce_labs_red_shirt'))

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_red_shirt'), 1)

WebUI.takeFullPageScreenshot()

// CHECKOUT
WebUI.scrollToElement(findTestObject('Inventory/link_cart'), 2, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Inventory/link_cart'))

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/cart.html', false)

// VERIFY CART
WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_backpack'), 1)

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_bike_light'), 1)

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_bolt_tshirt'), 1)

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_fleece_jacket'), 1)

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_onesie'), 1)

WebUI.verifyElementPresent(findTestObject('Inventory/btn_remove_sauce_labs_red_shirt'), 1)

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Object Repository/Checkout/btn_checkout'))

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/checkout-step-one.html', false)

// VERIFY FORM CHECKOUT
WebUI.verifyElementPresent(findTestObject('Checkout/txt_first_name'), 0)

WebUI.verifyElementPresent(findTestObject('Checkout/txt_last_name'), 0)

WebUI.verifyElementPresent(findTestObject('Checkout/txt_postal_code'), 0)

WebUI.verifyElementPresent(findTestObject('Checkout/btn_continue'), 0)

WebUI.delay(2)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Checkout/btn_continue'))

// VERIFY ERROR MANDATORY FIELD: FIRST NAME
WebUI.verifyTextPresent('Error: First Name is required', false)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Checkout/txt_first_name'), 'John')

WebUI.click(findTestObject('Checkout/btn_continue'))

// VERIFY ERROR MANDATORY FIELD: LAST NAME
WebUI.verifyTextPresent('Error: Last Name is required', false)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Checkout/txt_last_name'), 'Doe')

WebUI.click(findTestObject('Checkout/btn_continue'))

// VERIFY ERROR MANDATORY FIELD: POSTAL CODE
WebUI.verifyTextPresent('Error: Postal Code is required', false)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Checkout/txt_postal_code'), '90001')

WebUI.click(findTestObject('Checkout/btn_continue'))

WebUI.takeFullPageScreenshot()

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/checkout-step-two.html', false)

WebUI.scrollToElement(findTestObject('Checkout/btn_finish'), 0)

WebUI.click(findTestObject('Checkout/btn_finish'))

// VERIFY THANK YOU PAGE
WebUI.verifyTextPresent('Thank you for your order!', false)

WebUI.verifyTextPresent('Your order has been dispatched, and will arrive just as fast as the pony can get there!', false)

WebUI.verifyElementPresent(findTestObject('Checkout/btn_back_home'), 0)

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/checkout-complete.html', false)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Checkout/btn_back_home'))

WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/inventory.html', false)

WebUI.closeBrowser()

