package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzco {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzha f45598EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzgw f45599RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Application f45601zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzgt f45600ixm = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f45602oBRSAaY = null;

    public zzco(Application application) {
        this.f45601zyhKqkFVOX = application;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzif m41570zyhKqkFVOX(int i, String str, long j) {
        Bundle bundle;
        zzid zzidVarM41719EcrQTnpuWeUz = zzif.m41719EcrQTnpuWeUz();
        zzgu zzguVarM41701EcrQTnpuWeUz = zzhc.m41701EcrQTnpuWeUz();
        zzgx zzgxVarM41689EcrQTnpuWeUz = zzgy.m41689EcrQTnpuWeUz();
        zzgxVarM41689EcrQTnpuWeUz.m41685RSAaYbLdHgwGP(i);
        if (str != null) {
            zzgxVarM41689EcrQTnpuWeUz.m41684DjtfZs(str);
        }
        if (j > 0) {
            zzgxVarM41689EcrQTnpuWeUz.m41686qkFVOXoB(j);
        }
        zzguVarM41701EcrQTnpuWeUz.m41672OXoBRSAaYbL((zzgy) zzgxVarM41689EcrQTnpuWeUz.m41927RSAaYb());
        String str2 = this.f45602oBRSAaY;
        PackageInfo packageInfo = null;
        if (str2 == null) {
            try {
                Application application = this.f45601zyhKqkFVOX;
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                this.f45602oBRSAaY = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(this.f45602oBRSAaY)) {
                Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
            str2 = this.f45602oBRSAaY;
        }
        if (str2 != null) {
            zzguVarM41701EcrQTnpuWeUz.m41670qkFVOXoB(str2);
        }
        zzha zzhaVar = this.f45598EcrQTnpuWeUzy;
        if (zzhaVar == null) {
            zzgz zzgzVarM41695EcrQTnpuWeUz = zzha.m41695EcrQTnpuWeUz();
            zzgzVarM41695EcrQTnpuWeUz.m41692DjtfZs("4.0.0");
            zzhaVar = (zzha) zzgzVarM41695EcrQTnpuWeUz.m41927RSAaYb();
            this.f45598EcrQTnpuWeUzy = zzhaVar;
        }
        zzguVarM41701EcrQTnpuWeUz.m41671ixm(zzhaVar);
        zzgw zzgwVar = this.f45599RSAaYb;
        if (zzgwVar == null) {
            zzgv zzgvVarM41681EcrQTnpuWeUz = zzgw.m41681EcrQTnpuWeUz();
            zzgvVarM41681EcrQTnpuWeUz.m41674DjtfZs(Build.VERSION.SDK_INT);
            zzgvVarM41681EcrQTnpuWeUz.m41676qkFVOXoB(Build.MODEL);
            zzgvVarM41681EcrQTnpuWeUz.m41677zyhKqkFVOX(3);
            zzgvVarM41681EcrQTnpuWeUz.m41675RSAaYbLdHgwGP(Build.VERSION.RELEASE);
            zzgwVar = (zzgw) zzgvVarM41681EcrQTnpuWeUz.m41927RSAaYb();
            this.f45599RSAaYb = zzgwVar;
        }
        zzguVarM41701EcrQTnpuWeUz.m41673zyhKqkFVOX(zzgwVar);
        zzgt zzgtVar = this.f45600ixm;
        if (zzgtVar == null) {
            Application application2 = this.f45601zyhKqkFVOX;
            String packageName = application2.getPackageName();
            try {
                packageInfo = application2.getPackageManager().getPackageInfo(packageName, 0);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            if (packageInfo != null) {
                zzgs zzgsVarM41666EcrQTnpuWeUz = zzgt.m41666EcrQTnpuWeUz();
                zzgsVarM41666EcrQTnpuWeUz.m41663qkFVOXoB(Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
                zzgsVarM41666EcrQTnpuWeUz.m41662DjtfZs(packageName);
                this.f45600ixm = (zzgt) zzgsVarM41666EcrQTnpuWeUz.m41927RSAaYb();
            }
            zzgtVar = this.f45600ixm;
        }
        if (zzgtVar != null) {
            zzguVarM41701EcrQTnpuWeUz.m41669RSAaYbLdHgwGP(zzgtVar);
        }
        String string = PreferenceManager.getDefaultSharedPreferences(this.f45601zyhKqkFVOX).getString("UMP_eids", "");
        if (string != null && !string.isEmpty()) {
            Iterator it = zzdo.m41610zyhKqkFVOX(',').m41611EcrQTnpuWeUzy(string).iterator();
            while (it.hasNext()) {
                zzguVarM41701EcrQTnpuWeUz.m41668DjtfZs((String) it.next());
            }
        }
        zzidVarM41719EcrQTnpuWeUz.m41715DjtfZs((zzhc) zzguVarM41701EcrQTnpuWeUz.m41927RSAaYb());
        zzidVarM41719EcrQTnpuWeUz.m41716qkFVOXoB(System.currentTimeMillis());
        return (zzif) zzidVarM41719EcrQTnpuWeUz.m41927RSAaYb();
    }
}
