package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdwz {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f36631zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m34332EcrQTnpuWeUzy(String str, zzbxb zzbxbVar) {
        if (this.f36631zyhKqkFVOX.containsKey(str)) {
            return;
        }
        try {
            this.f36631zyhKqkFVOX.put(str, new zzdwy(str, zzbxbVar.mo31936RSAaYb(), zzbxbVar.mo31946oBRSAaY(), true));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m34333RSAaYb(String str) {
        zzbxq zzbxqVar;
        zzdwy zzdwyVarM34334ixm = m34334ixm(str);
        return (zzdwyVarM34334ixm == null || (zzbxqVar = zzdwyVarM34334ixm.f36627EcrQTnpuWeUzy) == null) ? "" : zzbxqVar.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized zzdwy m34334ixm(String str) {
        return (zzdwy) this.f36631zyhKqkFVOX.get(str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m34335zyhKqkFVOX(String str, zzflw zzflwVar) {
        zzbxq zzbxqVarM35759EcrQTnpuWeUzy;
        if (this.f36631zyhKqkFVOX.containsKey(str)) {
            return;
        }
        zzbxq zzbxqVarM35774ixm = null;
        if (zzflwVar == null) {
            zzbxqVarM35759EcrQTnpuWeUzy = null;
        } else {
            try {
                zzbxqVarM35759EcrQTnpuWeUzy = zzflwVar.m35759EcrQTnpuWeUzy();
            } catch (zzflf unused) {
                zzbxqVarM35759EcrQTnpuWeUzy = null;
            }
        }
        if (zzflwVar != null) {
            try {
                zzbxqVarM35774ixm = zzflwVar.m35774ixm();
            } catch (zzflf unused2) {
            }
        }
        boolean z = true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30215RSAaYbLdH)).booleanValue()) {
            if (zzflwVar == null) {
                z = false;
            } else {
                try {
                    zzflwVar.m35770DjtfZsNJMl();
                } catch (zzflf unused3) {
                    z = false;
                }
            }
        }
        this.f36631zyhKqkFVOX.put(str, new zzdwy(str, zzbxqVarM35759EcrQTnpuWeUzy, zzbxqVarM35774ixm, z));
    }
}
