package androidx.work.impl.background.greedy;

import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DelayedWorkTracker {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f15808RSAaYb = Logger.m15677jtfZsNJMlC("DelayedWorkTracker");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final RunnableScheduler f15809EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f15810ixm = new HashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final GreedyScheduler f15811zyhKqkFVOX;

    public DelayedWorkTracker(GreedyScheduler greedyScheduler, RunnableScheduler runnableScheduler) {
        this.f15811zyhKqkFVOX = greedyScheduler;
        this.f15809EcrQTnpuWeUzy = runnableScheduler;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m15828EcrQTnpuWeUzy(String str) {
        Runnable runnable = (Runnable) this.f15810ixm.remove(str);
        if (runnable != null) {
            this.f15809EcrQTnpuWeUzy.mo15693EcrQTnpuWeUzy(runnable);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m15829zyhKqkFVOX(final WorkSpec workSpec) {
        Runnable runnable = (Runnable) this.f15810ixm.remove(workSpec.f15999zyhKqkFVOX);
        if (runnable != null) {
            this.f15809EcrQTnpuWeUzy.mo15693EcrQTnpuWeUzy(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: androidx.work.impl.background.greedy.DelayedWorkTracker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.m15676ixm().mo15682zyhKqkFVOX(DelayedWorkTracker.f15808RSAaYb, String.format("Scheduling work %s", workSpec.f15999zyhKqkFVOX), new Throwable[0]);
                DelayedWorkTracker.this.f15811zyhKqkFVOX.mo15744zyhKqkFVOX(workSpec);
            }
        };
        this.f15810ixm.put(workSpec.f15999zyhKqkFVOX, runnable2);
        this.f15809EcrQTnpuWeUzy.mo15694zyhKqkFVOX(workSpec.m15980zyhKqkFVOX() - System.currentTimeMillis(), runnable2);
    }
}
