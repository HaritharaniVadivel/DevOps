
import {test,expect} from '@playwright/test'

test("Using CSS Locator", async({page})=>{

    await page.goto("https://demoblaze.com")
    // Using CSS Locator
    await page.click("#login2")//This type coming from Playwright
    await page.locator("#loginusername").fill("Haritharani")
    await page.fill('#loginpassword',"Hari@123")
   await page.locator("#logInModal > div > div > div.modal-footer > button.btn.btn-primary").click()

     const logoutElement = await page.locator('id=logout2');
    await expect(logoutElement).toBeVisible();

    await page.click("#logout2")
    await page.close();

})


