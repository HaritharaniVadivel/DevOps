/*
In Selenium ==> driver.findElement()--Used to find the element
In Cypress ===> cy.get() -- Used to find the element
*/

describe("Find Element Using CSS Locator", ()=>{
    it("Locator Excercise", ()=>{

        cy.visit("https://automationexercise.com/")
        cy.wait(4000)
        cy.get("a[href='/products']").click();
        cy.wait(4000)
        cy.get("input[type='text']").type("shirt")
        cy.get("button[id='submit_search']").click()
        cy.wait(4000)

    })
})



