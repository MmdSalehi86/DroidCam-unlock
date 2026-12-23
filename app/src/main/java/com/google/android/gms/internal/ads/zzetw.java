package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzetw implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfqg f38291EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzdoc f38292RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f38293ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzetr f38294zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzetz f38295oBRSAaY;

    public zzetw(zzetz zzetzVar, zzetr zzetrVar, zzfqg zzfqgVar, zzfpw zzfpwVar, zzdoc zzdocVar) {
        this.f38294zyhKqkFVOX = zzetrVar;
        this.f38291EcrQTnpuWeUzy = zzfqgVar;
        this.f38293ixm = zzfpwVar;
        this.f38292RSAaYb = zzdocVar;
        Objects.requireNonNull(zzetzVar);
        this.f38295oBRSAaY = zzetzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzfqg zzfqgVar;
        zzetz zzetzVar = this.f38295oBRSAaY;
        zzcxt zzcxtVar = (zzcxt) obj;
        synchronized (zzetzVar) {
            if (zzcxtVar != null) {
                try {
                    zzcxtVar.m33411fZsNJMl();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzcxtVar.m33417qkFVOXoBRSAaY().m33665zyhKqkFVOX(zzetzVar.m35218jtfZsNJMlC().m35211ixm());
            this.f38294zyhKqkFVOX.mo35127EcrQTnpuWeUzy(zzcxtVar);
            zzetzVar.m35220oBRSAaY().mo32872fZsNJMl().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzetv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f38290hKqkFVOX.f38295oBRSAaY.m35218jtfZsNJMlC().m35210RSAaYb().mo33238oBRSAaY();
                }
            });
            if (!((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue() || (zzfqgVar = this.f38291EcrQTnpuWeUzy) == null) {
                zzfqj zzfqjVarM35219qkFVOXoBRSAaY = zzetzVar.m35219qkFVOXoBRSAaY();
                zzfpw zzfpwVar = this.f38293ixm;
                zzfpwVar.mo35923RSAaYb(zzcxtVar.m33415puWeUzyhK().f39408EcrQTnpuWeUzy);
                zzfpwVar.mo35928YbLdHgwG(zzcxtVar.m33410RSAaYb().mo26711ixm());
                zzfpwVar.mo35922vIEcrQTnpuWeU(true);
                zzfqjVarM35219qkFVOXoBRSAaY.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
            } else {
                zzfqgVar.m35997oBRSAaY(zzcxtVar.m33415puWeUzyhK().f39408EcrQTnpuWeUzy);
                zzfqgVar.m35996qkFVOXoBRSAaY(zzcxtVar.m33410RSAaYb().mo26711ixm());
                zzfpw zzfpwVar2 = this.f38293ixm;
                zzfpwVar2.mo35922vIEcrQTnpuWeU(true);
                zzfqgVar.m35994zyhKqkFVOX(zzfpwVar2);
                zzfqgVar.m35993puWeUzyhK();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        zzfqg zzfqgVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29681YbLdHgwGPD)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Native ad failed to load", th);
        }
        zzdoc zzdocVar = this.f38292RSAaYb;
        final com.google.android.gms.ads.internal.client.zze zzeVarM33458qkFVOXoBRSAaY = zzdocVar.mo32979zyhKqkFVOX().m33458qkFVOXoBRSAaY(th);
        zzdocVar.mo32976EcrQTnpuWeUzy().mo33219EcrQTnpuWeU(zzeVarM33458qkFVOXoBRSAaY);
        zzetz zzetzVar = this.f38295oBRSAaY;
        zzetzVar.m35220oBRSAaY().mo32872fZsNJMl().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzetu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f38289hKqkFVOX.f38295oBRSAaY.m35218jtfZsNJMlC().m35213oBRSAaY().mo33219EcrQTnpuWeU(zzeVarM33458qkFVOXoBRSAaY);
            }
        });
        zzflv.m35758zyhKqkFVOX(zzeVarM33458qkFVOXoBRSAaY.f24039hKqkFVOX, th, "NativeAdLoader.onFailure");
        this.f38294zyhKqkFVOX.mo35128zyhKqkFVOX();
        if (!((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue() || (zzfqgVar = this.f38291EcrQTnpuWeUzy) == null) {
            zzfqj zzfqjVarM35219qkFVOXoBRSAaY = zzetzVar.m35219qkFVOXoBRSAaY();
            zzfpw zzfpwVar = this.f38293ixm;
            zzfpwVar.mo35933oBRSAaY(zzeVarM33458qkFVOXoBRSAaY);
            zzfpwVar.mo35927ixm(th);
            zzfpwVar.mo35922vIEcrQTnpuWeU(false);
            zzfqjVarM35219qkFVOXoBRSAaY.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
            return;
        }
        zzfqgVar.m35995jtfZsNJMlC(zzeVarM33458qkFVOXoBRSAaY);
        zzfpw zzfpwVar2 = this.f38293ixm;
        zzfpwVar2.mo35927ixm(th);
        zzfpwVar2.mo35922vIEcrQTnpuWeU(false);
        zzfqgVar.m35994zyhKqkFVOX(zzfpwVar2);
        zzfqgVar.m35993puWeUzyhK();
    }
}
