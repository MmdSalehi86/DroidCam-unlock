package androidx.core.util;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public final class TimeUtils {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object f5320zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static char[] f5319EcrQTnpuWeUzy = new char[24];

    private TimeUtils() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m4758EcrQTnpuWeUzy(long j, long j2, PrintWriter printWriter) {
        if (j == 0) {
            printWriter.print("--");
        } else {
            m4759RSAaYb(j - j2, printWriter, 0);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m4759RSAaYb(long j, PrintWriter printWriter, int i) {
        synchronized (f5320zyhKqkFVOX) {
            printWriter.print(new String(f5319EcrQTnpuWeUzy, 0, m4762jtfZsNJMlC(j, i)));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m4760ixm(long j, PrintWriter printWriter) {
        m4759RSAaYb(j, printWriter, 0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m4761zyhKqkFVOX(int i, int i2, boolean z, int i3) {
        if (i > 99 || (z && i3 >= 3)) {
            return i2 + 3;
        }
        if (i > 9 || (z && i3 >= 2)) {
            return i2 + 2;
        }
        if (z || i > 0) {
            return i2 + 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m4762jtfZsNJMlC(long j, int i) {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        long j2 = j;
        if (f5319EcrQTnpuWeUzy.length < i) {
            f5319EcrQTnpuWeUzy = new char[i];
        }
        char[] cArr = f5319EcrQTnpuWeUzy;
        if (j2 == 0) {
            int i6 = i - 1;
            while (i6 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j2 > 0) {
            c = '+';
        } else {
            j2 = -j2;
            c = '-';
        }
        int i7 = (int) (j2 % 1000);
        int iFloor = (int) Math.floor(j2 / 1000);
        if (iFloor > 86400) {
            i2 = iFloor / 86400;
            iFloor -= 86400 * i2;
        } else {
            i2 = 0;
        }
        if (iFloor > 3600) {
            i3 = iFloor / 3600;
            iFloor -= i3 * 3600;
        } else {
            i3 = 0;
        }
        if (iFloor > 60) {
            int i8 = iFloor / 60;
            iFloor -= i8 * 60;
            i4 = i8;
        } else {
            i4 = 0;
        }
        if (i != 0) {
            int iM4761zyhKqkFVOX = m4761zyhKqkFVOX(i2, 1, false, 0);
            int iM4761zyhKqkFVOX2 = iM4761zyhKqkFVOX + m4761zyhKqkFVOX(i3, 1, iM4761zyhKqkFVOX > 0, 2);
            int iM4761zyhKqkFVOX3 = iM4761zyhKqkFVOX2 + m4761zyhKqkFVOX(i4, 1, iM4761zyhKqkFVOX2 > 0, 2);
            int iM4761zyhKqkFVOX4 = iM4761zyhKqkFVOX3 + m4761zyhKqkFVOX(iFloor, 1, iM4761zyhKqkFVOX3 > 0, 2);
            i5 = 0;
            for (int iM4761zyhKqkFVOX5 = iM4761zyhKqkFVOX4 + m4761zyhKqkFVOX(i7, 2, true, iM4761zyhKqkFVOX4 > 0 ? 3 : 0) + 1; iM4761zyhKqkFVOX5 < i; iM4761zyhKqkFVOX5++) {
                cArr[i5] = ' ';
                i5++;
            }
        } else {
            i5 = 0;
        }
        cArr[i5] = c;
        int i9 = i5 + 1;
        boolean z = i != 0;
        int iM4763qkFVOXoBRSAaY = m4763qkFVOXoBRSAaY(cArr, i2, 'd', i9, false, 0);
        int iM4763qkFVOXoBRSAaY2 = m4763qkFVOXoBRSAaY(cArr, i3, 'h', iM4763qkFVOXoBRSAaY, iM4763qkFVOXoBRSAaY != i9, z ? 2 : 0);
        int iM4763qkFVOXoBRSAaY3 = m4763qkFVOXoBRSAaY(cArr, i4, 'm', iM4763qkFVOXoBRSAaY2, iM4763qkFVOXoBRSAaY2 != i9, z ? 2 : 0);
        int iM4763qkFVOXoBRSAaY4 = m4763qkFVOXoBRSAaY(cArr, iFloor, 's', iM4763qkFVOXoBRSAaY3, iM4763qkFVOXoBRSAaY3 != i9, z ? 2 : 0);
        int iM4763qkFVOXoBRSAaY5 = m4763qkFVOXoBRSAaY(cArr, i7, 'm', iM4763qkFVOXoBRSAaY4, true, (!z || iM4763qkFVOXoBRSAaY4 == i9) ? 0 : 3);
        cArr[iM4763qkFVOXoBRSAaY5] = 's';
        return iM4763qkFVOXoBRSAaY5 + 1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m4763qkFVOXoBRSAaY(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
        if ((!z || i3 < 3) && i <= 99) {
            i4 = i2;
        } else {
            int i5 = i / 100;
            cArr[i2] = (char) (i5 + 48);
            i4 = i2 + 1;
            i -= i5 * 100;
        }
        if ((z && i3 >= 2) || i > 9 || i2 != i4) {
            int i6 = i / 10;
            cArr[i4] = (char) (i6 + 48);
            i4++;
            i -= i6 * 10;
        }
        cArr[i4] = (char) (i + 48);
        cArr[i4 + 1] = c;
        return i4 + 2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m4764oBRSAaY(long j, StringBuilder sb) {
        synchronized (f5320zyhKqkFVOX) {
            sb.append(f5319EcrQTnpuWeUzy, 0, m4762jtfZsNJMlC(j, 0));
        }
    }
}
