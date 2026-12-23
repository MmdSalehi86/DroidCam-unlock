package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes.dex */
public interface VideoRendererEventListener {

    public static final class EventDispatcher {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final VideoRendererEventListener f11514EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f11515zyhKqkFVOX;

        public EventDispatcher(Handler handler, VideoRendererEventListener videoRendererEventListener) {
            this.f11515zyhKqkFVOX = videoRendererEventListener != null ? (Handler) Assertions.m8066oBRSAaY(handler) : null;
            this.f11514EcrQTnpuWeUzy = videoRendererEventListener;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static /* synthetic */ void m11943RSAaYb(EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
            eventDispatcher.getClass();
            decoderCounters.m8902ixm();
            ((VideoRendererEventListener) Util.m8338lCixm(eventDispatcher.f11514EcrQTnpuWeUzy)).mo8947zyhKq(decoderCounters);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m11952DjtfZs(final String str) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.mq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19562hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8950oBRSAaY(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m11953EcrQTnpuWeU(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.kq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19365hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8945qkFVOXoB(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m11954DjtfZsNJMl(final Exception exc) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.iq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19249hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8949OXoBRSAaYbL(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m11955RSAaYbLdHgwGP(final DecoderCounters decoderCounters) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.jq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19309hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8946YbLdHgwGPDjtfZsN(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m11956qkFVOXoB(final DecoderCounters decoderCounters) {
            decoderCounters.m8902ixm();
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.lq
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.m11943RSAaYb(this.f19501hKqkFVOX, decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void m11957ixm(final VideoSize videoSize) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.eq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f18956hKqkFVOX.f11514EcrQTnpuWeUzy)).onVideoSizeChanged(videoSize);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m11958YbLdHgwGPDjtfZsN(final String str, final long j, final long j2) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.dq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f18859hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8948jtfZsNJMlC(str, j, j2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m11959zyhKq(final int i, final long j) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.fq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19020hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8943lCixm(i, j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m11960OXoBRSAaYbL(final long j, final int i) {
            Handler handler = this.f11515zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.hq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19149hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8944lCixm(j, i);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m11961zyhKqkFVOX(final Object obj) {
            if (this.f11515zyhKqkFVOX != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f11515zyhKqkFVOX.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.gq
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((VideoRendererEventListener) Util.m8338lCixm(this.f19082hKqkFVOX.f11514EcrQTnpuWeUzy)).mo8942DjtfZs(obj, jElapsedRealtime);
                    }
                });
            }
        }
    }

    void onVideoSizeChanged(VideoSize videoSize);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    void mo8942DjtfZs(Object obj, long j);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    void mo8943lCixm(int i, long j);

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    void mo8944lCixm(long j, int i);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    void mo8945qkFVOXoB(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    void mo8946YbLdHgwGPDjtfZsN(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    void mo8947zyhKq(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    void mo8948jtfZsNJMlC(String str, long j, long j2);

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    void mo8949OXoBRSAaYbL(Exception exc);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    void mo8950oBRSAaY(String str);
}
