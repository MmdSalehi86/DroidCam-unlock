package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class SerialExecutor implements Executor {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public volatile Runnable f16085RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Executor f16086EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayDeque f16087hKqkFVOX = new ArrayDeque();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f16084VOXoBRSAa = new Object();

    public static class Task implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Runnable f16088EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SerialExecutor f16089hKqkFVOX;

        public Task(SerialExecutor serialExecutor, Runnable runnable) {
            this.f16089hKqkFVOX = serialExecutor;
            this.f16088EcrQTnpuWeUz = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f16088EcrQTnpuWeUz.run();
            } finally {
                this.f16089hKqkFVOX.m16075ixm();
            }
        }
    }

    public SerialExecutor(Executor executor) {
        this.f16086EcrQTnpuWeUz = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f16084VOXoBRSAa) {
            try {
                this.f16087hKqkFVOX.add(new Task(this, runnable));
                if (this.f16085RSAaY == null) {
                    m16075ixm();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m16074EcrQTnpuWeUzy() {
        boolean z;
        synchronized (this.f16084VOXoBRSAa) {
            z = !this.f16087hKqkFVOX.isEmpty();
        }
        return z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m16075ixm() {
        synchronized (this.f16084VOXoBRSAa) {
            try {
                Runnable runnable = (Runnable) this.f16087hKqkFVOX.poll();
                this.f16085RSAaY = runnable;
                if (runnable != null) {
                    this.f16086EcrQTnpuWeUz.execute(this.f16085RSAaY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
