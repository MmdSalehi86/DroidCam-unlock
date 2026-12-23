package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgoy implements zzgox {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgqh f41513EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f41514ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzimo f41515zyhKqkFVOX;

    public zzgoy(zzimo zzimoVar, zzgqh zzgqhVar, zzgcn zzgcnVar, long j) {
        this.f41515zyhKqkFVOX = zzimoVar;
        this.f41513EcrQTnpuWeUzy = zzgqhVar;
        this.f41514ixm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzgox
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo37186EcrQTnpuWeUzy(zzgfq zzgfqVar) {
        if (zzgfqVar == null || zzgfqVar.equals(zzgfq.m36961EcrQTnpuW())) {
            this.f41513EcrQTnpuWeUzy.m37252EcrQTnpuWeUzy(15102);
            return false;
        }
        if (zzgfqVar.m36968Cixm() == this.f41515zyhKqkFVOX.m40042EcrQTnpuWeUzy()) {
            return true;
        }
        this.f41513EcrQTnpuWeUzy.m37252EcrQTnpuWeUzy(15103);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgox
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37187zyhKqkFVOX(zzgfq zzgfqVar) {
        if (zzgfqVar == null || zzgfqVar.equals(zzgfq.m36961EcrQTnpuW())) {
            this.f41513EcrQTnpuWeUzy.m37252EcrQTnpuWeUzy(15104);
            return true;
        }
        if (zzgfqVar.m36968Cixm() != this.f41515zyhKqkFVOX.m40042EcrQTnpuWeUzy()) {
            this.f41513EcrQTnpuWeUzy.m37252EcrQTnpuWeUzy(15105);
            return true;
        }
        boolean z = (zzgfqVar.m36970SAaYbLdH().m30890Cixm() * 1000) - System.currentTimeMillis() <= this.f41514ixm;
        if (z) {
            this.f41513EcrQTnpuWeUzy.m37252EcrQTnpuWeUzy(15106);
        }
        return z;
    }
}
