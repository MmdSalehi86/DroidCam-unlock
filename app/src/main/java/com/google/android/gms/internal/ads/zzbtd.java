package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbtd implements zzcga {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f30870EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbtu f30871ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbtt f30872zyhKqkFVOX;

    public zzbtd(zzbtu zzbtuVar, zzbtt zzbttVar, zzfpw zzfpwVar) {
        this.f30872zyhKqkFVOX = zzbttVar;
        this.f30870EcrQTnpuWeUzy = zzfpwVar;
        Objects.requireNonNull(zzbtuVar);
        this.f30871ixm = zzbtuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcga
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void mo31728RSAaYb(Object obj) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (success): Trying to acquire lock");
        zzbtu zzbtuVar = this.f30871ixm;
        synchronized (zzbtuVar.m31746qkFVOXoBRSAaY()) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (success): Lock acquired");
                zzbtuVar.m31737DjtfZs(0);
                if (zzbtuVar.m31740lCixm() != null && this.f30872zyhKqkFVOX != zzbtuVar.m31740lCixm()) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("New JS engine is loaded, marking previous one as destroyable.");
                    zzbtuVar.m31740lCixm().m31733lCixm();
                }
                zzbtuVar.m31739fZsNJMl(this.f30872zyhKqkFVOX);
                if (((Boolean) zzbkj.f30501RSAaYb.m31482oBRSAaY()).booleanValue() && zzbtuVar.m31742puWeUzyhK() != null) {
                    zzfqj zzfqjVarM31742puWeUzyhK = zzbtuVar.m31742puWeUzyhK();
                    zzfpw zzfpwVar = this.f30870EcrQTnpuWeUzy;
                    zzfpwVar.mo35922vIEcrQTnpuWeU(true);
                    zzfqjVarM31742puWeUzyhK.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (success): Lock released");
    }
}
