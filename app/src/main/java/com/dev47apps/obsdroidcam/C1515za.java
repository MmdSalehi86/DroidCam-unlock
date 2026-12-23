package com.dev47apps.obsdroidcam;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1515za {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public NotificationManager f20409ixm = null;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Notification f20410zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Notification f20408EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Notification m22013EcrQTnpuWeUzy(Context context, int i) {
        Notification.Builder builderM21645zyhKqkFVOX;
        int i2;
        if (Build.VERSION.SDK_INT < 26) {
            builderM21645zyhKqkFVOX = new Notification.Builder(context);
            builderM21645zyhKqkFVOX.setSound(null).setVibrate(null);
            i2 = 0;
        } else {
            m22014RSAaYb(context);
            NotificationManager notificationManager = this.f20409ixm;
            if (notificationManager != null && notificationManager.getNotificationChannel("App Status") == null) {
                NotificationChannel notificationChannelM21204zyhKqkFVOX = AbstractC1110qa.m21204zyhKqkFVOX("App Status", "App Status", 3);
                notificationChannelM21204zyhKqkFVOX.setLockscreenVisibility(1);
                notificationChannelM21204zyhKqkFVOX.setDescription("App Status");
                notificationChannelM21204zyhKqkFVOX.setSound(null, null);
                notificationChannelM21204zyhKqkFVOX.setVibrationPattern(null);
                this.f20409ixm.createNotificationChannel(notificationChannelM21204zyhKqkFVOX);
            }
            builderM21645zyhKqkFVOX = AbstractC1335va.m21645zyhKqkFVOX(context, "App Status");
            i2 = 67108864;
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(872415232);
        builderM21645zyhKqkFVOX.setContentTitle(context.getString(i)).setColor(context.getColor(R.color.colorPrimary)).setContentIntent(PendingIntent.getActivity(context, 0, intent, i2)).setOngoing(true).setOnlyAlertOnce(true).setSmallIcon(R.drawable.ic_webcam_sm);
        return builderM21645zyhKqkFVOX.build();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m22014RSAaYb(Context context) {
        if (this.f20409ixm == null) {
            this.f20409ixm = (NotificationManager) context.getSystemService("notification");
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m22015ixm(Context context) {
        m22014RSAaYb(context);
        NotificationManager notificationManager = this.f20409ixm;
        return notificationManager != null && notificationManager.isNotificationPolicyAccessGranted();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m22016zyhKqkFVOX(Context context) {
        this.f20408EcrQTnpuWeUzy = m22013EcrQTnpuWeUzy(context, R.string.app_name);
        this.f20410zyhKqkFVOX = m22013EcrQTnpuWeUzy(context, R.string.app_active);
    }
}
