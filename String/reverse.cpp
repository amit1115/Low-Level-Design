#include <iostream>
#include <cstring>
using namespace std;

void reverseString(string &str) {
    for (int i = 0; i < str.size() / 2; ++i) {
        // Swap characters from the beginning with characters from the end
        char temp = str[i];
        str[i] = str[str.size() - 1 - i];
        str[str.size() - 1 - i] = temp;
    }
}

int main() {
    string myString = "Amit";
    
    cout << "Original string: " << myString << endl;

    // Reverse the string
    reverseString(myString);

    cout << "Reversed string: " << myString << endl;
    return 0;
}
