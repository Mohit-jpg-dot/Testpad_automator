class Solution {
    public String extractYCoordinate(String coords) {
        int index = coords.indexOf("Y:");
        if (index == -1) {
            return "";
        }
        int start = index + 2;
        int end = start;
        while (end < coords.length() && Character.isDigit(coords.charAt(end))) {
            end++;
        }
        return coords.substring(start, end);
    }
}