public class Question43Class {
    private int dayOfYear;
    private int[] startOfMonths;
    private String[] monthNames;

    public Question43Class(int dayOfYear) {
        this.dayOfYear = dayOfYear;
        fillMonthArrays();
    }

    public void translateDay(){
        String message = "";
        for (int monthIndex = 0; monthIndex < startOfMonths.length-1; ++monthIndex){
            if (startOfMonths[monthIndex] < dayOfYear  && dayOfYear <= startOfMonths[monthIndex+1]){
                System.out.print(monthNames[monthIndex]);
            }
        }
        if (dayOfYear <= startOfMonths[0] || dayOfYear > startOfMonths[12]){
            System.out.print("Outside scope. Number must be 1 to 365.");
        }
    }



    private void fillMonthArrays(){
        startOfMonths = new int[13];
        monthNames = new String[]{"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        //Fill with dates
        for (int i = 0; i < startOfMonths.length; i++) {
            startOfMonths[i] = switch (i){
                case 0 ->0;
                case 2 -> startOfMonths[i-1] + 28;
                case 4,6,9,11 -> startOfMonths[i-1]+30;
                case 1,3,5,7,8,10,12->  startOfMonths[i-1] + 31;
                default -> throw new IllegalStateException("Unexpected value: " + i);
            };
        }
    }
}
