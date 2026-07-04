//Write a test to visit a webpage and verify its title

describe("Lunch Application URL ", function(){

    it("Verify Application Title",()=>{
        cy.visit("https://google.co.in")
        cy.title().should('eq','Google')
        cy.log("Fetching Title Correctly")
    })
})

