package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzflv {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m35757EcrQTnpuWeUzy(Context context, boolean z) {
        if (z) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("This request is sent from a test device.");
            return;
        }
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        String strM27007jtfZsNJMlC = com.google.android.gms.ads.internal.util.client.zzf.m27007jtfZsNJMlC(context);
        StringBuilder sb = new StringBuilder(String.valueOf(strM27007jtfZsNJMlC).length() + 102);
        sb.append("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"");
        sb.append(strM27007jtfZsNJMlC);
        sb.append("\")) to get test ads on this device.");
        String string = sb.toString();
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m35758zyhKqkFVOX(int i, Throwable th, String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
        sb.append("Ad failed to load : ");
        sb.append(i);
        String string = sb.toString();
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string);
        com.google.android.gms.ads.internal.util.zze.m27207DjtfZs(str, th);
        if (i == 3) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, str);
    }
}
