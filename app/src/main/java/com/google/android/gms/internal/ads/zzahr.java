package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzahr implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzaht f26840EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f26841zyhKqkFVOX;

    public zzahr(zzaht zzahtVar, long j) {
        Objects.requireNonNull(zzahtVar);
        this.f26840EcrQTnpuWeUzy = zzahtVar;
        this.f26841zyhKqkFVOX = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        zzaht zzahtVar = this.f26840EcrQTnpuWeUzy;
        zzagz zzagzVarM29483qkFVOXoBRSAaY = zzahtVar.m29470zyhKqkFVOX()[0].m29483qkFVOXoBRSAaY(j);
        for (int i = 1; i < zzahtVar.m29470zyhKqkFVOX().length; i++) {
            zzagz zzagzVarM29483qkFVOXoBRSAaY2 = zzahtVar.m29470zyhKqkFVOX()[i].m29483qkFVOXoBRSAaY(j);
            if (zzagzVarM29483qkFVOXoBRSAaY2.f26783zyhKqkFVOX.f26787EcrQTnpuWeUzy < zzagzVarM29483qkFVOXoBRSAaY.f26783zyhKqkFVOX.f26787EcrQTnpuWeUzy) {
                zzagzVarM29483qkFVOXoBRSAaY = zzagzVarM29483qkFVOXoBRSAaY2;
            }
        }
        return zzagzVarM29483qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f26841zyhKqkFVOX;
    }
}
