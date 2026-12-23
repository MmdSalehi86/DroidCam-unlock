package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final LoadErrorAction f11182jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final LoadErrorAction f11183qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public LoadTask f11185EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public IOException f11186ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ExecutorService f11187zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final LoadErrorAction f11181RSAaYb = m11586qkFVOXoBRSAaY(false, -9223372036854775807L);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final LoadErrorAction f11184oBRSAaY = m11586qkFVOXoBRSAaY(true, -9223372036854775807L);

    public interface Callback<T extends Loadable> {
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        void mo11008lCixm(Loadable loadable, long j, long j2, boolean z);

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        void mo11011DjtfZsNJMl(Loadable loadable, long j, long j2);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        LoadErrorAction mo11017puWeUzyhK(Loadable loadable, long j, long j2, IOException iOException, int i);
    }

    public static final class LoadErrorAction {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f11188EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11189zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m11598ixm() {
            int i = this.f11189zyhKqkFVOX;
            return i == 0 || i == 1;
        }

        public LoadErrorAction(int i, long j) {
            this.f11189zyhKqkFVOX = i;
            this.f11188EcrQTnpuWeUzy = j;
        }
    }

    public final class LoadTask<T extends Loadable> extends Handler implements Runnable {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public boolean f11190lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final long f11192VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Callback f11193RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public Thread f11194zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public volatile boolean f11195ZsNJMlCixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Loadable f11196EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public IOException f11197LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f11198jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f11199hKqkFVOX;

        public LoadTask(Looper looper, Loadable loadable, Callback callback, int i, long j) {
            super(looper);
            this.f11196EcrQTnpuWeUz = loadable;
            this.f11193RSAaY = callback;
            this.f11199hKqkFVOX = i;
            this.f11192VOXoBRSAa = j;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f11195ZsNJMlCixm) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                m11599EcrQTnpuWeUzy();
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            m11601ixm();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f11192VOXoBRSAa;
            Callback callback = (Callback) Assertions.m8066oBRSAaY(this.f11193RSAaY);
            if (this.f11190lCixm) {
                callback.mo11008lCixm(this.f11196EcrQTnpuWeUz, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 2) {
                try {
                    callback.mo11011DjtfZsNJMl(this.f11196EcrQTnpuWeUz, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    Log.m8163RSAaYb("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.f11186ixm = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f11197LdHgwGPDjtfZsNJM = iOException;
            int i3 = this.f11198jtfZsNJMlC + 1;
            this.f11198jtfZsNJMlC = i3;
            LoadErrorAction loadErrorActionMo11017puWeUzyhK = callback.mo11017puWeUzyhK(this.f11196EcrQTnpuWeUz, jElapsedRealtime, j, iOException, i3);
            if (loadErrorActionMo11017puWeUzyhK.f11189zyhKqkFVOX == 3) {
                Loader.this.f11186ixm = this.f11197LdHgwGPDjtfZsNJM;
            } else if (loadErrorActionMo11017puWeUzyhK.f11189zyhKqkFVOX != 2) {
                if (loadErrorActionMo11017puWeUzyhK.f11189zyhKqkFVOX == 1) {
                    this.f11198jtfZsNJMlC = 1;
                }
                m11603jtfZsNJMlC(loadErrorActionMo11017puWeUzyhK.f11188EcrQTnpuWeUzy != -9223372036854775807L ? loadErrorActionMo11017puWeUzyhK.f11188EcrQTnpuWeUzy : m11600RSAaYb());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.f11190lCixm;
                    this.f11194zyhKqkFVO = Thread.currentThread();
                }
                if (!z) {
                    TraceUtil.m8312zyhKqkFVOX("load:" + this.f11196EcrQTnpuWeUz.getClass().getSimpleName());
                    try {
                        this.f11196EcrQTnpuWeUz.load();
                        TraceUtil.m8311EcrQTnpuWeUzy();
                    } catch (Throwable th) {
                        TraceUtil.m8311EcrQTnpuWeUzy();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f11194zyhKqkFVO = null;
                    Thread.interrupted();
                }
                if (this.f11195ZsNJMlCixm) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.f11195ZsNJMlCixm) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Error e2) {
                if (!this.f11195ZsNJMlCixm) {
                    Log.m8163RSAaYb("LoadTask", "Unexpected error loading stream", e2);
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                if (this.f11195ZsNJMlCixm) {
                    return;
                }
                Log.m8163RSAaYb("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.f11195ZsNJMlCixm) {
                    return;
                }
                Log.m8163RSAaYb("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m11599EcrQTnpuWeUzy() {
            this.f11197LdHgwGPDjtfZsNJM = null;
            Loader.this.f11187zyhKqkFVOX.execute((Runnable) Assertions.m8066oBRSAaY(Loader.this.f11185EcrQTnpuWeUzy));
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long m11600RSAaYb() {
            return Math.min((this.f11198jtfZsNJMlC - 1) * 1000, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m11601ixm() {
            Loader.this.f11185EcrQTnpuWeUzy = null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m11602zyhKqkFVOX(boolean z) {
            this.f11195ZsNJMlCixm = z;
            this.f11197LdHgwGPDjtfZsNJM = null;
            if (hasMessages(1)) {
                this.f11190lCixm = true;
                removeMessages(1);
                if (!z) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f11190lCixm = true;
                        this.f11196EcrQTnpuWeUz.mo11032EcrQTnpuWeUzy();
                        Thread thread = this.f11194zyhKqkFVO;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                m11601ixm();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((Callback) Assertions.m8066oBRSAaY(this.f11193RSAaY)).mo11008lCixm(this.f11196EcrQTnpuWeUz, jElapsedRealtime, jElapsedRealtime - this.f11192VOXoBRSAa, true);
                this.f11193RSAaY = null;
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m11603jtfZsNJMlC(long j) {
            Assertions.m8065qkFVOXoBRSAaY(Loader.this.f11185EcrQTnpuWeUzy == null);
            Loader.this.f11185EcrQTnpuWeUzy = this;
            if (j > 0) {
                sendEmptyMessageDelayed(1, j);
            } else {
                m11599EcrQTnpuWeUzy();
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m11604oBRSAaY(int i) throws IOException {
            IOException iOException = this.f11197LdHgwGPDjtfZsNJM;
            if (iOException != null && this.f11198jtfZsNJMlC > i) {
                throw iOException;
            }
        }
    }

    public interface Loadable {
        void load();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo11032EcrQTnpuWeUzy();
    }

    public interface ReleaseCallback {
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        void mo11021qkFVOXoBRSAaY();
    }

    public static final class ReleaseTask implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final ReleaseCallback f11200hKqkFVOX;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.f11200hKqkFVOX = releaseCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11200hKqkFVOX.mo11021qkFVOXoBRSAaY();
        }
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb.append(str);
            super(sb.toString(), th);
        }
    }

    static {
        long j = -9223372036854775807L;
        f11182jtfZsNJMlC = new LoadErrorAction(2, j);
        f11183qkFVOXoBRSAaY = new LoadErrorAction(3, j);
    }

    public Loader(String str) {
        this.f11187zyhKqkFVOX = Util.m8344JMlC("ExoPlayer:Loader:" + str);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static LoadErrorAction m11586qkFVOXoBRSAaY(boolean z, long j) {
        return new LoadErrorAction(z ? 1 : 0, j);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m11587DjtfZs() {
        m11590qkFVOXoB(null);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m11588fZsNJMl() throws IOException {
        m11592YbLdHgwGPDjtfZsN(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m11589lCixm() {
        return this.f11185EcrQTnpuWeUzy != null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m11590qkFVOXoB(ReleaseCallback releaseCallback) {
        LoadTask loadTask = this.f11185EcrQTnpuWeUzy;
        if (loadTask != null) {
            loadTask.m11602zyhKqkFVOX(true);
        }
        if (releaseCallback != null) {
            this.f11187zyhKqkFVOX.execute(new ReleaseTask(releaseCallback));
        }
        this.f11187zyhKqkFVOX.shutdown();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m11591puWeUzyhK() {
        return this.f11186ixm != null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m11592YbLdHgwGPDjtfZsN(int i) throws IOException {
        IOException iOException = this.f11186ixm;
        if (iOException != null) {
            throw iOException;
        }
        LoadTask loadTask = this.f11185EcrQTnpuWeUzy;
        if (loadTask != null) {
            if (i == Integer.MIN_VALUE) {
                i = loadTask.f11199hKqkFVOX;
            }
            loadTask.m11604oBRSAaY(i);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long m11593zyhKq(Loadable loadable, Callback callback, int i) {
        Looper looper = (Looper) Assertions.m8060lCixm(Looper.myLooper());
        this.f11186ixm = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new LoadTask(looper, loadable, callback, i, jElapsedRealtime).m11603jtfZsNJMlC(0L);
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m11594jtfZsNJMlC() {
        this.f11186ixm = null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m11595oBRSAaY() {
        ((LoadTask) Assertions.m8060lCixm(this.f11185EcrQTnpuWeUzy)).m11602zyhKqkFVOX(false);
    }
}
