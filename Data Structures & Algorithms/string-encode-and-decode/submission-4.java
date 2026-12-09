class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (String s: strs) {
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if (str == "") return new ArrayList<>();
        System.out.println(str);
        List<String> decoded_strs = new ArrayList<>();
        StringBuilder length = new StringBuilder();
        StringBuilder s = new StringBuilder();
        boolean isLengthChar = true;
        int i = 0;
        while (i < str.length() || !isLengthChar) {
            if (isLengthChar) {
                if (str.charAt(i) != '#') length.append(str.charAt(i));
                else isLengthChar = false;
                i++;
                continue;
            }

            int l = Integer.parseInt(length.toString());
            for (int j = 0; j < l; j++) {
                s.append(str.charAt(i++));
            }
            isLengthChar = true;
            decoded_strs.add(s.toString());
            s = new StringBuilder();
            length = new StringBuilder();
        }
        return decoded_strs;
    }
}
