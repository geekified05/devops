import random

nums = [random.randint(1, 100) for i in range(10)]

print(nums)
print("Maximum:", max(nums))
print("Minimum:", min(nums))
print("Average:", sum(nums)/len(nums))