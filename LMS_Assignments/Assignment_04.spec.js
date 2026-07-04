
import {test,expect} from '@playwright/test'

test("Upload Files",async({page})=>{
    await page.goto("https://the-internet.herokuapp.com/upload")

    let filepath = "C:\\abdd\\abcd.txt"
    await page.setInputFiles('#file-upload',filepath)
    await page.locator("#file-submit").click()
    await page.waitForTimeout(2000)

    let gettext = await page.locator("#uploaded-files").textContent()
    console.log("Get Uploaded Folder Text: "+gettext)
})
