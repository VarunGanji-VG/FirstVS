# import pandas as pd
# web = {'Day':[1,2,3,4,5],"vizitors_X":[100,70,60,50,82],'bounce_rate':[20,23,15,10,34]}
# df = pd.DataFrame(web)
# # print(df)


# ****OPERATIONS OF PANDAS***
# Slicing  Head and tail 
# joining & Merging 
# concatination
# changing the Index
# data conversion
# changing the column 



# import pandas as pd
# web1 = pd.DataFrame({'Day':[1,2,3,4,5],"vizitors_X":[100,70,60,50,82],'bounce_rate':[20,23,15,10,34]}, index=[1,2,3,4,5])
# web2 = pd.DataFrame({'Days':[1,2,3,4,5],"vizitors_y":[100,70,60,50,82],'bounce_rate_X':[20,23,15,10,34]}, index=[1,2,3,4,5])
# df = pd.merge(web1,web2)
# print(df)


# import pandas as pd
# web1 = pd.DataFrame({'Day':[1,2,3,4,5],"vizitors_X":[100,70,60,50,82],'bounce_rate':[20,23,15,10,34]}, index=[1,2,3,4,5])
# web2 = pd.DataFrame({'Days':[1,2,3,4,5],"vizitors_y":[100,70,60,50,82],'bounce_rate_X':[20,23,15,10,34]}, index=[1,2,3,4,5])
# df = web1.join(web2)
# print(df)



# import pandas as pd
# import matplotlib.pyplot as plt
# from matplotlib import style
# style.use("fivethirtyeight")
# web2 = pd.DataFrame({'Days':[1,2,3,4,5],"vizitors_y":[100,70,60,50,82],'bounce_rate_X':[20,23,15,10,34]})
# web2.set_index("Days",inplace=True)
# # print(web2)
# web2.plot()
# web2.show()



# import pandas as pd
# import matplotlib.pyplot as plt
# from matplotlib import style
# style.use("fivethirtyeight")
# web2 = pd.DataFrame({'Days':[1,2,3,4,5],"vizitors_y":[100,70,60,50,82],'bounce_rate_X':[20,23,15,10,34]})
# web2= web2.rename(columns={"viz itors_y":"users"})
# print(web2)
 

# concat= pd.concat([df1,df2])
# print(concat)