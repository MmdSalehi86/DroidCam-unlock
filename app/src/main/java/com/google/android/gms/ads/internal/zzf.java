package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbih;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbty;
import com.google.android.gms.internal.ads.zzbuc;
import com.google.android.gms.internal.ads.zzbuf;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzcey;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzcfu;
import com.google.android.gms.internal.ads.zzdzk;
import com.google.android.gms.internal.ads.zzdzl;
import com.google.android.gms.internal.ads.zzfpw;
import com.google.android.gms.internal.ads.zzfqj;
import com.google.android.gms.internal.ads.zzhbe;
import com.google.android.gms.internal.ads.zzhbw;
import com.google.android.gms.internal.ads.zzhcg;
import com.inmobi.ads.core.JI.hMPwF;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f24594EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Context f24595zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceFutureC0647g3 m27346RSAaYb(Long l, zzdzl zzdzlVar, zzfpw zzfpwVar, zzfqj zzfqjVar, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27253Cixm(jSONObject.getString("appSettingsJson"));
            if (l != null) {
                m27347jtfZsNJMlC(zzdzlVar, "cld_s", zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - l.longValue());
            }
        }
        String strOptString = jSONObject.optString("errorReason", "");
        if (!TextUtils.isEmpty(strOptString)) {
            zzfpwVar.mo35930MlCixm(strOptString);
        }
        zzfpwVar.mo35922vIEcrQTnpuWeU(zOptBoolean);
        zzfqjVar.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
        return zzhbw.m37807zyhKqkFVOX(null);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final void m27347jtfZsNJMlC(zzdzl zzdzlVar, String str, long j) {
        if (zzdzlVar != null) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30148hKqkFVOXoB)).booleanValue()) {
                zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "lat_init");
                zzdzkVarM34439zyhKqkFVOX.m34430ixm(str, Long.toString(j));
                zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m27349EcrQTnpuWeUzy(Context context, VersionInfoParcel versionInfoParcel, String str, zzcey zzceyVar, zzfqj zzfqjVar, boolean z) {
        m27350ixm(context, versionInfoParcel, false, zzceyVar, zzceyVar != null ? zzceyVar.m32260oBRSAaY() : null, str, null, zzfqjVar, null, null, z);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27351zyhKqkFVOX(Context context, VersionInfoParcel versionInfoParcel, String str, Runnable runnable, zzfqj zzfqjVar, zzdzl zzdzlVar, Long l, boolean z) {
        m27350ixm(context, versionInfoParcel, true, null, str, null, runnable, zzfqjVar, zzdzlVar, l, z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m27350ixm(Context context, VersionInfoParcel versionInfoParcel, boolean z, zzcey zzceyVar, String str, String str2, Runnable runnable, final zzfqj zzfqjVar, final zzdzl zzdzlVar, final Long l, boolean z2) {
        zzfpw zzfpwVar;
        Exception exc;
        PackageInfo packageInfoM28794jtfZsNJMlC;
        if (zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - this.f24594EcrQTnpuWeUzy < 5000) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(hMPwF.ZuYDcGFAXqZE);
            return;
        }
        this.f24594EcrQTnpuWeUzy = zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
        if (zzceyVar != null && !TextUtils.isEmpty(zzceyVar.m32250RSAaYb())) {
            if (zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - zzceyVar.m32248EcrQTnpuWeUzy() <= ((Long) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29702eUzyhKq)).longValue() && zzceyVar.m32254ixm()) {
                return;
            }
        }
        if (context == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.f24595zyhKqkFVOX = applicationContext;
        final zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(context, 4);
        zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
        zzbui zzbuiVarM31752EcrQTnpuWeUzy = zzt.m27415xm().m31752EcrQTnpuWeUzy(this.f24595zyhKqkFVOX, versionInfoParcel, zzfqjVar);
        zzbuc zzbucVar = zzbuf.f30922zyhKqkFVOX;
        zzbty zzbtyVarM31759zyhKqkFVOX = zzbuiVarM31752EcrQTnpuWeUzy.m31759zyhKqkFVOX("google.afma.config.fetchAppSettings", zzbucVar, zzbucVar);
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, str2);
                }
                jSONObject.put("is_init", z);
                jSONObject.put("pn", context.getPackageName());
                zzbih zzbihVar = zzbiq.f30016zyhKqkFVOX;
                jSONObject.put("experiment_ids", TextUtils.join(",", zzba.m26566EcrQTnpuWeUzy().m31369oBRSAaY()));
                jSONObject.put("js", versionInfoParcel.f24340hKqkFVOX);
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29697x45516a3e)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z2);
                }
                try {
                    ApplicationInfo applicationInfo = this.f24595zyhKqkFVOX.getApplicationInfo();
                    if (applicationInfo != null && (packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(applicationInfo.packageName, 0)) != null) {
                        jSONObject.put("version", packageInfoM28794jtfZsNJMlC.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Error fetching PackageInfo.");
                }
                InterfaceFutureC0647g3 interfaceFutureC0647g3Mo31749EcrQTnpuWeUzy = zzbtyVarM31759zyhKqkFVOX.mo31749EcrQTnpuWeUzy(jSONObject);
                try {
                    zzhbe zzhbeVar = new zzhbe(this) { // from class: com.google.android.gms.ads.internal.zzd
                        @Override // com.google.android.gms.internal.ads.zzhbe
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                        public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                            return zzf.m27346RSAaYb(l, zzdzlVar, zzfpwVarM21584zyhKqkFVOX, zzfqjVar, (JSONObject) obj);
                        }
                    };
                    zzfpwVar = zzfpwVarM21584zyhKqkFVOX;
                    try {
                        zzhcg zzhcgVar = zzcfr.f31540puWeUzyhK;
                        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3Mo31749EcrQTnpuWeUzy, zzhbeVar, zzhcgVar);
                        if (runnable != null) {
                            interfaceFutureC0647g3Mo31749EcrQTnpuWeUzy.mo2251qkFVOXoB(runnable, zzhcgVar);
                        }
                        if (l != null) {
                            interfaceFutureC0647g3Mo31749EcrQTnpuWeUzy.mo2251qkFVOXoB(new Runnable(this) { // from class: com.google.android.gms.ads.internal.zze
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzf.m27347jtfZsNJMlC(zzdzlVar, "cld_r", zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - l.longValue());
                                }
                            }, zzhcgVar);
                        }
                        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29751fZsNJM)).booleanValue()) {
                            zzcfu.m32319EcrQTnpuWeUzy(interfaceFutureC0647g3M37798fZsNJMl, "ConfigLoader.maybeFetchNewAppSettings");
                        } else {
                            zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3M37798fZsNJMl, "ConfigLoader.maybeFetchNewAppSettings", zzhcgVar);
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error requesting application settings", exc);
                        zzfpwVar.mo35927ixm(exc);
                        zzfpwVar.mo35922vIEcrQTnpuWeU(false);
                        zzfqjVar.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
                    }
                } catch (Exception e2) {
                    e = e2;
                    zzfpwVar = zzfpwVarM21584zyhKqkFVOX;
                }
            } catch (Exception e3) {
                exc = e3;
                zzfpwVar = zzfpwVarM21584zyhKqkFVOX;
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error requesting application settings", exc);
                zzfpwVar.mo35927ixm(exc);
                zzfpwVar.mo35922vIEcrQTnpuWeU(false);
                zzfqjVar.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
            }
        } catch (Exception e4) {
            e = e4;
            zzfpwVar = zzfpwVarM21584zyhKqkFVOX;
        }
    }
}
