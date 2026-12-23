package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzinh implements zzind {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f43716ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Object f43717EcrQTnpuWeUzy = f43716ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zzind f43718zyhKqkFVOX;

    public zzinh(zzind zzindVar) {
        this.f43718zyhKqkFVOX = zzindVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzind m40071zyhKqkFVOX(zzind zzindVar) {
        return ((zzindVar instanceof zzinh) || (zzindVar instanceof zzimt)) ? zzindVar : new zzinh(zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo27186EcrQTnpuWeUzy() {
        Object obj = this.f43717EcrQTnpuWeUzy;
        if (obj != f43716ixm) {
            return obj;
        }
        zzind zzindVar = this.f43718zyhKqkFVOX;
        if (zzindVar == null) {
            return this.f43717EcrQTnpuWeUzy;
        }
        Object objMo27186EcrQTnpuWeUzy = zzindVar.mo27186EcrQTnpuWeUzy();
        this.f43717EcrQTnpuWeUzy = objMo27186EcrQTnpuWeUzy;
        this.f43718zyhKqkFVOX = null;
        return objMo27186EcrQTnpuWeUzy;
    }
}
