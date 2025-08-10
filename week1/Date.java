public class Date{

    private int year;
    private int month;
    private int day;

    public Date(int month, int day, int year){
        if( !isValid(year, month, day)){
                    throw new IllegalArgumentException("Date is invalid!");
                }
                this.month = month; 
                this.day = day;
                this.year = year;
            }
        
    private boolean isValid(int year, int month, int day) {
            if( month < 1 || month > 12){
                return false;
            }
            if( year < 0){
                return false;
            }
            if(day < 1 || day > daysInMonth(month, year)){
                return false;
            }
            return true;
    }
    private int daysInMonth(int  month,int year){
        if (month == 4 || month == 6 || month == 9 || month == 11){
            return 30;
        }
        if(month == 2){
            if(isLeapYear(year)){
                return 29;
            }else{
                return 28;
            }
        }
        return 31;

    }
    private boolean isLeapYear(int year){
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0) ){
            return true;
        }
        return false;
    }
        
    public int month(){
        return month;
    }

    public int day(){
        return day;
    }

    public int year(){
        return year;
    }

    public String toString(){
        return "Date: " + day() + "/" + month() + "/" + year();
    }

    public boolean before(Date other){
        return (year < other.year() || (year == other.year() && month < other.month()) || (year == other.year() && month == other.month() && day < other.day()));
    }

    public int daysSinceBeginYear(){
        int days = 0;
        for(int i = 1; i < month; i++){
            days += daysInMonth(i, year);
        }
        return days + day;
    }

    public int daysUntilEndYear(){
        if(isLeapYear(year)){
            return 366 - this.daysSinceBeginYear();
        }else{
        return 365 - this.daysSinceBeginYear();
        }
    }

    public int daysBetween(Date other){
        if(this.year == other.year){
            return Math.abs(this.daysSinceBeginYear() - other.daysSinceBeginYear());
        }else{
            int days = 0;
            Date first = this.before(other) ? this : other;
            Date last = (first == this ? other : this);
            days = first.daysUntilEndYear() + last.daysSinceBeginYear();
            for(int i = first.year + 1; i < last.year; i++){
                days += isLeapYear(i) ? 366 : 365;
            }
            return days;
        }
    }

    public static void main(String[] args){
        Date date = new Date(1, 1, 2025);
        System.out.println(date.daysBetween(new Date(1, 31, 2025)));
    }
}