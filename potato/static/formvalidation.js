function namevalidation(){
    let name =document.getElementById("name").value;
    var a=document.getElementById("button");
    if(name.trim()!=""&&name.length>4){
        document.getElementById("namemsg").innerHTML="";
        a.disabled=false;   
    }else{
        document.getElementById("namemsg").innerHTML="<p style='color:red'>Enter valid name</p>";
        a.disabled=true;
    }
}