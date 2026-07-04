

describe("Handling Radio Button", ()=>{
    it("Check Radio Button", ()=>{
        cy.visit("https://testautomationpractice.blogspot.com/")
        cy.get("[type='radio']").eq(1).should('be.not.checked')
        cy.get("[type='radio']").eq(1).click().should('be.checked')


    })


})







