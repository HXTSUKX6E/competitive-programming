class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) { // заполняем, есть значение - тру, else - false
            allowed[mappings[i][0]][mappings[i][1]] = true;
        }


        for (int i = 0; i < s.length(); i++) {

            int count = 0;

            for (int j = 0; j < sub.length() && i + j < s.length(); j++) { // не ловим IndexOfBounds
                char old = sub.charAt(j);
                char current = s.charAt(i + j);

                if (current == old || allowed[old][current]) count++; //наличие
                else break;
            }

            if (count == sub.length()) return true;
        }

        return false;
    }
}