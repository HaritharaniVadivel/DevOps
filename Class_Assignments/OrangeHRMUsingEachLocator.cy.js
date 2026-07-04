

describe("Validate OrangeHRM Using Each Locators",()=>{

    it("Using Get Locator",()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.get("[name='username']").type("Admin")
        cy.get("[name='password']").type("admin123")
        cy.get("[type='submit']").click()

        cy.get(".oxd-topbar-header-breadcrumb>h6").should('be.visible','Dashboard')
    })

    it("Using Xpath Locator",()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.xpath("//input[@name='username']").type("Admin")
        cy.xpath("//input[@name='password']").type("admin123")
        cy.xpath("//button[@type='submit']").click()

        cy.xpath("//span[@class='oxd-topbar-header-breadcrumb']/h6").should('be.visible','Dashboard')
    })

    it("Using Find Locator",()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
       cy.get("[name='username']").type("Admin")
       cy.get("[name='password']").type("admin123")
       cy.get("[type='submit']").click()
        cy.get(".oxd-main-menu").eq(1)
           .find(".oxd-text.oxd-text--span.oxd-main-menu-item--name").eq(0).click()
       
    })

    it.only("Using Children Locator",()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
       cy.get("[name='username']").type("Admin")
       cy.get("[name='password']").type("admin123")
       cy.get("[type='submit']").click()
        cy.get(".oxd-main-menu").eq(1)
           .children(".oxd-main-menu-item-wrapper").eq(0).click()
    })
})




