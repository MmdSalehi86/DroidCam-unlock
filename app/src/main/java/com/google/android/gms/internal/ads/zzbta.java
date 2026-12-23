package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbta implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.util.zzbv f30861EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbtu f30862ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbsp f30863zyhKqkFVOX;

    public zzbta(zzbtu zzbtuVar, zzbap zzbapVar, zzbsp zzbspVar, com.google.android.gms.ads.internal.util.zzbv zzbvVar) {
        this.f30863zyhKqkFVOX = zzbspVar;
        this.f30861EcrQTnpuWeUzy = zzbvVar;
        Objects.requireNonNull(zzbtuVar);
        this.f30862ixm = zzbtuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
        zzbtu zzbtuVar = this.f30862ixm;
        synchronized (zzbtuVar.m31746qkFVOXoBRSAaY()) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /requestReload handler: Lock acquired");
                com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("JS Engine is requesting an update");
                if (zzbtuVar.m31744YbLdHgwGPDjtfZsN() == 0) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Starting reload.");
                    zzbtuVar.m31737DjtfZs(2);
                    zzbtuVar.m31743zyhKqkFVOX(null);
                }
                this.f30863zyhKqkFVOX.mo31727oBRSAaY("/requestReload", (zzbpq) this.f30861EcrQTnpuWeUzy.m27179zyhKqkFVOX());
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > /requestReload handler: Lock released");
    }
}
