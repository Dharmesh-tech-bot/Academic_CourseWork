#include <iostream>
using namespace std;

class student{
    string name;
    int age;

    public:
    void setName(string name){
        this->name=name;
    }
    void setAge(int age){
        this->age=age;
    }

    string getName(){
        return name;
    }

    int getAge(){
        return age;
    }
};


int main()
{
    student s;
    s.setName("Dharmesh Kumar");
    s.setAge(19);

    cout<<"\nName : " <<s.getName();
    cout<<"\nAge: " <<s.getAge();

    return 0;
}
