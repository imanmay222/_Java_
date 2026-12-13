// Create three concurrent tasks.

// Requirements:
// 1. Create a function called PrintTask.
// 2. It should accept an integer id.
// 3. Print the task ID five times.
// 4. Add a one-second delay between iterations.
// 5. Launch three goroutines using go PrintTask().
// 6. Ensure the main function doesn't terminate before the tasks finish.

package main

import (
	"fmt"
	"time"
)

func printTask(taskID int){
	for i:=1;i<6;i++{
		fmt.Printf("Task Iteration : %v for Task_id : %v\n",i,taskID)
		time.Sleep(time.Second)
	}
}

func main(){
	var taskID int
	fmt.Println("enter the task_id for the execution of the GoRoutines : ")
	fmt.Scanf("%v",&taskID)
	go printTask(taskID+1)
	go printTask(taskID+2)
	go printTask(taskID+3) //go routines.

	fmt.Println("Hello from GoLang!!!!")
	
	time.Sleep(time.Second*10)
}