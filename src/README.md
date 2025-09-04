# To-Do List App (Module 2 Assignment)

A simple command-line To-Do list application written in Java.  
Built as part of **Software Development 2, Module 2** at Valencia College.

## Features
- Add a to-do item with a description
- Delete an item by its ID
- View all items in insertion order
- Each item includes:
    - Unique ID
    - Task description
    - Timestamp (when the item was added)

## Usage
Compile and run:

```bash
javac src/ToDoListApp.java
java -cp src ToDoListApp

## EAXMPLE RUN
To-Do App
Commands: add <text> | del <id> | list | quit
> add buy milk
Added  #1  buy milk
> add study module 2
Added  #2  study module 2
> list
#1   [14:05:12] buy milk
#2   [14:05:20] study module 2
> del 1
Deleted #1
> list
#2   [14:05:20] study module 2
> quit
Bye!
