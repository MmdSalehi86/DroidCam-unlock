package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzenf implements zzels {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdng f37703EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfke f37704RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f37705ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37706zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdzl f37707oBRSAaY;

    public zzenf(Context context, Executor executor, zzdng zzdngVar, zzfke zzfkeVar, zzdzl zzdzlVar) {
        this.f37706zyhKqkFVOX = context;
        this.f37703EcrQTnpuWeUzy = zzdngVar;
        this.f37705ixm = executor;
        this.f37704RSAaYb = zzfkeVar;
        this.f37707oBRSAaY = zzdzlVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m34967oBRSAaY(zzfkf zzfkfVar) {
        try {
            return zzfkfVar.f39353xm.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo34930EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        Context context = this.f37706zyhKqkFVOX;
        return (context instanceof Activity) && zzbjr.m31429zyhKqkFVOX(context) && !TextUtils.isEmpty(m34967oBRSAaY(zzfkfVar));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzdzl m34968RSAaYb() {
        return this.f37707oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34969ixm(Uri uri, zzfkq zzfkqVar, zzfkf zzfkfVar, zzfki zzfkiVar, Object obj) {
        try {
            CustomTabsIntent customTabsIntentM1716zyhKqkFVOX = new CustomTabsIntent.Builder().m1716zyhKqkFVOX();
            customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX.setData(uri);
            com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX, null);
            zzcfw zzcfwVar = new zzcfw();
            zzdma zzdmaVarMo33076RSAaYb = this.f37703EcrQTnpuWeUzy.mo33076RSAaYb(new zzcyj(zzfkqVar, zzfkfVar, null), new zzdmd(new zzend(this, zzcfwVar, zzfkfVar), null));
            zzcfwVar.m32324EcrQTnpuWeUzy(new AdOverlayInfoParcel(zzcVar, null, zzdmaVarMo33076RSAaYb.mo33066lCixm(), null, new VersionInfoParcel(0, 0, false), null, null, zzfkiVar.f39375EcrQTnpuWeUzy));
            this.f37704RSAaYb.m35596RSAaYb();
            return zzhbw.m37807zyhKqkFVOX(zzdmaVarMo33076RSAaYb.mo33068puWeUzyhK());
        } catch (Throwable th) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error in CustomTabsAdRenderer", th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo34931zyhKqkFVOX(final zzfkq zzfkqVar, final zzfkf zzfkfVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29823XoBR)).booleanValue()) {
            zzdzk zzdzkVarM34439zyhKqkFVOX = this.f37707oBRSAaY.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "cstm_tbs_rndr");
            zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
        }
        String strM34967oBRSAaY = m34967oBRSAaY(zzfkfVar);
        final Uri uri = strM34967oBRSAaY != null ? Uri.parse(strM34967oBRSAaY) : null;
        final zzfki zzfkiVar = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy;
        return zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzene
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37701zyhKqkFVOX.m34969ixm(uri, zzfkqVar, zzfkfVar, zzfkiVar, obj);
            }
        }, this.f37705ixm);
    }
}
