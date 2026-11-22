class Solution {
    public int countSeniors(String[] details) {
        int res = 0;

        for (String s: details) {
            Character first = s.charAt(11);
            Character second = s.charAt(12);
            if (Character.isDigit(first) && Character.isDigit(second)) {
                String str = "" + first + second; // лучше и проще через сабстрик
                int age = Integer.parseInt(str);
                if (age > 60) res++;
            }
        }

        return res;
    }
}