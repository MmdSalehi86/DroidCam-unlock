package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class zztg implements zztk {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f45973ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Object f45974EcrQTnpuWeUzy = f45973ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zztk f45975zyhKqkFVOX;

    public zztg(zztk zztkVar) {
        this.f45975zyhKqkFVOX = zztkVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zztk m42137zyhKqkFVOX(zztk zztkVar) {
        return zztkVar instanceof zztg ? zztkVar : new zztg(zztkVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo41497EcrQTnpuWeUzy() {
        Object obj = this.f45974EcrQTnpuWeUzy;
        return obj == f45973ixm ? m42138ixm() : obj;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized Object m42138ixm() {
        try {
            Object obj = this.f45974EcrQTnpuWeUzy;
            Object obj2 = f45973ixm;
            if (obj != obj2) {
                return obj;
            }
            Object objMo41497EcrQTnpuWeUzy = this.f45975zyhKqkFVOX.mo41497EcrQTnpuWeUzy();
            Object obj3 = this.f45974EcrQTnpuWeUzy;
            if (obj3 != obj2 && obj3 != objMo41497EcrQTnpuWeUzy) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo41497EcrQTnpuWeUzy + ". This is likely due to a circular dependency.");
            }
            this.f45974EcrQTnpuWeUzy = objMo41497EcrQTnpuWeUzy;
            this.f45975zyhKqkFVOX = null;
            return objMo41497EcrQTnpuWeUzy;
        } catch (Throwable th) {
            throw th;
        }
    }
}
