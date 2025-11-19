var heading=document.getElementById("headings");

heading.onclick = function(e){
    console.log("click");
};

heading.addEventListener("headings").onclick = (e)=>{
    heading.innerText="new one";
}