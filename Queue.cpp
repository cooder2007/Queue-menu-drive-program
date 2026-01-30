#include<iostream>

using namespace std;

int main() {
    
    int n,choice,f=-1,r=-1,prg=0,var;
    cout << "Enter the size of Queue: ";
    cin >> n;
    int* queue = new int[n];

    while (prg != 1)
    {
        cout << "\nEnter 1 for Delete Element"
             << "\nEnter 2 for Enter Element"
             << "\nEnter 3 for Peek"
             << "\nEnter 4 to Display Queue"
             << "\nEnter 5 to end the program\n\n";

        cin >> choice;

        switch (choice)
        {
            case 1:
                if (f == -1 || f > r)
                {
                    cout << "\nQueue condition: Underflow\n";
                }
                else
                {
                    cout << "\nRemoved element: " << queue[f] << endl;
                    f++;
                }
                break;

            case 2: 
                if (r == (n-1))
                {
                    cout << "\nQueue condition: Overflow\n";
                }
                else
                {
                    if (f == -1) f = 0; 
                    cout << "\nEnter Variable: ";
                    cin >> var;
                    queue[++r] = var;
                    cout << "Element enqueued successfully\n";
                }
                break;

            case 3: 
                if (f == -1 || f > r)
                {
                    cout << "\nQueue is Empty\n";
                }
                else
                {
                    cout << "\nFront element is: " << queue[f] << endl;
                }
                break;

            case 4: 
                if (f == -1 || f > r)
                {
                    cout << "\nNo element present in queue\n";
                }
                else
                {
                    cout << "\nQueue elements: ";
                    for (int i = f; i <= r; i++)
                        cout << queue[i] << " ";
                    cout << endl;
                }
                break;

            case 5:
                prg = 1;
                cout << "\nProgram Terminated!";
                break;

            default:
                cout << "\nWrong Input\n";
        }
    }

    delete[] queue;
    return 0;
    
    return 0;
}