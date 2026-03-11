import javax.management.InvalidApplicationException;

class DataProcess {
        public void processData(String data) throws InvalidApplicationException {
            if (data == null || data.isEmpty()) {
                throw new InvalidApplicationException("Input data cannot be null or empty.");
            }
            // ... process data
        }

       

       
    }
    
    public class DataProcessor {
        public static void main(String[] args) {
        	DataProcess processor = new DataProcess();

            try {
                processor.processData(""); // Throws InvalidInputException
            } catch (InvalidApplicationException e) {
                System.out.println("Caught Checked Exception: " + e.getMessage());
            }

           
        }
    }