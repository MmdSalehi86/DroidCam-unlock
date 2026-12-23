package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes2.dex */
public class InstantApps {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Boolean f26061EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Context f26062zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static synchronized boolean m28788zyhKqkFVOX(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f26062zyhKqkFVOX;
        if (context2 != null && (bool = f26061EcrQTnpuWeUzy) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f26061EcrQTnpuWeUzy = null;
        if (PlatformVersion.m28769RSAaYb()) {
            f26061EcrQTnpuWeUzy = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f26061EcrQTnpuWeUzy = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f26061EcrQTnpuWeUzy = Boolean.FALSE;
            }
        }
        f26062zyhKqkFVOX = applicationContext;
        return f26061EcrQTnpuWeUzy.booleanValue();
    }
}
