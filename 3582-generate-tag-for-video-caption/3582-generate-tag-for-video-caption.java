class Solution {
    public String generateTag(String caption) {

        String[] words = caption.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();
        sb.append('#');

        for (int i = 0; i < words.length; i++) {
            if (i == 0) {
                sb.append(words[i].toLowerCase());
            } else {
                sb.append(words[i].substring(0,1).toUpperCase());
                sb.append(words[i].substring(1).toLowerCase());
            }
        }
        return sb.toString().substring(0, Math.min(sb.length(), 100));
    }
}