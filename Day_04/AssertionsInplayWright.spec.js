
import {test,expect} from '@playwright/test'

test("AssertionsInPlaywright",async({page})=>{
    await page.goto("https://demo.nopcommerce.com/register?returnUrl=%2F")
    //Page based Assertions
    let pagetitle = await page.title()
    console.log("Get The Page Title: "+pagetitle)
    let pageUrl = await page.url()
    console.log("Get The cureent Page URL : "+pageUrl)

    await expect(page).toHaveTitle(pagetitle)
    await expect(page).toHaveURL(pageUrl)

    //Locator Based Assertions
    const searchelement = await page.locator("#small-searchterms")
    await expect(searchelement).toBeEnabled()
    await expect(searchelement).toBeEditable
    await expect(searchelement).toHaveAttribute('aria-label','Search store')

    //Checked Assertion
    const femalegenderelement = await page.locator("#gender-female")
    await expect(femalegenderelement).not.toBeChecked
        await femalegenderelement.click()
    await expect(femalegenderelement).toBeChecked()

    //Field Assertions
    let fieldelement = await page.locator("#FirstName")
    await expect(fieldelement).toBeEmpty()
    await fieldelement.fill("Haritharani")
    await expect(fieldelement).toHaveValue('Haritharani') //PW assertion
    expect(fieldelement).toHaveValue('Haritharani')  //JS Assertion

})
