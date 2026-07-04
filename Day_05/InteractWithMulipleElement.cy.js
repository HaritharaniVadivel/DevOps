
describe("Interact Multile Element",()=>{

    it("get the Element Sizes",()=>{
        cy.visit("https://automationexercise.com/")
        cy.get(".features_items .col-sm-4").then((gettotalsizes)=>{
            var totalsizes = gettotalsizes.length
            cy.log("Total Size Of Element Is: "+totalsizes)
        })

    })  

    //Below one is give the text of the element
   /* it.only("get the Element Text",()=>{
        cy.visit("https://automationexercise.com/category_products/4")
        cy.get(".features_items .productinfo.text-center").then((gettotalsizes)=>{
            var totalsizes = gettotalsizes.length
            cy.log("Total Size Of Element Is: "+totalsizes)

            cy.log(gettotalsizes.eq(1).text())

            cy.log("get Total Element texts IS: ")
            for(let i=0; i<totalsizes; i++){

                cy.log(gettotalsizes.eq(i).text())
            }
        })

    }) */

    it("get the Element Text",()=>{
        cy.visit("https://automationexercise.com/category_products/4")
        cy.get(".features_items .choose a").then((gettotalsizes)=>{
            var totalsizes = gettotalsizes.length
            cy.log("Total Size Of Element Is: "+totalsizes)

            cy.log(gettotalsizes.eq(1).text())

            cy.log("get Total Element texts IS: ")
            for(let i=0; i<totalsizes; i++){

                cy.log(gettotalsizes.eq(i).text())
            }
        })

    })

    it.only("Click The View Product One By One",()=>{
        cy.visit("https://automationexercise.com/category_products/4")
        
        cy.screenshot("Test1")  //Take full page screenshot
        cy.get(".features_items .choose a").then((gettotalsizes)=>{
            var totalsizes = gettotalsizes.length
            cy.log("Total Size Of Element Is: "+totalsizes)

            cy.log("get Total Element texts IS: ")
            for(let i=0; i<totalsizes; i++){

                cy.log(gettotalsizes.eq(i).text())
                cy.get(".features_items .choose a").eq(i).click()
                //Getting The page totle
                cy.title().then((title)=>{
                    cy.log(title)
                })

                //Navigation Command
                cy.go('back')
            }
        })

    })
})