class Solution {
public:
    string reversePrefix(string word, char ch) {
        bool first = false;
        string str;
        for(int  i = 0; i<word.length();i++){
            if(word[i] == ch && first == false){
                str.push_back(word[i]);
                reverse(str.begin(), str.end());
                first = true;
            }
            else{
                str.push_back(word[i]);
            }
            
        }
        return str;
    }
};