package androidx.media3.exoplayer.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.CopyOnWriteMultiset;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ExoMediaDrm f9711EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final MediaDrmCallback f9712DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ReferenceCountListener f9713RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f9714fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f9715EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final CopyOnWriteMultiset f9716lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public DrmSession.DrmSessionException f9717lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public byte[] f9718sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public RequestHandler f9719DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ResponseHandler f9720RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final UUID f9721qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public CryptoConfig f9722ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ProvisioningManager f9723ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final HashMap f9724puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f9725zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final PlayerId f9726YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Looper f9727zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public ExoMediaDrm.KeyRequest f9728AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f9729jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public byte[] f9730xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f9731qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public HandlerThread f9732OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f9733zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f9734oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ExoMediaDrm.ProvisionRequest f9735hKqkFVOX;

    public interface ProvisioningManager {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo10143EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        void mo10144ixm(DefaultDrmSession defaultDrmSession);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo10145zyhKqkFVOX(Exception exc, boolean z);
    }

    public interface ReferenceCountListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo10146EcrQTnpuWeUzy(DefaultDrmSession defaultDrmSession, int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo10147zyhKqkFVOX(DefaultDrmSession defaultDrmSession, int i);
    }

    public class RequestHandler extends Handler {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f9737zyhKqkFVOX;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo10263zyhKqkFVOX;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    objMo10263zyhKqkFVOX = DefaultDrmSession.this.f9712DjtfZs.mo10263zyhKqkFVOX(DefaultDrmSession.this.f9721qkFVOXoB, (ExoMediaDrm.ProvisionRequest) requestTask.f9739RSAaYb);
                } else {
                    if (i != 2) {
                        throw new RuntimeException();
                    }
                    objMo10263zyhKqkFVOX = DefaultDrmSession.this.f9712DjtfZs.mo10262EcrQTnpuWeUzy(DefaultDrmSession.this.f9721qkFVOXoB, (ExoMediaDrm.KeyRequest) requestTask.f9739RSAaYb);
                }
            } catch (MediaDrmCallbackException e) {
                boolean zM10150zyhKqkFVOX = m10150zyhKqkFVOX(message, e);
                objMo10263zyhKqkFVOX = e;
                if (zM10150zyhKqkFVOX) {
                    return;
                }
            } catch (Exception e2) {
                Log.m8164lCixm("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objMo10263zyhKqkFVOX = e2;
            }
            DefaultDrmSession.this.f9714fZsNJMl.mo11579EcrQTnpuWeUzy(requestTask.f9741zyhKqkFVOX);
            synchronized (this) {
                try {
                    if (!this.f9737zyhKqkFVOX) {
                        DefaultDrmSession.this.f9720RSAaYbLdHgwGP.obtainMessage(message.what, Pair.create(requestTask.f9739RSAaYb, objMo10263zyhKqkFVOX)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m10148EcrQTnpuWeUzy(int i, Object obj, boolean z) {
            obtainMessage(i, new RequestTask(LoadEventInfo.m10909zyhKqkFVOX(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public synchronized void m10149ixm() {
            removeCallbacksAndMessages(null);
            this.f9737zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean m10150zyhKqkFVOX(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            RequestTask requestTask = (RequestTask) message.obj;
            if (!requestTask.f9738EcrQTnpuWeUzy) {
                return false;
            }
            int i = requestTask.f9742oBRSAaY + 1;
            requestTask.f9742oBRSAaY = i;
            if (i > DefaultDrmSession.this.f9714fZsNJMl.mo11580ixm(3)) {
                return false;
            }
            long jMo11581zyhKqkFVOX = DefaultDrmSession.this.f9714fZsNJMl.mo11581zyhKqkFVOX(new LoadErrorHandlingPolicy.LoadErrorInfo(new LoadEventInfo(requestTask.f9741zyhKqkFVOX, mediaDrmCallbackException.f9823hKqkFVOX, mediaDrmCallbackException.f9822EcrQTnpuWeUz, mediaDrmCallbackException.f9820VOXoBRSAa, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - requestTask.f9740ixm, mediaDrmCallbackException.f9821RSAaY), new MediaLoadData(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), requestTask.f9742oBRSAaY));
            if (jMo11581zyhKqkFVOX == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f9737zyhKqkFVOX) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo11581zyhKqkFVOX);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class RequestTask {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f9738EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Object f9739RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f9740ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f9741zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f9742oBRSAaY;

        public RequestTask(long j, boolean z, long j2, Object obj) {
            this.f9741zyhKqkFVOX = j;
            this.f9738EcrQTnpuWeUzy = z;
            this.f9740ixm = j2;
            this.f9739RSAaYb = obj;
        }
    }

    public class ResponseHandler extends Handler {
        public ResponseHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 1) {
                DefaultDrmSession.this.m10123RSAaY(obj, obj2);
            } else {
                if (i != 2) {
                    return;
                }
                DefaultDrmSession.this.m10136xm(obj, obj2);
            }
        }
    }

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy, PlayerId playerId) {
        if (i == 1 || i == 3) {
            Assertions.m8066oBRSAaY(bArr);
        }
        this.f9721qkFVOXoB = uuid;
        this.f9723ixm = provisioningManager;
        this.f9713RSAaYb = referenceCountListener;
        this.f9711EcrQTnpuWeUzy = exoMediaDrm;
        this.f9734oBRSAaY = i;
        this.f9729jtfZsNJMlC = z;
        this.f9731qkFVOXoBRSAaY = z2;
        if (bArr != null) {
            this.f9718sNJMlCixm = bArr;
            this.f9725zyhKqkFVOX = null;
        } else {
            this.f9725zyhKqkFVOX = Collections.unmodifiableList((List) Assertions.m8066oBRSAaY(list));
        }
        this.f9724puWeUzyhK = map;
        this.f9712DjtfZs = mediaDrmCallback;
        this.f9716lCixm = new CopyOnWriteMultiset();
        this.f9714fZsNJMl = loadErrorHandlingPolicy;
        this.f9726YbLdHgwGPDjtfZsN = playerId;
        this.f9715EcrQTnpuWeU = 2;
        this.f9727zyhKq = looper;
        this.f9720RSAaYbLdHgwGP = new ResponseHandler(looper);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        m10126ZsNJMlCixm();
        if (this.f9715EcrQTnpuWeU == 1) {
            return this.f9717lCixm;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        m10126ZsNJMlCixm();
        return this.f9715EcrQTnpuWeU;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final UUID mo10118EcrQTnpuWeUzy() {
        m10126ZsNJMlCixm();
        return this.f9721qkFVOXoB;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m10119lCixm() {
        try {
            this.f9711EcrQTnpuWeUzy.mo10230puWeUzyhK(this.f9730xm, this.f9718sNJMlCixm);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            m10125lCixm(e, 1);
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Map mo10120RSAaYb() {
        m10126ZsNJMlCixm();
        byte[] bArr = this.f9730xm;
        if (bArr == null) {
            return null;
        }
        return this.f9711EcrQTnpuWeUzy.mo10222EcrQTnpuWeUzy(bArr);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m10121EcrQTnpuWeU(Consumer consumer) {
        Iterator it = this.f9716lCixm.m8097jtfZsNJMlC().iterator();
        while (it.hasNext()) {
            consumer.accept((DrmSessionEventListener.EventDispatcher) it.next());
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m10122VOXoBRSAa(Exception exc, boolean z) {
        m10125lCixm(exc, z ? 1 : 3);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m10123RSAaY(Object obj, Object obj2) {
        if (obj == this.f9735hKqkFVOX) {
            if (this.f9715EcrQTnpuWeU == 2 || m10129ixm()) {
                this.f9735hKqkFVOX = null;
                if (obj2 instanceof Exception) {
                    this.f9723ixm.mo10145zyhKqkFVOX((Exception) obj2, false);
                    return;
                }
                try {
                    this.f9711EcrQTnpuWeUzy.mo10223DjtfZs((byte[]) obj2);
                    this.f9723ixm.mo10143EcrQTnpuWeUzy();
                } catch (Exception e) {
                    this.f9723ixm.mo10145zyhKqkFVOX(e, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m10124zyhKqkFVO() {
        this.f9735hKqkFVOX = this.f9711EcrQTnpuWeUzy.mo10224RSAaYb();
        ((RequestHandler) Util.m8338lCixm(this.f9719DjtfZsNJMl)).m10148EcrQTnpuWeUzy(1, Assertions.m8066oBRSAaY(this.f9735hKqkFVOX), true);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m10125lCixm(final Throwable th, int i) {
        this.f9717lCixm = new DrmSession.DrmSessionException(th, DrmUtil.m10218zyhKqkFVOX(th, i));
        Log.m8163RSAaYb("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            m10121EcrQTnpuWeU(new Consumer() { // from class: androidx.media3.exoplayer.drm.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).m10207DjtfZs((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!DrmUtil.m10217ixm(th) && !DrmUtil.m10216EcrQTnpuWeUzy(th)) {
                throw ((Error) th);
            }
        }
        if (this.f9715EcrQTnpuWeU != 4) {
            this.f9715EcrQTnpuWeU = 1;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m10126ZsNJMlCixm() {
        if (Thread.currentThread() != this.f9727zyhKq.getThread()) {
            Log.m8164lCixm("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f9727zyhKq.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m10127sNJMlCixm(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || DrmUtil.m10216EcrQTnpuWeUzy(th)) {
            this.f9723ixm.mo10144ixm(this);
        } else {
            m10125lCixm(th, z ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m10128DjtfZsNJMl(byte[] bArr) {
        m10126ZsNJMlCixm();
        return Arrays.equals(this.f9730xm, bArr);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m10129ixm() {
        int i = this.f9715EcrQTnpuWeU;
        return i == 3 || i == 4;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo10130ixm() {
        m10126ZsNJMlCixm();
        return this.f9729jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m10131EcrQTnpuWeUz() {
        if (m10133LdHgwGPDjtfZsNJM()) {
            m10139zyhKqkFVOX(true);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo10132zyhKqkFVOX(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m10126ZsNJMlCixm();
        if (this.f9733zyhKqkFVOX < 0) {
            Log.m8165ixm("DefaultDrmSession", "Session reference count less than zero: " + this.f9733zyhKqkFVOX);
            this.f9733zyhKqkFVOX = 0;
        }
        if (eventDispatcher != null) {
            this.f9716lCixm.m8096ixm(eventDispatcher);
        }
        int i = this.f9733zyhKqkFVOX + 1;
        this.f9733zyhKqkFVOX = i;
        if (i == 1) {
            Assertions.m8065qkFVOXoBRSAaY(this.f9715EcrQTnpuWeU == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f9732OXoBRSAaYbL = handlerThread;
            handlerThread.start();
            this.f9719DjtfZsNJMl = new RequestHandler(this.f9732OXoBRSAaYbL.getLooper());
            if (m10133LdHgwGPDjtfZsNJM()) {
                m10139zyhKqkFVOX(true);
            }
        } else if (eventDispatcher != null && m10129ixm() && this.f9716lCixm.m8095RSAaYb(eventDispatcher) == 1) {
            eventDispatcher.m10213YbLdHgwGPDjtfZsN(this.f9715EcrQTnpuWeU);
        }
        this.f9713RSAaYb.mo10147zyhKqkFVOX(this, this.f9733zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m10133LdHgwGPDjtfZsNJM() {
        if (m10129ixm()) {
            return true;
        }
        try {
            byte[] bArrMo10234jtfZsNJMlC = this.f9711EcrQTnpuWeUzy.mo10234jtfZsNJMlC();
            this.f9730xm = bArrMo10234jtfZsNJMlC;
            this.f9711EcrQTnpuWeUzy.mo10233zyhKq(bArrMo10234jtfZsNJMlC, this.f9726YbLdHgwGPDjtfZsN);
            this.f9722ixm = this.f9711EcrQTnpuWeUzy.mo10236oBRSAaY(this.f9730xm);
            final int i = 3;
            this.f9715EcrQTnpuWeU = 3;
            m10121EcrQTnpuWeU(new Consumer() { // from class: androidx.media3.exoplayer.drm.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).m10213YbLdHgwGPDjtfZsN(i);
                }
            });
            Assertions.m8066oBRSAaY(this.f9730xm);
            return true;
        } catch (NotProvisionedException unused) {
            this.f9723ixm.mo10144ixm(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (DrmUtil.m10216EcrQTnpuWeUzy(e)) {
                this.f9723ixm.mo10144ixm(this);
                return false;
            }
            m10125lCixm(e, 1);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (DrmUtil.m10216EcrQTnpuWeUzy(e)) {
                this.f9723ixm.mo10144ixm(this);
                return false;
            }
            m10125lCixm(e, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m10134AaYbLdHgwGPDjtfZ() {
        if (this.f9734oBRSAaY == 0 && this.f9715EcrQTnpuWeU == 4) {
            Util.m8338lCixm(this.f9730xm);
            m10139zyhKqkFVOX(false);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean mo10135jtfZsNJMlC(String str) {
        m10126ZsNJMlCixm();
        return this.f9711EcrQTnpuWeUzy.mo10235qkFVOXoBRSAaY((byte[]) Assertions.m8060lCixm(this.f9730xm), str);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m10136xm(Object obj, Object obj2) {
        if (obj == this.f9728AaYbLdHgwGPDjtfZ && m10129ixm()) {
            this.f9728AaYbLdHgwGPDjtfZ = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                m10127sNJMlCixm((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f9734oBRSAaY == 3) {
                    this.f9711EcrQTnpuWeUzy.mo10225fZsNJMl((byte[]) Util.m8338lCixm(this.f9718sNJMlCixm), bArr);
                    m10121EcrQTnpuWeU(new Consumer() { // from class: com.dev47apps.obsdroidcam.Åh㭜ôᦶK㚚ÏẊÂᵄqᗸÍᥖk㤖F㤸VῈç㰛OⲚÕナØቜXᜦÞ㖰öㅵÒῑä㞤oήB㔐íᶷü㗓Î㥣Ôሸý㾏RᤛSᛚA
                        @Override // androidx.media3.common.util.Consumer
                        public final void accept(Object obj3) {
                            ((DrmSessionEventListener.EventDispatcher) obj3).m10209lCixm();
                        }
                    });
                    return;
                }
                byte[] bArrMo10225fZsNJMl = this.f9711EcrQTnpuWeUzy.mo10225fZsNJMl(this.f9730xm, bArr);
                int i = this.f9734oBRSAaY;
                if ((i == 2 || (i == 0 && this.f9718sNJMlCixm != null)) && bArrMo10225fZsNJMl != null && bArrMo10225fZsNJMl.length != 0) {
                    this.f9718sNJMlCixm = bArrMo10225fZsNJMl;
                }
                this.f9715EcrQTnpuWeU = 4;
                m10121EcrQTnpuWeU(new Consumer() { // from class: com.dev47apps.obsdroidcam.ᮄþსùὭòቆÿ㼫C㚻µ㷢ñᒡåᨵi㰚xᅁm㭍Ë㝸ëⳣẳ㥍ㇾᶏ
                    @Override // androidx.media3.common.util.Consumer
                    public final void accept(Object obj3) {
                        ((DrmSessionEventListener.EventDispatcher) obj3).m10212puWeUzyhK();
                    }
                });
            } catch (Exception e) {
                e = e;
                m10127sNJMlCixm(e, true);
            } catch (NoSuchMethodError e2) {
                e = e2;
                m10127sNJMlCixm(e, true);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final CryptoConfig mo10137qkFVOXoBRSAaY() {
        m10126ZsNJMlCixm();
        return this.f9722ixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final long m10138OXoBRSAaYbL() {
        if (!C.f7160RSAaYb.equals(this.f9721qkFVOXoB)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.m8066oBRSAaY(WidevineUtil.m10266EcrQTnpuWeUzy(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m10139zyhKqkFVOX(boolean z) {
        if (this.f9731qkFVOXoBRSAaY) {
            return;
        }
        byte[] bArr = (byte[]) Util.m8338lCixm(this.f9730xm);
        int i = this.f9734oBRSAaY;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.f9718sNJMlCixm == null || m10119lCixm()) {
                    m10141jtfZsNJMlC(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            Assertions.m8066oBRSAaY(this.f9718sNJMlCixm);
            Assertions.m8066oBRSAaY(this.f9730xm);
            m10141jtfZsNJMlC(this.f9718sNJMlCixm, 3, z);
            return;
        }
        if (this.f9718sNJMlCixm == null) {
            m10141jtfZsNJMlC(bArr, 1, z);
            return;
        }
        if (this.f9715EcrQTnpuWeU == 4 || m10119lCixm()) {
            long jM10138OXoBRSAaYbL = m10138OXoBRSAaYbL();
            if (this.f9734oBRSAaY != 0 || jM10138OXoBRSAaYbL > 60) {
                if (jM10138OXoBRSAaYbL <= 0) {
                    m10125lCixm(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f9715EcrQTnpuWeU = 4;
                    m10121EcrQTnpuWeU(new Consumer() { // from class: com.dev47apps.obsdroidcam.てíᖱüⳮÎㄹÔᔗý㻎RᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó
                        @Override // androidx.media3.common.util.Consumer
                        public final void accept(Object obj) {
                            ((DrmSessionEventListener.EventDispatcher) obj).m10208fZsNJMl();
                        }
                    });
                    return;
                }
            }
            Log.m8162EcrQTnpuWeUzy("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM10138OXoBRSAaYbL);
            m10141jtfZsNJMlC(bArr, 2, z);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo10140oBRSAaY(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        m10126ZsNJMlCixm();
        int i = this.f9733zyhKqkFVOX;
        if (i <= 0) {
            Log.m8165ixm("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.f9733zyhKqkFVOX = i2;
        if (i2 == 0) {
            this.f9715EcrQTnpuWeU = 0;
            ((ResponseHandler) Util.m8338lCixm(this.f9720RSAaYbLdHgwGP)).removeCallbacksAndMessages(null);
            ((RequestHandler) Util.m8338lCixm(this.f9719DjtfZsNJMl)).m10149ixm();
            this.f9719DjtfZsNJMl = null;
            ((HandlerThread) Util.m8338lCixm(this.f9732OXoBRSAaYbL)).quit();
            this.f9732OXoBRSAaYbL = null;
            this.f9722ixm = null;
            this.f9717lCixm = null;
            this.f9728AaYbLdHgwGPDjtfZ = null;
            this.f9735hKqkFVOX = null;
            byte[] bArr = this.f9730xm;
            if (bArr != null) {
                this.f9711EcrQTnpuWeUzy.mo10226lCixm(bArr);
                this.f9730xm = null;
            }
        }
        if (eventDispatcher != null) {
            this.f9716lCixm.m8098qkFVOXoBRSAaY(eventDispatcher);
            if (this.f9716lCixm.m8095RSAaYb(eventDispatcher) == 0) {
                eventDispatcher.m10211qkFVOXoB();
            }
        }
        this.f9713RSAaYb.mo10146EcrQTnpuWeUzy(this, this.f9733zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m10141jtfZsNJMlC(byte[] bArr, int i, boolean z) {
        try {
            this.f9728AaYbLdHgwGPDjtfZ = this.f9711EcrQTnpuWeUzy.mo10228qkFVOXoB(bArr, this.f9725zyhKqkFVOX, i, this.f9724puWeUzyhK);
            ((RequestHandler) Util.m8338lCixm(this.f9719DjtfZsNJMl)).m10148EcrQTnpuWeUzy(2, Assertions.m8066oBRSAaY(this.f9728AaYbLdHgwGPDjtfZ), z);
        } catch (Exception | NoSuchMethodError e) {
            m10127sNJMlCixm(e, true);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m10142hKqkFVOX(int i) {
        if (i != 2) {
            return;
        }
        m10134AaYbLdHgwGPDjtfZ();
    }
}
