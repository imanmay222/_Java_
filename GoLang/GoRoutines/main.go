package main

import (
	"fmt"
	"time"
)

func PrintNumber(task_id int){
	for i:=1;i<=5;i++{
		fmt.Printf("Number : %v, Task Id : %v\n",i,task_id)

		time.Sleep(time.Second) //sleeps for 1 sec
	}
}

func main(){
	go PrintNumber(1)
	go PrintNumber(2)
	go PrintNumber(3)
	go PrintNumber(4) //go routines.

	fmt.Print("Hello from GoLang")
	time.Sleep(time.Second*16)
}