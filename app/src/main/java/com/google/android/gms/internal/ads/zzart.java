package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzart {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f28277zyhKqkFVOX = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f28276EcrQTnpuWeUzy = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzarr m30050EcrQTnpuWeUzy(zzafz zzafzVar) throws zzat {
        byte[] bArr;
        int i;
        byte[] bArr2;
        zzet zzetVar = new zzet(16);
        long j = m30051RSAaYb(1718449184, zzafzVar, zzetVar).f28274EcrQTnpuWeUzy;
        zzgtj.m37382lCixm(j >= 16);
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, 16);
        zzetVar.m35156ZsNJMlCixm(0);
        int iM35182Cixm = zzetVar.m35182Cixm();
        int iM35182Cixm2 = zzetVar.m35182Cixm();
        int iM35146lCixm = zzetVar.m35146lCixm();
        int iM35146lCixm2 = zzetVar.m35146lCixm();
        int iM35182Cixm3 = zzetVar.m35182Cixm();
        int iM35182Cixm4 = zzetVar.m35182Cixm();
        int i2 = ((int) j) - 16;
        if (i2 > 0) {
            bArr = new byte[i2];
            zzafzVar.mo29370YbLdHgwGPDjtfZsN(bArr, 0, i2);
            if (iM35182Cixm == 65534) {
                if (i2 == 24) {
                    zzet zzetVar2 = new zzet(bArr);
                    zzetVar2.m35182Cixm();
                    int iM35182Cixm5 = zzetVar2.m35182Cixm();
                    if (iM35182Cixm5 != 0 && iM35182Cixm5 != iM35182Cixm4) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iM35182Cixm5).length() + 33 + String.valueOf(iM35182Cixm4).length() + 19);
                        sb.append("validBits ( ");
                        sb.append(iM35182Cixm5);
                        sb.append(")  != bitsPerSample( ");
                        sb.append(iM35182Cixm4);
                        sb.append(") are not supported");
                        throw zzat.m30125ixm(sb.toString());
                    }
                    int iM35146lCixm3 = zzetVar2.m35146lCixm();
                    if ((iM35146lCixm3 >> 18) != 0) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM35146lCixm3).length() + 21);
                        sb2.append("invalid channel mask ");
                        sb2.append(iM35146lCixm3);
                        throw zzat.m30125ixm(sb2.toString());
                    }
                    if (iM35146lCixm3 != 0 && Integer.bitCount(iM35146lCixm3) != iM35182Cixm2) {
                        int iBitCount = Integer.bitCount(iM35146lCixm3);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iBitCount).length() + 46 + String.valueOf(iM35146lCixm3).length());
                        sb3.append("invalid number of channels (");
                        sb3.append(iBitCount);
                        sb3.append(") in channel mask ");
                        sb3.append(iM35146lCixm3);
                        throw zzat.m30125ixm(sb3.toString());
                    }
                    iM35182Cixm = zzetVar2.m35182Cixm();
                    byte[] bArr3 = new byte[14];
                    zzetVar2.m35160OXoBRSAa(bArr3, 0, 14);
                    if (!Arrays.equals(bArr3, f28277zyhKqkFVOX) && !Arrays.equals(bArr3, f28276EcrQTnpuWeUzy)) {
                        throw zzat.m30125ixm("invalid wav format extension guid");
                    }
                } else {
                    bArr2 = bArr;
                    i = 65534;
                }
            }
            zzafzVar.mo29374EcrQTnpuWeUz((int) (zzafzVar.mo29371qkFVOXoB() - zzafzVar.mo29377zyhKq()));
            return new zzarr(i, iM35182Cixm2, iM35146lCixm, iM35146lCixm2, iM35182Cixm3, iM35182Cixm4, bArr2);
        }
        bArr = zzfl.f39464EcrQTnpuWeUzy;
        i = iM35182Cixm;
        bArr2 = bArr;
        zzafzVar.mo29374EcrQTnpuWeUz((int) (zzafzVar.mo29371qkFVOXoB() - zzafzVar.mo29377zyhKq()));
        return new zzarr(i, iM35182Cixm2, iM35146lCixm, iM35146lCixm2, iM35182Cixm3, iM35182Cixm4, bArr2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Pair m30052ixm(zzafz zzafzVar) throws zzat {
        zzafzVar.mo29367lCixm();
        zzars zzarsVarM30051RSAaYb = m30051RSAaYb(1684108385, zzafzVar, new zzet(8));
        zzafzVar.mo29374EcrQTnpuWeUz(8);
        return Pair.create(Long.valueOf(zzafzVar.mo29377zyhKq()), Long.valueOf(zzarsVarM30051RSAaYb.f28274EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m30053zyhKqkFVOX(zzafz zzafzVar) {
        zzet zzetVar = new zzet(8);
        int i = zzars.m30049zyhKqkFVOX(zzafzVar, zzetVar).f28275zyhKqkFVOX;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, 4);
        zzetVar.m35156ZsNJMlCixm(0);
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        if (iM35138EcrQTnpuWeUzy == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iM35138EcrQTnpuWeUzy).length() + 23);
        sb.append("Unsupported form type: ");
        sb.append(iM35138EcrQTnpuWeUzy);
        zzeg.m34742oBRSAaY("WavHeaderReader", sb.toString());
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzars m30051RSAaYb(int i, zzafz zzafzVar, zzet zzetVar) throws zzat {
        zzars zzarsVarM30049zyhKqkFVOX = zzars.m30049zyhKqkFVOX(zzafzVar, zzetVar);
        while (true) {
            int i2 = zzarsVarM30049zyhKqkFVOX.f28275zyhKqkFVOX;
            if (i2 != i) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 28);
                sb.append(JmghxPSwNM.KURxxmikdHefiPq);
                sb.append(i2);
                zzeg.m34738ixm("WavHeaderReader", sb.toString());
                long j = zzarsVarM30049zyhKqkFVOX.f28274EcrQTnpuWeUzy;
                long j2 = 8 + j;
                if ((1 & j) != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    zzafzVar.mo29374EcrQTnpuWeUz((int) j2);
                    zzarsVarM30049zyhKqkFVOX = zzars.m30049zyhKqkFVOX(zzafzVar, zzetVar);
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 40);
                    sb2.append("Chunk is too large (~2GB+) to skip; id: ");
                    sb2.append(i2);
                    throw zzat.m30125ixm(sb2.toString());
                }
            } else {
                return zzarsVarM30049zyhKqkFVOX;
            }
        }
    }
}
