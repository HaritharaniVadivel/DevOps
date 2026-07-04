//Write a test to fill out a form and submit it.Verify that the form submission was successful.


describe("Form Filling Scenario",()=>{
    it("Verify Form Submission",()=>{
        cy.visit("https://autotestacademy.com/#/practice/forms")
        cy.get("input[id='firstName']").type("Haritharani")
        cy.get("input[id='lastName']").type("Sathish")
        cy.get("input[id='email']").type("haritharaniv2026@gmail.com")
        cy.get("input[value='female']").click()
        cy.get("input[type='checkbox']").eq(0).click()
        cy.get("select[id='country']").select('in')
        cy.get("button[type='submit']").click()
        cy.get("div[id='submit-message']").then((validmessage)=>{
            let actmessage = validmessage.text()
            cy.log("Get Validation Message: "+actmessage)
        })

    })


})


