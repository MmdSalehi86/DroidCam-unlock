package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzflg implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzctj f39476EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzekg f39477RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfsc f39478ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzcku f39479zyhKqkFVOX;

    public zzflg(zzcku zzckuVar, zzctj zzctjVar, zzfsc zzfscVar, zzekg zzekgVar) {
        this.f39479zyhKqkFVOX = zzckuVar;
        this.f39476EcrQTnpuWeUzy = zzctjVar;
        this.f39478ixm = zzfscVar;
        this.f39477RSAaYb = zzekgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzctj zzctjVar;
        String str = (String) obj;
        zzcku zzckuVar = this.f39479zyhKqkFVOX;
        zzfkf zzfkfVarMo32669eUzyhK = zzckuVar.mo32669eUzyhK();
        if (zzfkfVarMo32669eUzyhK != null && !zzfkfVarMo32669eUzyhK.f39314kFVOXoBRSAaY) {
            com.google.android.gms.ads.internal.util.client.zzv zzvVar = zzfkfVarMo32669eUzyhK.f39357Cixm;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29546kFVOXoB)).booleanValue() && (zzctjVar = this.f39476EcrQTnpuWeUzy) != null && zzctj.m33200ixm(str)) {
                zzctjVar.m33206zyhKqkFVOX(str, this.f39478ixm, com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK(), zzvVar);
                return;
            } else {
                this.f39478ixm.m36125EcrQTnpuWeUzy(str, zzvVar, null, null);
                return;
            }
        }
        zzfki zzfkiVarMo32698YbLdHgwGPDjtfZsN = zzckuVar.mo32698YbLdHgwGPDjtfZsN();
        if (zzfkiVarMo32698YbLdHgwGPDjtfZsN == null) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        boolean zM32285xm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32285xm(zzckuVar.getContext());
        boolean z = false;
        boolean z2 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30332ZsNJMl)).booleanValue() && zzfkfVarMo32669eUzyhK != null && zzfkfVarMo32669eUzyhK.f39325YbLdHgwGPDjtfZsN;
        if (zzfkfVarMo32669eUzyhK != null && zzfkfVarMo32669eUzyhK.f39346MlCixm != null) {
            z = true;
        }
        this.f39477RSAaYb.m34870lCixm(new zzeki(jMo28736zyhKqkFVOX, zzfkiVarMo32698YbLdHgwGPDjtfZsN.f39375EcrQTnpuWeUzy, str, (zM32285xm || z2 || z) ? 2 : 1));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
    }
}
