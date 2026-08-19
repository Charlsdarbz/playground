package me.darbz.playground.util;

public class TextUtils {

    private static final String NORMAL_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SMALL_CAPS_ALPHABET = "ᴀʙᴄᴅᴇғɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ";

    public static String toSmallCaps(String input) {
        StringBuilder stringBuilder = new StringBuilder(input.length());
        boolean skipNext = false;
        boolean noColor = false;

        int i = 0;

        while (i < input.length()) {
            char ch = input.charAt(i);

            if (!noColor && ch == '&') {
                if (i + 1 < input.length() && input.charAt(i + 1) == '&') {
                    noColor = true;
                    i += 2;
                    continue;
                }

                stringBuilder.append(ch);
                skipNext = true;
                i++;
                continue;
            }

            if (skipNext) {
                stringBuilder.append(ch);
                skipNext = false;
                i++;
                continue;
            }

            if (noColor) {
                noColor = false;
            }

            if (!Character.isLetter(ch)) {
                stringBuilder.append(ch);
                i++;
                continue;
            }

            int index = NORMAL_ALPHABET.indexOf(Character.toUpperCase(ch));

            stringBuilder.append(
                    index != -1
                            ? SMALL_CAPS_ALPHABET.charAt(index)
                            : ch
            );

            i++;
        }

        return stringBuilder.toString();
    }

    // replaces underscores with spaces.
    public static String format(String input) {
        return input.replace('_', ' ');
    }

    public static String colorize(String input) {
        return input.replace('&', '§');
    }
}