package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f26817EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f26818RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f26819ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f26820zyhKqkFVOX;

    public zzahn(List list, int i, String str, int i2) {
        this.f26820zyhKqkFVOX = list;
        this.f26817EcrQTnpuWeUzy = i;
        this.f26819ixm = str;
        this.f26818RSAaYb = i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzahn m29463zyhKqkFVOX(zzet zzetVar) throws zzat {
        int iM35147zyhKq;
        int iM35147zyhKq2;
        int i;
        int i2;
        int i3;
        try {
            if (zzetVar.m35138EcrQTnpuWeUzy() != 0) {
                throw zzat.m30124EcrQTnpuWeUzy("Unsupported VVC version", null);
            }
            int iM35147zyhKq3 = zzetVar.m35147zyhKq();
            int i4 = iM35147zyhKq3 >> 1;
            int i5 = 1;
            String str = "L";
            if ((iM35147zyhKq3 & 1) != 0) {
                zzetVar.m35152XoBRSAaYbLdHgw(1);
                int iM35147zyhKq4 = zzetVar.m35147zyhKq() >> 4;
                iM35147zyhKq = zzetVar.m35147zyhKq() >> 5;
                int iM35147zyhKq5 = zzetVar.m35147zyhKq() & 63;
                int iM35147zyhKq6 = zzetVar.m35147zyhKq();
                i = iM35147zyhKq6 >> 1;
                str = (iM35147zyhKq6 & 1) != 0 ? "H" : "L";
                iM35147zyhKq2 = zzetVar.m35147zyhKq();
                zzetVar.m35152XoBRSAaYbLdHgw(iM35147zyhKq5);
                int i6 = iM35147zyhKq4 & 7;
                if (i6 > 1) {
                    int iM35147zyhKq7 = zzetVar.m35147zyhKq();
                    for (int i7 = 0; i7 < i6 - 1; i7++) {
                        if (((iM35147zyhKq7 >> (7 - i7)) & 1) != 0) {
                            zzetVar.m35152XoBRSAaYbLdHgw(1);
                        }
                    }
                }
                zzetVar.m35152XoBRSAaYbLdHgw(zzetVar.m35147zyhKq() * 4);
                zzetVar.m35152XoBRSAaYbLdHgw(6);
            } else {
                iM35147zyhKq = 0;
                iM35147zyhKq2 = 0;
                i = 0;
            }
            int iM35147zyhKq8 = zzetVar.m35147zyhKq();
            int iM35140lCixm = zzetVar.m35140lCixm();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                i2 = 12;
                i3 = 13;
                if (i8 >= iM35147zyhKq8) {
                    break;
                }
                int iM35147zyhKq9 = zzetVar.m35147zyhKq() & 31;
                int iM35161YbLdHgwGPDjtfZsN = (iM35147zyhKq9 == 13 || iM35147zyhKq9 == 12) ? 1 : zzetVar.m35161YbLdHgwGPDjtfZsN();
                for (int i10 = 0; i10 < iM35161YbLdHgwGPDjtfZsN; i10++) {
                    int iM35161YbLdHgwGPDjtfZsN2 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    i9 += iM35161YbLdHgwGPDjtfZsN2 + 4;
                    zzetVar.m35152XoBRSAaYbLdHgw(iM35161YbLdHgwGPDjtfZsN2);
                }
                i8++;
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            byte[] bArr = new byte[i9];
            int i11 = 0;
            int i12 = 0;
            while (i11 < iM35147zyhKq8) {
                int iM35147zyhKq10 = zzetVar.m35147zyhKq() & 31;
                int iM35161YbLdHgwGPDjtfZsN3 = (iM35147zyhKq10 == i3 || iM35147zyhKq10 == i2) ? i5 : zzetVar.m35161YbLdHgwGPDjtfZsN();
                int i13 = i5;
                for (int i14 = 0; i14 < iM35161YbLdHgwGPDjtfZsN3; i14++) {
                    int iM35161YbLdHgwGPDjtfZsN4 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    System.arraycopy(zzgp.f41523zyhKqkFVOX, 0, bArr, i12, 4);
                    int i15 = i12 + 4;
                    zzetVar.m35160OXoBRSAa(bArr, i15, iM35161YbLdHgwGPDjtfZsN4);
                    i12 = i15 + iM35161YbLdHgwGPDjtfZsN4;
                }
                i11++;
                i5 = i13;
                i2 = 12;
                i3 = 13;
            }
            int i16 = i5;
            Locale locale = Locale.US;
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(iM35147zyhKq2);
            Object[] objArr = new Object[3];
            objArr[0] = numValueOf;
            objArr[i16] = str;
            objArr[2] = numValueOf2;
            return new zzahn(zzgwm.m37563zyhKqkFVOX(bArr), (i4 & 3) + 1, String.format(locale, "vvc1.%d.%s%d", objArr), iM35147zyhKq + 8);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzat.m30124EcrQTnpuWeUzy("Error parsing VVC configuration", e);
        }
    }
}
