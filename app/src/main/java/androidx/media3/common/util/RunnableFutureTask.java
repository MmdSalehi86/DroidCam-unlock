package androidx.media3.common.util;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Exception f8207RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f8208zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Object f8210LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Thread f8211jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ConditionVariable f8212hKqkFVOX = new ConditionVariable();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ConditionVariable f8209EcrQTnpuWeUz = new ConditionVariable();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f8206VOXoBRSAa = new Object();

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this.f8206VOXoBRSAa) {
            try {
                if (!this.f8208zyhKqkFVO && !this.f8209EcrQTnpuWeUz.m8094oBRSAaY()) {
                    this.f8208zyhKqkFVO = true;
                    mo8277ixm();
                    Thread thread = this.f8211jtfZsNJMlC;
                    if (thread == null) {
                        this.f8212hKqkFVOX.m8093jtfZsNJMlC();
                        this.f8209EcrQTnpuWeUz.m8093jtfZsNJMlC();
                    } else if (z) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f8209EcrQTnpuWeUz.m8092zyhKqkFVOX();
        return m8279oBRSAaY();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f8208zyhKqkFVO;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f8209EcrQTnpuWeUz.m8094oBRSAaY();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f8206VOXoBRSAa) {
            try {
                if (this.f8208zyhKqkFVO) {
                    return;
                }
                this.f8211jtfZsNJMlC = Thread.currentThread();
                this.f8212hKqkFVOX.m8093jtfZsNJMlC();
                try {
                    try {
                        this.f8210LdHgwGPDjtfZsNJM = mo8276RSAaYb();
                        synchronized (this.f8206VOXoBRSAa) {
                            this.f8209EcrQTnpuWeUz.m8093jtfZsNJMlC();
                            this.f8211jtfZsNJMlC = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f8206VOXoBRSAa) {
                            this.f8209EcrQTnpuWeUz.m8093jtfZsNJMlC();
                            this.f8211jtfZsNJMlC = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e) {
                    this.f8207RSAaY = e;
                    synchronized (this.f8206VOXoBRSAa) {
                        this.f8209EcrQTnpuWeUz.m8093jtfZsNJMlC();
                        this.f8211jtfZsNJMlC = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m8275EcrQTnpuWeUzy() {
        this.f8212hKqkFVOX.m8091ixm();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract Object mo8276RSAaYb();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo8277ixm() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8278zyhKqkFVOX() {
        this.f8209EcrQTnpuWeUz.m8091ixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m8279oBRSAaY() throws ExecutionException {
        if (this.f8208zyhKqkFVO) {
            throw new CancellationException();
        }
        if (this.f8207RSAaY == null) {
            return this.f8210LdHgwGPDjtfZsNJM;
        }
        throw new ExecutionException(this.f8207RSAaY);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws TimeoutException {
        if (this.f8209EcrQTnpuWeUz.m8089EcrQTnpuWeUzy(TimeUnit.MILLISECONDS.convert(j, timeUnit))) {
            return m8279oBRSAaY();
        }
        throw new TimeoutException();
    }
}
