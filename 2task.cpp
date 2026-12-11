#include <iostream>
#include <vector>

using namespace std;
long long findMax(int index ,const vector <long long> &array, long long &calls, long long max) {
    calls++;
    if (array[index]>max){
        max=array[index];
    }
    if (index==0){
        return max;
    }
    return findMax (index-1,array,calls,max);
}
int main(){
    long long calls=0;
    int length;
    cin >> length;
    if (length<=0){
        cout << "error" << endl;
        return 0;
    }
    vector <long long> array (length);
    for (int i=0;  i<length; i++ ){
        cin >> array[i];
    }
    cout << findMax(length - 1, array, calls, array[length - 1]) << "(calls:" << calls << ")" << endl;
    return 0;
}