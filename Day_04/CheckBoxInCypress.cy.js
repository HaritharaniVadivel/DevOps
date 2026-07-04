
describe("CheckBox Handling", ()=>{
    it("Check The CheckBox",()=>{
        cy.visit("https://testautomationpractice.blogspot.com/")
        cy.get("input#sunday").should('be.not.checked')
        cy.get("input#sunday").click().should('be.checked')
        //Uncheck
        cy.get("input#sunday").uncheck().should('be.not.checked')

        //Check All the checkbox 
        cy.get("input.form-check-input[type='checkbox']").check().should('be.checked')
        //Uncheck all tge checkbox
        cy.get("input.form-check-input[type='checkbox']").uncheck().should('be.not.checked')

        //To check first and last checkbox
        cy.get("input.form-check-input[type='checkbox']").first().check().should('be.checked')
        cy.get("input.form-check-input[type='checkbox']").last().check().should('be.checked')

    })

    it.only("Print The CheckBox Text",()=>{
        cy.visit("https://testautomationpractice.blogspot.com/")
        cy.get(".form-check-input[type='checkbox']").check().should('be.checked')
        // cy.get(".form-check-input[type='checkbox']").then((checkboxlength)=>{
        //     let actlength = checkboxlength.length
        //     cy.log("Total CheckBox Count is"+actlength)
        //})
            cy.get(".form-check.form-check-inline .form-check-label").then((text)=>{

                const acttext = text.length
            for(let i=0; i<acttext; i++){
                cy.log(text.eq(i).text())
            }
        })
        
    })
})




