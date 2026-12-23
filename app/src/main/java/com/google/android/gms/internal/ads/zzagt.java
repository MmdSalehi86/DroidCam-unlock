package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f26763zyhKqkFVOX = new zzet(10);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29440EcrQTnpuWeUzy(zzafz zzafzVar, int i) {
        int i2;
        int i3 = 0;
        do {
            int i4 = i3 % 10;
            if (i4 == 0) {
                if (i3 != 0) {
                    zzet zzetVar = this.f26763zyhKqkFVOX;
                    System.arraycopy(zzetVar.m35148EcrQTnpuWeU(), 10, zzetVar.m35148EcrQTnpuWeU(), 0, 9);
                }
                i2 = 0;
            } else {
                i2 = i4;
            }
            int i5 = i3 != 0 ? 1 : 10;
            try {
                zzet zzetVar2 = this.f26763zyhKqkFVOX;
                int i6 = i4 + 10;
                zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar2.m35148EcrQTnpuWeU(), i6 - i5, i5);
                zzetVar2.m35156ZsNJMlCixm(i2);
                zzetVar2.m35153zyhKqkFVO(i6);
                if (zzetVar2.m35181VOXoBRSAaYb() == 4801587) {
                    return true;
                }
                if (zzagw.m29451zyhKqkFVOX(zzetVar2.m35164sNJMlCixm()) != -1) {
                    return false;
                }
                if (i3 == 0) {
                    zzetVar2.m35151RSAaY(20);
                }
                i3++;
            } catch (EOFException unused) {
            }
        } while (i3 <= i);
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzap m29441zyhKqkFVOX(zzafz zzafzVar, zzajk zzajkVar, int i) {
        zzap zzapVarM29525zyhKqkFVOX = null;
        int i2 = 0;
        while (m29440EcrQTnpuWeUzy(zzafzVar, i)) {
            zzet zzetVar = this.f26763zyhKqkFVOX;
            int iM35140lCixm = zzetVar.m35140lCixm();
            zzetVar.m35152XoBRSAaYbLdHgw(6);
            int iM35177qkFVOXoBRSAaY = zzetVar.m35177qkFVOXoBRSAaY();
            int i3 = iM35177qkFVOXoBRSAaY + 10;
            if (zzapVarM29525zyhKqkFVOX == null) {
                byte[] bArr = new byte[i3];
                System.arraycopy(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm, bArr, 0, 10);
                zzafzVar.mo29370YbLdHgwGPDjtfZsN(bArr, 10, iM35177qkFVOXoBRSAaY);
                zzapVarM29525zyhKqkFVOX = zzajn.m29525zyhKqkFVOX(bArr, i3, zzajkVar, new zzaiy());
            } else {
                zzafzVar.mo29366OXoBRS(iM35177qkFVOXoBRSAaY);
            }
            i2 += i3;
        }
        zzafzVar.mo29367lCixm();
        zzafzVar.mo29366OXoBRS(i2);
        return zzapVarM29525zyhKqkFVOX;
    }
}
