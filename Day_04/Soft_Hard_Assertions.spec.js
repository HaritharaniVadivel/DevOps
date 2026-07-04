
import {test,expect} from '@playwright/test'


test("Using Hard Assertion" ,async({page})=>{

    await page.goto("https://demoblaze.com/")
    console.log("A")
    await expect(page).toHaveTitle('STORE')
    console.log("B")
    console.log("C")
})

test.only("Using Soft Assertion" ,async({page})=>{

    await page.goto("https://demoblaze.com/")
    console.log("A")
    await expect.soft(page).toHaveTitle('STORE12')
    console.log("B")
    console.log("C")
})