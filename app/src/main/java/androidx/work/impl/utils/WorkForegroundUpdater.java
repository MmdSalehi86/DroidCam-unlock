package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class WorkForegroundUpdater implements ForegroundUpdater {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f16121RSAaYb = Logger.m15677jtfZsNJMlC("WMFgUpdater");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ForegroundProcessor f16122EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WorkSpecDao f16123ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TaskExecutor f16124zyhKqkFVOX;

    public WorkForegroundUpdater(WorkDatabase workDatabase, ForegroundProcessor foregroundProcessor, TaskExecutor taskExecutor) {
        this.f16122EcrQTnpuWeUzy = foregroundProcessor;
        this.f16124zyhKqkFVOX = taskExecutor;
        this.f16123ixm = workDatabase.mo15767zyhKqkFVO();
    }

    @Override // androidx.work.ForegroundUpdater
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceFutureC0647g3 mo15664zyhKqkFVOX(final Context context, final UUID uuid, final ForegroundInfo foregroundInfo) {
        final SettableFuture settableFutureM16113lCixm = SettableFuture.m16113lCixm();
        this.f16124zyhKqkFVOX.mo16114EcrQTnpuWeUzy(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!settableFutureM16113lCixm.isCancelled()) {
                        String string = uuid.toString();
                        WorkInfo.State stateMo15987EcrQTnpuWeU = WorkForegroundUpdater.this.f16123ixm.mo15987EcrQTnpuWeU(string);
                        if (stateMo15987EcrQTnpuWeU == null || stateMo15987EcrQTnpuWeU.m15695RSAaYb()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        WorkForegroundUpdater.this.f16122EcrQTnpuWeUzy.mo15738zyhKqkFVOX(string, foregroundInfo);
                        context.startService(SystemForegroundDispatcher.m15935zyhKqkFVOX(context, string, foregroundInfo));
                    }
                    settableFutureM16113lCixm.mo16104zyhKqkFVOX(null);
                } catch (Throwable th) {
                    settableFutureM16113lCixm.mo16103OXoBRSAaYbL(th);
                }
            }
        });
        return settableFutureM16113lCixm;
    }
}
