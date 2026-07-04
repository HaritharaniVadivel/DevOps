/*
In Selnium ==> driver.gettitle()--> It's return the URL title
In Cypress ==> cy.title() ==> it's return the title

 In selenium we have one method to validate the URL==> Like, Assert
In Cypress we have one function ==> should('eq','Expected title'
*/


describe("Validate URl Title", ()=>{
     it("Validate the URL-Positive", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.title()//.should('eq',"OrangeHRM")
        cy.log("Title getting sucessfully")
        

})
     it("Validate Google URL- Negative", ()=>{
          cy.visit("https://www.google.com/")
          cy.title().should("eq","google")
          cy.log("Google title getting Correctly")

     })

})











