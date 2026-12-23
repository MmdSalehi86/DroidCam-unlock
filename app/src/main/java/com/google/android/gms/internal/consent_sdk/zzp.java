package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Activity f45742EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ConsentRequestParameters f45743RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ConsentDebugSettings f45744ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzn f45745zyhKqkFVOX;

    public /* synthetic */ zzp(zzn zznVar, Activity activity, ConsentDebugSettings consentDebugSettings, ConsentRequestParameters consentRequestParameters, zzo zzoVar) {
        this.f45745zyhKqkFVOX = zznVar;
        this.f45742EcrQTnpuWeUzy = activity;
        this.f45744ixm = consentDebugSettings;
        this.f45743RSAaYb = consentRequestParameters;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ zzcl m41794zyhKqkFVOX(zzp zzpVar) throws zzg {
        Bundle bundle;
        List list;
        List list2;
        PackageInfo packageInfo;
        zzcl zzclVar = new zzcl();
        String strZza = zzpVar.f45743RSAaYb.zza();
        if (TextUtils.isEmpty(strZza)) {
            try {
                zzn zznVar = zzpVar.f45745zyhKqkFVOX;
                bundle = zznVar.f45726zyhKqkFVOX.getPackageManager().getApplicationInfo(zznVar.f45726zyhKqkFVOX.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                strZza = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(strZza)) {
                throw new zzg(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        }
        zzclVar.f45584zyhKqkFVOX = strZza;
        ConsentDebugSettings consentDebugSettings = zzpVar.f45744ixm;
        if (consentDebugSettings.isTestDevice()) {
            ArrayList arrayList = new ArrayList();
            int debugGeography = consentDebugSettings.getDebugGeography();
            if (debugGeography == 1) {
                arrayList.add(zzcg.GEO_OVERRIDE_EEA);
            } else if (debugGeography == 2) {
                arrayList.add(zzcg.GEO_OVERRIDE_NON_EEA);
            } else if (debugGeography == 3) {
                arrayList.add(zzcg.GEO_OVERRIDE_REGULATED_US_STATE);
            } else if (debugGeography == 4) {
                arrayList.add(zzcg.GEO_OVERRIDE_OTHER);
            }
            arrayList.add(zzcg.PREVIEWING_DEBUG_MESSAGES);
            list = arrayList;
        } else {
            list = Collections.EMPTY_LIST;
        }
        zzclVar.f45580fZsNJMl = list;
        zzn zznVar2 = zzpVar.f45745zyhKqkFVOX;
        zzclVar.f45585jtfZsNJMlC = zznVar2.f45725EcrQTnpuWeUzy.m41518ixm();
        zzclVar.f45587oBRSAaY = Boolean.valueOf(zzpVar.f45743RSAaYb.isTagForUnderAgeOfConsent());
        zzclVar.f45579RSAaYb = Locale.getDefault().toLanguageTag();
        zzch zzchVar = new zzch();
        int i = Build.VERSION.SDK_INT;
        zzchVar.f45566EcrQTnpuWeUzy = Integer.valueOf(i);
        zzchVar.f45568zyhKqkFVOX = Build.MODEL;
        zzchVar.f45567ixm = 2;
        zzclVar.f45582ixm = zzchVar;
        Configuration configuration = zznVar2.f45726zyhKqkFVOX.getResources().getConfiguration();
        zznVar2.f45726zyhKqkFVOX.getResources().getConfiguration();
        zzcj zzcjVar = new zzcj();
        zzcjVar.f45576zyhKqkFVOX = Integer.valueOf(configuration.screenWidthDp);
        zzcjVar.f45573EcrQTnpuWeUzy = Integer.valueOf(configuration.screenHeightDp);
        zzcjVar.f45575ixm = Double.valueOf(zznVar2.f45726zyhKqkFVOX.getResources().getDisplayMetrics().density);
        if (i < 28) {
            list2 = Collections.EMPTY_LIST;
        } else {
            Activity activity = zzpVar.f45742EcrQTnpuWeUzy;
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout == null) {
                list2 = Collections.EMPTY_LIST;
            } else {
                displayCutout.getSafeInsetBottom();
                ArrayList arrayList2 = new ArrayList();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        zzci zzciVar = new zzci();
                        zzciVar.f45569EcrQTnpuWeUzy = Integer.valueOf(rect.left);
                        zzciVar.f45571ixm = Integer.valueOf(rect.right);
                        zzciVar.f45572zyhKqkFVOX = Integer.valueOf(rect.top);
                        zzciVar.f45570RSAaYb = Integer.valueOf(rect.bottom);
                        arrayList2.add(zzciVar);
                    }
                }
                list2 = arrayList2;
            }
        }
        zzcjVar.f45574RSAaYb = list2;
        zzclVar.f45586qkFVOXoBRSAaY = zzcjVar;
        Application application = zznVar2.f45726zyhKqkFVOX;
        try {
            packageInfo = zznVar2.f45726zyhKqkFVOX.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        zzcf zzcfVar = new zzcf();
        zzcfVar.f45556zyhKqkFVOX = application.getPackageName();
        zzn zznVar3 = zzpVar.f45745zyhKqkFVOX;
        CharSequence applicationLabel = zznVar3.f45726zyhKqkFVOX.getPackageManager().getApplicationLabel(zznVar3.f45726zyhKqkFVOX.getApplicationInfo());
        zzcfVar.f45554EcrQTnpuWeUzy = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            zzcfVar.f45555ixm = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        zzclVar.f45583puWeUzyhK = zzcfVar;
        zzck zzckVar = new zzck();
        zzckVar.f45577zyhKqkFVOX = "4.0.0";
        zzclVar.f45581lCixm = zzckVar;
        zzclVar.f45578EcrQTnpuWeUzy = zzpVar.f45743RSAaYb.getConsentSyncId();
        return zzclVar;
    }
}
