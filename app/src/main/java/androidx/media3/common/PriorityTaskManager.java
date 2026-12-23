package androidx.media3.common;

import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f7653zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final PriorityQueue f7651EcrQTnpuWeUzy = new PriorityQueue(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f7652ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m7685EcrQTnpuWeUzy(int i) {
        synchronized (this.f7653zyhKqkFVOX) {
            while (this.f7652ixm != i) {
                try {
                    this.f7653zyhKqkFVOX.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m7686RSAaYb(int i) {
        synchronized (this.f7653zyhKqkFVOX) {
            this.f7651EcrQTnpuWeUzy.remove(Integer.valueOf(i));
            this.f7652ixm = this.f7651EcrQTnpuWeUzy.isEmpty() ? BRSAaYbLdHgw.MUTABLE_FLAG_MASK : ((Integer) Util.m8338lCixm((Integer) this.f7651EcrQTnpuWeUzy.peek())).intValue();
            this.f7653zyhKqkFVOX.notifyAll();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m7687ixm(int i) {
        synchronized (this.f7653zyhKqkFVOX) {
            try {
                if (this.f7652ixm != i) {
                    throw new PriorityTooLowException(i, this.f7652ixm);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m7688zyhKqkFVOX(int i) {
        synchronized (this.f7653zyhKqkFVOX) {
            this.f7651EcrQTnpuWeUzy.add(Integer.valueOf(i));
            this.f7652ixm = Math.max(this.f7652ixm, i);
        }
    }
}
