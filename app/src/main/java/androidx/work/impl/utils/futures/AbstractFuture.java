package androidx.work.impl.utils.futures;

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
public abstract class AbstractFuture<V> implements InterfaceFutureC0647g3 {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Object f16148zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final AtomicHelper f16150jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile Waiter f16151VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile Listener f16152EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Object f16153hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean f16147RSAaY = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Logger f16149LdHgwGPDjtfZsNJM = Logger.getLogger(AbstractFuture.class.getName());

    public static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract boolean mo16106EcrQTnpuWeUzy(AbstractFuture abstractFuture, Object obj, Object obj2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract void mo16107RSAaYb(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract boolean mo16108ixm(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean mo16109zyhKqkFVOX(AbstractFuture abstractFuture, Listener listener, Listener listener2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public abstract void mo16110oBRSAaY(Waiter waiter, Thread thread);
    }

    public static final class Cancellation {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Cancellation f16154RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Cancellation f16155ixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Throwable f16156EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f16157zyhKqkFVOX;

        static {
            if (AbstractFuture.f16147RSAaY) {
                f16154RSAaYb = null;
                f16155ixm = null;
            } else {
                f16154RSAaYb = new Cancellation(false, null);
                f16155ixm = new Cancellation(true, null);
            }
        }

        public Cancellation(boolean z, Throwable th) {
            this.f16157zyhKqkFVOX = z;
            this.f16156EcrQTnpuWeUzy = th;
        }
    }

    public static final class Failure {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final Failure f16158EcrQTnpuWeUzy = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Throwable f16159zyhKqkFVOX;

        public Failure(Throwable th) {
            this.f16159zyhKqkFVOX = (Throwable) AbstractFuture.m16088RSAaYb(th);
        }
    }

    public static final class Listener {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Listener f16160RSAaYb = new Listener(null, null);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f16161EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Listener f16162ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Runnable f16163zyhKqkFVOX;

        public Listener(Runnable runnable, Executor executor) {
            this.f16163zyhKqkFVOX = runnable;
            this.f16161EcrQTnpuWeUzy = executor;
        }
    }

    public static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f16164EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f16165RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f16166ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f16167zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f16168oBRSAaY;

        public SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f16167zyhKqkFVOX = atomicReferenceFieldUpdater;
            this.f16164EcrQTnpuWeUzy = atomicReferenceFieldUpdater2;
            this.f16166ixm = atomicReferenceFieldUpdater3;
            this.f16165RSAaYb = atomicReferenceFieldUpdater4;
            this.f16168oBRSAaY = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo16106EcrQTnpuWeUzy(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f16168oBRSAaY, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo16107RSAaYb(Waiter waiter, Waiter waiter2) {
            this.f16164EcrQTnpuWeUzy.lazySet(waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo16108ixm(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f16166ixm, abstractFuture, waiter, waiter2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo16109zyhKqkFVOX(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f16165RSAaYb, abstractFuture, listener, listener2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo16110oBRSAaY(Waiter waiter, Thread thread) {
            this.f16167zyhKqkFVOX.lazySet(waiter, thread);
        }
    }

    public static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceFutureC0647g3 f16169EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final AbstractFuture f16170hKqkFVOX;

        public SetFuture(AbstractFuture abstractFuture, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
            this.f16170hKqkFVOX = abstractFuture;
            this.f16169EcrQTnpuWeUz = interfaceFutureC0647g3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16170hKqkFVOX.f16153hKqkFVOX != this) {
                return;
            }
            if (AbstractFuture.f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this.f16170hKqkFVOX, this, AbstractFuture.m16090lCixm(this.f16169EcrQTnpuWeUz))) {
                AbstractFuture.m16096jtfZsNJMlC(this.f16170hKqkFVOX);
            }
        }
    }

    public static final class SynchronizedHelper extends AtomicHelper {
        public SynchronizedHelper() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo16106EcrQTnpuWeUzy(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f16153hKqkFVOX != obj) {
                        return false;
                    }
                    abstractFuture.f16153hKqkFVOX = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo16107RSAaYb(Waiter waiter, Waiter waiter2) {
            waiter.f16172EcrQTnpuWeUzy = waiter2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo16108ixm(AbstractFuture abstractFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f16151VOXoBRSAa != waiter) {
                        return false;
                    }
                    abstractFuture.f16151VOXoBRSAa = waiter2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo16109zyhKqkFVOX(AbstractFuture abstractFuture, Listener listener, Listener listener2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f16152EcrQTnpuWeUz != listener) {
                        return false;
                    }
                    abstractFuture.f16152EcrQTnpuWeUz = listener2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AtomicHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo16110oBRSAaY(Waiter waiter, Thread thread) {
            waiter.f16173zyhKqkFVOX = thread;
        }
    }

    public static final class Waiter {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Waiter f16171ixm = new Waiter(false);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile Waiter f16172EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile Thread f16173zyhKqkFVOX;

        public Waiter(boolean z) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m16111EcrQTnpuWeUzy() {
            Thread thread = this.f16173zyhKqkFVOX;
            if (thread != null) {
                this.f16173zyhKqkFVOX = null;
                LockSupport.unpark(thread);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m16112zyhKqkFVOX(Waiter waiter) {
            AbstractFuture.f16150jtfZsNJMlC.mo16107RSAaYb(this, waiter);
        }

        public Waiter() {
            AbstractFuture.f16150jtfZsNJMlC.mo16110oBRSAaY(this, Thread.currentThread());
        }
    }

    static {
        AtomicHelper synchronizedHelper;
        try {
            synchronizedHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
            th = null;
        } catch (Throwable th) {
            th = th;
            synchronizedHelper = new SynchronizedHelper();
        }
        f16150jtfZsNJMlC = synchronizedHelper;
        if (th != null) {
            f16149LdHgwGPDjtfZsNJM.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f16148zyhKqkFVO = new Object();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Object m16088RSAaYb(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    private static Object m16089fZsNJMl(Future future) {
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

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Object m16090lCixm(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        if (interfaceFutureC0647g3 instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) interfaceFutureC0647g3).f16153hKqkFVOX;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            if (cancellation.f16157zyhKqkFVOX) {
                return cancellation.f16156EcrQTnpuWeUzy != null ? new Cancellation(false, cancellation.f16156EcrQTnpuWeUzy) : Cancellation.f16154RSAaYb;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC0647g3.isCancelled();
        if ((!f16147RSAaY) && zIsCancelled) {
            return Cancellation.f16154RSAaYb;
        }
        try {
            Object objM16089fZsNJMl = m16089fZsNJMl(interfaceFutureC0647g3);
            return objM16089fZsNJMl == null ? f16148zyhKqkFVO : objM16089fZsNJMl;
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

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    private String m16091ixm(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    private static CancellationException m16092ixm(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    private Object m16093puWeUzyhK(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m16092ixm("Task was cancelled.", ((Cancellation) obj).f16156EcrQTnpuWeUzy);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f16159zyhKqkFVOX);
        }
        if (obj == f16148zyhKqkFVO) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    private void m16094zyhKqkFVOX(StringBuilder sb) {
        try {
            Object objM16089fZsNJMl = m16089fZsNJMl(this);
            sb.append("SUCCESS, result=[");
            sb.append(m16091ixm(objM16089fZsNJMl));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m16095zyhKq() {
        Waiter waiter;
        do {
            waiter = this.f16151VOXoBRSAa;
        } while (!f16150jtfZsNJMlC.mo16108ixm(this, waiter, Waiter.f16171ixm));
        while (waiter != null) {
            waiter.m16111EcrQTnpuWeUzy();
            waiter = waiter.f16172EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m16096jtfZsNJMlC(AbstractFuture abstractFuture) {
        Listener listener = null;
        while (true) {
            abstractFuture.m16095zyhKq();
            abstractFuture.m16098EcrQTnpuWeUzy();
            Listener listenerM16105oBRSAaY = abstractFuture.m16105oBRSAaY(listener);
            while (listenerM16105oBRSAaY != null) {
                listener = listenerM16105oBRSAaY.f16162ixm;
                Runnable runnable = listenerM16105oBRSAaY.f16163zyhKqkFVOX;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractFuture = setFuture.f16170hKqkFVOX;
                    if (abstractFuture.f16153hKqkFVOX == setFuture) {
                        if (f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(abstractFuture, setFuture, m16090lCixm(setFuture.f16169EcrQTnpuWeUz))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m16097qkFVOXoBRSAaY(runnable, listenerM16105oBRSAaY.f16161EcrQTnpuWeUzy);
                }
                listenerM16105oBRSAaY = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private static void m16097qkFVOXoBRSAaY(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f16149LdHgwGPDjtfZsNJM.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Cancellation cancellation;
        Object obj = this.f16153hKqkFVOX;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        if (f16147RSAaY) {
            cancellation = new Cancellation(z, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z ? Cancellation.f16155ixm : Cancellation.f16154RSAaYb;
        }
        AbstractFuture<V> abstractFuture = this;
        boolean z2 = false;
        while (true) {
            if (f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(abstractFuture, obj, cancellation)) {
                if (z) {
                    abstractFuture.m16102YbLdHgwGPDjtfZsN();
                }
                m16096jtfZsNJMlC(abstractFuture);
                if (obj instanceof SetFuture) {
                    InterfaceFutureC0647g3 interfaceFutureC0647g3 = ((SetFuture) obj).f16169EcrQTnpuWeUz;
                    if (interfaceFutureC0647g3 instanceof AbstractFuture) {
                        abstractFuture = (AbstractFuture) interfaceFutureC0647g3;
                        obj = abstractFuture.f16153hKqkFVOX;
                        if ((obj == null) | (obj instanceof SetFuture)) {
                            z2 = true;
                        }
                    } else {
                        interfaceFutureC0647g3.cancel(z);
                    }
                }
                return true;
            }
            obj = abstractFuture.f16153hKqkFVOX;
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
        Object obj = this.f16153hKqkFVOX;
        if ((obj != null) && (!(obj instanceof SetFuture))) {
            return m16093puWeUzyhK(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter = this.f16151VOXoBRSAa;
            if (waiter != Waiter.f16171ixm) {
                Waiter waiter2 = new Waiter();
                while (true) {
                    waiter2.m16112zyhKqkFVOX(waiter);
                    if (f16150jtfZsNJMlC.mo16108ixm(this, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m16101RSAaYbLdHgwGP(waiter2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f16153hKqkFVOX;
                            if ((obj2 != null) && (!(obj2 instanceof SetFuture))) {
                                return m16093puWeUzyhK(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m16101RSAaYbLdHgwGP(waiter2);
                        break;
                    }
                    waiter = this.f16151VOXoBRSAa;
                    if (waiter == Waiter.f16171ixm) {
                    }
                }
            }
            return m16093puWeUzyhK(this.f16153hKqkFVOX);
        }
        while (nanos > 0) {
            Object obj3 = this.f16153hKqkFVOX;
            if ((obj3 != null) && (!(obj3 instanceof SetFuture))) {
                return m16093puWeUzyhK(obj3);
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
        return this.f16153hKqkFVOX instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f16153hKqkFVOX;
        return (!(obj instanceof SetFuture)) & (obj != null);
    }

    public String toString() {
        String strM16099DjtfZs;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m16094zyhKqkFVOX(sb);
        } else {
            try {
                strM16099DjtfZs = m16099DjtfZs();
            } catch (RuntimeException e) {
                strM16099DjtfZs = "Exception thrown from implementation: " + e.getClass();
            }
            if (strM16099DjtfZs != null && !strM16099DjtfZs.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strM16099DjtfZs);
                sb.append("]");
            } else if (isDone()) {
                m16094zyhKqkFVOX(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m16098EcrQTnpuWeUzy() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String m16099DjtfZs() {
        Object obj = this.f16153hKqkFVOX;
        if (obj instanceof SetFuture) {
            return "setFuture=[" + m16091ixm(((SetFuture) obj).f16169EcrQTnpuWeUz) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean mo16100DjtfZsNJMl(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        Failure failure;
        m16088RSAaYb(interfaceFutureC0647g3);
        Object obj = this.f16153hKqkFVOX;
        if (obj == null) {
            if (interfaceFutureC0647g3.isDone()) {
                if (!f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this, null, m16090lCixm(interfaceFutureC0647g3))) {
                    return false;
                }
                m16096jtfZsNJMlC(this);
                return true;
            }
            SetFuture setFuture = new SetFuture(this, interfaceFutureC0647g3);
            if (f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this, null, setFuture)) {
                try {
                    interfaceFutureC0647g3.mo2251qkFVOXoB(setFuture, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f16158EcrQTnpuWeUzy;
                    }
                    f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this, setFuture, failure);
                }
                return true;
            }
            obj = this.f16153hKqkFVOX;
        }
        if (obj instanceof Cancellation) {
            interfaceFutureC0647g3.cancel(((Cancellation) obj).f16157zyhKqkFVOX);
        }
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m16101RSAaYbLdHgwGP(Waiter waiter) {
        waiter.f16173zyhKqkFVOX = null;
        while (true) {
            Waiter waiter2 = this.f16151VOXoBRSAa;
            if (waiter2 == Waiter.f16171ixm) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f16172EcrQTnpuWeUzy;
                if (waiter2.f16173zyhKqkFVOX != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f16172EcrQTnpuWeUzy = waiter4;
                    if (waiter3.f16173zyhKqkFVOX == null) {
                    }
                } else if (!f16150jtfZsNJMlC.mo16108ixm(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        m16088RSAaYb(runnable);
        m16088RSAaYb(executor);
        Listener listener = this.f16152EcrQTnpuWeUz;
        if (listener != Listener.f16160RSAaYb) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.f16162ixm = listener;
                if (f16150jtfZsNJMlC.mo16109zyhKqkFVOX(this, listener, listener2)) {
                    return;
                } else {
                    listener = this.f16152EcrQTnpuWeUz;
                }
            } while (listener != Listener.f16160RSAaYb);
        }
        m16097qkFVOXoBRSAaY(runnable, executor);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m16102YbLdHgwGPDjtfZsN() {
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean mo16103OXoBRSAaYbL(Throwable th) {
        if (!f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this, null, new Failure((Throwable) m16088RSAaYb(th)))) {
            return false;
        }
        m16096jtfZsNJMlC(this);
        return true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean mo16104zyhKqkFVOX(Object obj) {
        if (obj == null) {
            obj = f16148zyhKqkFVO;
        }
        if (!f16150jtfZsNJMlC.mo16106EcrQTnpuWeUzy(this, null, obj)) {
            return false;
        }
        m16096jtfZsNJMlC(this);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Listener m16105oBRSAaY(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.f16152EcrQTnpuWeUz;
        } while (!f16150jtfZsNJMlC.mo16109zyhKqkFVOX(this, listener2, Listener.f16160RSAaYb));
        Listener listener3 = listener;
        Listener listener4 = listener2;
        while (listener4 != null) {
            Listener listener5 = listener4.f16162ixm;
            listener4.f16162ixm = listener3;
            listener3 = listener4;
            listener4 = listener5;
        }
        return listener3;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f16153hKqkFVOX;
            if ((obj2 != null) & (!(obj2 instanceof SetFuture))) {
                return m16093puWeUzyhK(obj2);
            }
            Waiter waiter = this.f16151VOXoBRSAa;
            if (waiter != Waiter.f16171ixm) {
                Waiter waiter2 = new Waiter();
                do {
                    waiter2.m16112zyhKqkFVOX(waiter);
                    if (f16150jtfZsNJMlC.mo16108ixm(this, waiter, waiter2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f16153hKqkFVOX;
                            } else {
                                m16101RSAaYbLdHgwGP(waiter2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof SetFuture))));
                        return m16093puWeUzyhK(obj);
                    }
                    waiter = this.f16151VOXoBRSAa;
                } while (waiter != Waiter.f16171ixm);
            }
            return m16093puWeUzyhK(this.f16153hKqkFVOX);
        }
        throw new InterruptedException();
    }
}
