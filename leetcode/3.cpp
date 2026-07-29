#include <iostream>
#include <unordered_set>
using namespace std;
int main(){
    string s;
    cin>>s;
    int n=s.size();
    unordered_set<int> st;
    int i,j=0;
    int mx=0;
    while (j<n)
    {
        if (st.find(s[j])==st.end())
        {
            st.insert(s[j]);
        }
        mx=max(mx,j-i+1);
        j++;
        if (st.find(s[j])!=st.end())
        {
            st.erase(s[j]);
            i++;
        
        
        
    }
    cout<<mx;
    
    return 0;
}