package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarj {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m30038EcrQTnpuWeUzy(zzet zzetVar, int i, int i2) {
        zzetVar.m35156ZsNJMlCixm(i);
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 5) {
            return -9223372036854775807L;
        }
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        if ((8388608 & iM35138EcrQTnpuWeUzy) != 0 || ((iM35138EcrQTnpuWeUzy >> 8) & 8191) != i2 || (iM35138EcrQTnpuWeUzy & 32) == 0 || zzetVar.m35147zyhKq() < 7 || zzetVar.m35173LdHgwGPDjtfZsNJM() < 7 || (zzetVar.m35147zyhKq() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        zzetVar.m35160OXoBRSAa(bArr, 0, 6);
        long j = bArr[0];
        long j2 = bArr[1];
        long j3 = bArr[2];
        long j4 = bArr[3] & 255;
        return ((j & 255) << 25) | ((j2 & 255) << 17) | ((j3 & 255) << 9) | (j4 + j4) | ((((long) bArr[4]) & 255) >> 7);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m30039zyhKqkFVOX(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }
}
