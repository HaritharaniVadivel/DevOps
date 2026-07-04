/*
Visit a Page with a Dropdown Menu: Navigate to a webpage that contains at least one
 dropdown menu.Select an Option from the Dropdown: Write a test that selects an 
 option from a dropdown menu.Verify the Selected Option: Ensure that the selected
  option is correctly reflected in the UI
(e.g., displayed in the dropdown or a related output).
*/

describe("Handling Drop-Down Menu", ()=>{
    it("Print Selected Value", ()=>{
        cy.visit("https://autotestacademy.com/#/practice/forms")
        cy.get("select[id='country']").select('in')
        .find("[value='in']")
        .then((countryname)=>{
            let actName = countryname.text()
            cy.log("Selected Value is: "+actName)
            
        })
    })
})









