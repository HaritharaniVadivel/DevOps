

describe("Learning Parent And Child Locator In Cypress", ()=>{
     it("Child Locator Exercise", ()=>{
        cy.visit("https://automationexercise.com/products")
        cy.get(".features_items").children(".col-sm-4").should('have.length',34)
    })

    it("Find Locator Execrise", ()=>{
        cy.visit("https://automationexercise.com/products")
        cy.get(".features_items").children(".col-sm-4").eq(0)
        .find("[href='/product_details/1']")
        .should('have.text','View Product')
    })

    it.only("Validate Number Of CheckBox", ()=>{
        cy.visit("https://omayo.blogspot.com/")
        //cy.get("[type='checkbox']").eq(3).click().should('be.checked') //Approach-1
        cy.get("[type='checkbox']").filter("[value='Pen']").eq(1).click()
        .should('be.checked')



    })
})



