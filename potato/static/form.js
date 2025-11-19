function formvalidation(event){
    event.preventDefault();
    var name = document.getElementById("name").value;
    console.log(name);
    let email = document.getElementById("emailid").value;
    console.log(email);
    var button = document.getElementById("button");
    var errMsg = document.getElementById("errormsg");
    var nameError = document.getElementById("namemsg");
    var emailError = document.getElementById("emailmsg");
    console.log.isChecked.checked;

    if(
        name.trim()!="" && 
        email.trim()!="" &&
         name.length && 
         email.includes("0") && (isNoChecked.checked == true || isYesChecked.checked == true)
        )
         {
            if(isYesChecked!= false || isNoChecked!= false){
            button.disabled = false;
            errMsg.innerHTML = "<span style = 'color:green'>Valid data:</span>";
             emailError.innerHTML="";
              nameError.innerHTML="";
          
            }
            else{
                 errMsg.innerHTML = "<span style = 'color:green'>Valid data:</span>";
             emailError.innerHTML="";
              nameError.innerHTML="";
            }
    }
    else{
        buttonutton.disabled = true;
        emailError.innerHTML="<span style = 'color:red'>Enter valid email:</span>";
         nameError.innerHTML="<span style = 'color:red'>Enter valid name:</span>";
          errMsg.innerHTML="<span style = 'color:red'>Valid data:</span>";
    }
}