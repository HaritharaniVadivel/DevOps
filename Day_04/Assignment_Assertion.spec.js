
import {test,expect} from '@playwright/test'

test("Validate Newsletter checkbox", async({page})=>{
    await page.goto("https://demo.nopcommerce.com/register?returnUrl=%2F")
     var newsletterchechbox = await page.locator(".form-check-input")
     await expect(newsletterchechbox).toBeChecked()

      const validateText = await page.locator("#register-button")
      await expect(validateText).toHaveText('Register')
})
