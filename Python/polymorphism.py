# def add(a,b):
#     print(a+b)
# add(1,2)
# add('var','un')
# add('c','c')
# add((3,4),(5,6)) 


#same type is impoertant in arrays
# import array
# a=array.array('i',[1,2,3,4,5,6])
# b=len(a)  #length of an array
# print(type(a))
# print(a[0])  #accessing the elements
# print(b)
# #methods
# a.insert(1,9)
# a.append(56)
# a.extend([5688])
# a.pop(5)  #removes value at that index
# a.remove(2) #removes values
# i=array.array('i',[5,51,48,9,9532,4])
# j=array.array('i')
# j=i+a
# # print(j)
# # print(a)
# k=a.[0:3]
# print(k)
 
# from array import *
# class mike():
#     def var(self):
#         a=array('i',[1,2,3,4,5,6,7,8,9])
#         for i in a:
#             print(i,end='')
        
# j=mike()
# j.var()

from array import *
class mike():
    def var(self):
        a=array('i',[1,2,3,4,5,6,7,8,9])
        b=0
        while b<a[2]:
            print(b, "here is i")
            b=b+1
            # break
        
j=mike()
j.var()