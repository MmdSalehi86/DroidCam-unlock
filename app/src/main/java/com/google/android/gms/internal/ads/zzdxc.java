package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdxc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdwz f36633EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzflu f36634zyhKqkFVOX;

    public zzdxc(zzflu zzfluVar, zzdwz zzdwzVar) {
        this.f36634zyhKqkFVOX = zzfluVar;
        this.f36633EcrQTnpuWeUzy = zzdwzVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbxb m34343EcrQTnpuWeUzy(String str) {
        zzbxb zzbxbVarMo31771sNJMlCixm = m34344RSAaYb().mo31771sNJMlCixm(str);
        this.f36633EcrQTnpuWeUzy.m34332EcrQTnpuWeUzy(str, zzbxbVarMo31771sNJMlCixm);
        return zzbxbVarMo31771sNJMlCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbvc m34344RSAaYb() throws RemoteException {
        zzbvc zzbvcVarM35753RSAaYb = this.f36634zyhKqkFVOX.m35753RSAaYb();
        if (zzbvcVarM35753RSAaYb != null) {
            return zzbvcVarM35753RSAaYb;
        }
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m34345ixm() {
        return this.f36634zyhKqkFVOX.m35753RSAaYb() != null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzflw m34346zyhKqkFVOX(String str, JSONObject jSONObject) {
        zzbvf zzbvfVarMo31772xm;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbvfVarMo31772xm = new zzbwd(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbvfVarMo31772xm = new zzbwd(new zzbxu());
            } else {
                zzbvc zzbvcVarM34344RSAaYb = m34344RSAaYb();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (zzbvcVarM34344RSAaYb.mo31770zyhKq(string)) {
                            zzbvfVarMo31772xm = zzbvcVarM34344RSAaYb.mo31772xm("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            zzbvfVarMo31772xm = zzbvcVarM34344RSAaYb.mo31769EcrQTnpuW(string) ? zzbvcVarM34344RSAaYb.mo31772xm(string) : zzbvcVarM34344RSAaYb.mo31772xm("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Invalid custom event.", e);
                        zzbvfVarMo31772xm = zzbvcVarM34344RSAaYb.mo31772xm(str);
                    }
                } else {
                    zzbvfVarMo31772xm = zzbvcVarM34344RSAaYb.mo31772xm(str);
                }
            }
            zzflw zzflwVar = new zzflw(zzbvfVarMo31772xm);
            this.f36633EcrQTnpuWeUzy.m34335zyhKqkFVOX(str, zzflwVar);
            return zzflwVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30215RSAaYbLdH)).booleanValue()) {
                this.f36633EcrQTnpuWeUzy.m34335zyhKqkFVOX(str, null);
            }
            throw new zzflf(th);
        }
    }
}
