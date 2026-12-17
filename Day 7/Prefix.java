public class Prefix {
    public static void main(String[] args) {
        String str = "Word Worried Apple watch";
        String[] arr = str.split(" ");
        String result = "";
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            String a = arr[i].substring(0, 2);
            for (int j = 0; j < arr.length; j++) {
                String b = arr[j].substring(0, 2);
                if (a.equalsIgnoreCase(b)) {
                    count++;
                }
            }
            if (count > max) {
                max = count;
                result = a;
            }
        }
        System.out.println("Prefix: " + result);
        System.out.println("Count: " + max);
    }
}