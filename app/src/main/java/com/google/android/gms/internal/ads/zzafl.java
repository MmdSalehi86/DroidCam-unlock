package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafl {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m29353EcrQTnpuWeUzy(long j, zzet zzetVar, zzahk[] zzahkVarArr) {
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        if ((iM35147zyhKq & 64) != 0) {
            int i = iM35147zyhKq & 31;
            zzetVar.m35152XoBRSAaYbLdHgw(1);
            int iM35140lCixm = zzetVar.m35140lCixm();
            for (zzahk zzahkVar : zzahkVarArr) {
                int i2 = i * 3;
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                zzahkVar.mo29389ixm(zzetVar, i2);
                zzgtj.m37382lCixm(j != -9223372036854775807L);
                zzahkVar.mo29393oBRSAaY(j, 1, i2, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m29354ixm(zzet zzetVar) {
        int i = 0;
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() != 0) {
            int iM35147zyhKq = zzetVar.m35147zyhKq();
            i += iM35147zyhKq;
            if (iM35147zyhKq != 255) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m29355zyhKqkFVOX(long j, zzet zzetVar, zzahk[] zzahkVarArr) {
        int iM35138EcrQTnpuWeUzy;
        while (true) {
            if (zzetVar.m35173LdHgwGPDjtfZsNJM() <= 1) {
                return;
            }
            int iM29354ixm = m29354ixm(zzetVar);
            int iM29354ixm2 = m29354ixm(zzetVar);
            int iM35140lCixm = zzetVar.m35140lCixm() + iM29354ixm2;
            if (iM29354ixm2 == -1 || iM29354ixm2 > zzetVar.m35173LdHgwGPDjtfZsNJM()) {
                zzeg.m34738ixm("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM35140lCixm = zzetVar.m35183jtfZsNJMlC();
            } else if (iM29354ixm == 4 && iM29354ixm2 >= 8) {
                int iM35147zyhKq = zzetVar.m35147zyhKq();
                int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
                if (iM35161YbLdHgwGPDjtfZsN == 49) {
                    iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
                    iM35161YbLdHgwGPDjtfZsN = 49;
                } else {
                    iM35138EcrQTnpuWeUzy = 0;
                }
                int iM35147zyhKq2 = zzetVar.m35147zyhKq();
                if (iM35161YbLdHgwGPDjtfZsN == 47) {
                    zzetVar.m35152XoBRSAaYbLdHgw(1);
                    iM35161YbLdHgwGPDjtfZsN = 47;
                }
                boolean z = iM35147zyhKq == 181 && (iM35161YbLdHgwGPDjtfZsN == 49 || iM35161YbLdHgwGPDjtfZsN == 47) && iM35147zyhKq2 == 3;
                if (iM35161YbLdHgwGPDjtfZsN == 49) {
                    z &= iM35138EcrQTnpuWeUzy == 1195456820;
                }
                if (z) {
                    m29353EcrQTnpuWeUzy(j, zzetVar, zzahkVarArr);
                }
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
        }
    }
}
