
import {test,expect} from '@playwright/test'

test("UploadFiles",async({page})=>{
    await page.goto("https://the-internet.herokuapp.com/upload")
    await page.waitForTimeout(4000)

    let filePath  = "C:\\abdd\\abcd.txt"
    await page.setInputFiles('#file-upload',filePath)
    await page.locator("#file-submit").click()

   //let validationText =  await page.locator("#uploaded-files").textContent()
    //console.log("Get The Validation Text: "+validationText)

})

/*import { test, expect } from '@playwright/test';

test('test', async ({ page }) => {
  await page.goto('https://the-internet.herokuapp.com/upload');
  await page.getByRole('button', { name: 'Choose File' }).click();
  await page.getByRole('button', { name: 'Choose File' }).setInputFiles('C:\Users\sathi\OneDrive\Desktop\JavaScript\Assignments');
  await page.getByRole('button', { name: 'Upload' }).click();
  await page.getByText('Selenium Sceernshot.jpg').click();
});*/
