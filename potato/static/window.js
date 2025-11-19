console.log(window);
//console.log(window.document.childNodes[1]);
//console.log(document.childNodes[1].children[2]);

// var a=document.firstElementChild.children[1];

// a.innerHTML="<h1 style='color:blue'>Sindhu</h1>";
// console.log(a.innerHTML);
// console.log(a.innertext);

// a.innerText="<h1 style='color:blue'>Sindhu</h1>";
// console.log(a.innertext);

var b=window.document.firstElementChild.children[1].children[1];
console.log(b);
b.innerHTML="<h1>hii</h1>";

var c=document.getElementById(para);
console.log(c);

var d=document.getElementsByClassName("class");
console.log(d.length);

for(let i=0;i<d.length;i++){
    console.log(d[i].innerText);
    d[i].innerText="hi babu";
}

document.getElementsByTagName("p");

var z=document.querySelector("h1");
console.log(z);

console.log(document.querySelectorAll(".headings"));