package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtz {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzbui f30917RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzbui f30918ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f30919zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f30916EcrQTnpuWeUzy = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Context m31750RSAaYb(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m31751oBRSAaY(Context context) {
        if (((Boolean) zzbkw.f30585ixm.m31482oBRSAaY()).booleanValue()) {
            return false;
        }
        return com.google.android.gms.ads.internal.util.zzs.m27304ixm(m31750RSAaYb(context)).m27263zyhKqkFVOX().toLowerCase(Locale.ROOT).equals("ru");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbui m31752EcrQTnpuWeUzy(Context context, VersionInfoParcel versionInfoParcel, zzfqj zzfqjVar) {
        zzbui zzbuiVar;
        String str;
        synchronized (this.f30919zyhKqkFVOX) {
            try {
                if (this.f30918ixm == null) {
                    if (m31751oBRSAaY(context)) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29912ixm);
                    } else if (((Boolean) zzbkw.f30588qkFVOXoBRSAaY.m31482oBRSAaY()).booleanValue()) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30016zyhKqkFVOX);
                    } else {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29494EcrQTnpuWeUzy);
                    }
                    this.f30918ixm = new zzbui(m31750RSAaYb(context), versionInfoParcel, str, zzfqjVar);
                }
                zzbuiVar = this.f30918ixm;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbuiVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m31753ixm() {
        synchronized (this.f30919zyhKqkFVOX) {
            try {
                zzbui zzbuiVar = this.f30918ixm;
                if (zzbuiVar != null) {
                    zzbuiVar.m31758ixm();
                    this.f30918ixm = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbui m31754zyhKqkFVOX(Context context, VersionInfoParcel versionInfoParcel, zzfqj zzfqjVar) {
        zzbui zzbuiVar;
        String str;
        synchronized (this.f30916EcrQTnpuWeUzy) {
            try {
                if (this.f30917RSAaYb == null) {
                    Context contextM31750RSAaYb = m31750RSAaYb(context);
                    if (m31751oBRSAaY(context)) {
                        str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29912ixm);
                    } else {
                        str = (String) zzbla.f30634zyhKqkFVOX.m31482oBRSAaY();
                    }
                    this.f30917RSAaYb = new zzbui(contextM31750RSAaYb, versionInfoParcel, str, zzfqjVar);
                }
                zzbuiVar = this.f30917RSAaYb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbuiVar;
    }
}
