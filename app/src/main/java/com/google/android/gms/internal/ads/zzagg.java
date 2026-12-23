package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagg {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m29419EcrQTnpuWeUzy(zzafz zzafzVar, zzagl zzaglVar) throws zzat {
        zzafzVar.mo29367lCixm();
        zzafzVar.mo29366OXoBRS(1);
        byte[] bArr = new byte[1];
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(bArr, 0, 1);
        int i = bArr[0] & 1;
        boolean z = 1 == i;
        zzafzVar.mo29366OXoBRS(2);
        int i2 = 1 != i ? 6 : 7;
        zzet zzetVar = new zzet(i2);
        zzetVar.m35153zyhKqkFVO(zzagc.m29413EcrQTnpuWeUzy(zzafzVar, zzetVar.m35148EcrQTnpuWeU(), 0, i2));
        zzafzVar.mo29367lCixm();
        zzagf zzagfVar = new zzagf();
        if (m29420RSAaYb(zzetVar, zzaglVar, z, zzagfVar)) {
            return zzagfVar.f26722zyhKqkFVOX;
        }
        throw zzat.m30124EcrQTnpuWeUzy(null, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m29420RSAaYb(zzet zzetVar, zzagl zzaglVar, boolean z, zzagf zzagfVar) {
        try {
            long jM35162RSAaYbLdHgwGP = zzetVar.m35162RSAaYbLdHgwGP();
            if (!z) {
                jM35162RSAaYbLdHgwGP *= (long) zzaglVar.f26728EcrQTnpuWeUzy;
            }
            long j = zzaglVar.f26731fZsNJMl;
            if (j != 0 && jM35162RSAaYbLdHgwGP > j) {
                return false;
            }
            zzagfVar.f26722zyhKqkFVOX = jM35162RSAaYbLdHgwGP;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m29421ixm(zzet zzetVar, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return zzetVar.m35147zyhKq() + 1;
            case 7:
                return zzetVar.m35161YbLdHgwGPDjtfZsN() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m29422zyhKqkFVOX(zzet zzetVar, zzagl zzaglVar, int i, zzagf zzagfVar) {
        int iM35140lCixm = zzetVar.m35140lCixm();
        long jM35185tfZsNJMlCixm = zzetVar.m35185tfZsNJMlCixm();
        long j = jM35185tfZsNJMlCixm >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jM35185tfZsNJMlCixm >> 12;
        long j3 = jM35185tfZsNJMlCixm >> 8;
        long j4 = jM35185tfZsNJMlCixm >> 4;
        long j5 = jM35185tfZsNJMlCixm >> 1;
        long j6 = jM35185tfZsNJMlCixm & 1;
        int i2 = (int) (j4 & 15);
        if (i2 <= 7) {
            if (i2 != zzaglVar.f26738qkFVOXoBRSAaY - 1) {
                return false;
            }
        } else if (i2 > 10 || zzaglVar.f26738qkFVOXoBRSAaY != 2) {
            return false;
        }
        int i3 = (int) (j5 & 7);
        if ((i3 != 0 && i3 != zzaglVar.f26732lCixm) || j6 == 1 || !m29420RSAaYb(zzetVar, zzaglVar, z, zzagfVar)) {
            return false;
        }
        long j7 = zzagfVar.f26722zyhKqkFVOX;
        int iM29421ixm = m29421ixm(zzetVar, (int) (j2 & 15));
        long j8 = zzaglVar.f26731fZsNJMl;
        boolean z2 = j8 == 0 || j7 + ((long) iM29421ixm) >= j8;
        if (iM29421ixm == -1) {
            return false;
        }
        if ((!z2 && iM29421ixm < zzaglVar.f26735zyhKqkFVOX) || iM29421ixm > zzaglVar.f26728EcrQTnpuWeUzy) {
            return false;
        }
        int i4 = zzaglVar.f26739oBRSAaY;
        int i5 = (int) (j3 & 15);
        if (i5 != 0) {
            if (i5 <= 11) {
                if (i5 != zzaglVar.f26737jtfZsNJMlC) {
                    return false;
                }
            } else if (i5 == 12) {
                if (zzetVar.m35147zyhKq() * 1000 != i4) {
                    return false;
                }
            } else {
                if (i5 > 14) {
                    return false;
                }
                int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
                if (i5 == 14) {
                    iM35161YbLdHgwGPDjtfZsN *= 10;
                }
                if (iM35161YbLdHgwGPDjtfZsN != i4) {
                    return false;
                }
            }
        }
        if (zzetVar.m35147zyhKq() != zzfl.m35671DjtfZs(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm, zzetVar.m35140lCixm() - 1, 0)) {
            return false;
        }
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() != 0) {
            int iM35169YbLdHgw = zzetVar.m35169YbLdHgw();
            if ((iM35169YbLdHgw & 128) != 0) {
                return false;
            }
            int i6 = (iM35169YbLdHgw & 126) >> 1;
            if ((i6 >= 2 && i6 <= 7) || (i6 >= 13 && i6 <= 31)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 57);
                sb.append("Ignoring frame where first subframe has a reserved type: ");
                sb.append(i6);
                zzeg.m34736EcrQTnpuWeUzy("FlacFrameReader", sb.toString());
                return false;
            }
        }
        return true;
    }
}
