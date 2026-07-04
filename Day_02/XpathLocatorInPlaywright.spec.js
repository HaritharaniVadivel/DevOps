
import {test,expect} from '@playwright/test'

test('Xpathlocators',async({page})=>{
    await page.goto("https://www.demoblaze.com/")
   
    // //This is Playwright Property Type
    // await page.locator("//a[@id='login2']").click();
    //  await page.locator("//input[@id='loginusername']").fill("Haritharani")
    // await page.locator("//input[@id='loginpassword']").fill("Hari@123")
    // await page.locator("//*[@id='logInModal']/div/div/div[3]/button[2]").click()

    //This is Javascript Property Type
   await page.click("//a[@id='login2']")
    await page.fill("//input[@id='loginusername']","Haritharani")
    await page.fill("//input[@id='loginpassword']","Hari@123")
    await page.click("//*[@id='logInModal']/div/div/div[3]/button[2]")

    const logoutElement = await page.locator("//a[@id='logout2']");
    await expect(logoutElement).toBeVisible();

    await page.click("//a[@id='logout2']")
    await page.close();

})
