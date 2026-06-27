package core_java.enums.enum_02_enum_with_constructor;

public enum Day {

    MONDAY(101,"First day of the week"),
    TUESDAY(102,"Second day of the week"),
    WEDNESDAY(103,"Third day of the week"),
    THURSDAY(104,"Fourth day of the week"),
    FRIDAY(105,"Fifth day of the week"),
    SATURDAY(106,"its first week off"),
    SUNDAY(107,"its second wek off");

    private int val;
    private String comment;

    Day(int val , String comment){
        this.val=val;
        this.comment = comment;
    }

    public String getComment(){
        return comment;
    }

    public static Day getEnumFromValue(int val){

        for(Day day:Day.values()){
            if(day.val==val)
                return day;
        }
        return null;
    }

}
