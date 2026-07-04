
import {test,expect} from '@playwright/test'

test("Interact With Multiple Element",async({page})=>{

        await page.goto("https://the-internet.herokuapp.com/")
        console.log("Application URL Lunched Sucessfully")

    let totallinks = await page.locator("#content a")
    var linkcounts = await totallinks.count()
    console.log("To Get Total Number Of Links: "+linkcounts)

    for(let i=0; i<linkcounts; i++){
        var linktext = totallinks.nth(i)
        let totallinktexts = await linktext.textContent()
        console.log("Text Of All Links: "+totallinktexts)

        await linktext.click()
       const title =  await page.title()
        console.log("Title: "+title)
        await page.goBack()

    }
})
