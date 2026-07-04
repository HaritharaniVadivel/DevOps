
import {test} from '@playwright/test'

//Test Scenario-01

test("Open Amazon", async({page})=>{
    await page.goto("https://www.amazon.com")
    console.log("Amazon Opened")
})

test("Open Facebook", async({page})=>{
    await page.goto("https://www.facebook.com")
    console.log("Facebook Opened")
})

test("Open Google", async({page})=>{
    await page.goto("https://www.google.co.in")
    console.log("Google Opened")
})
