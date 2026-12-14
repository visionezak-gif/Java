
 
const student = {name: "John Doe", age: 22, courses: [ "Math", "Physics", "Computer Science"], address: { city: "New York", zip: 10001,}}


console.log(student.name)
console.log(student.courses[2])
console.log(student.address.zip)
console.log(student.age = 23)
console.log(student.GPA = 3.8)

function getDetails(){
 return student["name"] + " is " + student["age"] + " years old and has a GPA of "+ student["GPA"]
 
 }
 
console.log(getDetails())





//account ={owner: "Alice", balance: 500, deposit: 200, withdraw: 1000}
//
//balance = balance + deposit
//
//if(withdraw < balance){
//console.log("withdrawal succesful")
//}
//else{
//console.log("Insufficient funds")
//}
//



const inventory = {
   apple: 10,
   banana: 5,
   orange: 8,
   mango: 12
 };


for (const[key, value] of Object.entries(inventory))
console.log(key, value)


sum = 0
for (const value of Object.values(inventory)){
sum += value
}

console.log(sum)


















