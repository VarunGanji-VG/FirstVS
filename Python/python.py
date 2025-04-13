# x= "varun"
# print(x)


# F-String
# =================================================
# x= "varun"
# print(f"hello {x}")
# ========================================================
# name = input("whats your name?:")
# age= input("whats your age?:")
# print(f"hello {name} !!")
# print(f"Dude your age is {age}, you are not allowed !!")


# ============================================================


# length=int(input("what is the lenght of rectangle :"))
# width=int(input("what is the width of rectangle :"))
# area=length * width
# print(f"the area of rectangle is : {area}")


# ============================================================
# import math 
# radius =float(input("what is the radius of circle :"))
# circle =2* math.pi* radius
# print(f"the area of cirle is : {circle}")



# import time
# seconds = int(input("enter the time : "))
# for seconds in range(seconds,0,-1):
#     time.sleep(2)
#     print(f"00:00:{seconds}")
# print("Time UP")


# rows =   int(input(" Enter the Numbe rof rows : "))
# Colums = int(input(" Enter the Numbe rof columns : "))

# for rows in range(0,rows):
#     for colums in range(0,Colums):
#         print(colums, end = " ")
#     print()


# food = input("Enter the food that you need (q to Quit) : ")
# price = float(input("Enter the price that you need (q to Quit) : "))



Display_Tiffins={"1":"Bonda","2":"Puri","3":"dosa","4":"idli"}
Display_drinks={"1":"water bottle","2":"tea","3":"boost","4":"horlicks"}


while True:
    order=input("Enter 1 for food menu and 2 for drinks (q to quit):")
    if order == 'q': 
        print("Thank you for your response.. !!") 
        break
    elif order == '1':
      print(f"Food Menu {Display_Tiffins}")
      x=int(input("Enter your order: "))
    if x == 1:
       print("ey sir ku plate bondee")
    elif order == '2':
      print(f"Drinks menu: {Display_drinks}")













