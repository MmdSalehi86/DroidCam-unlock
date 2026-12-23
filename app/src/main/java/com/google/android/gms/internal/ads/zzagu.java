package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagu implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeh f26764EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f26765ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzeh f26766zyhKqkFVOX;

    public zzagu(long[] jArr, long[] jArr2, long j) {
        int length = jArr.length;
        int length2 = jArr2.length;
        zzgtj.m37387zyhKqkFVOX(length == length2);
        if (length2 <= 0 || jArr2[0] <= 0) {
            this.f26766zyhKqkFVOX = new zzeh(length2);
            this.f26764EcrQTnpuWeUzy = new zzeh(length2);
        } else {
            int i = length2 + 1;
            zzeh zzehVar = new zzeh(i);
            this.f26766zyhKqkFVOX = zzehVar;
            zzeh zzehVar2 = new zzeh(i);
            this.f26764EcrQTnpuWeUzy = zzehVar2;
            zzehVar.m34763zyhKqkFVOX(0L);
            zzehVar2.m34763zyhKqkFVOX(0L);
        }
        this.f26766zyhKqkFVOX.m34760EcrQTnpuWeUzy(jArr);
        this.f26764EcrQTnpuWeUzy.m34760EcrQTnpuWeUzy(jArr2);
        this.f26765ixm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return this.f26764EcrQTnpuWeUzy.m34761RSAaYb() > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        zzeh zzehVar = this.f26764EcrQTnpuWeUzy;
        if (zzehVar.m34761RSAaYb() == 0) {
            zzahc zzahcVar = zzahc.f26786ixm;
            return new zzagz(zzahcVar, zzahcVar);
        }
        int iM35675xb13f1487 = zzfl.m35675xb13f1487(zzehVar, j, true, true);
        long jM34762ixm = zzehVar.m34762ixm(iM35675xb13f1487);
        zzeh zzehVar2 = this.f26766zyhKqkFVOX;
        zzahc zzahcVar2 = new zzahc(jM34762ixm, zzehVar2.m34762ixm(iM35675xb13f1487));
        if (zzahcVar2.f26788zyhKqkFVOX == j || iM35675xb13f1487 == zzehVar.m34761RSAaYb() - 1) {
            return new zzagz(zzahcVar2, zzahcVar2);
        }
        int i = iM35675xb13f1487 + 1;
        return new zzagz(zzahcVar2, new zzahc(zzehVar.m34762ixm(i), zzehVar2.m34762ixm(i)));
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f26765ixm;
    }
}
