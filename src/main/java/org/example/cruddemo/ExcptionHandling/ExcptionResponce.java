package org.example.cruddemo.ExcptionHandling;

public class ExcptionResponce {
     int Status;
     String Message;
    String TimeStamp;

    public ExcptionResponce(int status, String message, String timeStamp) {
        Status = status;
        Message = message;
        TimeStamp = timeStamp;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }

    public String getTimeStamp() {
        return TimeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        TimeStamp = timeStamp;
    }
}
