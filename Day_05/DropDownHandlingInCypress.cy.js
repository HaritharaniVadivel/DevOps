
describe("Handling DropDown",()=>{
    it.only("DropDown With Select TagName",()=>{
        cy.visit("https://testautomationpractice.blogspot.com/")
        cy.get("#country").select('india')  //Select Option By value attribute and validation also
        .should('have.value','india')
        cy.wait(4000)
        cy.get("#country").select('Japan')  //Select the Value By Using Visible Text
        .should('have.value','japan')
        cy.wait(2000)
        cy.get("#country").select(9)  //Select the Value By using Index
        .should('have.value','india')

        cy.screenshot("FullPage_DropDown")
    })

    it("DropDown Without Select TagName",()=>{
        cy.visit("https://www.dummyticket.com/dummy-ticket-for-visa-application/")
        cy.get("#select2-reasondummy-container").click()
        
        cy.get(".select2-search__field").type("Proof of return at airport").type('{enter}')
        cy.get(".select2-selection__rendered").should('have.text',' Proof of return at airport')

    })
})

