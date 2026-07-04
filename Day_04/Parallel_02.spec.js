
import {test} from '@playwright/test'


//Test Scenario- 02

test("Open Amazon", async({page,browserName})=>{
    await page.goto("https://www.amazon.com")
    console.log("Amazon Opened")
    console.log(`Running yTest On ${browserName}`)
})