
import {test,expect} from '@playwright/test'

test("Handling WebTable", async({page})=>{
    await page.goto("https://testautomationpractice.blogspot.com/")

    const rows = await page.locator("//table[@name='BookTable']/tbody/tr")
    

    const rowscount = await rows.count()
    console.log("Get The Rows Count: "+rowscount)
    
    for(let r=0; r<rowscount; r++){
        const rowtext = await rows.nth(r).innerText()
       console.log(rowtext)
    }
   
    // for(let i=0; i<rowscount; i++){

    //     const cell = await rows.nth(i).locator('td')
    //     const cellcount = await cell.count()
    //    // console.log("Get The Cell Count: "+cellcount)
    // let rowData = [];
    // for(let j=0; j<cellcount; j++){
    //     const celltext = await cell.nth(j).innerText()
    //    // console.log("Get The Text: "+celltext)
    //     rowData.push(celltext.trim());
    // }
    // // Print all cells in one line
    // console.log(rowData.join(' | '));
    // }
})