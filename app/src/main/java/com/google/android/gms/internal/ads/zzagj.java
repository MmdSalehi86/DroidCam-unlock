package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagj implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f26724EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzagl f26725zyhKqkFVOX;

    public zzagj(zzagl zzaglVar, long j) {
        this.f26725zyhKqkFVOX = zzaglVar;
        this.f26724EcrQTnpuWeUzy = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        zzagl zzaglVar = this.f26725zyhKqkFVOX;
        zzagk zzagkVar = zzaglVar.f26736YbLdHgwGPDjtfZsN;
        zzagkVar.getClass();
        long jM29429EcrQTnpuWeUzy = zzaglVar.m29429EcrQTnpuWeUzy(j);
        long[] jArr = zzagkVar.f26727zyhKqkFVOX;
        int iM35677OXoBRS = zzfl.m35677OXoBRS(jArr, jM29429EcrQTnpuWeUzy, true, false);
        long j2 = iM35677OXoBRS == -1 ? 0L : jArr[iM35677OXoBRS];
        long[] jArr2 = zzagkVar.f26726EcrQTnpuWeUzy;
        zzahc zzahcVarM29426qkFVOXoBRSAaY = m29426qkFVOXoBRSAaY(j2, iM35677OXoBRS != -1 ? jArr2[iM35677OXoBRS] : 0L);
        if (zzahcVarM29426qkFVOXoBRSAaY.f26788zyhKqkFVOX == j || iM35677OXoBRS == jArr.length - 1) {
            return new zzagz(zzahcVarM29426qkFVOXoBRSAaY, zzahcVarM29426qkFVOXoBRSAaY);
        }
        int i = iM35677OXoBRS + 1;
        return new zzagz(zzahcVarM29426qkFVOXoBRSAaY, m29426qkFVOXoBRSAaY(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f26725zyhKqkFVOX.m29432zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzahc m29426qkFVOXoBRSAaY(long j, long j2) {
        return new zzahc((j * 1000000) / ((long) this.f26725zyhKqkFVOX.f26739oBRSAaY), this.f26724EcrQTnpuWeUzy + j2);
    }
}
