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
import groovy.json.JsonSlurper
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

//1. Get Method/Test Object
def userResponse = findTestObject('swagger/Update Pet')

// 2. Get body payload
def userPayload = userResponse.getHttpBody()

// 3. Parse Json
def jsonBody = new JsonSlurper().parseText(userPayload)

assert jsonBody.id == 1212
assert jsonBody.category.id == 12
assert jsonBody.category.name == 'kucing manis'
assert jsonBody.name == 'meong'
assert jsonBody.tags[0].name == 'acil'
assert jsonBody.status == 'available'

// 4. Send request + return response data
def response = WS.sendRequest(userResponse)

// 5. Define assertion for response
WS.verifyResponseStatusCode(response, 200)
WS.verifyElementPropertyValue(response, 'id', 1212)
WS.verifyElementPropertyValue(response, 'category.id', 12)
WS.verifyElementPropertyValue(response, 'category.name', 'kucing manis')
WS.verifyElementPropertyValue(response, 'name', 'meong')
WS.verifyElementPropertyValue(response, 'tags[0].name', 'acil')
WS.verifyElementPropertyValue(response, 'status', 'available')
