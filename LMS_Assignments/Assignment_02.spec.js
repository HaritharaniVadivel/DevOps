
import {test,expect} from '@playwright/test'

test("Login Scenarios",async({page})=>{
    await page.goto("https://practicetestautomation.com/practice-test-login/")
    await page.locator("#username").fill("student")
    await page.locator("#password").fill("Password123")
    await page.locator("#submit").click()
    await page.waitForTimeout(2000)
    let validationtext = await page.locator(".post-header")
        let getmessage = await validationtext.textContent()
        console.log("Get The Login Validation : "+getmessage)
})