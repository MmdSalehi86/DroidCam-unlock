package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavg implements zzave {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzavi f28488ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f28489zyhKqkFVOX = (((((~1539942439) & 2070175971) | 1100945533) + ((1539942439 & (-1166483302)) | (-2145608135))) - 96382817) ^ (1143565421 % 981914693);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f28487EcrQTnpuWeUzy = new byte[(((((~991039875) & 475472926) | 1225689584) + ((991039875 & 357672014) | 1805818736)) - (-1256743880)) ^ (1671581032 % 1337434154)];

    public zzavg(zzavi zzaviVar) {
        this.f28488ixm = zzaviVar;
    }

    @Override // com.google.android.gms.internal.ads.zzave
    public final /* bridge */ /* synthetic */ zzave zzc() {
        return new zzavg(this.f28488ixm);
    }

    @Override // com.google.android.gms.internal.ads.zzave
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzavq mo30221EcrQTnpuWeUzy(zzavq zzavqVar, int i, int i2) {
        if (i < 0 || i > i2 || i2 > zzavqVar.f28558zyhKqkFVOX.length) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = new byte[i2 - i];
        int i3 = 0;
        while (i < i2) {
            bArr[i3] = mo30222zyhKqkFVOX(zzavqVar, i);
            i++;
            i3++;
        }
        return zzavq.m30231oBRSAaY(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzave
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte mo30222zyhKqkFVOX(zzavq zzavqVar, int i) {
        int i2 = ((((~1264448664) & 231739608) | 1128901767) + ((1264448664 & 479203675) | 860794247)) - 1823332376;
        int i3 = 1761855727 % 1384724137;
        int i4 = (((((~143154913) & 992498304) | 439467622) + ((143154913 & 1627930754) | 1212551295)) - (-2089988634)) ^ (2033018190 % 70061690);
        int i5 = ((((~1661299468) & 613450408) | 2017391535) + ((1661299468 & 109051904) | 2071555381)) - (-441392543);
        int i6 = 1694830070 % 1383960411;
        int i7 = i >>> i4;
        if (i7 != this.f28489zyhKqkFVOX) {
            this.f28488ixm.m30224zyhKqkFVOX(i7, this.f28487EcrQTnpuWeUzy);
            this.f28489zyhKqkFVOX = i7;
        }
        int i8 = i5 ^ i6;
        return (byte) (((zzavqVar.m30232EcrQTnpuWeUzy(i) ^ this.f28487EcrQTnpuWeUzy[i % (i2 ^ i3)]) << i8) >> i8);
    }
}
