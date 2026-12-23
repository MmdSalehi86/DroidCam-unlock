package com.dev47apps.obsdroidcam;

import java.net.ProtocolException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1030ok {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zyhKqkFVOX f19754RSAaYb = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f19755EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f19756ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final EnumC0350Wd f19757zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ok$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1030ok m21089zyhKqkFVOX(String str) throws ProtocolException {
            EnumC0350Wd enumC0350Wd;
            int i;
            String strSubstring;
            N.m18278jtfZsNJMlC(str, "statusLine");
            if (Mk.m18203OXoBRSAa(str, "HTTP/1.", false, 2, null)) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    enumC0350Wd = EnumC0350Wd.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
                    }
                    enumC0350Wd = EnumC0350Wd.HTTP_1_1;
                }
            } else {
                if (!Mk.m18203OXoBRSAa(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
                }
                enumC0350Wd = EnumC0350Wd.HTTP_1_0;
                i = 4;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
            }
            try {
                String strSubstring2 = str.substring(i, i2);
                N.m18281oBRSAaY(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i3 = Integer.parseInt(strSubstring2);
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
                    }
                    strSubstring = str.substring(i + 4);
                    N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new C1030ok(enumC0350Wd, i3, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(N.m18266DjtfZs("Unexpected status line: ", str));
            }
        }

        public zyhKqkFVOX() {
        }
    }

    public C1030ok(EnumC0350Wd enumC0350Wd, int i, String str) {
        N.m18278jtfZsNJMlC(enumC0350Wd, "protocol");
        N.m18278jtfZsNJMlC(str, "message");
        this.f19757zyhKqkFVOX = enumC0350Wd;
        this.f19755EcrQTnpuWeUzy = i;
        this.f19756ixm = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f19757zyhKqkFVOX == EnumC0350Wd.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f19755EcrQTnpuWeUzy);
        sb.append(' ');
        sb.append(this.f19756ixm);
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
