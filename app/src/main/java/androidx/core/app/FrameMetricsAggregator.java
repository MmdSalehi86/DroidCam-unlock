package androidx.core.app;

import android.os.Build;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import android.view.Window$OnFrameMetricsAvailableListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FrameMetricsBaseImpl f4544zyhKqkFVOX;

    public static class FrameMetricsApi24Impl extends FrameMetricsBaseImpl {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4548zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SparseIntArray[] f4545EcrQTnpuWeUzy = new SparseIntArray[9];

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ArrayList f4547ixm = new ArrayList();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Window$OnFrameMetricsAvailableListener f4546RSAaYb = new Window$OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                FrameMetricsApi24Impl frameMetricsApi24Impl = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl.f4548zyhKqkFVOX & 1) != 0) {
                    frameMetricsApi24Impl.m3592zyhKqkFVOX(frameMetricsApi24Impl.f4545EcrQTnpuWeUzy[0], frameMetrics.getMetric(8));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl2 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl2.f4548zyhKqkFVOX & 2) != 0) {
                    frameMetricsApi24Impl2.m3592zyhKqkFVOX(frameMetricsApi24Impl2.f4545EcrQTnpuWeUzy[1], frameMetrics.getMetric(1));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl3 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl3.f4548zyhKqkFVOX & 4) != 0) {
                    frameMetricsApi24Impl3.m3592zyhKqkFVOX(frameMetricsApi24Impl3.f4545EcrQTnpuWeUzy[2], frameMetrics.getMetric(3));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl4 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl4.f4548zyhKqkFVOX & 8) != 0) {
                    frameMetricsApi24Impl4.m3592zyhKqkFVOX(frameMetricsApi24Impl4.f4545EcrQTnpuWeUzy[3], frameMetrics.getMetric(4));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl5 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl5.f4548zyhKqkFVOX & 16) != 0) {
                    frameMetricsApi24Impl5.m3592zyhKqkFVOX(frameMetricsApi24Impl5.f4545EcrQTnpuWeUzy[4], frameMetrics.getMetric(5));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl6 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl6.f4548zyhKqkFVOX & 64) != 0) {
                    frameMetricsApi24Impl6.m3592zyhKqkFVOX(frameMetricsApi24Impl6.f4545EcrQTnpuWeUzy[6], frameMetrics.getMetric(7));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl7 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl7.f4548zyhKqkFVOX & 32) != 0) {
                    frameMetricsApi24Impl7.m3592zyhKqkFVOX(frameMetricsApi24Impl7.f4545EcrQTnpuWeUzy[5], frameMetrics.getMetric(6));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl8 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl8.f4548zyhKqkFVOX & 128) != 0) {
                    frameMetricsApi24Impl8.m3592zyhKqkFVOX(frameMetricsApi24Impl8.f4545EcrQTnpuWeUzy[7], frameMetrics.getMetric(0));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl9 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl9.f4548zyhKqkFVOX & 256) != 0) {
                    frameMetricsApi24Impl9.m3592zyhKqkFVOX(frameMetricsApi24Impl9.f4545EcrQTnpuWeUzy[8], frameMetrics.getMetric(2));
                }
            }
        };

        public FrameMetricsApi24Impl(int i) {
            this.f4548zyhKqkFVOX = i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3592zyhKqkFVOX(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }
    }

    public static class FrameMetricsBaseImpl {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MetricType {
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4544zyhKqkFVOX = new FrameMetricsApi24Impl(i);
        } else {
            this.f4544zyhKqkFVOX = new FrameMetricsBaseImpl();
        }
    }
}
