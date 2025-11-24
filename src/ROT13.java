public class ROT13 {
    public static void main(String[] args) {
        String enc = encrypt("Asela");
        System.out.println(enc);
        System.out.println(encrypt(enc));

    }

    public static String encrypt(String password) {
        StringBuilder sb = new StringBuilder();
        for (char c : password.toCharArray()) {
            if (!Character.isLetter(c)) {
                sb.append(c);
                continue;
            }

            char base = Character.isUpperCase(c) ? 'A' : 'a';
            sb.append((char) ((c - base + 13) % 26 + base));

        } return sb.toString();
    }
}
