package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzamn implements zzahb {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzamo f27490zyhKqkFVOX;

    public /* synthetic */ zzamn(zzamo zzamoVar, byte[] bArr) {
        Objects.requireNonNull(zzamoVar);
        this.f27490zyhKqkFVOX = zzamoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        zzamo zzamoVar = this.f27490zyhKqkFVOX;
        long jM29737zyhKqkFVOX = zzamoVar.m29737zyhKqkFVOX() + BigInteger.valueOf(zzamoVar.m29735RSAaYb().m29759puWeUzyhK(j)).multiply(BigInteger.valueOf(zzamoVar.m29736ixm() - zzamoVar.m29737zyhKqkFVOX())).divide(BigInteger.valueOf(zzamoVar.m29739oBRSAaY())).longValue();
        String str = zzfl.f39469zyhKqkFVOX;
        zzahc zzahcVar = new zzahc(j, Math.max(zzamoVar.m29737zyhKqkFVOX(), Math.min(jM29737zyhKqkFVOX - 30000, zzamoVar.m29736ixm() - 1)));
        return new zzagz(zzahcVar, zzahcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        zzamo zzamoVar = this.f27490zyhKqkFVOX;
        return zzamoVar.m29735RSAaYb().m29761qkFVOXoBRSAaY(zzamoVar.m29739oBRSAaY());
    }
}
