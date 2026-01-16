# Java Keyboard Input Activity

## Introduction

In this activity you write a simple Java program that reads values from the keyboard.

## Part A

You have these tasks to complete:

1. Try running the file Averager.java
2. Modify the Averager.java file (see below)
3. "Commit" the file changes
4. "Push" to GitHub.com

### Step 1

Open your Visual Studio Code editor, and close the folder (menubar "File" > "Close Folder"). You can
then find the "Clone Repository" action in the Explorer pane.

After cloning the repository from GitHub, you will see the following files in the Explorer pane:

- README.md: This file
- Averager.java: The Java file to edit
- .vscode: Various settings for vscode

Then open the Averager.java file and add the following comments in main:

    // Step 1: Create Scanner
    // Step 2: Prompt for A
    // Step 3: Prompt for B
    // Step 4: Calculate the average
    // Step 5: Print the average

This is a high-level sketch of the same TwoAverager program we discussed in class.

Let's commit the work we've done so far. Run the following command:

    $ git add Averager.java

This command will add the changes to the "Staging Area," which is like adding items to a box.

Then run the following command:

    $ git commit -m "Completed Step 1"

This is committing the changes, which is like sealing your box.

## Step 2

How go back to the file Averager.java and add the code after each line and complete them.

Finally, test it out:

    $ java Averager.java
    A: 3
    B: 8
    Average: 5.50

Once you are satisfied with the output, commit the work. Run the following command again:

    $ git add Averager.java

Then run the following command:

    $ git commit -m "Completed Step 2"

### Step 3

Go back to the Averager.java file and change it to compute the average of 3 values (a, b, and c).

First, add the high-level sketch (the lines that start with `//`).

Then, update the code.

Finally, test it out. For example:

    $ java Averager.java
    A: 3
    B: 8
    C: 1
    Average: 4.00

Once you are satisfied with the output, commit the work:

    $ git add Averager.java
    $ git commit -m "Completed Step 3"

Lastly, run this command:

    git push

This will sending your package to destination, which is GitHub.com. The instructor can only access
files that are pushed to GitHub.com, so make sure you always do so at the end!

