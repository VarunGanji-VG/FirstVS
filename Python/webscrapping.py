import requests
import pandas
from bs4 import BeautifulSoup

response=requests.get("https://www.google.com")
# print(response)
soup=BeautifulSoup(response.content, 'html.parser')
print(soup)
