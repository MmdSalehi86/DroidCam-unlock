package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaew {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f26599zyhKqkFVOX = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f26598EcrQTnpuWeUzy = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r11 != 3) goto L58;
     */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzaev m29299EcrQTnpuWeUzy(zzes zzesVar, boolean z) throws zzat {
        int i;
        int iM29301ixm = m29301ixm(zzesVar);
        int iM29300RSAaYb = m29300RSAaYb(zzesVar);
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(4);
        StringBuilder sb = new StringBuilder(String.valueOf(iM29301ixm).length() + 8);
        sb.append("mp4a.40.");
        sb.append(iM29301ixm);
        String string = sb.toString();
        if (iM29301ixm == 5 || iM29301ixm == 29) {
            iM29300RSAaYb = m29300RSAaYb(zzesVar);
            iM29301ixm = m29301ixm(zzesVar);
            if (iM29301ixm == 22) {
                iM35112fZsNJMl = zzesVar.m35112fZsNJMl(4);
            }
        }
        if (z) {
            int i2 = 3;
            if (iM29301ixm != 1 && iM29301ixm != 2 && iM29301ixm != 3 && iM29301ixm != 4 && iM29301ixm != 6 && iM29301ixm != 7 && iM29301ixm != 17) {
                switch (iM29301ixm) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM29301ixm).length() + 31);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iM29301ixm);
                        throw zzat.m30125ixm(sb2.toString());
                }
            }
            if (zzesVar.m35114lCixm()) {
                zzeg.m34738ixm("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (zzesVar.m35114lCixm()) {
                zzesVar.m35118puWeUzyhK(14);
            }
            boolean zM35114lCixm = zzesVar.m35114lCixm();
            if (iM35112fZsNJMl == 0) {
                throw new UnsupportedOperationException();
            }
            if (iM29301ixm == 6) {
                zzesVar.m35118puWeUzyhK(3);
            } else if (iM29301ixm == 20) {
                iM29301ixm = 20;
                zzesVar.m35118puWeUzyhK(3);
            }
            if (zM35114lCixm) {
                if (iM29301ixm == 22) {
                    zzesVar.m35118puWeUzyhK(16);
                    i = 22;
                } else {
                    i = iM29301ixm;
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    zzesVar.m35118puWeUzyhK(3);
                }
                zzesVar.m35118puWeUzyhK(1);
            }
            switch (iM29301ixm) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2);
                    if (iM35112fZsNJMl2 == 2) {
                        i2 = iM35112fZsNJMl2;
                    }
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb3.append("Unsupported epConfig: ");
                    sb3.append(i2);
                    throw zzat.m30125ixm(sb3.toString());
            }
        }
        int i3 = f26598EcrQTnpuWeUzy[iM35112fZsNJMl];
        if (i3 != -1) {
            return new zzaev(iM29300RSAaYb, i3, string, null);
        }
        throw zzat.m30124EcrQTnpuWeUzy(null, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m29300RSAaYb(zzes zzesVar) throws zzat {
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(4);
        if (iM35112fZsNJMl == 15) {
            if (zzesVar.m35117ixm() >= 24) {
                return zzesVar.m35112fZsNJMl(24);
            }
            throw zzat.m30124EcrQTnpuWeUzy("AAC header insufficient data", null);
        }
        if (iM35112fZsNJMl < 13) {
            return f26599zyhKqkFVOX[iM35112fZsNJMl];
        }
        throw zzat.m30124EcrQTnpuWeUzy("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m29301ixm(zzes zzesVar) {
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(5);
        return iM35112fZsNJMl == 31 ? zzesVar.m35112fZsNJMl(6) + 32 : iM35112fZsNJMl;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaev m29302zyhKqkFVOX(byte[] bArr) {
        return m29299EcrQTnpuWeUzy(new zzes(bArr, bArr.length), false);
    }
}
