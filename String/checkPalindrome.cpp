#include <iostream>
#include <cstring>
using namespace std;

bool checkPalindrome(string str)
{
    for(int i=0;i<str.size()/2;i++)
    {
        if(str[i] != str[str.size() - 1 - i])
        {
            return false;
        }
    }
    return true;
}

int main() {
    string myString = "SOSOS";
    if(checkPalindrome(myString))
    {
        cout << "String is a palindrome" << endl ;
    }
    else{
        cout << "Not a plaindrome " << endl;
    }
    return 0;
}
