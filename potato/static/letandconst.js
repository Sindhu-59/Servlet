console.log("hi");
let a= 10;


//Hoist
//console.log(b);
//let b;


const c=0;
console.log(c);

var b = ()=>{
    console.log("arrow function");
    return 10;
    console.log("return"); //this line will not print and not give error also
};
b();


var v =  function on(){
    console.log("arrow function");
};
v();
