
import { test, expect } from '@playwright/test'

test("Handling promt Alert", async ({ page }) => {
    await page.goto("https://testautomationpractice.blogspot.com/")

    page.on('dialog', async dialog=> {
       expect(dialog.type()).toContain('prompt')
        expect(dialog.message()).toContain('Please enter your name:')
        const message = dialog.message()
        console.log("Get The Prompt Message: "+message)
        await dialog.accept('Haritharani')
    })
    await page.locator("#promptBtn").click()
    await page.waitForTimeout(2000)
     const promttext = await page.locator("#demo").innerText()
    console.log("Get Promt Message : " + promttext)
})