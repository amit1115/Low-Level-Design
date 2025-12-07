#include <iostream>
#include <cstring>
using namespace std;

void lowerCaseToUpperCase(string &str)
{
    for(int i=0;i<str.length();i++)
    {
        if(str[i] >= 97  && str[i] <= 122)
        {
            str[i] = str[i] - 'a' +  'A';
        }
    }
}

void upperCaseToLowerCase(string &str)
{
    for(int i=0;i<str.length();i++)
    {
        if(str[i] >= 65  && str[i] <= 90)
        {
            str[i] = str[i] - 'A' +  'a';
        }
    }
}

int main() {
    string str1 = "listen";
    lowerCaseToUpperCase(str1);
    cout << str1 << endl;
    upperCaseToLowerCase(str1);
    cout << str1 << endl;
    return 0;
}
