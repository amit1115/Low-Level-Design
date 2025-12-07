#include <iostream>
#include <cstring>
#include <bits/stdc++.h>
using namespace std;

bool validAnagram(string str1, string str2)
{
    int len1 = str1.length();
    int len2 = str2.length();

    if(len1 != len2)
    {
        return false;
    }

    sort(str1.begin(), str1.end());
    sort(str2.begin(), str2.end());

    for (int i = 0; i < len1; i++)
    {
        if (str1[i] != str2[i])
            return false;
    }
    return true;
}

int main() {
    string str1 = "listen";
    string str2 = "silent";
    if(validAnagram(str1, str2))
    {
        cout <<  "The two strings are anagrams of each other." << endl;
    } else {
        cout <<  "The two strings are not anagrams of each other." << endl;
    }
    return 0;
}
