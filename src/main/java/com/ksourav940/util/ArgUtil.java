package com.ksourav940.util;

import com.ksourav940.Logger;
import com.ksourav940.data.Category;

public class ArgUtil {

    public Args parseArgs(String[] args){

        if(!validate(args)){
            throw new RuntimeException("Invalid arguments");
        }

        Args argsObj = new Args();

        String cmdString = args[0];
        Commands command = switch (cmdString){
            case "start" -> Commands.TASK_START;
            case "stop" -> Commands.TASK_STOP;
            case "report" -> "task".equals(args[1]) ? Commands.REPORT_TASKS :
                "category".equals(args[1]) ? Commands.REPORT_CATEGORY : null;
            default -> throw new RuntimeException("Invalid input arguments: " + cmdString);
        };

        argsObj.setCommands(command);
        if(Commands.TASK_START.equals(command) || Commands.TASK_STOP.equals(command)){
            argsObj.setTaskName(args[1]);
            argsObj.setCategoryName(args.length == 3 ? args[2] : Category.NONE);
        }
        return argsObj;
    }

    public boolean validate(String[] args){
        if(args.length < 2){
            Logger.log("Error! NOt enough arguments!");
            return false;
        }
        return true;
    }
}
