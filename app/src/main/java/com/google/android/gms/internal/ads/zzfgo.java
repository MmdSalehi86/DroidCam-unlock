package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfgo implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f39063EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzfgs f39064RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzcwq f39065ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfqg f39066zyhKqkFVOX;

    public zzfgo(zzfgs zzfgsVar, zzfqg zzfqgVar, zzfpw zzfpwVar, zzcwq zzcwqVar) {
        this.f39066zyhKqkFVOX = zzfqgVar;
        this.f39063EcrQTnpuWeUzy = zzfpwVar;
        this.f39065ixm = zzcwqVar;
        Objects.requireNonNull(zzfgsVar);
        this.f39064RSAaYb = zzfgsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzfqg zzfqgVar;
        zzfgs zzfgsVar = this.f39064RSAaYb;
        zzcvl zzcvlVar = (zzcvl) obj;
        synchronized (zzfgsVar) {
            if (zzcvlVar != null) {
                try {
                    zzcvlVar.m33411fZsNJMl();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zzfgsVar.m35507OXoBRSAaYbL()) {
                zzfgsVar.m35501ixm();
            }
            if (!((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue() || (zzfqgVar = this.f39066zyhKqkFVOX) == null) {
                zzfqj zzfqjVarM35495EcrQTnpuWeU = zzfgsVar.m35495EcrQTnpuWeU();
                zzfpw zzfpwVar = this.f39063EcrQTnpuWeUzy;
                zzfpwVar.mo35923RSAaYb(zzcvlVar.m33415puWeUzyhK().f39408EcrQTnpuWeUzy);
                zzfpwVar.mo35928YbLdHgwG(zzcvlVar.m33410RSAaYb().mo26711ixm());
                zzfpwVar.mo35922vIEcrQTnpuWeU(true);
                zzfqjVarM35495EcrQTnpuWeU.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
            } else {
                zzfqgVar.m35997oBRSAaY(zzcvlVar.m33415puWeUzyhK().f39408EcrQTnpuWeUzy);
                zzfqgVar.m35996qkFVOXoBRSAaY(zzcvlVar.m33410RSAaYb().mo26711ixm());
                zzfpw zzfpwVar2 = this.f39063EcrQTnpuWeUzy;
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
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Banner ad failed to load", th);
        }
        zzfgs zzfgsVar = this.f39064RSAaYb;
        synchronized (zzfgsVar) {
            try {
                zzcwq zzcwqVar = this.f39065ixm;
                com.google.android.gms.ads.internal.client.zze zzeVarM33458qkFVOXoBRSAaY = zzcwqVar.mo33031EcrQTnpuWeUzy().m33458qkFVOXoBRSAaY(th);
                zzfgsVar.m35497DjtfZsNJMl(zzeVarM33458qkFVOXoBRSAaY);
                zzcwqVar.mo33036zyhKqkFVOX().mo33219EcrQTnpuWeU(zzeVarM33458qkFVOXoBRSAaY);
                zzflv.m35758zyhKqkFVOX(zzeVarM33458qkFVOXoBRSAaY.f24039hKqkFVOX, th, "BannerAdLoader.onFailure");
                if (zzfgsVar.m35507OXoBRSAaYbL()) {
                    zzfgsVar.m35504zyhKq();
                    zzfgsVar.m35498RSAaYbLdHgwGP().m33657hKqkFVOX(zzfgsVar.m35508zyhKqkFVOX().m33680zyhKqkFVOX());
                }
                if (!((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue() || (zzfqgVar = this.f39066zyhKqkFVOX) == null) {
                    zzfqj zzfqjVarM35495EcrQTnpuWeU = zzfgsVar.m35495EcrQTnpuWeU();
                    zzfpw zzfpwVar = this.f39063EcrQTnpuWeUzy;
                    zzfpwVar.mo35933oBRSAaY(zzeVarM33458qkFVOXoBRSAaY);
                    zzfpwVar.mo35927ixm(th);
                    zzfpwVar.mo35922vIEcrQTnpuWeU(false);
                    zzfqjVarM35495EcrQTnpuWeU.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
                } else {
                    zzfqgVar.m35995jtfZsNJMlC(zzeVarM33458qkFVOXoBRSAaY);
                    zzfpw zzfpwVar2 = this.f39063EcrQTnpuWeUzy;
                    zzfpwVar2.mo35927ixm(th);
                    zzfpwVar2.mo35922vIEcrQTnpuWeU(false);
                    zzfqgVar.m35994zyhKqkFVOX(zzfpwVar2);
                    zzfqgVar.m35993puWeUzyhK();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
