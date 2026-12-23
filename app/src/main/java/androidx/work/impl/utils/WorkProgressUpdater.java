package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.ProgressUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class WorkProgressUpdater implements ProgressUpdater {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String f16130ixm = Logger.m15677jtfZsNJMlC("WorkProgressUpdater");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TaskExecutor f16131EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WorkDatabase f16132zyhKqkFVOX;

    public WorkProgressUpdater(WorkDatabase workDatabase, TaskExecutor taskExecutor) {
        this.f16132zyhKqkFVOX = workDatabase;
        this.f16131EcrQTnpuWeUzy = taskExecutor;
    }

    @Override // androidx.work.ProgressUpdater
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceFutureC0647g3 mo15692zyhKqkFVOX(Context context, final UUID uuid, final Data data) {
        final SettableFuture settableFutureM16113lCixm = SettableFuture.m16113lCixm();
        this.f16131EcrQTnpuWeUzy.mo16114EcrQTnpuWeUzy(new Runnable() { // from class: androidx.work.impl.utils.WorkProgressUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                String string = uuid.toString();
                Logger loggerM15676ixm = Logger.m15676ixm();
                String str = WorkProgressUpdater.f16130ixm;
                loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Updating progress for %s (%s)", uuid, data), new Throwable[0]);
                WorkProgressUpdater.this.f16132zyhKqkFVOX.m14814ixm();
                try {
                    WorkSpec workSpecMo16007zyhKqkFVOX = WorkProgressUpdater.this.f16132zyhKqkFVOX.mo15767zyhKqkFVO().mo16007zyhKqkFVOX(string);
                    if (workSpecMo16007zyhKqkFVOX == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (workSpecMo16007zyhKqkFVOX.f15989EcrQTnpuWeUzy == WorkInfo.State.RUNNING) {
                        WorkProgressUpdater.this.f16132zyhKqkFVOX.mo15771jtfZsNJMlC().mo15974ixm(new WorkProgress(string, data));
                    } else {
                        Logger.m15676ixm().mo15681puWeUzyhK(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
                    }
                    settableFutureM16113lCixm.mo16104zyhKqkFVOX(null);
                    WorkProgressUpdater.this.f16132zyhKqkFVOX.m14813ixm();
                } catch (Throwable th) {
                    try {
                        Logger.m15676ixm().mo15679EcrQTnpuWeUzy(WorkProgressUpdater.f16130ixm, "Error updating Worker progress", th);
                        settableFutureM16113lCixm.mo16103OXoBRSAaYbL(th);
                    } finally {
                        WorkProgressUpdater.this.f16132zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                    }
                }
            }
        });
        return settableFutureM16113lCixm;
    }
}
