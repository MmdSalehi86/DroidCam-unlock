package androidx.work;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DelegatingWorkerFactory extends WorkerFactory {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String f15624ixm = Logger.m15677jtfZsNJMlC("DelegatingWkrFctry");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f15625EcrQTnpuWeUzy = new CopyOnWriteArrayList();

    @Override // androidx.work.WorkerFactory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ListenableWorker mo15660zyhKqkFVOX(Context context, String str, WorkerParameters workerParameters) {
        Iterator it = this.f15625EcrQTnpuWeUzy.iterator();
        while (it.hasNext()) {
            try {
                ListenableWorker listenableWorkerMo15660zyhKqkFVOX = ((WorkerFactory) it.next()).mo15660zyhKqkFVOX(context, str, workerParameters);
                if (listenableWorkerMo15660zyhKqkFVOX != null) {
                    return listenableWorkerMo15660zyhKqkFVOX;
                }
            } catch (Throwable th) {
                Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15624ixm, String.format("Unable to instantiate a ListenableWorker (%s)", str), th);
                throw th;
            }
        }
        return null;
    }
}
