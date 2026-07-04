
import {test,expect} from '@playwright/test'

test("Lunch Application URL", async({page})=>{

    await page.goto("https://www.demoblaze.com/")
    //Get the page Title
    let pagetitle = await page.title()
    console.log("Get Page Title: "+pagetitle)
    //Get the cureent Page URL
    let currenturl = await page.url()
    console.log("Get Current URL: "+currenturl)

    //Validating The Page Title And Current URL
     await expect(page).toHaveTitle(pagetitle)
     await expect(page).toHaveURL(currenturl)


})





