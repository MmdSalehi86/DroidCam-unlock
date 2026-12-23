package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15921zyhKqkFVOX = Logger.m15677jtfZsNJMlC("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15921zyhKqkFVOX, "Requesting diagnostics", new Throwable[0]);
        try {
            WorkManager.m15696RSAaYb(context).m15698EcrQTnpuWeUzy(OneTimeWorkRequest.m15684RSAaYb(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15921zyhKqkFVOX, "WorkManager is not initialized", e);
        }
    }
}
