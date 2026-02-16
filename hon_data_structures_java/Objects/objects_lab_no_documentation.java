package Objects;
class Calculator
{
    public int add(int a, int b)
    {
        return a + b;
    }

    public int subtract(int a, int b)
    {
        return a - b;
    }

    public int multiply(int a, int b)
    {
        return a * b;
    }

    public int square(int n)
    {
        return n * n;
    }

    public boolean isOdd(int n)
    {
        return n % 2 != 0;
    }

    public int max(int a, int b)
    {
        return (a > b) ? a : b;
    }

    public int abs(int n)
    {
        return (n < 0) ? -n : n;
    }
}

class Box
{
    private int value;

    public Box(int v)
    {
        value = v;
    }

    public int getValue()
    {
        return value;
    }

    public void setValue(int v)
    {
        value = v;
    }
}

class Counter
{
    private int count;

    public Counter()
    {
        count = 0;
    }

    public void tick()
    {
        count++;
    }

    public int getCount()
    {
        return count;
    }

    public void reset()
    {
        count = 0;
    }
}

class Flipper
{
    private boolean state;

    public Flipper()
    {
        state = true;
    }

    public boolean next()
    {
        boolean current = state;
        state = !state;
        return current;
    }
}

class Fibber
{
    private int prev1;
    private int prev2;
    private int index;

    public Fibber()
    {
        prev1 = 0;
        prev2 = 1;
        index = 0;
    }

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

class Container
{
    private Object stuff;

    public Container(Object s)
    {
        stuff = s;
    }

    public Object getStuff()
    {
        return stuff;
    }

    public void setStuff(Object s)
    {
        stuff = s;
    }
}

class Swapper
{
    public void swap(Container c1, Container c2)
    {
        Object temp = c1.getStuff();
        c1.setStuff(c2.getStuff());
        c2.setStuff(temp);
    }
}

class Enumerator
{
    private int current;
    private int high;

    public Enumerator(int low, int high)
    {
        this.current = low;
        this.high = high;
    }

    public boolean hasNext()
    {
        return current <= high;
    }

    public int next()
    {
        return current++;
    }
}
