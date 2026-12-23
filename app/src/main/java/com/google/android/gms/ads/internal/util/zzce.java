package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.WebSettings;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.SharedPreferencesUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzce {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzce f24499EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f24500zyhKqkFVOX;

    private zzce() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzce m27188zyhKqkFVOX() {
        if (f24499EcrQTnpuWeUzy == null) {
            f24499EcrQTnpuWeUzy = new zzce();
        }
        return f24499EcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m27189EcrQTnpuWeUzy(Context context) {
        SharedPreferences.Editor editorPutString;
        zze.m27209YbLdHgwGPDjtfZsN("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(this.f24500zyhKqkFVOX)) {
            Context contextM27871oBRSAaY = GooglePlayServicesUtilLight.m27871oBRSAaY(context);
            if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                editorPutString = context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context));
                if (contextM27871oBRSAaY == null) {
                    editorPutString.apply();
                } else {
                    SharedPreferencesUtils.m28779zyhKqkFVOX(context, editorPutString, "admob_user_agent");
                }
            } else if (contextM27871oBRSAaY == null) {
                contextM27871oBRSAaY = null;
                editorPutString = context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context));
                if (contextM27871oBRSAaY == null) {
                    editorPutString.apply();
                } else {
                    SharedPreferencesUtils.m28779zyhKqkFVOX(context, editorPutString, "admob_user_agent");
                }
            }
            this.f24500zyhKqkFVOX = defaultUserAgent;
        }
        zze.m27209YbLdHgwGPDjtfZsN("User agent is updated.");
    }
}
