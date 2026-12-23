package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbum implements zzbty {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbub f30935EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f30936RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbtu f30937ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbua f30938zyhKqkFVOX;

    public zzbum(zzbtu zzbtuVar, String str, zzbub zzbubVar, zzbua zzbuaVar) {
        this.f30937ixm = zzbtuVar;
        this.f30936RSAaYb = str;
        this.f30935EcrQTnpuWeUzy = zzbubVar;
        this.f30938zyhKqkFVOX = zzbuaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbty
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo31749EcrQTnpuWeUzy(Object obj) {
        zzcfw zzcfwVar = new zzcfw();
        zzbto zzbtoVarM31736EcrQTnpuWeUzy = this.f30937ixm.m31736EcrQTnpuWeUzy(null);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("callJs > getEngine: Promise created");
        zzbtoVarM31736EcrQTnpuWeUzy.m32330zyhKqkFVOX(new zzbuj(this, zzbtoVarM31736EcrQTnpuWeUzy, obj, zzcfwVar), new zzbuk(this, zzcfwVar, zzbtoVarM31736EcrQTnpuWeUzy));
        return zzcfwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbe
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
        return mo31749EcrQTnpuWeUzy(obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbua m31760ixm() {
        return this.f30938zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m31761zyhKqkFVOX(zzbto zzbtoVar, zzbtv zzbtvVar, Object obj, zzcfw zzcfwVar) {
        try {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            String string = UUID.randomUUID().toString();
            zzbpp.f30735RSAaYbLdHgwGP.m31670EcrQTnpuWeUzy(string, new zzbul(this, zzbtoVar, zzcfwVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", this.f30935EcrQTnpuWeUzy.mo31756EcrQTnpuWeUzy(obj));
            zzbtvVar.mo31725ixm(this.f30936RSAaYb, jSONObject);
        } catch (Exception e) {
            try {
                zzcfwVar.m32325ixm(e);
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to invokeJavascript", e);
            } finally {
                zzbtoVar.m31731qkFVOXoBRSAaY();
            }
        }
    }
}
