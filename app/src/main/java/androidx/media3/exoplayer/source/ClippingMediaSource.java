package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;
import com.applovin.sdk.AppLovinMediationProvider;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ClippingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean f10224xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean f10225OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ClippingTimeline f10226zyhKq;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final long f10227eUzyhK;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public long f10228x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final long f10229OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public IllegalClippingException f10230YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final Timeline.Window f10231sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean f10232YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final ArrayList f10233VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public long f10234Cixm;

    public static final class ClippingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean f10235lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final long f10236puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final long f10237jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final long f10238qkFVOXoBRSAaY;

        public ClippingTimeline(Timeline timeline, long j, long j2) throws IllegalClippingException {
            super(timeline);
            boolean z = false;
            if (timeline.mo7775lCixm() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window windowM7844zyhKq = timeline.m7844zyhKq(0, new Timeline.Window());
            long jMax = Math.max(0L, j);
            if (!windowM7844zyhKq.f7832YbLdHgwGPDjtfZsN && jMax != 0 && !windowM7844zyhKq.f7830puWeUzyhK) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? windowM7844zyhKq.f7828qkFVOXoB : Math.max(0L, j2);
            long j3 = windowM7844zyhKq.f7828qkFVOXoB;
            if (j3 != -9223372036854775807L) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f10237jtfZsNJMlC = jMax;
            this.f10238qkFVOXoBRSAaY = jMax2;
            this.f10236puWeUzyhK = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (windowM7844zyhKq.f7826lCixm && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
                z = true;
            }
            this.f10235lCixm = z;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            this.f10350oBRSAaY.mo7776RSAaYbLdHgwGP(0, window, 0L);
            long j2 = window.f7825EcrQTnpuWeU;
            long j3 = this.f10237jtfZsNJMlC;
            window.f7825EcrQTnpuWeU = j2 + j3;
            window.f7828qkFVOXoB = this.f10236puWeUzyhK;
            window.f7826lCixm = this.f10235lCixm;
            long j4 = window.f7822DjtfZs;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                window.f7822DjtfZs = jMax;
                long j5 = this.f10238qkFVOXoBRSAaY;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                window.f7822DjtfZs = jMax - this.f10237jtfZsNJMlC;
            }
            long jM8357npuWeUzy = Util.m8357npuWeUzy(this.f10237jtfZsNJMlC);
            long j6 = window.f7836oBRSAaY;
            if (j6 != -9223372036854775807L) {
                window.f7836oBRSAaY = j6 + jM8357npuWeUzy;
            }
            long j7 = window.f7834jtfZsNJMlC;
            if (j7 != -9223372036854775807L) {
                window.f7834jtfZsNJMlC = j7 + jM8357npuWeUzy;
            }
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            this.f10350oBRSAaY.mo7781qkFVOXoBRSAaY(0, period, z);
            long jM7853EcrQTnpuWeU = period.m7853EcrQTnpuWeU() - this.f10237jtfZsNJMlC;
            long j = this.f10236puWeUzyhK;
            return period.m7855lCixm(period.f7797zyhKqkFVOX, period.f7794EcrQTnpuWeUzy, 0, j != -9223372036854775807L ? j - jM7853EcrQTnpuWeU : -9223372036854775807L, jM7853EcrQTnpuWeU);
        }
    }

    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f10239hKqkFVOX;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + m10794zyhKqkFVOX(i));
            this.f10239hKqkFVOX = i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static String m10794zyhKqkFVOX(int i) {
            if (i == 0) {
                return "invalid period count";
            }
            if (i != 1) {
                return i != 2 ? AppLovinMediationProvider.UNKNOWN : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j, long j2, boolean z, boolean z2, boolean z3) {
        super((MediaSource) Assertions.m8066oBRSAaY(mediaSource));
        Assertions.m8063zyhKqkFVOX(j >= 0);
        this.f10227eUzyhK = j;
        this.f10229OXoBRSAa = j2;
        this.f10232YbLdHgw = z;
        this.f10225OXoBRS = z2;
        this.f10224xb13f1487 = z3;
        this.f10233VOXoBRSAaYb = new ArrayList();
        this.f10231sNJMlCixm = new Timeline.Window();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void mo10789OXoBRS() throws IllegalClippingException {
        IllegalClippingException illegalClippingException = this.f10230YbLdHgwGPDjtfZsN;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.mo10789OXoBRS();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        super.mo10742AaYbLdH();
        this.f10230YbLdHgwGPDjtfZsN = null;
        this.f10226zyhKq = null;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m10790JMlC(Timeline timeline) {
        long j;
        timeline.m7844zyhKq(0, this.f10231sNJMlCixm);
        long jM7876oBRSAaY = this.f10231sNJMlCixm.m7876oBRSAaY();
        long j2 = Long.MIN_VALUE;
        if (this.f10226zyhKq == null || this.f10233VOXoBRSAaYb.isEmpty() || this.f10225OXoBRS) {
            j = this.f10227eUzyhK;
            long j3 = this.f10229OXoBRSAa;
            if (this.f10224xb13f1487) {
                long jM7872ixm = this.f10231sNJMlCixm.m7872ixm();
                j += jM7872ixm;
                j3 += jM7872ixm;
            }
            this.f10234Cixm = jM7876oBRSAaY + j;
            this.f10228x6428a58a = this.f10229OXoBRSAa != Long.MIN_VALUE ? jM7876oBRSAaY + j3 : Long.MIN_VALUE;
            int size = this.f10233VOXoBRSAaYb.size();
            for (int i = 0; i < size; i++) {
                ((ClippingMediaPeriod) this.f10233VOXoBRSAaYb.get(i)).m10772lCixm(this.f10234Cixm, this.f10228x6428a58a);
            }
            j2 = j3;
        } else {
            j = this.f10234Cixm - jM7876oBRSAaY;
            if (this.f10229OXoBRSAa != Long.MIN_VALUE) {
                j2 = this.f10228x6428a58a - jM7876oBRSAaY;
            }
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j, j2);
            this.f10226zyhKq = clippingTimeline;
            m10739x30d4d93a(clippingTimeline);
        } catch (IllegalClippingException e) {
            this.f10230YbLdHgwGPDjtfZsN = e;
            for (int i2 = 0; i2 < this.f10233VOXoBRSAaYb.size(); i2++) {
                ((ClippingMediaPeriod) this.f10233VOXoBRSAaYb.get(i2)).m10773RSAaYbLdHgwGP(this.f10230YbLdHgwGPDjtfZsN);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.f10654Cixm.mo10791XoBRSAaYbLdHgw(mediaPeriodId, allocator, j), this.f10232YbLdHgw, this.f10234Cixm, this.f10228x6428a58a);
        this.f10233VOXoBRSAaYb.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void mo10792hKqkFVO(Timeline timeline) {
        if (this.f10230YbLdHgwGPDjtfZsN != null) {
            return;
        }
        m10790JMlC(timeline);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        Assertions.m8065qkFVOXoBRSAaY(this.f10233VOXoBRSAaYb.remove(mediaPeriod));
        this.f10654Cixm.mo10793tfZsNJMlCixm(((ClippingMediaPeriod) mediaPeriod).f10220hKqkFVOX);
        if (!this.f10233VOXoBRSAaYb.isEmpty() || this.f10225OXoBRS) {
            return;
        }
        m10790JMlC(((ClippingTimeline) Assertions.m8066oBRSAaY(this.f10226zyhKq)).f10350oBRSAaY);
    }
}
