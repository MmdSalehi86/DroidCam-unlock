package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m42230EcrQTnpuWeUzy(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(m42231RSAaYb(i, i2, "index"));
        }
        return i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m42231RSAaYb(int i, int i2, String str) {
        if (i < 0) {
            return zzbn.m42234zyhKqkFVOX("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zzbn.m42234zyhKqkFVOX("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m42232ixm(int i, int i2, int i3) {
        String strM42231RSAaYb;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM42231RSAaYb = m42231RSAaYb(i, i3, "start index");
            } else {
                strM42231RSAaYb = (i2 < 0 || i2 > i3) ? m42231RSAaYb(i2, i3, "end index") : zzbn.m42234zyhKqkFVOX("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM42231RSAaYb);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m42233zyhKqkFVOX(int i, int i2, String str) {
        String strM42234zyhKqkFVOX;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            strM42234zyhKqkFVOX = zzbn.m42234zyhKqkFVOX("%s (%s) must not be negative", "index", Integer.valueOf(i));
        } else {
            if (i2 < 0) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("negative size: ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
            strM42234zyhKqkFVOX = zzbn.m42234zyhKqkFVOX("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException(strM42234zyhKqkFVOX);
    }
}
