package androidx.work.impl.utils;

import androidx.work.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class WorkTimer {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f16137jtfZsNJMlC = Logger.m15677jtfZsNJMlC("WorkTimer");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f16138EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f16139RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f16140ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ThreadFactory f16141zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object f16142oBRSAaY;

    public interface TimeLimitExceededListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo15858zyhKqkFVOX(String str);
    }

    public static class WorkTimerRunnable implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final String f16145EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final WorkTimer f16146hKqkFVOX;

        public WorkTimerRunnable(WorkTimer workTimer, String str) {
            this.f16146hKqkFVOX = workTimer;
            this.f16145EcrQTnpuWeUz = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f16146hKqkFVOX.f16142oBRSAaY) {
                try {
                    if (((WorkTimerRunnable) this.f16146hKqkFVOX.f16140ixm.remove(this.f16145EcrQTnpuWeUz)) != null) {
                        TimeLimitExceededListener timeLimitExceededListener = (TimeLimitExceededListener) this.f16146hKqkFVOX.f16139RSAaYb.remove(this.f16145EcrQTnpuWeUz);
                        if (timeLimitExceededListener != null) {
                            timeLimitExceededListener.mo15858zyhKqkFVOX(this.f16145EcrQTnpuWeUz);
                        }
                    } else {
                        Logger.m15676ixm().mo15682zyhKqkFVOX("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f16145EcrQTnpuWeUz), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public WorkTimer() {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: androidx.work.impl.utils.WorkTimer.1

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f16144zyhKqkFVOX = 0;

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f16144zyhKqkFVOX);
                this.f16144zyhKqkFVOX = this.f16144zyhKqkFVOX + 1;
                return threadNewThread;
            }
        };
        this.f16141zyhKqkFVOX = threadFactory;
        this.f16140ixm = new HashMap();
        this.f16139RSAaYb = new HashMap();
        this.f16142oBRSAaY = new Object();
        this.f16138EcrQTnpuWeUzy = Executors.newSingleThreadScheduledExecutor(threadFactory);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m16085EcrQTnpuWeUzy(String str, long j, TimeLimitExceededListener timeLimitExceededListener) {
        synchronized (this.f16142oBRSAaY) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16137jtfZsNJMlC, String.format("Starting timer for %s", str), new Throwable[0]);
            m16086ixm(str);
            WorkTimerRunnable workTimerRunnable = new WorkTimerRunnable(this, str);
            this.f16140ixm.put(str, workTimerRunnable);
            this.f16139RSAaYb.put(str, timeLimitExceededListener);
            this.f16138EcrQTnpuWeUzy.schedule(workTimerRunnable, j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m16086ixm(String str) {
        synchronized (this.f16142oBRSAaY) {
            try {
                if (((WorkTimerRunnable) this.f16140ixm.remove(str)) != null) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f16137jtfZsNJMlC, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f16139RSAaYb.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m16087zyhKqkFVOX() {
        if (this.f16138EcrQTnpuWeUzy.isShutdown()) {
            return;
        }
        this.f16138EcrQTnpuWeUzy.shutdownNow();
    }
}
