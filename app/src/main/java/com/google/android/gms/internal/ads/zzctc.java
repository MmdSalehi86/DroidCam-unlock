package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzctc implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ String f34759EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzctj f34760RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv f34761ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfsc f34762zyhKqkFVOX;

    public zzctc(zzctj zzctjVar, zzfsc zzfscVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.f34762zyhKqkFVOX = zzfscVar;
        this.f34759EcrQTnpuWeUzy = str;
        this.f34761ixm = zzvVar;
        Objects.requireNonNull(zzctjVar);
        this.f34760RSAaYb = zzctjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        final zzfsc zzfscVar = this.f34762zyhKqkFVOX;
        final String str = (String) obj;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.f34761ixm;
        this.f34760RSAaYb.m33203fZsNJMl().mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcta
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfscVar.m36125EcrQTnpuWeUzy(str, zzvVar, null, null);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(final Throwable th) {
        final zzfsc zzfscVar = this.f34762zyhKqkFVOX;
        final String str = this.f34759EcrQTnpuWeUzy;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.f34761ixm;
        this.f34760RSAaYb.m33203fZsNJMl().mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzctb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30144Cixm)).booleanValue();
                Throwable th2 = th;
                zzctc zzctcVar = this.f34758hKqkFVOX;
                if (zBooleanValue) {
                    zzctj zzctjVar = zzctcVar.f34760RSAaYb;
                    zzcaa zzcaaVarM32032oBRSAaY = zzbzy.m32032oBRSAaY(zzctjVar.m33204lCixm());
                    zzctjVar.f34778lCixm = zzcaaVarM32032oBRSAaY;
                    zzcaaVarM32032oBRSAaY.mo32036zyhKqkFVOX(th2, "AttributionReporting.registerSourceAndPingClickUrl");
                } else {
                    zzctj zzctjVar2 = zzctcVar.f34760RSAaYb;
                    zzcaa zzcaaVarM32028ixm = zzbzy.m32028ixm(zzctjVar2.m33204lCixm());
                    zzctjVar2.f34780puWeUzyhK = zzcaaVarM32028ixm;
                    zzcaaVarM32028ixm.mo32036zyhKqkFVOX(th2, "AttributionReportingSampled.registerSourceAndPingClickUrl");
                }
                com.google.android.gms.ads.internal.util.client.zzv zzvVar2 = zzvVar;
                zzfscVar.m36125EcrQTnpuWeUzy(str, zzvVar2, null, null);
            }
        });
    }
}
