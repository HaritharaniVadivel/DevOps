
import {test,expect} from '@playwright/test'

test("To get HyperLink Count",async({page})=>{
    await page.goto("https://www.google.co.in")
    let linkcount = await page.locator(".L3eUgb a")
        const totalcount = await linkcount.count()
        console.log("To Get Total Link Count : "+totalcount)
        for(let i=0; i<totalcount; i++){
            let linktext = await linkcount.nth(i)
            const totaltext = await linktext.textContent()
            console.log("Link Text Is: "+totaltext)
        }
})
