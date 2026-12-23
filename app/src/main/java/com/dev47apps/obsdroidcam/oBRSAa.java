package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᑚo㢌Bḇí㷙üホÎṤÔᆫý㝼R㤞SᨎAᖧÑ㢆aᝮêὃã㳾æ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class oBRSAa {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SharedPreferences f20827EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f20828RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0398ae f20829ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f20830zyhKqkFVOX;

    public oBRSAa(Context context, String str, InterfaceC0398ae interfaceC0398ae) {
        Context contextM22662zyhKqkFVOX = m22662zyhKqkFVOX(context);
        this.f20830zyhKqkFVOX = contextM22662zyhKqkFVOX;
        this.f20827EcrQTnpuWeUzy = contextM22662zyhKqkFVOX.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f20829ixm = interfaceC0398ae;
        this.f20828RSAaYb = m22665ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Context m22662zyhKqkFVOX(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : ContextCompat.m4023EcrQTnpuWeUzy(context);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized boolean m22663EcrQTnpuWeUzy() {
        return this.f20828RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m22664RSAaYb() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f20830zyhKqkFVOX.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f20830zyhKqkFVOX.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m22665ixm() {
        return this.f20827EcrQTnpuWeUzy.contains("firebase_data_collection_default_enabled") ? this.f20827EcrQTnpuWeUzy.getBoolean("firebase_data_collection_default_enabled", true) : m22664RSAaYb();
    }
}
