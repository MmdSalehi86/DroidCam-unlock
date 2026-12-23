package androidx.concurrent.futures;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class CallbackToFutureAdapter {

    public static final class Completer<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SafeFuture f2433EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f2434RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ResolvableFuture f2435ixm = ResolvableFuture.m2275RSAaY();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object f2436zyhKqkFVOX;

        public void finalize() {
            ResolvableFuture resolvableFuture;
            SafeFuture safeFuture = this.f2433EcrQTnpuWeUzy;
            if (safeFuture != null && !safeFuture.isDone()) {
                safeFuture.m2273ixm(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f2436zyhKqkFVOX));
            }
            if (this.f2434RSAaYb || (resolvableFuture = this.f2435ixm) == null) {
                return;
            }
            resolvableFuture.mo2254AaYbLdHgwGPDjtfZ(null);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m2265EcrQTnpuWeUzy() {
            this.f2436zyhKqkFVOX = null;
            this.f2433EcrQTnpuWeUzy = null;
            this.f2435ixm.mo2254AaYbLdHgwGPDjtfZ(null);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m2266RSAaYb() {
            this.f2434RSAaYb = true;
            SafeFuture safeFuture = this.f2433EcrQTnpuWeUzy;
            boolean z = safeFuture != null && safeFuture.m2274zyhKqkFVOX(true);
            if (z) {
                m2270oBRSAaY();
            }
            return z;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m2267ixm(Object obj) {
            this.f2434RSAaYb = true;
            SafeFuture safeFuture = this.f2433EcrQTnpuWeUzy;
            boolean z = safeFuture != null && safeFuture.m2272EcrQTnpuWeUzy(obj);
            if (z) {
                m2270oBRSAaY();
            }
            return z;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m2268zyhKqkFVOX(Runnable runnable, Executor executor) {
            ResolvableFuture resolvableFuture = this.f2435ixm;
            if (resolvableFuture != null) {
                resolvableFuture.mo2251qkFVOXoB(runnable, executor);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m2269jtfZsNJMlC(Throwable th) {
            this.f2434RSAaYb = true;
            SafeFuture safeFuture = this.f2433EcrQTnpuWeUzy;
            boolean z = safeFuture != null && safeFuture.m2273ixm(th);
            if (z) {
                m2270oBRSAaY();
            }
            return z;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m2270oBRSAaY() {
            this.f2436zyhKqkFVOX = null;
            this.f2433EcrQTnpuWeUzy = null;
            this.f2435ixm = null;
        }
    }

    public static final class FutureGarbageCollectedException extends Throwable {
        public FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public interface Resolver<T> {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        Object mo2271zyhKqkFVOX(Completer completer);
    }

    public static final class SafeFuture<T> implements InterfaceFutureC0647g3 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final AbstractResolvableFuture f2437EcrQTnpuWeUz = new AbstractResolvableFuture<T>() { // from class: androidx.concurrent.futures.CallbackToFutureAdapter.SafeFuture.1
            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
            public String mo2249lCixm() {
                Completer completer = (Completer) SafeFuture.this.f2438hKqkFVOX.get();
                if (completer == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + completer.f2436zyhKqkFVOX + "]";
            }
        };

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final WeakReference f2438hKqkFVOX;

        public SafeFuture(Completer completer) {
            this.f2438hKqkFVOX = new WeakReference(completer);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            Completer completer = (Completer) this.f2438hKqkFVOX.get();
            boolean zCancel = this.f2437EcrQTnpuWeUz.cancel(z);
            if (zCancel && completer != null) {
                completer.m2265EcrQTnpuWeUzy();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f2437EcrQTnpuWeUz.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f2437EcrQTnpuWeUz.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f2437EcrQTnpuWeUz.isDone();
        }

        public String toString() {
            return this.f2437EcrQTnpuWeUz.toString();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m2272EcrQTnpuWeUzy(Object obj) {
            return this.f2437EcrQTnpuWeUz.mo2254AaYbLdHgwGPDjtfZ(obj);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
            this.f2437EcrQTnpuWeUz.mo2251qkFVOXoB(runnable, executor);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m2273ixm(Throwable th) {
            return this.f2437EcrQTnpuWeUz.mo2256hKqkFVOX(th);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m2274zyhKqkFVOX(boolean z) {
            return this.f2437EcrQTnpuWeUz.cancel(z);
        }

        @Override // java.util.concurrent.Future
        public Object get(long j, TimeUnit timeUnit) {
            return this.f2437EcrQTnpuWeUz.get(j, timeUnit);
        }
    }

    private CallbackToFutureAdapter() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m2264zyhKqkFVOX(Resolver resolver) {
        Completer completer = new Completer();
        SafeFuture safeFuture = new SafeFuture(completer);
        completer.f2433EcrQTnpuWeUzy = safeFuture;
        completer.f2436zyhKqkFVOX = resolver.getClass();
        try {
            Object objMo2271zyhKqkFVOX = resolver.mo2271zyhKqkFVOX(completer);
            if (objMo2271zyhKqkFVOX == null) {
                return safeFuture;
            }
            completer.f2436zyhKqkFVOX = objMo2271zyhKqkFVOX;
            return safeFuture;
        } catch (Exception e) {
            safeFuture.m2273ixm(e);
            return safeFuture;
        }
    }
}
