package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzimt implements zzind, zzimo {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f43707ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Object f43708EcrQTnpuWeUzy = f43707ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zzind f43709zyhKqkFVOX;

    public zzimt(zzind zzindVar) {
        this.f43709zyhKqkFVOX = zzindVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzimo m40050ixm(zzind zzindVar) {
        if (zzindVar instanceof zzimo) {
            return (zzimo) zzindVar;
        }
        zzindVar.getClass();
        return new zzimt(zzindVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzind m40051zyhKqkFVOX(zzind zzindVar) {
        return zzindVar instanceof zzimt ? zzindVar : new zzimt(zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo27186EcrQTnpuWeUzy() {
        Object obj = this.f43708EcrQTnpuWeUzy;
        return obj == f43707ixm ? m40052RSAaYb() : obj;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized Object m40052RSAaYb() {
        try {
            Object obj = this.f43708EcrQTnpuWeUzy;
            Object obj2 = f43707ixm;
            if (obj != obj2) {
                return obj;
            }
            Object objMo27186EcrQTnpuWeUzy = this.f43709zyhKqkFVOX.mo27186EcrQTnpuWeUzy();
            Object obj3 = this.f43708EcrQTnpuWeUzy;
            if (obj3 != obj2 && obj3 != objMo27186EcrQTnpuWeUzy) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo27186EcrQTnpuWeUzy + ". This is likely due to a circular dependency.");
            }
            this.f43708EcrQTnpuWeUzy = objMo27186EcrQTnpuWeUzy;
            this.f43709zyhKqkFVOX = null;
            return objMo27186EcrQTnpuWeUzy;
        } catch (Throwable th) {
            throw th;
        }
    }
}
