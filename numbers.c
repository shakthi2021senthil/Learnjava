#include<stdio.h>
struct time{
    int hours;
    int minutes;
    int seconds;
};
int main(){
    struct time t1;
    printf("Enter hours: ");
    scanf("%d", &t1.hours);
    printf("Enter minutes: ");
    scanf("%d", &t1.minutes);
    printf("Enter seconds: ");
    scanf("%d", &t1.seconds);

    printf("\nTime Details:\n");
    printf("Hours: %d\n", t1.hours);
    printf("Minutes: %d\n", t1.minutes);
    printf("Seconds: %d\n", t1.seconds);

    return 0;
    struct time t2;
    printf("Enter hours: ");
    scanf("%d", &t2.hours);
    printf("Enter minutes: ");
    scanf("%d", &t2.minutes);
    printf("Enter seconds: ");
    scanf("%d", &t2.seconds);

    printf("\nTime Details:\n");
    printf("Hours: %d\n", t2.hours);
    printf("Minutes: %d\n", t2.minutes);
    printf("Seconds: %d\n", t2.seconds);
}