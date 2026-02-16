def main(n):
    if (n <=1):
        return
    else:
        print(n)
        main(n-1)

main(10)