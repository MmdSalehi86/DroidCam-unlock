package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbte implements zzcfy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f30873EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbtu f30874ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbtt f30875zyhKqkFVOX;

    public zzbte(zzbtu zzbtuVar, zzbtt zzbttVar, zzfpw zzfpwVar) {
        this.f30875zyhKqkFVOX = zzbttVar;
        this.f30873EcrQTnpuWeUzy = zzfpwVar;
        Objects.requireNonNull(zzbtuVar);
        this.f30874ixm = zzbtuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcfy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo31729zyhKqkFVOX() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (failure): Trying to acquire lock");
        zzbtu zzbtuVar = this.f30874ixm;
        synchronized (zzbtuVar.m31746qkFVOXoBRSAaY()) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (failure): Lock acquired");
                zzbtuVar.m31737DjtfZs(1);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed loading new engine. Marking new engine destroyable.");
                this.f30875zyhKqkFVOX.m31733lCixm();
                if (((Boolean) zzbkj.f30501RSAaYb.m31482oBRSAaY()).booleanValue() && zzbtuVar.m31742puWeUzyhK() != null) {
                    zzfqj zzfqjVarM31742puWeUzyhK = zzbtuVar.m31742puWeUzyhK();
                    zzfpw zzfpwVar = this.f30873EcrQTnpuWeUzy;
                    zzfpwVar.mo35930MlCixm("Failed loading new engine");
                    zzfpwVar.mo35922vIEcrQTnpuWeU(false);
                    zzfqjVarM31742puWeUzyhK.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine (failure): Lock released");
    }
}
