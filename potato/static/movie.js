var movie=2003;
function film(){
    var movie=2004;
    if(true){
        console.log(movie);
    }
}
film();

let mahesh=50;
function hero(){
    mahesh=60;
    if(true){
        let mahesh=70;
    }
}
hero();
console.log(mahesh);

window.setTimeout(function cb() {},10000); 
loop();
//10000=10secs which hekp us to delay the execution of the function

function loop(){
    for(let i=0;i<10000;i++){
        console.log(i);
    }
}
confirm("Hi.....");
console.log("this is first");

setTimeout(function (){
    console.log("this function run at 2 sec");
},2000);

setTimeout(function cb(){
    console.log("this is third");
},1000);
console.log("now start");
