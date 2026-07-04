
import {test,expect} from '@playwright/test'

test("Find Element Using GetByLable", async({page})=>{
    await page.goto("https://the-internet.herokuapp.com/login")
    //await page.getByLabel('Username').nth(1).fill("tomsmith")
    await page.getByLabel('Username').fill('tomsmith');
    await page.getByLabel('Password').fill("SuperSecretPassword!")
    await page.getByText('Login').nth(1).click()
    await page.waitForTimeout(2000)
})


