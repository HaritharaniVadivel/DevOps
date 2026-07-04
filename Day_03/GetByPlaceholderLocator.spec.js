
import {test,expect} from '@playwright/test'

test("Find Element Using GetByPlaceholder",async({page})=>{
    await page.goto("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
    
    await page.getByPlaceholder("Username").fill("Admin")
    await page.getByPlaceholder("Password").fill("admin123")
    await page.getByText("Login").click

    await page.waitForTimeout(2000)
})