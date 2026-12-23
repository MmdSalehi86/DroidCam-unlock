package com.dev47apps.obsdroidcam;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Ds {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String m17292zyhKqkFVOX(char c) {
        String strValueOf = String.valueOf(c);
        N.m18267RSAaYb(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        N.m18281oBRSAaY(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        N.m18267RSAaYb(upperCase, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = upperCase.substring(1);
        N.m18281oBRSAaY(strSubstring, "substring(...)");
        N.m18267RSAaYb(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }
}
