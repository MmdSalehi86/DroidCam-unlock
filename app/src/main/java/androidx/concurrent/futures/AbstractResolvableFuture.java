package androidx.concurrent.futures;

import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC1691zyhKq;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractResolvableFuture<V> implements InterfaceFutureC0647g3 {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Object f2407zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final AtomicHelper f2409jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile Waiter f2410VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile Listener f2411EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Object f2412hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean f2406RSAaY = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Logger f2408LdHgwGPDjtfZsNJM = Logger.getLogger(AbstractResolvableFuture.class.getName());

    public static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract boolean mo2257EcrQTnpuWeUzy(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract void mo2258RSAaYb(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract boolean mo2259ixm(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean mo2260zyhKqkFVOX(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public abstract void mo2261oBRSAaY(Waiter waiter, Thread thread);
    }

    public static final class Cancellation {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Cancellation f2413RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Cancellation f2414ixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Throwable f2415EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f2416zyhKqkFVOX;

        static {
            if (AbstractResolvableFuture.f2406RSAaY) {
                f2413RSAaYb = null;
                f2414ixm = null;
            } else {
                f2413RSAaYb = new Cancellation(false, null);
                f2414ixm = new Cancellation(true, null);
            }
        }

        public Cancellation(boolean z, Throwable th) {
            this.f2416zyhKqkFVOX = z;
            this.f2415EcrQTnpuWeUzy = th;
        }
    }

    public static final class Failure {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final Failure f2417EcrQTnpuWeUzy = new Failure(new Throwable(QoFXof.wWf) { // from class: androidx.concurrent.futures.AbstractResolvableFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Throwable f2418zyhKqkFVOX;

        public Failure(Throwable th) {
            this.f2418zyhKqkFVOX = (Throwable) AbstractResolvableFuture.m2240lCixm(th);
        }
    }

    public static final class Listener {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Listener f2419RSAaYb = new Listener(null, null);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f2420EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Listener f2421ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Runnable f2422zyhKqkFVOX;

        public Listener(Runnable runnable, Executor executor) {
            this.f2422zyhKqkFVOX = runnable;
            this.f2420EcrQTnpuWeUzy = executor;
        }
    }

    public static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f2423EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f2424RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f2425ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f2426zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f2427oBRSAaY;

        public SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f2426zyhKqkFVOX = atomicReferenceFieldUpdater;
            this.f2423EcrQTnpuWeUzy = atomicReferenceFieldUpdater2;
            this.f2425ixm = atomicReferenceFieldUpdater3;
            this.f2424RSAaYb = atomicReferenceFieldUpdater4;
            this.f2427oBRSAaY = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo2257EcrQTnpuWeUzy(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f2427oBRSAaY, abstractResolvableFuture, obj, obj2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo2258RSAaYb(Waiter waiter, Waiter waiter2) {
            this.f2423EcrQTnpuWeUzy.lazySet(waiter, waiter2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo2259ixm(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f2425ixm, abstractResolvableFuture, waiter, waiter2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo2260zyhKqkFVOX(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f2424RSAaYb, abstractResolvableFuture, listener, listener2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo2261oBRSAaY(Waiter waiter, Thread thread) {
            this.f2426zyhKqkFVOX.lazySet(waiter, thread);
        }
    }

    public static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceFutureC0647g3 f2428EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final AbstractResolvableFuture f2429hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2429hKqkFVOX.f2412hKqkFVOX != this) {
                return;
            }
            if (AbstractResolvableFuture.f2409jtfZsNJMlC.mo2257EcrQTnpuWeUzy(this.f2429hKqkFVOX, this, AbstractResolvableFuture.m2245OXoBRSAaYbL(this.f2428EcrQTnpuWeUz))) {
                AbstractResolvableFuture.m2243YbLdHgwGPDjtfZsN(this.f2429hKqkFVOX);
            }
        }
    }

    public static final class SynchronizedHelper extends AtomicHelper {
        public SynchronizedHelper() {
            super();
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo2257EcrQTnpuWeUzy(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f2412hKqkFVOX != obj) {
                        return false;
                    }
                    abstractResolvableFuture.f2412hKqkFVOX = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo2258RSAaYb(Waiter waiter, Waiter waiter2) {
            waiter.f2431EcrQTnpuWeUzy = waiter2;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo2259ixm(AbstractResolvableFuture abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f2410VOXoBRSAa != waiter) {
                        return false;
                    }
                    abstractResolvableFuture.f2410VOXoBRSAa = waiter2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo2260zyhKqkFVOX(AbstractResolvableFuture abstractResolvableFuture, Listener listener, Listener listener2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f2411EcrQTnpuWeUz != listener) {
                        return false;
                    }
                    abstractResolvableFuture.f2411EcrQTnpuWeUz = listener2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo2261oBRSAaY(Waiter waiter, Thread thread) {
            waiter.f2432zyhKqkFVOX = thread;
        }
    }

    public static final class Waiter {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Waiter f2430ixm = new Waiter(false);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile Waiter f2431EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile Thread f2432zyhKqkFVOX;

        public Waiter(boolean z) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m2262EcrQTnpuWeUzy() {
            Thread thread = this.f2432zyhKqkFVOX;
            if (thread != null) {
                this.f2432zyhKqkFVOX = null;
                LockSupport.unpark(thread);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m2263zyhKqkFVOX(Waiter waiter) {
            AbstractResolvableFuture.f2409jtfZsNJMlC.mo2258RSAaYb(this, waiter);
        }

        public Waiter() {
            AbstractResolvableFuture.f2409jtfZsNJMlC.mo2261oBRSAaY(this, Thread.currentThread());
        }
    }

    static {
        AtomicHelper synchronizedHelper;
        try {
            synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Waiter.class, "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Listener.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
            th = null;
        } catch (Throwable th) {
            th = th;
            synchronizedHelper = new SynchronizedHelper();
        }
        f2409jtfZsNJMlC = synchronizedHelper;
        if (th != null) {
            f2408LdHgwGPDjtfZsNJM.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f2407zyhKqkFVO = new Object();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static void m2238DjtfZs(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f2408LdHgwGPDjtfZsNJM.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Object m2240lCixm(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static Object m2241DjtfZsNJMl(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    private static CancellationException m2242puWeUzyhK(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m2243YbLdHgwGPDjtfZsN(AbstractResolvableFuture abstractResolvableFuture) {
        Listener listener = null;
        while (true) {
            abstractResolvableFuture.m2244xm();
            abstractResolvableFuture.mo2255oBRSAaY();
            Listener listenerM2247fZsNJMl = abstractResolvableFuture.m2247fZsNJMl(listener);
            while (listenerM2247fZsNJMl != null) {
                listener = listenerM2247fZsNJMl.f2421ixm;
                Runnable runnable = listenerM2247fZsNJMl.f2422zyhKqkFVOX;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractResolvableFuture = setFuture.f2429hKqkFVOX;
                    if (abstractResolvableFuture.f2412hKqkFVOX == setFuture) {
                        if (f2409jtfZsNJMlC.mo2257EcrQTnpuWeUzy(abstractResolvableFuture, setFuture, m2245OXoBRSAaYbL(setFuture.f2428EcrQTnpuWeUz))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m2238DjtfZs(runnable, listenerM2247fZsNJMl.f2420EcrQTnpuWeUzy);
                }
                listenerM2247fZsNJMl = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    private void m2244xm() {
        Waiter waiter;
        do {
            waiter = this.f2410VOXoBRSAa;
        } while (!f2409jtfZsNJMlC.mo2259ixm(this, waiter, Waiter.f2430ixm));
        while (waiter != null) {
            waiter.m2262EcrQTnpuWeUzy();
            waiter = waiter.f2431EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Object m2245OXoBRSAaYbL(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        if (interfaceFutureC0647g3 instanceof AbstractResolvableFuture) {
            Object obj = ((AbstractResolvableFuture) interfaceFutureC0647g3).f2412hKqkFVOX;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            if (cancellation.f2416zyhKqkFVOX) {
                return cancellation.f2415EcrQTnpuWeUzy != null ? new Cancellation(false, cancellation.f2415EcrQTnpuWeUzy) : Cancellation.f2413RSAaYb;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC0647g3.isCancelled();
        if ((!f2406RSAaY) && zIsCancelled) {
            return Cancellation.f2413RSAaYb;
        }
        try {
            Object objM2241DjtfZsNJMl = m2241DjtfZsNJMl(interfaceFutureC0647g3);
            return objM2241DjtfZsNJMl == null ? f2407zyhKqkFVO : objM2241DjtfZsNJMl;
        } catch (CancellationException e) {
            if (zIsCancelled) {
                return new Cancellation(false, e);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC0647g3, e));
        } catch (ExecutionException e2) {
            return new Failure(e2.getCause());
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private Object m2246zyhKqkFVOX(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m2242puWeUzyhK("Task was cancelled.", ((Cancellation) obj).f2415EcrQTnpuWeUzy);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f2418zyhKqkFVOX);
        }
        if (obj == f2407zyhKqkFVO) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Cancellation cancellation;
        Object obj = this.f2412hKqkFVOX;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        if (f2406RSAaY) {
            cancellation = new Cancellation(z, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z ? Cancellation.f2414ixm : Cancellation.f2413RSAaYb;
        }
        AbstractResolvableFuture<V> abstractResolvableFuture = this;
        boolean z2 = false;
        while (true) {
            if (f2409jtfZsNJMlC.mo2257EcrQTnpuWeUzy(abstractResolvableFuture, obj, cancellation)) {
                if (z) {
                    abstractResolvableFuture.m2252ixm();
                }
                m2243YbLdHgwGPDjtfZsN(abstractResolvableFuture);
                if (obj instanceof SetFuture) {
                    InterfaceFutureC0647g3 interfaceFutureC0647g3 = ((SetFuture) obj).f2428EcrQTnpuWeUz;
                    if (interfaceFutureC0647g3 instanceof AbstractResolvableFuture) {
                        abstractResolvableFuture = (AbstractResolvableFuture) interfaceFutureC0647g3;
                        obj = abstractResolvableFuture.f2412hKqkFVOX;
                        if ((obj == null) | (obj instanceof SetFuture)) {
                            z2 = true;
                        }
                    } else {
                        interfaceFutureC0647g3.cancel(z);
                    }
                }
                return true;
            }
            obj = abstractResolvableFuture.f2412hKqkFVOX;
            if (!(obj instanceof SetFuture)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f2412hKqkFVOX;
        if ((obj != null) && (!(obj instanceof SetFuture))) {
            return m2246zyhKqkFVOX(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.f2410VOXoBRSAa;
            if (waiter != Waiter.f2430ixm) {
                Waiter waiter2 = new Waiter();
                while (true) {
                    waiter2.m2263zyhKqkFVOX(waiter);
                    if (f2409jtfZsNJMlC.mo2259ixm(this, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m2250sNJMlCixm(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f2412hKqkFVOX;
                            if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
                                return m2246zyhKqkFVOX(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m2250sNJMlCixm(waiter2);
                        break;
                    }
                    waiter = this.f2410VOXoBRSAa;
                    if (waiter == Waiter.f2430ixm) {
                    }
                }
            }
            return m2246zyhKqkFVOX(this.f2412hKqkFVOX);
        }
        while (nanos > 0) {
            Object obj3 = this.f2412hKqkFVOX;
            if ((obj3 != null) && (!(obj3 instanceof SetFuture))) {
                return m2246zyhKqkFVOX(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2412hKqkFVOX instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f2412hKqkFVOX;
        return (!(obj instanceof SetFuture)) & (obj != null);
    }

    public String toString() {
        String strMo2249lCixm;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m2239RSAaYb(sb);
        } else {
            try {
                strMo2249lCixm = mo2249lCixm();
            } catch (RuntimeException e) {
                strMo2249lCixm = "Exception thrown from implementation: " + e.getClass();
            }
            if (strMo2249lCixm != null && !strMo2249lCixm.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo2249lCixm);
                sb.append("]");
            } else if (isDone()) {
                m2239RSAaYb(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Listener m2247fZsNJMl(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.f2411EcrQTnpuWeUz;
        } while (!f2409jtfZsNJMlC.mo2260zyhKqkFVOX(this, listener2, Listener.f2419RSAaYb));
        Listener listener3 = listener;
        Listener listener4 = listener2;
        while (listener4 != null) {
            Listener listener5 = listener4.f2421ixm;
            listener4.f2421ixm = listener3;
            listener3 = listener4;
            listener4 = listener5;
        }
        return listener3;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m2248VOXoBRSAa() {
        Object obj = this.f2412hKqkFVOX;
        return (obj instanceof Cancellation) && ((Cancellation) obj).f2416zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m2250sNJMlCixm(Waiter waiter) {
        waiter.f2432zyhKqkFVOX = null;
        while (true) {
            Waiter waiter2 = this.f2410VOXoBRSAa;
            if (waiter2 == Waiter.f2430ixm) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f2431EcrQTnpuWeUzy;
                if (waiter2.f2432zyhKqkFVOX != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f2431EcrQTnpuWeUzy = waiter4;
                    if (waiter3.f2432zyhKqkFVOX == null) {
                    }
                } else if (!f2409jtfZsNJMlC.mo2259ixm(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        m2240lCixm(runnable);
        m2240lCixm(executor);
        Listener listener = this.f2411EcrQTnpuWeUz;
        if (listener != Listener.f2419RSAaYb) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.f2421ixm = listener;
                if (f2409jtfZsNJMlC.mo2260zyhKqkFVOX(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.f2411EcrQTnpuWeUz;
                }
            } while (listener != Listener.f2419RSAaYb);
        }
        m2238DjtfZs(runnable, executor);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m2252ixm() {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String m2253EcrQTnpuWeUz(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean mo2254AaYbLdHgwGPDjtfZ(Object obj) {
        if (obj == null) {
            obj = f2407zyhKqkFVO;
        }
        if (!f2409jtfZsNJMlC.mo2257EcrQTnpuWeUzy(this, null, obj)) {
            return false;
        }
        m2243YbLdHgwGPDjtfZsN(this);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo2255oBRSAaY() {
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean mo2256hKqkFVOX(Throwable th) {
        if (!f2409jtfZsNJMlC.mo2257EcrQTnpuWeUzy(this, null, new Failure((Throwable) m2240lCixm(th)))) {
            return false;
        }
        m2243YbLdHgwGPDjtfZsN(this);
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    private void m2239RSAaYb(StringBuilder sb) {
        try {
            Object objM2241DjtfZsNJMl = m2241DjtfZsNJMl(this);
            sb.append("SUCCESS, result=[");
            sb.append(m2253EcrQTnpuWeUz(objM2241DjtfZsNJMl));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append(NSeizlmZ.FkCjDOkDLQPdyK);
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public String mo2249lCixm() {
        Object obj = this.f2412hKqkFVOX;
        if (obj instanceof SetFuture) {
            return "setFuture=[" + m2253EcrQTnpuWeUz(((SetFuture) obj).f2428EcrQTnpuWeUz) + NSeizlmZ.kPJsk;
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f2412hKqkFVOX;
            if ((obj2 != null) & (!(obj2 instanceof SetFuture))) {
                return m2246zyhKqkFVOX(obj2);
            }
            Waiter waiter = this.f2410VOXoBRSAa;
            if (waiter != Waiter.f2430ixm) {
                Waiter waiter2 = new Waiter();
                do {
                    waiter2.m2263zyhKqkFVOX(waiter);
                    if (f2409jtfZsNJMlC.mo2259ixm(this, waiter, waiter2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f2412hKqkFVOX;
                            } else {
                                m2250sNJMlCixm(waiter2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof SetFuture))));
                        return m2246zyhKqkFVOX(obj);
                    }
                    waiter = this.f2410VOXoBRSAa;
                } while (waiter != Waiter.f2430ixm);
            }
            return m2246zyhKqkFVOX(this.f2412hKqkFVOX);
        }
        throw new InterruptedException();
    }
}
