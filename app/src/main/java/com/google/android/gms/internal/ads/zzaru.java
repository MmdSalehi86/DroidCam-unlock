package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzaru implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f28278EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f28279RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f28280ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzarr f28281zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f28282oBRSAaY;

    public zzaru(zzarr zzarrVar, int i, long j, long j2) {
        this.f28281zyhKqkFVOX = zzarrVar;
        this.f28278EcrQTnpuWeUzy = i;
        this.f28280ixm = j;
        long j3 = (j2 - j) / ((long) zzarrVar.f28269RSAaYb);
        this.f28279RSAaYb = j3;
        this.f28282oBRSAaY = m30054qkFVOXoBRSAaY(j3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final long m30054qkFVOXoBRSAaY(long j) {
        return zzfl.m35691x6428a58a(j * ((long) this.f28278EcrQTnpuWeUzy), 1000000L, this.f28281zyhKqkFVOX.f28270ixm, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        long j2 = this.f28278EcrQTnpuWeUzy;
        zzarr zzarrVar = this.f28281zyhKqkFVOX;
        long j3 = (((long) zzarrVar.f28270ixm) * j) / (j2 * 1000000);
        String str = zzfl.f39469zyhKqkFVOX;
        long j4 = this.f28279RSAaYb - 1;
        long jMax = Math.max(0L, Math.min(j3, j4));
        long j5 = zzarrVar.f28269RSAaYb;
        long jM30054qkFVOXoBRSAaY = m30054qkFVOXoBRSAaY(jMax);
        long j6 = this.f28280ixm;
        zzahc zzahcVar = new zzahc(jM30054qkFVOXoBRSAaY, (jMax * j5) + j6);
        if (jM30054qkFVOXoBRSAaY >= j || jMax == j4) {
            return new zzagz(zzahcVar, zzahcVar);
        }
        long j7 = jMax + 1;
        return new zzagz(zzahcVar, new zzahc(m30054qkFVOXoBRSAaY(j7), j6 + (j5 * j7)));
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f28282oBRSAaY;
    }
}
