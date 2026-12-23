package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15849zyhKqkFVOX = Logger.m15677jtfZsNJMlC("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15849zyhKqkFVOX, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(context).m15800ixm(goAsync());
        } catch (IllegalStateException e) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15849zyhKqkFVOX, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
