package projectmanagementsystem;

/**
 *
 * @author tanyo
 */
public class Intake {
    private String intake_ID;
    private String intake_name;
    private String start_date;
    private String end_date;
            
    public Intake(String intake_ID, String intake_name, String start_date, String end_date){
        this.intake_ID = intake_ID;
        this.intake_name = intake_name;
        this.start_date = start_date;
        this.end_date = end_date;
        
    }

    public String getIntake_ID() {
        return intake_ID;
    }

    public void setIntake_ID(String intake_ID) {
        this.intake_ID = intake_ID;
    }

    public String getIntake_name() {
        return intake_name;
    }

    public void setIntake_name(String intake_name) {
        this.intake_name = intake_name;
    }

    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }
    
    
    
}
