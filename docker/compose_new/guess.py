import random

n = random.randint(1, 10)

while True:
    guess = int(input("Guess a number (1-10): "))

    if guess == n:
        print("Correct!")
        break
    elif guess < n:
        print("Too low")
    else:
        print("Too high")