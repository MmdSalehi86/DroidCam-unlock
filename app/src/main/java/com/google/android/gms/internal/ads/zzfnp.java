package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfnp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f39599EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfnh f39602zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f39601ixm = false;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f39600RSAaYb = false;

    public zzfnp(final zzfmn zzfmnVar, final zzfng zzfngVar, final zzfnh zzfnhVar) {
        this.f39602zyhKqkFVOX = zzfnhVar;
        this.f39599EcrQTnpuWeUzy = zzhbw.m37806puWeUzyhK(zzhbw.m37798fZsNJMl(zzfngVar.mo35515EcrQTnpuWeUzy(zzfnhVar), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfno
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f39598zyhKqkFVOX.m35858ixm(zzfngVar, zzfmnVar, zzfnhVar, (zzfmw) obj);
            }
        }, zzfnhVar.mo35524zyhKqkFVOX()), Exception.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfnm
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f39593zyhKqkFVOX.m35857RSAaYb(zzfngVar, (Exception) obj);
            }
        }, zzfnhVar.mo35524zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m35856EcrQTnpuWeUzy(zzfnh zzfnhVar) {
        if (!this.f39600RSAaYb && !this.f39601ixm) {
            zzfnh zzfnhVar2 = this.f39602zyhKqkFVOX;
            if (zzfnhVar2.mo35523EcrQTnpuWeUzy() != null && zzfnhVar.mo35523EcrQTnpuWeUzy() != null && zzfnhVar2.mo35523EcrQTnpuWeUzy().equals(zzfnhVar.mo35523EcrQTnpuWeUzy())) {
                this.f39601ixm = true;
                return this.f39599EcrQTnpuWeUzy;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35857RSAaYb(zzfng zzfngVar, Exception exc) {
        synchronized (this) {
            this.f39600RSAaYb = true;
            throw exc;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35858ixm(zzfng zzfngVar, zzfmn zzfmnVar, zzfnh zzfnhVar, zzfmw zzfmwVar) {
        synchronized (this) {
            try {
                this.f39600RSAaYb = true;
                zzfngVar.mo35516zyhKqkFVOX(zzfmwVar);
                if (this.f39601ixm) {
                    return zzhbw.m37807zyhKqkFVOX(new zzfnf(zzfmwVar, zzfnhVar));
                }
                zzfmnVar.mo35819RSAaYb(zzfnhVar.mo35523EcrQTnpuWeUzy(), zzfmwVar);
                return zzhbw.m37807zyhKqkFVOX(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35859zyhKqkFVOX(zzhbt zzhbtVar) {
        zzfnh zzfnhVar = this.f39602zyhKqkFVOX;
        zzhbw.m37812OXoBRSAaYbL(zzhbw.m37798fZsNJMl(this.f39599EcrQTnpuWeUzy, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfnn
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzhbw.m37795EcrQTnpuWeUzy();
            }
        }, zzfnhVar.mo35524zyhKqkFVOX()), zzhbtVar, zzfnhVar.mo35524zyhKqkFVOX());
    }
}
