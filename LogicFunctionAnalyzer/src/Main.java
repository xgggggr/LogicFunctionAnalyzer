import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Введите количество переменных:");
            if (!scanner.hasNextInt()) {
                System.out.println("Ожидалось целое число (количество переменных)");
                scanner.nextLine();
                continue;
            }
            int numOfVariables = scanner.nextInt();
            scanner.nextLine();
            if (numOfVariables <= 0) {
                break;
            }
            String functionValue = getFunctionValue(scanner, numOfVariables);
            if(functionValue == null){
                continue;
            }
            processFunction(numOfVariables, functionValue);
        }
    }
    private static String getFunctionValue(Scanner scanner, int numOfVariables){

        int expectedLength =(int) Math.pow(2, numOfVariables);
        System.out.println("Введите значение функции(двоичная строка длины " + expectedLength + "):");
        String functionValue = scanner.nextLine().trim();
        if(functionValue.length() != expectedLength) {
            System.out.println("Длина строки не равна " + expectedLength);
            return null;
        }
        for(int i = 0; i < expectedLength; ++i) {
            if (functionValue.charAt(i) != '0' && functionValue.charAt(i) != '1') {
                System.out.println("Строка должна содержать только символы 0 и 1");
                return null;
            }
        }

        return functionValue;
    }
    private static void truthTable(int numOfVariables, String functionValue){
        System.out.println("Таблица истинности:");
        if(numOfVariables == 0){
            if(functionValue.equals("1")){
                System.out.println(" f(x)");
                System.out.println("-----");
                System.out.println("  1  ");
            }
            if (functionValue.equals("0")){
                System.out.println(" f(x)");
                System.out.println("-----");
                System.out.println("  0  ");
            }
        }
        else {
            for (int i = 1; i <= numOfVariables; ++i) {
                if (i < 10) {
                    System.out.print(" x" + i + "  |");
                } else if (i < 100) {
                    System.out.print(" x" + i + " |");
                } else if (i < 1000) {
                    System.out.print(" x" + i + "|");
                }
            }
            System.out.println(" f(x)");
            for (int i = 0; i < numOfVariables; ++i) {
                System.out.print("------");
            }
            System.out.println("-----");
            int lines = (int) Math.pow(2, numOfVariables);
            for (int i = 0; i < lines; ++i) {
                String valuables = Integer.toBinaryString(i);
                while (valuables.length() < numOfVariables) {
                    valuables = "0" + valuables;
                }
                for (int j = 0; j < valuables.length(); ++j) {
                    System.out.print("  " + valuables.charAt(j) + "  |");
                }
                System.out.println("  " + functionValue.charAt(i));
            }
        }
    }
    private static void printFDNF(int numOfVariables, String functionValue) {
        int countZeros = 0;
        int countOnes = 0;
        for (int i = 0; i < functionValue.length(); ++i) {
            if (functionValue.charAt(i) == '0') {
                countZeros += 1;
            } else {
                countOnes += 1;
            }
        }
        if (countOnes == functionValue.length()) {
            System.out.println("СДНФ: 1");
        }
        else if (countZeros == functionValue.length()) {
            System.out.println("СДНФ: 0");
        }
        else if(numOfVariables == 1){
            System.out.print("СДНФ: ");
            for(int bracket = 0; bracket < functionValue.length(); ++bracket){
                if(functionValue.charAt(bracket) == '1'){
                    String values = Integer.toBinaryString(bracket);
                    if(values.equals("1")){
                        System.out.println("(x1)");
                    }
                    else{
                        System.out.println("(!x1)");
                    }
                }

            }
        }
        else {
            System.out.print("СДНФ: ");
            int lastTruth = 0;
            for (int bracket = 0; bracket < functionValue.length(); ++bracket) {
                if (functionValue.charAt(bracket) == '1') {
                    lastTruth = bracket;
                }
            }
            for (int bracket = 0; bracket < functionValue.length(); ++bracket) {
                if (functionValue.charAt(bracket) == '1') {
                    String values = Integer.toBinaryString(bracket);
                    while (values.length() < numOfVariables) {
                        values = "0" + values;
                    }

                    String[] valuesArr = values.split("");

                    for (int valuables = 0; valuables < valuesArr.length; ++valuables) {
                        if (valuesArr[valuables].equals("1")) {
                            valuesArr[valuables] = "x" + Integer.toString(valuables + 1);
                        } else {
                            valuesArr[valuables] = "!x" + Integer.toString(valuables + 1);
                        }
                    }
                    if (bracket != lastTruth) {
                        for (int i = 0; i < valuesArr.length; ++i) {
                            if (i == 0) {
                                System.out.print("(" + valuesArr[i] + " ^ ");
                            } else if (i == valuesArr.length - 1) {
                                System.out.print(valuesArr[i] + ")");
                            } else {
                                System.out.print(valuesArr[i] + " ^ ");
                            }
                        }

                        System.out.print(" v ");
                    } else {
                        for (int i = 0; i < valuesArr.length; ++i) {
                            if (i == 0) {
                                System.out.print("(" + valuesArr[i] + " ^ ");
                            } else if (i == valuesArr.length - 1) {
                                System.out.println(valuesArr[i] + ")");
                            } else {
                                System.out.print(valuesArr[i] + " ^ ");
                            }
                        }
                    }
                }
            }
        }
    }
    private static void printFCNF(int numOfVariables, String functionValue){
        int countZeros = 0;
        int countOnes = 0;
        for(int i = 0; i < functionValue.length(); ++i) {
            if (functionValue.charAt(i) == '0') {
                countZeros += 1;
            } else {
                countOnes += 1;
            }
        }
        if(countOnes == functionValue.length()){
            System.out.println("СКНФ: 1");
        }
        else if(countZeros == functionValue.length()){
            System.out.println("СКНФ: 0");
        }
        else if(numOfVariables == 1){
            System.out.print("СКНФ: ");
            for(int bracket = 0; bracket < functionValue.length(); ++bracket){
                if(functionValue.charAt(bracket) == '0'){
                    String values = Integer.toBinaryString(bracket);
                    if(values.equals("1")){
                        System.out.println("(!x1)");
                    }
                    else{
                        System.out.println("(x1)");
                    }
                }

            }
        }
        else {
            System.out.print("СКНФ: ");
            int lastFalse = 0;
            for (int bracket = 0; bracket < functionValue.length(); ++bracket) {
                if (functionValue.charAt(bracket) == '0') {
                    lastFalse = bracket;
                }
            }
            for (int bracket = 0; bracket < functionValue.length(); ++bracket) {
                if (functionValue.charAt(bracket) == '0') {
                    String values = Integer.toBinaryString(bracket);
                    while (values.length() < numOfVariables) {
                        values = "0" + values;
                    }

                    String[] valuesArr = values.split("");

                    for (int valuables = 0; valuables < valuesArr.length; ++valuables) {
                        if (valuesArr[valuables].equals("1")) {
                            valuesArr[valuables] = "!x" + Integer.toString(valuables+1);
                        } else {
                            valuesArr[valuables] = "x" + Integer.toString(valuables+1);
                        }
                    }
                    if (bracket != lastFalse) {
                        for (int i = 0; i < valuesArr.length; ++i) {
                            if (i == 0) {
                                System.out.print("(" + valuesArr[i] + " v ");
                            } else if (i == valuesArr.length - 1) {
                                System.out.print(valuesArr[i] + ")");
                            } else {
                                System.out.print(valuesArr[i] + " v ");
                            }
                        }

                        System.out.print(" ^ ");
                    } else {
                        for (int i = 0; i < valuesArr.length; ++i) {
                            if (i == 0) {
                                System.out.print("(" + valuesArr[i] + " v ");
                            } else if (i == valuesArr.length - 1) {
                                System.out.println(valuesArr[i] + ")");
                            } else {
                                System.out.print(valuesArr[i] + " v ");
                            }
                        }
                    }
                }
            }
        }
    }
    private static int[] findFictitiousVars(int numOfVariables, String functionValue) {
        boolean[] isSignificant = new boolean[numOfVariables];
        for(int var = 0; var < numOfVariables; ++var){
            for (int line = 0; line < functionValue.length(); ++line) {
                String values = Integer.toBinaryString(line);
                while(numOfVariables > values.length()){
                    values = "0" + values;
                }
                String valuesPair = changeBit(values, var);
                int linePair = Integer.parseInt(valuesPair, 2);
                if(functionValue.charAt(line) != functionValue.charAt(linePair)){
                    isSignificant[var] = true;
                }
            }
        }
        int countFictitious = 0;
        for(int i = 0; i < isSignificant.length; ++i){
            if(!isSignificant[i]){
                countFictitious += 1;
            }
        }
        int[] fictitiousVars = new int[countFictitious];
        int index = 0;
        for(int i = 0; i < isSignificant.length; ++i){
            if(!isSignificant[i]){
                fictitiousVars[index] = i;
                index += 1;
            }
        }
        return fictitiousVars;
    }
    private static String changeBit(String line, int var) {
        String linePair = "";
        for(int i = 0; i < line.length(); ++i){
            if(i == var && line.charAt(var) == '1'){
                linePair = linePair + "0";
            }
            else if(i == var && line.charAt(var) == '0'){
                linePair = linePair + "1";
            }
            else{
                String bit = Character.toString(line.charAt(i));
                linePair = linePair + bit;
            }
        }
        return linePair;
    }
    private static String newFunctionValue(int numOfVariables, String functionValue, int[] fictitiousVars){
        boolean[] keepVariables = new boolean[numOfVariables];
        for(int i = 0; i < numOfVariables; ++i){
            keepVariables[i] = true;
        }
        for(int j : fictitiousVars){
            keepVariables[j] = false;
        }
        int newNumOfVariables = numOfVariables - fictitiousVars.length;
        int newNumOfLines = (int) Math.pow(2, newNumOfVariables);
        String newFunction = "";
        for(int newLine = 0; newLine < newNumOfLines; ++newLine){
            String newValues = Integer.toBinaryString(newLine);
            while(newValues.length() < newNumOfVariables){
                newValues = "0" + newValues;
            }

            String oldValues = "";
            int index = 0;
            for(int var = 0; var < numOfVariables; ++var){
                if(keepVariables[var]){
                    oldValues = oldValues + newValues.charAt(index);
                    index += 1;
                }
                else{
                    oldValues = oldValues + "0";
                }

            }
            int oldLine = Integer.parseInt(oldValues, 2);
            newFunction = newFunction + functionValue.charAt(oldLine);
        }
        return newFunction;
    }
    private static void processFunction(int numOfVariables, String functionValue){
        truthTable(numOfVariables, functionValue);
        printFDNF(numOfVariables, functionValue);
        printFCNF(numOfVariables, functionValue);
        int[] fictitiousVars = findFictitiousVars(numOfVariables, functionValue);
        if(fictitiousVars.length == 0){
            return;
        }
        int newNumOfVars = numOfVariables - fictitiousVars.length;

        String newFunctionValue = newFunctionValue(numOfVariables, functionValue, fictitiousVars);
        System.out.println();
        System.out.println("После удаления фиктивных переменных:");
        System.out.println(newNumOfVars);
        System.out.println(newFunctionValue);
        truthTable(newNumOfVars, newFunctionValue);
        printFDNF(newNumOfVars, newFunctionValue);
        printFCNF(newNumOfVars, newFunctionValue);

    }
}



