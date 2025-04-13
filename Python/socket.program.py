import socket
s=socket.socket(socket.AF_INET, socket.SOCK_STREAM) 
s.bind((socket.gethostname(),1234))
s.listen(5)
while True:
    clt, adr = s.accept()
    print(f"connection to {adr} is eastablished")
    clt.send(bytes("scoket pgm in python","utf-8"))
