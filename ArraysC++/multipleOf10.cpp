#include <iostream>
using namespace std;

void tableOf10(int arr[], int size)
{
    for (int i = 0; i < size; i++) 
    {
        arr[i] = 10 * i;
        cout << arr[i] << endl;
    }
}

int main()
{
    int arr[10];
    tableOf10(arr, 10);

    return 0;
}