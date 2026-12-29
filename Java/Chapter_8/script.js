
let studentsData;
let jsonString;

// 1. FETCH JSON FILE

function loadStudents() {

    fetch("students.json")

        .then(response => response.json())

        .then(data => {

            studentsData = data;

            console.log("JSON file loaded:");
            console.log(studentsData);

            showStudents();

        })

        .catch(error => {
            console.log("Error loading JSON:", error);
        });
}


// 2. JSON.stringify()

function convertToJSON() {

    if (!studentsData) {
        alert("Load students first!");
        return;
    }

    jsonString = JSON.stringify(studentsData);

    console.log("Converted into JSON string:");
    console.log(jsonString);

    console.log(typeof jsonString);

    document.getElementById("result").innerText =
        jsonString;
}


// 3. JSON.stringify() WITH FORMATTING

function formattedJSON() {

    let formattedData = JSON.stringify(
        studentsData,
        null,
        4
    );

    console.log(formattedData);
}


// 4. JSON.parse()

function convertToObject() {

    if (!jsonString) {
        alert("Convert to JSON string first!");
        return;
    }

    let convertedObject = JSON.parse(jsonString);

    console.log("Converted back into JavaScript object:");

    console.log(convertedObject);

    console.log(convertedObject.students[0].name);

    document.getElementById("result").innerText =
        convertedObject.students[0].name;
}


// 5. ACCESSING JSON DATA

function showStudents() {

    if (!studentsData) {
        alert("Load students first!");
        return;
    }

    let output = "";

    studentsData.students.forEach(function(student) {

        output +=
            "<h3>" + student.name + "</h3>" +
            "ID: " + student.id + "<br>" +
            "Age: " + student.age + "<br>" +
            "Department: " + student.department + "<br>" +
            "Skills: " + student.skills.join(", ") + "<br>" +
            "Placed: " + student.placed + "<hr>";

    });

    document.getElementById("result").innerHTML = output;
}


// 6. ADDING DATA TO JSON OBJECT

function addStudent() {

    if (!studentsData) {
        alert("Load students first!");
        return;
    }

    let newStudent = {

        id: 104,
        name: "Neha",
        age: 22,
        department: "IT",
        skills: ["Java", "SQL"],
        placed: false

    };

    studentsData.students.push(newStudent);

    console.log("After adding student:");
    console.log(studentsData);

    showStudents();
}


// 7. REMOVING DATA

function removeStudent() {

    if (!studentsData) {
        alert("Load students first!");
        return;
    }

    studentsData.students.pop();

    console.log("After removing student:");
    console.log(studentsData);

    showStudents();
}


// 8. JSON STRING TO OBJECT AGAIN

function restoreData() {

    let data = '{"id":105,"name":"Karan"}';

    let student = JSON.parse(data);

    console.log(student.name);
}


// 9. OBJECT TO JSON STRING

function objectToJSON() {

    let student = {

        id: 106,
        name: "Rohan",
        age: 21

    };

    let data = JSON.stringify(student);

    console.log(data);
}


// 10. ERROR HANDLING IN JSON

function safeParse() {

    let data = '{"name":"Rahul", "age":21}';

    try {

        let student = JSON.parse(data);

        console.log(student);

    }

    catch(error) {

        console.log("Invalid JSON data!");

    }

}
