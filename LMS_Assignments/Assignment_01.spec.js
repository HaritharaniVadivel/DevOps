
import {test,expect} from '@playwright/test'

test("Lunch BRowser and Take Screenshot",async({page})=>{
    await page.goto("https://practicetestautomation.com/practice-test-login/")
    await page.screenshot({path:'screenshot.png',fullpage:true})
})