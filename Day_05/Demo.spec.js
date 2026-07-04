
import {test,expect} from '@playwright/test'

test("Upload File",async({page})=>{
    await page.goto("https://testautomationpractice.blogspot.com/")
    const filepath = 'C:\\abdd\\abcd.txt'
    await page.setInputFiles('#singleFileInput',filepath)
    await page.getByText("Upload Single File").click()
    await page.waitForTimeout(2000)
    let message = await page.locator('#singleFileStatus').innerText()
    console.log("Get Uploaded File Name: "+message)
})

test.only("Handling Muliple File Uploaded", async({page})=>{
    await page.goto("https://testautomationpractice.blogspot.com/")
    await page.locator("#multipleFilesInput").setInputFiles([
        'C:\\abdd\\abcd.txt',
        'C:\\abdd\\za.txt'
    ])
    await page.getByText('Upload Multiple Files').click()
    let text = await page.locator("#multipleFilesStatus").innerText()
    console.log("Get The UpLoaded Files Name :"+text)
})
