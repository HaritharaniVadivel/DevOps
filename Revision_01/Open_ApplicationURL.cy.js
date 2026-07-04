

describe("Application URL Lunching", ()=>{

    it("Open Application URL", ()=>{
        cy.visit("https://www.google.co.in")
        cy.title().should('eq','Google')
        cy.viewport(320,480)
        cy.wait(4000)
        cy.viewport(1366,768)



    })
    it("Handling Multiple Element",()=>{
        cy.visit("https://automationexercise.com/")
        cy.get("a[href='/products']").click()
        cy.get("input[id='search_product']").type("Shirt")
        cy.get("button[id='submit_search']").click()

        cy.get(".features_items .col-sm-4").should('have.length',13)
         cy.get(".features_items .col-sm-4").then((totalsize)=>{
            let actsize = totalsize.length
            cy.log("Total size is: "+actsize)
         })

         
    })
    it("Find Element Using Text", ()=>{
            cy.visit("https://automationexercise.com/")
            cy.contains("Signup / Login").click()
            cy.contains("Login to your account").should('be.visible')
           cy.contains('a','Products').click()
           cy.wait(4000)
           cy.contains('a','Home').click() 

         })

         it("Login Scenario Using Xpath",()=>{
            cy.visit("https://automationexercise.com/login")
            cy.xpath("//input[@data-qa='signup-name']").type("Sathishari")
            cy.xpath("//input[@data-qa='signup-email']").type("haritharanisv2026@gmail.com")
            cy.xpath("//button[@data-qa='signup-button']").click()
            cy.contains("Enter Account Information").should('be.visible')
            cy.get(".title.text-center").should('contain','Information')

         })
         it.only("Form Filling in cypress", ()=>{
            cy.visit("https://automationexercise.com/login")
            cy.xpath("//input[@data-qa='signup-name']").type("Sathishari")
            cy.xpath("//input[@data-qa='signup-email']").type("haritharanisv2026@gmail.com")
            cy.xpath("//button[@data-qa='signup-button']").click()
            cy.contains("Enter Account Information").should('be.visible')
            cy.get("#id_gender2").click()
            cy.get("[data-qa='password']").type("Hari@123")
            cy.get("[data-qa='days']").select(20)
            cy.get("[data-qa='months']").select(5)
             cy.get("[data-qa='years']").select(23)
             cy.get(".checkbox #newsletter").click().should('be.checked')
             cy.contains("Address Information").should('be.visible')
             cy.get("[data-qa='first_name']").type("Haritharani")
            cy.get("[data-qa='last_name']").type("Sathish")
            cy.get("[data-qa='company']").type("ABC")
            cy.get("[data-qa='address']").type("Dharmapuri(D.T),Palacode(T.K)")
            cy.get("[data-qa='address2']").type("Jakkasamudram")
            cy.get("[data-qa='country']").select('India').should('have.value','India')
            cy.get("[data-qa='state']").type("TamilNadu")
            cy.get("[data-qa='city']").type("Dharmapuri")
            cy.get("[data-qa='zipcode']").type("636805")
            cy.get("[data-qa='mobile_number']").type("8778698486")
            cy.get("[data-qa='create-account']").click()
            cy.get(".title.text-center").then((getmeaasge)=>{
                let message = getmeaasge.text
                cy.log("Get Message Is: "+message)
            })
            cy.contains('Continue').click()
            cy.get(".logo.pull-left").then((homepage)=>{
                let actpage = homepage.text
                cy.log("Getting Home Page Text Is: "+actpage)
            })
         })
})