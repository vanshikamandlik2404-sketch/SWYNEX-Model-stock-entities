# SWYNEX Task 1: Model stock entities

## What this project does
My project reads 24 stock movements from a CSV file and keeps track of how much stock each product has in each warehouse .or input represents fictional practice case not the real client engagement.

## Class diagram
![Class diagram](docs/class-diagram.png)

## My classes
- **Item**: Item stores only one thing i.e. product's SKU code and it can't be changed because SKU is the product's id,so if it becomes same it will get mixed ....it is just like the roll no. of student in a classroom.
- **Movement**: If the direction is IN, give the quantity as it is (+11). Otherwise give it as negative (-9)." This is how OUT movements reduce the stock when we add everything up.
- **Direction**: I made Direction so that a movement can only be IN or OUT. If the CSV has a wrong word like 'sideways', the program rejects that row.
- **StockLedger**: It keeps all the accepted movements, will refuse any of the repeated movement ID, and calculates the stock for each product in each warehouse
- **MovementLoader**: It reads the CSV file and makes a Movement from each row.

## Decisions I made
1. ID's i have made will get fixed once created and for that i have used 'final' keyword.
2. Bad rows are rejected and a reason is saved. I do not fix them silently.
3. For negative stock i will report it because the data has no starting stock rather than rejecting them.

## Limitations
1.The data has no dates, so I cannot know the order of movements or the stock on a certain day.
2.There are no product names, only SKU codes.

## How to run
```
javac -d build src/*.java
java -cp build Main
```

## Output
![Program output](docs/output-screenshot.png)

## Tests
| ID | Case | Expected | Observed | Result |
|----|------|----------|----------|--------|
| T01 | Normal input | 24 loaded, 0 rejected | 24 loaded, 0 rejected | PASS |
| T02 | Empty input | 0 loaded | 0 loaded | PASS |
| T03 | Bad data | 1 loaded, 4 rejected | 1 loaded, 4 rejected | PASS |

## What I learned
I learned how to stop bad data from entering a program, and I used Claude (an AI assistant) to help me build the project and understand the code. I have also learned what final means, or what a getter is and why we will not be using setter as this is the major diff i came across.
