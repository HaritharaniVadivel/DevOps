
describe("Data Attribute Locator", ()=>{

    it("Login Scenario Using Data_Attribute", ()=>{
        cy.visit("https://automationexercise.com/login")
        cy.get("input[data-qa='signup-name']").type("Helan S")
        cy.get("[data-qa='signup-email']").type("Helan2023@gmail.com")
        cy.get("button[data-qa='signup-button']").click()
    })
})
