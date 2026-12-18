public class DueDate implements Comparable<DueDate> {
    private int month;
    private int day;
    private int year;

    public DueDate(int month, int day, int year){
        this.month = month;
        this.day = day;
        this.year = year;
    }

    public void extend(int days){
        while(days > 0) {
            int maxDays = 31;
            if (month == 4 || month == 6 || month == 9 || month == 11) {
                maxDays = 30;
            }
            if (month == 2) {
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    maxDays = 29;
                } else {
                    maxDays = 28;
                }
            }
            day++;
            days--;
            if(day > maxDays){
                day = 1;
                month++;
            }
            if(month > 12){
                month = 1;
                year++;
            }
        }
    }

    public void removeTime(int days){
        while(days > 0){
            day--;
            days--;
            if(day < 1){
                month--;
            }
            if(month < 1){
                month = 12;
                year--;
            }
            day = 31;
            if(month == 4 || month == 6 || month == 9 || month == 11) {
                day = 30;
            }
            if(month == 2){
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    day = 29;
                } else {
                    day = 28;
                }
            }
        }
    }

    public String toString(){
        return month + "/" + day + "/" + year;
    }

    public int compareTo(DueDate other){
        if(year > other.year){
            return -1;
        }
        if(year < other.year){
            return 1;
        }
        if(month > other.month){
            return -1;
        }
        if(month < other.month){
            return 1;
        }
        if(day > other.day){
            return -1;
        }
        if(day < other.day){
            return 1;
        }
        return 0;
    }
}
/*
Notes:
Make sure months and days stay valid after extending or removing time. There are 12 months in the year (1-12).
January, March, May, July, August, October, and December have 31 days.
        April, June, September, and November have 30 days
February has 29 days if the year is divisible by 400 or (4 and not 100), and 28 if not

2/27/2000 extended by 2 days becomes 2/29/2000
        2/27/1900 extended by 2 days becomes 3/1/1900
        12/30/2026 extended by 3 days 1/2/2027

A DueDate is greater if its deadline is earlier. They are equal if they represent the exact same date.
        9/1/25 is greater than 12/2/26
        1/1/27 is less than 12/16/26

toString will result in month/day/year: "9/1/2027"
*/