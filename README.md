[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/n4JhxjZ1)
# Picasso
# Authors Javan Hirwa, UJ Nwokoye, Israel Mikkelson, Edison Dokken, Ethan Tai

An application that allows the user to create expressions that
evaluate to colors and then eventually to images.

The given code base is a good start, but it is sparsely documented
(document each method/part after you understand what it's doing), and,
as your application grows, you may need to refactor.

See the specification for Picasso on the course web site.

## Running Picasso

To run Picasso, run `picasso.Main`

## Project Organization

`src` - the source code for the project

`conf` - the configuration files for the project

`images` - contains some sample images generated from Picasso. Some of the expressions for these images can be found in the `expressions` directory.

## Code Base History

This code base originated as a project in a course at Duke University.  The professors realized that the code could be designed better and refactored.  This code base has some code leftover from the original version.

## Extensions

### Local Expression History (Edison)
When creating the expression history, I thought upon how terminals are navigated with the arrow keys.
I implemented all of this within the frame, where essentially you use the up and down arrows to go through your local expression history.
You can also use $ followed by a number to access the local history by the expression's index number.

## Using Extensions

### Breeding Expressions
After at least one expression had been input through the GUI, pressing enter or evaluate in the GUI with an empty string
will envoke breed in which it combines past expressions randomly with up to 5 randomly selected operators. These operators include plus,
minus, divide, multiply, modulo, and exponentiate. After an expression has been bred it will be added to the map of previous expressions
to be used in future breeds. Also, pressing start instead of evaluate will begin automatically generating functions rather than having you
press evaluate each time.

### Animation
Add the variable t to your expression and press start to animate your expression changing gradients.
t can be used with the operators and expressions in the same way as x and y, which can cause unique color variation animation,
depending on your uniquely crafted expression. Expressions will only animate if the t variable is present.
If you don't wish to use t and still witness animation, then you can utilize the breed extension.
Simply leave the entry text box empty and press Start. Press Stop to cancel any animation.

