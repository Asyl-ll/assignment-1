#include <iostream>
using namespace std;
long long sumDigits(long long number,int base, long long &calls){
    calls ++;
    if (number==0){
        return 0;
    }
    return (number % base +sumDigits(number / base, base,calls));
}
int main(){
    long long number;
    int base;
    long long calls;
    cin >> number >> base;
    if (base<2){
        cout << "error" << endl;
        return 0;
    }
    calls=0;
    if (number<0){
        number=-number;
    }
    cout << sumDigits(number, base, calls) << " (calls: " << calls << ")" << endl;
}