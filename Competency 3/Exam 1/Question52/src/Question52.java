public class Question52 extends TimeClass{


    public Question52() {
    }

    public Question52(int hour) {
        super(hour);
    }

    public Question52(int hour, int minute) {
        super(hour, minute);
    }

    public Question52(int hour, int minute, int second) {
        super(hour, minute, second);
    }

    //incrementSecond - a method that increments the time stored in a Question52 object by one second.
    public void incrementSecond(){
        if (getSecond() == 59){ //Check if makes minute
            setSecond(0);
            incrementMinute();
        } else {
            setSecond(getSecond() + 1);
        }
    }

    //incrementMinute - a method to increment the minute in a Question52 object by one minute
    public void incrementMinute(){
        if(getMinute() == 59){ //Check if makes hour
            setMinute(0);
            incrementHour();
        } else {
            setMinute(getMinute() + 1);
        }
    }

    //incrementHour - a method to increment the hour in a Question52 object by one hour.
    public void incrementHour(){
        if (getHour() == 23) { //If incrementing means tomorrow
            setHour(0);
        } else { //else
            setHour(getHour()+1);
        }
    }

    //toString - a method to print a Question52 object in the form of standard-time format (H:MM:SS AM or PM)

    @Override
    public String toString() {
        String timeMessage = "";
        timeMessage += String.format("%02d",((getHour()>=12) ? getHour()-12 : getHour())) +":"; //Add Hour in 12 hour format
        timeMessage += String.format("%02d",getMinute()) + ":"; //Add Minute
        timeMessage += String.format("%02d",getSecond()) + " ";
        timeMessage += ((getHour()>=12) ? "PM" : "AM");
        return timeMessage;
    }


    //toUniversalString - a method to print a Question52 object in the form of universal-time format (HH:MM:SS)
    public String toUniversalString() {
        String timeMessage = "";
        timeMessage += String.format("%02d",getHour()) + ":"; //Add Hour in 24 hour format
        timeMessage += String.format("%02d",getMinute()) + ":"; //Add Minute
        timeMessage += String.format("%02d",getSecond()) + " "; //Add Second
        return timeMessage;
    }
}
