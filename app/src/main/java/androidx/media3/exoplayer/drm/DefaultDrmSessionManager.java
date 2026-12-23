package androidx.media3.exoplayer.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.dev47apps.obsdroidcam.AbstractC0580ei;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final UUID f9744EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long f9745DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final MediaDrmCallback f9746RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f9747fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f9748EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ProvisioningManagerImpl f9749lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Handler f9750lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public byte[] f9751sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public DefaultDrmSession f9752DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Set f9753RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final List f9754qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Looper f9755ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ExoMediaDrm.Provider f9756ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f9757puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ReferenceCountListenerImpl f9758YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Set f9759zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public PlayerId f9760AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f9761jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f9762xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int[] f9763qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public DefaultDrmSession f9764OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ExoMediaDrm f9765zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final HashMap f9766oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile MediaDrmHandler f9767hKqkFVOX;

    public static final class Builder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f9769RSAaYb;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final HashMap f9772zyhKqkFVOX = new HashMap();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public UUID f9768EcrQTnpuWeUzy = C.f7160RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ExoMediaDrm.Provider f9770ixm = FrameworkMediaDrm.f9811RSAaYb;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int[] f9775oBRSAaY = new int[0];

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f9773jtfZsNJMlC = true;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public LoadErrorHandlingPolicy f9774qkFVOXoBRSAaY = new DefaultLoadErrorHandlingPolicy();

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public long f9771puWeUzyhK = 300000;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m10186EcrQTnpuWeUzy(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f9774qkFVOXoBRSAaY = (LoadErrorHandlingPolicy) Assertions.m8066oBRSAaY(loadErrorHandlingPolicy);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m10187RSAaYb(boolean z) {
            this.f9773jtfZsNJMlC = z;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m10188ixm(boolean z) {
            this.f9769RSAaYb = z;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public DefaultDrmSessionManager m10189zyhKqkFVOX(MediaDrmCallback mediaDrmCallback) {
            return new DefaultDrmSessionManager(this.f9768EcrQTnpuWeUzy, this.f9770ixm, mediaDrmCallback, this.f9772zyhKqkFVOX, this.f9769RSAaYb, this.f9775oBRSAaY, this.f9773jtfZsNJMlC, this.f9774qkFVOXoBRSAaY, this.f9771puWeUzyhK);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m10190jtfZsNJMlC(UUID uuid, ExoMediaDrm.Provider provider) {
            this.f9768EcrQTnpuWeUzy = (UUID) Assertions.m8066oBRSAaY(uuid);
            this.f9770ixm = (ExoMediaDrm.Provider) Assertions.m8066oBRSAaY(provider);
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m10191oBRSAaY(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                Assertions.m8063zyhKqkFVOX(z);
            }
            this.f9775oBRSAaY = (int[]) iArr.clone();
            return this;
        }
    }

    public class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
        public MediaDrmEventListener() {
        }

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.OnEventListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo10192zyhKqkFVOX(ExoMediaDrm exoMediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((MediaDrmHandler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9767hKqkFVOX)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    public class MediaDrmHandler extends Handler {
        public MediaDrmHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f9754qkFVOXoB) {
                if (defaultDrmSession.m10128DjtfZsNJMl(bArr)) {
                    defaultDrmSession.m10142hKqkFVOX(message.what);
                    return;
                }
            }
        }
    }

    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final DrmSessionEventListener.EventDispatcher f9778EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f9779RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public DrmSession f9780ixm;

        public PreacquiredSessionReference(DrmSessionEventListener.EventDispatcher eventDispatcher) {
            this.f9778EcrQTnpuWeUzy = eventDispatcher;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m10193EcrQTnpuWeUzy(PreacquiredSessionReference preacquiredSessionReference) {
            if (preacquiredSessionReference.f9779RSAaYb) {
                return;
            }
            DrmSession drmSession = preacquiredSessionReference.f9780ixm;
            if (drmSession != null) {
                drmSession.mo10140oBRSAaY(preacquiredSessionReference.f9778EcrQTnpuWeUzy);
            }
            DefaultDrmSessionManager.this.f9759zyhKq.remove(preacquiredSessionReference);
            preacquiredSessionReference.f9779RSAaYb = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m10194zyhKqkFVOX(PreacquiredSessionReference preacquiredSessionReference, Format format) {
            if (DefaultDrmSessionManager.this.f9748EcrQTnpuWeU == 0 || preacquiredSessionReference.f9779RSAaYb) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            preacquiredSessionReference.f9780ixm = defaultDrmSessionManager.m10174lCixm((Looper) Assertions.m8066oBRSAaY(defaultDrmSessionManager.f9755ixm), preacquiredSessionReference.f9778EcrQTnpuWeUzy, format, false);
            DefaultDrmSessionManager.this.f9759zyhKq.add(preacquiredSessionReference);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m10195RSAaYb(final Format format) {
            ((Handler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9750lCixm)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.PreacquiredSessionReference.m10194zyhKqkFVOX(this.f9831hKqkFVOX, format);
                }
            });
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo10196ixm() {
            Util.m8391EcrQTnpuWeUzy((Handler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9750lCixm), new Runnable() { // from class: androidx.media3.exoplayer.drm.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.PreacquiredSessionReference.m10193EcrQTnpuWeUzy(this.f9829hKqkFVOX);
                }
            });
        }
    }

    public class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public DefaultDrmSession f9782EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Set f9784zyhKqkFVOX = new HashSet();

        public ProvisioningManagerImpl() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10143EcrQTnpuWeUzy() {
            this.f9782EcrQTnpuWeUzy = null;
            TnpuWeUzyhK tnpuWeUzyhKM22163DjtfZsNJMl = TnpuWeUzyhK.m22163DjtfZsNJMl(this.f9784zyhKqkFVOX);
            this.f9784zyhKqkFVOX.clear();
            Oo it = tnpuWeUzyhKM22163DjtfZsNJMl.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m10131EcrQTnpuWeUz();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m10197RSAaYb(DefaultDrmSession defaultDrmSession) {
            this.f9784zyhKqkFVOX.remove(defaultDrmSession);
            if (this.f9782EcrQTnpuWeUzy == defaultDrmSession) {
                this.f9782EcrQTnpuWeUzy = null;
                if (this.f9784zyhKqkFVOX.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f9784zyhKqkFVOX.iterator().next();
                this.f9782EcrQTnpuWeUzy = defaultDrmSession2;
                defaultDrmSession2.m10124zyhKqkFVO();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo10144ixm(DefaultDrmSession defaultDrmSession) {
            this.f9784zyhKqkFVOX.add(defaultDrmSession);
            if (this.f9782EcrQTnpuWeUzy != null) {
                return;
            }
            this.f9782EcrQTnpuWeUzy = defaultDrmSession;
            defaultDrmSession.m10124zyhKqkFVO();
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10145zyhKqkFVOX(Exception exc, boolean z) {
            this.f9782EcrQTnpuWeUzy = null;
            TnpuWeUzyhK tnpuWeUzyhKM22163DjtfZsNJMl = TnpuWeUzyhK.m22163DjtfZsNJMl(this.f9784zyhKqkFVOX);
            this.f9784zyhKqkFVOX.clear();
            Oo it = tnpuWeUzyhKM22163DjtfZsNJMl.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m10122VOXoBRSAa(exc, z);
            }
        }
    }

    public class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
        public ReferenceCountListenerImpl() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10146EcrQTnpuWeUzy(final DefaultDrmSession defaultDrmSession, int i) {
            if (i == 1 && DefaultDrmSessionManager.this.f9748EcrQTnpuWeU > 0 && DefaultDrmSessionManager.this.f9745DjtfZs != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f9753RSAaYbLdHgwGP.add(defaultDrmSession);
                ((Handler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9750lCixm)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.mo10140oBRSAaY(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f9745DjtfZs);
            } else if (i == 0) {
                DefaultDrmSessionManager.this.f9754qkFVOXoB.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f9764OXoBRSAaYbL == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f9764OXoBRSAaYbL = null;
                }
                if (DefaultDrmSessionManager.this.f9752DjtfZsNJMl == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f9752DjtfZsNJMl = null;
                }
                DefaultDrmSessionManager.this.f9749lCixm.m10197RSAaYb(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f9745DjtfZs != -9223372036854775807L) {
                    ((Handler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9750lCixm)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f9753RSAaYbLdHgwGP.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m10184jtfZsNJMlC();
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10147zyhKqkFVOX(DefaultDrmSession defaultDrmSession, int i) {
            if (DefaultDrmSessionManager.this.f9745DjtfZs != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f9753RSAaYbLdHgwGP.remove(defaultDrmSession);
                ((Handler) Assertions.m8066oBRSAaY(DefaultDrmSessionManager.this.f9750lCixm)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static List m10159EcrQTnpuWeUz(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f7200RSAaY);
        for (int i = 0; i < drmInitData.f7200RSAaY; i++) {
            DrmInitData.SchemeData schemeDataM7377jtfZsNJMlC = drmInitData.m7377jtfZsNJMlC(i);
            if ((schemeDataM7377jtfZsNJMlC.m7381ixm(uuid) || (C.f7161ixm.equals(uuid) && schemeDataM7377jtfZsNJMlC.m7381ixm(C.f7159EcrQTnpuWeUzy))) && (schemeDataM7377jtfZsNJMlC.f7206LdHgwGPDjtfZsNJM != null || z)) {
                arrayList.add(schemeDataM7377jtfZsNJMlC);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static boolean m10163xm(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) Assertions.m8066oBRSAaY(drmSession.getError())).getCause();
        return (cause instanceof ResourceBusyException) || DrmUtil.m10217ixm(cause);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public DrmSession mo10167EcrQTnpuWeUzy(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        m10177Cixm(false);
        Assertions.m8065qkFVOXoBRSAaY(this.f9748EcrQTnpuWeU > 0);
        Assertions.m8060lCixm(this.f9755ixm);
        return m10174lCixm(this.f9755ixm, eventDispatcher, format, true);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m10168lCixm() {
        Oo it = AbstractC1801Cixm.m23598OXoBRSAaYbL(this.f9759zyhKq).iterator();
        while (it.hasNext()) {
            ((PreacquiredSessionReference) it.next()).mo10196ixm();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo10169RSAaYb(Format format) {
        m10177Cixm(false);
        int iMo10227RSAaYbLdHgwGP = ((ExoMediaDrm) Assertions.m8066oBRSAaY(this.f9765zyhKqkFVOX)).mo10227RSAaYbLdHgwGP();
        DrmInitData drmInitData = format.f7278OXoBRSAaYbL;
        if (drmInitData == null) {
            if (Util.m8360hKqkFVO(this.f9763qkFVOXoBRSAaY, MimeTypes.m7652puWeUzyhK(format.f7273zyhKq)) == -1) {
                return 0;
            }
        } else if (!m10176sNJMlCixm(drmInitData)) {
            return 1;
        }
        return iMo10227RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m10170EcrQTnpuWeU(DrmSession drmSession, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        drmSession.mo10140oBRSAaY(eventDispatcher);
        if (this.f9745DjtfZs != -9223372036854775807L) {
            drmSession.mo10140oBRSAaY(null);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final synchronized void m10171VOXoBRSAa(Looper looper) {
        try {
            Looper looper2 = this.f9755ixm;
            if (looper2 == null) {
                this.f9755ixm = looper;
                this.f9750lCixm = new Handler(looper);
            } else {
                Assertions.m8065qkFVOXoBRSAaY(looper2 == looper);
                Assertions.m8066oBRSAaY(this.f9750lCixm);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final DrmSession m10172RSAaY(int i, boolean z) {
        ExoMediaDrm exoMediaDrm = (ExoMediaDrm) Assertions.m8066oBRSAaY(this.f9765zyhKqkFVOX);
        if ((exoMediaDrm.mo10227RSAaYbLdHgwGP() == 2 && FrameworkCryptoConfig.f9807RSAaYb) || Util.m8360hKqkFVO(this.f9763qkFVOXoBRSAaY, i) == -1 || exoMediaDrm.mo10227RSAaYbLdHgwGP() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f9764OXoBRSAaYbL;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionM10185hKqkFVOX = m10185hKqkFVOX(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), true, null, z);
            this.f9754qkFVOXoB.add(defaultDrmSessionM10185hKqkFVOX);
            this.f9764OXoBRSAaYbL = defaultDrmSessionM10185hKqkFVOX;
        } else {
            defaultDrmSession.mo10132zyhKqkFVOX(null);
        }
        return this.f9764OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m10173zyhKqkFVO() {
        Oo it = AbstractC1801Cixm.m23598OXoBRSAaYbL(this.f9753RSAaYbLdHgwGP).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).mo10140oBRSAaY(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final DrmSession m10174lCixm(Looper looper, DrmSessionEventListener.EventDispatcher eventDispatcher, Format format, boolean z) {
        List listM10159EcrQTnpuWeUz;
        m10180LdHgwGPDjtfZsNJM(looper);
        DrmInitData drmInitData = format.f7278OXoBRSAaYbL;
        if (drmInitData == null) {
            return m10172RSAaY(MimeTypes.m7652puWeUzyhK(format.f7273zyhKq), z);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f9751sNJMlCixm == null) {
            listM10159EcrQTnpuWeUz = m10159EcrQTnpuWeUz((DrmInitData) Assertions.m8066oBRSAaY(drmInitData), this.f9744EcrQTnpuWeUzy, false);
            if (listM10159EcrQTnpuWeUz.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f9744EcrQTnpuWeUzy);
                Log.m8163RSAaYb("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (eventDispatcher != null) {
                    eventDispatcher.m10207DjtfZs(missingSchemeDataException);
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listM10159EcrQTnpuWeUz = null;
        }
        if (this.f9761jtfZsNJMlC) {
            for (DefaultDrmSession defaultDrmSession2 : this.f9754qkFVOXoB) {
                if (Util.m8380ixm(defaultDrmSession2.f9725zyhKqkFVOX, listM10159EcrQTnpuWeUz)) {
                    defaultDrmSession = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f9752DjtfZsNJMl;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.mo10132zyhKqkFVOX(eventDispatcher);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionM10185hKqkFVOX = m10185hKqkFVOX(listM10159EcrQTnpuWeUz, false, eventDispatcher, z);
        if (!this.f9761jtfZsNJMlC) {
            this.f9752DjtfZsNJMl = defaultDrmSessionM10185hKqkFVOX;
        }
        this.f9754qkFVOXoB.add(defaultDrmSessionM10185hKqkFVOX);
        return defaultDrmSessionM10185hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m10175ZsNJMlCixm(int i, byte[] bArr) {
        Assertions.m8065qkFVOXoBRSAaY(this.f9754qkFVOXoB.isEmpty());
        if (i == 1 || i == 3) {
            Assertions.m8066oBRSAaY(bArr);
        }
        this.f9762xm = i;
        this.f9751sNJMlCixm = bArr;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m10176sNJMlCixm(DrmInitData drmInitData) {
        if (this.f9751sNJMlCixm != null) {
            return true;
        }
        if (m10159EcrQTnpuWeUz(drmInitData, this.f9744EcrQTnpuWeUzy, true).isEmpty()) {
            if (drmInitData.f7200RSAaY != 1 || !drmInitData.m7377jtfZsNJMlC(0).m7381ixm(C.f7159EcrQTnpuWeUzy)) {
                return false;
            }
            Log.m8166puWeUzyhK("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f9744EcrQTnpuWeUzy);
        }
        String str = drmInitData.f7199VOXoBRSAa;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return Util.f8239zyhKqkFVOX >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m10177Cixm(boolean z) {
        if (z && this.f9755ixm == null) {
            Log.m8164lCixm("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.m8066oBRSAaY(this.f9755ixm)).getThread()) {
            Log.m8164lCixm("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f9755ixm.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo10178ixm() {
        m10177Cixm(true);
        int i = this.f9748EcrQTnpuWeU - 1;
        this.f9748EcrQTnpuWeU = i;
        if (i != 0) {
            return;
        }
        if (this.f9745DjtfZs != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f9754qkFVOXoB);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((DefaultDrmSession) arrayList.get(i2)).mo10140oBRSAaY(null);
            }
        }
        m10168lCixm();
        m10184jtfZsNJMlC();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo10179zyhKqkFVOX(Looper looper, PlayerId playerId) {
        m10171VOXoBRSAa(looper);
        this.f9760AaYbLdHgwGPDjtfZ = playerId;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m10180LdHgwGPDjtfZsNJM(Looper looper) {
        if (this.f9767hKqkFVOX == null) {
            this.f9767hKqkFVOX = new MediaDrmHandler(looper);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final DefaultDrmSession m10181AaYbLdHgwGPDjtfZ(List list, boolean z, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m8066oBRSAaY(this.f9765zyhKqkFVOX);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f9744EcrQTnpuWeUzy, this.f9765zyhKqkFVOX, this.f9749lCixm, this.f9758YbLdHgwGPDjtfZsN, list, this.f9762xm, this.f9757puWeUzyhK | z, z, this.f9751sNJMlCixm, this.f9766oBRSAaY, this.f9746RSAaYb, (Looper) Assertions.m8066oBRSAaY(this.f9755ixm), this.f9747fZsNJMl, (PlayerId) Assertions.m8066oBRSAaY(this.f9760AaYbLdHgwGPDjtfZ));
        defaultDrmSession.mo10132zyhKqkFVOX(eventDispatcher);
        if (this.f9745DjtfZs != -9223372036854775807L) {
            defaultDrmSession.mo10132zyhKqkFVOX(null);
        }
        return defaultDrmSession;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public DrmSessionManager.DrmSessionReference mo10182jtfZsNJMlC(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        Assertions.m8065qkFVOXoBRSAaY(this.f9748EcrQTnpuWeU > 0);
        Assertions.m8060lCixm(this.f9755ixm);
        PreacquiredSessionReference preacquiredSessionReference = new PreacquiredSessionReference(eventDispatcher);
        preacquiredSessionReference.m10195RSAaYb(format);
        return preacquiredSessionReference;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo10183oBRSAaY() {
        m10177Cixm(true);
        int i = this.f9748EcrQTnpuWeU;
        this.f9748EcrQTnpuWeU = i + 1;
        if (i != 0) {
            return;
        }
        if (this.f9765zyhKqkFVOX == null) {
            ExoMediaDrm exoMediaDrmMo10237zyhKqkFVOX = this.f9756ixm.mo10237zyhKqkFVOX(this.f9744EcrQTnpuWeUzy);
            this.f9765zyhKqkFVOX = exoMediaDrmMo10237zyhKqkFVOX;
            exoMediaDrmMo10237zyhKqkFVOX.mo10232YbLdHgwGPDjtfZsN(new MediaDrmEventListener());
        } else if (this.f9745DjtfZs != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.f9754qkFVOXoB.size(); i2++) {
                ((DefaultDrmSession) this.f9754qkFVOXoB.get(i2)).mo10132zyhKqkFVOX(null);
            }
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m10184jtfZsNJMlC() {
        if (this.f9765zyhKqkFVOX != null && this.f9748EcrQTnpuWeU == 0 && this.f9754qkFVOXoB.isEmpty() && this.f9759zyhKq.isEmpty()) {
            ((ExoMediaDrm) Assertions.m8066oBRSAaY(this.f9765zyhKqkFVOX)).mo10229ixm();
            this.f9765zyhKqkFVOX = null;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final DefaultDrmSession m10185hKqkFVOX(List list, boolean z, DrmSessionEventListener.EventDispatcher eventDispatcher, boolean z2) {
        DefaultDrmSession defaultDrmSessionM10181AaYbLdHgwGPDjtfZ = m10181AaYbLdHgwGPDjtfZ(list, z, eventDispatcher);
        if (m10163xm(defaultDrmSessionM10181AaYbLdHgwGPDjtfZ) && !this.f9753RSAaYbLdHgwGP.isEmpty()) {
            m10173zyhKqkFVO();
            m10170EcrQTnpuWeU(defaultDrmSessionM10181AaYbLdHgwGPDjtfZ, eventDispatcher);
            defaultDrmSessionM10181AaYbLdHgwGPDjtfZ = m10181AaYbLdHgwGPDjtfZ(list, z, eventDispatcher);
        }
        if (!m10163xm(defaultDrmSessionM10181AaYbLdHgwGPDjtfZ) || !z2 || this.f9759zyhKq.isEmpty()) {
            return defaultDrmSessionM10181AaYbLdHgwGPDjtfZ;
        }
        m10168lCixm();
        if (!this.f9753RSAaYbLdHgwGP.isEmpty()) {
            m10173zyhKqkFVO();
        }
        m10170EcrQTnpuWeU(defaultDrmSessionM10181AaYbLdHgwGPDjtfZ, eventDispatcher);
        return m10181AaYbLdHgwGPDjtfZ(list, z, eventDispatcher);
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap map, boolean z, int[] iArr, boolean z2, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        Assertions.m8066oBRSAaY(uuid);
        Assertions.m8057EcrQTnpuWeUzy(!C.f7159EcrQTnpuWeUzy.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f9744EcrQTnpuWeUzy = uuid;
        this.f9756ixm = provider;
        this.f9746RSAaYb = mediaDrmCallback;
        this.f9766oBRSAaY = map;
        this.f9761jtfZsNJMlC = z;
        this.f9763qkFVOXoBRSAaY = iArr;
        this.f9757puWeUzyhK = z2;
        this.f9747fZsNJMl = loadErrorHandlingPolicy;
        this.f9749lCixm = new ProvisioningManagerImpl();
        this.f9758YbLdHgwGPDjtfZsN = new ReferenceCountListenerImpl();
        this.f9762xm = 0;
        this.f9754qkFVOXoB = new ArrayList();
        this.f9759zyhKq = AbstractC0580ei.m20235puWeUzyhK();
        this.f9753RSAaYbLdHgwGP = AbstractC0580ei.m20235puWeUzyhK();
        this.f9745DjtfZs = j;
    }
}
