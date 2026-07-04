
import {test,expect} from '@playwright/test'

test("Handling Simple Alert", async({page})=>{
    await page.goto("https://omayo.blogspot.com/")
    page.on('dialog' ,async dialog=>{
        //expect(dialog.type()).toContain('GetAlert')
        const m1 = dialog.message()
        console.log("Get Simple Alert Message: "+m1)
        await dialog.accept()
    })
    await page.locator("#alert1").click()
    await page.waitForTimeout(2000)

})

test("Handling Confimation Alert", async({page})=>{
     await page.goto("https://omayo.blogspot.com/")
    page.on('dialog' ,async dialog=>{
        //expect(dialog.type()).toContain('GetAlert')
        const m2 = dialog.message()
        console.log("Get confirm Alert Message: "+m2)
        await dialog.accept()
    })
    await page.locator("#confirm").click()
    await page.waitForTimeout(2000)
})

test("Handling Prompt Alert", async({page})=>{
     await page.goto("https://omayo.blogspot.com/")
    page.on('dialog' ,async dialog=>{
        //expect(dialog.type()).toContain('GetAlert')
        const m3 = dialog.message()
        console.log("Get Prompt Alert Message: "+m3)
        await dialog.accept('Haritharani')
    })
    await page.locator("#prompt").click()
    await page.waitForTimeout(2000)
})