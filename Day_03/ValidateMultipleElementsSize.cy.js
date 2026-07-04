

describe("Validate Element Size", ()=>{
    it("Getting Product Size", ()=>{
        cy.visit("https://automationexercise.com/")
        cy.get("a[href='/products']").click()
        cy.get("input[id='search_product']").type("Tops")
        cy.get("button[id='submit_search']").click()

        //search an element and hold number of matching node and validate against  expected size
        cy.get(".features_items .col-sm-4").should('have.length',13)


    })

    


})






