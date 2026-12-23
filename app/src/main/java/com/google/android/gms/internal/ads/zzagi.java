package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagi {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m29423EcrQTnpuWeUzy(zzafz zzafzVar, zzagh zzaghVar) {
        zzafzVar.mo29367lCixm();
        zzes zzesVar = new zzes(new byte[4], 4);
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzesVar.f38179zyhKqkFVOX, 0, 4);
        boolean zM35114lCixm = zzesVar.m35114lCixm();
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(7);
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(24) + 4;
        if (iM35112fZsNJMl == 0) {
            byte[] bArr = new byte[38];
            zzafzVar.mo29372sNJMlCixm(bArr, 0, 38);
            zzaghVar.f26723zyhKqkFVOX = new zzagl(bArr, 4);
            return zM35114lCixm;
        }
        zzagl zzaglVar = zzaghVar.f26723zyhKqkFVOX;
        if (zzaglVar == null) {
            throw new IllegalArgumentException();
        }
        if (iM35112fZsNJMl == 3) {
            zzet zzetVar = new zzet(iM35112fZsNJMl2);
            zzafzVar.mo29372sNJMlCixm(zzetVar.m35148EcrQTnpuWeU(), 0, iM35112fZsNJMl2);
            zzaghVar.f26723zyhKqkFVOX = zzaglVar.m29433oBRSAaY(m29424ixm(zzetVar));
            return zM35114lCixm;
        }
        if (iM35112fZsNJMl == 4) {
            zzet zzetVar2 = new zzet(iM35112fZsNJMl2);
            zzafzVar.mo29372sNJMlCixm(zzetVar2.m35148EcrQTnpuWeU(), 0, iM35112fZsNJMl2);
            zzetVar2.m35152XoBRSAaYbLdHgw(4);
            zzaghVar.f26723zyhKqkFVOX = new zzagl(zzaglVar.f26735zyhKqkFVOX, zzaglVar.f26728EcrQTnpuWeUzy, zzaglVar.f26733ixm, zzaglVar.f26730RSAaYb, zzaglVar.f26739oBRSAaY, zzaglVar.f26738qkFVOXoBRSAaY, zzaglVar.f26734puWeUzyhK, zzaglVar.f26731fZsNJMl, zzaglVar.f26736YbLdHgwGPDjtfZsN, zzaglVar.m29430RSAaYb(zzahm.m29461EcrQTnpuWeUzy(Arrays.asList(zzhe.m37901EcrQTnpuWeUzy(zzetVar2, false, false).f42057zyhKqkFVOX))));
            return zM35114lCixm;
        }
        if (iM35112fZsNJMl != 6) {
            zzafzVar.mo29374EcrQTnpuWeUz(iM35112fZsNJMl2);
            return zM35114lCixm;
        }
        zzet zzetVar3 = new zzet(iM35112fZsNJMl2);
        zzafzVar.mo29372sNJMlCixm(zzetVar3.m35148EcrQTnpuWeU(), 0, iM35112fZsNJMl2);
        zzetVar3.m35152XoBRSAaYbLdHgw(4);
        zzaghVar.f26723zyhKqkFVOX = new zzagl(zzaglVar.f26735zyhKqkFVOX, zzaglVar.f26728EcrQTnpuWeUzy, zzaglVar.f26733ixm, zzaglVar.f26730RSAaYb, zzaglVar.f26739oBRSAaY, zzaglVar.f26738qkFVOXoBRSAaY, zzaglVar.f26734puWeUzyhK, zzaglVar.f26731fZsNJMl, zzaglVar.f26736YbLdHgwGPDjtfZsN, zzaglVar.m29430RSAaYb(new zzap(zzgwm.m37563zyhKqkFVOX(zzajc.m29514EcrQTnpuWeUzy(zzetVar3)))));
        return zM35114lCixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzagk m29424ixm(zzet zzetVar) {
        zzetVar.m35152XoBRSAaYbLdHgw(1);
        int iM35184Cixm = zzetVar.m35184Cixm();
        long jM35140lCixm = zzetVar.m35140lCixm();
        long j = iM35184Cixm;
        int i = iM35184Cixm / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jM35141RSAaYb = zzetVar.m35141RSAaYb();
            if (jM35141RSAaYb == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jM35141RSAaYb;
            jArrCopyOf2[i2] = zzetVar.m35141RSAaYb();
            zzetVar.m35152XoBRSAaYbLdHgw(2);
        }
        zzetVar.m35152XoBRSAaYbLdHgw((int) ((jM35140lCixm + j) - ((long) zzetVar.m35140lCixm())));
        return new zzagk(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzap m29425zyhKqkFVOX(zzafz zzafzVar, boolean z) {
        zzap zzapVarM29441zyhKqkFVOX = new zzagt().m29441zyhKqkFVOX(zzafzVar, z ? null : zzajn.f27029zyhKqkFVOX, 0);
        if (zzapVarM29441zyhKqkFVOX == null || zzapVarM29441zyhKqkFVOX.m29917zyhKqkFVOX() == 0) {
            return null;
        }
        return zzapVarM29441zyhKqkFVOX;
    }
}
