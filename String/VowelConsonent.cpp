#include <iostream>
#include <cstring>
using namespace std;

void vowelAndCons(string str)
{
    char ch;
    int countVow = 0, countCon = 0;
    for(int i=0;i<str.size();i++)
    {
        ch = str[i];
        if(ch == 'a' || ch == 'A' || ch == 'e' | ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U')
        {
            countVow++;
        }
        else if((ch >= 'A' && ch <= 'Z') ||  (ch >= 'a' && ch <= 'z'))
        {
            countCon++;
        }
    }

    cout << "No of Vowels = " << countVow << endl;
    cout << "No of Consonants = " << countCon << endl;
}

int main() {
    string myString = "My name is John Doe";
    vowelAndCons(myString);

    return 0;
}
