package com.google.android.gms.internal.ads;

import androidx.media3.extractor.flv.ME.GTuSOo;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhe {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhb m37901EcrQTnpuWeUzy(zzet zzetVar, boolean z, boolean z2) throws zzat {
        if (z) {
            m37902ixm(3, zzetVar, false);
        }
        String strM35172YbLdHgwGPDjtfZsN = zzetVar.m35172YbLdHgwGPDjtfZsN((int) zzetVar.m35171zyhKqkFVOX(), StandardCharsets.UTF_8);
        int length = strM35172YbLdHgwGPDjtfZsN.length();
        long jM35171zyhKqkFVOX = zzetVar.m35171zyhKqkFVOX();
        String[] strArr = new String[(int) jM35171zyhKqkFVOX];
        int length2 = length + 15;
        for (int i = 0; i < jM35171zyhKqkFVOX; i++) {
            String strM35172YbLdHgwGPDjtfZsN2 = zzetVar.m35172YbLdHgwGPDjtfZsN((int) zzetVar.m35171zyhKqkFVOX(), StandardCharsets.UTF_8);
            strArr[i] = strM35172YbLdHgwGPDjtfZsN2;
            length2 = length2 + 4 + strM35172YbLdHgwGPDjtfZsN2.length();
        }
        if (z2 && (zzetVar.m35147zyhKq() & 1) == 0) {
            throw zzat.m30124EcrQTnpuWeUzy("framing bit expected to be set", null);
        }
        return new zzhb(strM35172YbLdHgwGPDjtfZsN, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m37903zyhKqkFVOX(int i) {
        int i2 = 0;
        while (i > 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m37902ixm(int i, zzet zzetVar, boolean z) throws zzat {
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 7) {
            if (z) {
                return false;
            }
            int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
            StringBuilder sb = new StringBuilder(String.valueOf(iM35173LdHgwGPDjtfZsNJM).length() + 18);
            sb.append("too short header: ");
            sb.append(iM35173LdHgwGPDjtfZsNJM);
            throw zzat.m30124EcrQTnpuWeUzy(sb.toString(), null);
        }
        if (zzetVar.m35147zyhKq() != i) {
            if (z) {
                return false;
            }
            throw zzat.m30124EcrQTnpuWeUzy("expected header type ".concat(String.valueOf(Integer.toHexString(i))), null);
        }
        if (zzetVar.m35147zyhKq() == 118 && zzetVar.m35147zyhKq() == 111 && zzetVar.m35147zyhKq() == 114 && zzetVar.m35147zyhKq() == 98 && zzetVar.m35147zyhKq() == 105 && zzetVar.m35147zyhKq() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw zzat.m30124EcrQTnpuWeUzy(GTuSOo.vjwEpzYDHSk, null);
    }
}
