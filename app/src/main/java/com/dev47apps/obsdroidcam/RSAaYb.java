package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RSAaYb {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int m22587EcrQTnpuWeUzy(C0937mh c0937mh, int i) {
        N.m18278jtfZsNJMlC(c0937mh, "<this>");
        int iM22588zyhKqkFVOX = m22588zyhKqkFVOX(c0937mh.m20792ZsNJMlCixm(), i + 1, 0, c0937mh.m20789EcrQTnpuWeU().length);
        return iM22588zyhKqkFVOX >= 0 ? iM22588zyhKqkFVOX : ~iM22588zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int m22588zyhKqkFVOX(int[] iArr, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }
}
