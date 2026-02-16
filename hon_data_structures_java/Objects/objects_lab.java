package Objects;
// Calculator provides basic arithmetic and utility operations.
// author: Anika Basu 
// version: 9/1/2025
class Calculator
{
    // Adds two numbers.
    // param: a first number
    // param: b second number
    // return: sum of a and b
    public int add(int a, int b)
    {
        return a + b;
    }

    // Subtracts the second number from the first.
    // param: a first number
    // param: b second number
    // return: difference a - b
    public int subtract(int a, int b)
    {
        return a - b;
    }

    // Multiplies two numbers.
    // param: a first number
    // param: b second number
    // return: product of a and b
    public int multiply(int a, int b)
    {
        return a * b;
    }

    // Squares a number.
    // param: n number to square
    // return: n squared
    public int square(int n)
    {
        return n * n;
    }

    // Checks if a number is odd.
    // param: n number to check
    // return: true if odd, false if even
    public boolean isOdd(int n)
    {
        return n % 2 != 0;
    }

    // Returns the greater of two numbers.
    // param: a first number
    // param: b second number
    // return: larger of a and b
    public int max(int a, int b)
    {
        return (a > b) ? a : b;
    }

    // Returns the absolute value of a number.
    // param: n number to process
    // return: absolute value of n
    public int abs(int n)
    {
        return (n < 0) ? -n : n;
    }
}

// Box stores and retrieves a single integer value.
class Box
{
    private int value;

    // Constructs a Box with a given value.
    // param: v initial value
    public Box(int v)
    {
        value = v;
    }

    // Gets the stored value.
    // return: current value
    public int getValue()
    {
        return value;
    }

    // Updates the stored value.
    // param: v new value
    public void setValue(int v)
    {
        value = v;
    }
}

// Counter increments and tracks counts.
class Counter
{
    private int count;

    // Constructs a Counter starting at zero.
    public Counter()
    {
        count = 0;
    }

    // Increases the counter by one.
    public void tick()
    {
        count++;
    }

    // Gets the current count.
    // return: current count
    public int getCount()
    {
        return count;
    }

    // Resets the counter to zero.
    public void reset()
    {
        count = 0;
    }
}

// Flipper alternates between true and false values.
class Flipper
{
    private boolean state;

    // Constructs a Flipper starting at true.
    public Flipper()
    {
        state = true;
    }

    // Returns the current state and flips it.
    // return: current boolean value
    public boolean next()
    {
        boolean current = state;
        state = !state;
        return current;
    }
}

// Fibber generates Fibonacci sequence values.
class Fibber
{
    private int prev1;
    private int prev2;
    private int index;

    // Constructs a Fibber initialized at 0 and 1.
    public Fibber()
    {
        prev1 = 0;
        prev2 = 1;
        index = 0;
    }

    // Returns the next Fibonacci number in sequence.
    // return: next Fibonacci number
    public int next()
    {
        if (index == 0)
        {
            index++;
            return 0;
        }
        else if (index == 1)
        {
            index++;
            return 1;
        }
        else
        {
            int nextVal = prev1 + prev2;
            prev1 = prev2;
            prev2 = nextVal;
            index++;
            return nextVal;
        }
    }
}

// Container stores and retrieves a single object.
class Container
{
    private Object stuff;

    // Constructs a Container with given content.
    // param: s object to store
    public Container(Object s)
    {
        stuff = s;
    }

    // Gets the stored object.
    // return: stored object
    public Object getStuff()
    {
        return stuff;
    }

    // Updates the stored object.
    // param: s new object
    public void setStuff(Object s)
    {
        stuff = s;
    }
}

// Swapper exchanges contents of two containers.
class Swapper
{
    // Swaps the stored values of two containers.
    // param: c1 first container
    // param: c2 second container
    public void swap(Container c1, Container c2)
    {
        Object temp = c1.getStuff();
        c1.setStuff(c2.getStuff());
        c2.setStuff(temp);
    }
}

// Enumerator lists integers in a given range.
class Enumerator
{
    private int current;
    private int high;

    // Constructs an Enumerator with given bounds.
    // param: low starting number
    // param: high ending number
    public Enumerator(int low, int high)
    {
        this.current = low;
        this.high = high;
    }

    // Checks if more numbers remain.
    // return: true if another number exists
    public boolean hasNext()
    {
        return current <= high;
    }

    // Returns the next number in sequence.
    // return: next integer
    public int next()
    {
        return current++;
    }
}
