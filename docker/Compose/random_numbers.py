import random

numbers = [random.randint(1, 100) for i in range(10)]

print("Random Numbers:", numbers)
print("Maximum:", max(numbers))
print("Minimum:", min(numbers))
print("Average:", sum(numbers) / len(numbers))
