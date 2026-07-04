
import {test,expect} from '@playwright/test'

test("Get Element Using AltText", async({page})=>{
    await page.goto("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")

     var logo1 = await page.getByAltText("company-branding")
     var logo2 = await page.getByAltText("orangehrm-logo").nth(1)

     await expect(logo1).toBeVisible()
     await expect(logo2).toBeVisible()

     await page.close()
})



