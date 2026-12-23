package androidx.media3.exoplayer.source;

import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;

/* JADX INFO: loaded from: classes.dex */
public final class MaskingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public MaskingMediaPeriod f10380xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public MaskingTimeline f10381OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f10382zyhKq;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean f10383eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Timeline.Window f10384OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f10385sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Timeline.Period f10386YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f10387VOXoBRSAaYb;

    public static final class MaskingTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static final Object f10388puWeUzyhK = new Object();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Object f10389jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Object f10390qkFVOXoBRSAaY;

        public MaskingTimeline(Timeline timeline, Object obj, Object obj2) {
            super(timeline);
            this.f10389jtfZsNJMlC = obj;
            this.f10390qkFVOXoBRSAaY = obj2;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public static MaskingTimeline m10928lCixm(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.f7818zyhKqkFVOX, f10388puWeUzyhK);
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public static MaskingTimeline m10930xm(Timeline timeline, Object obj, Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo7772EcrQTnpuWeUzy(Object obj) {
            Object obj2;
            Timeline timeline = this.f10350oBRSAaY;
            if (f10388puWeUzyhK.equals(obj) && (obj2 = this.f10390qkFVOXoBRSAaY) != null) {
                obj = obj2;
            }
            return timeline.mo7772EcrQTnpuWeUzy(obj);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            this.f10350oBRSAaY.mo7776RSAaYbLdHgwGP(i, window, j);
            if (Util.m8380ixm(window.f7831zyhKqkFVOX, this.f10389jtfZsNJMlC)) {
                window.f7831zyhKqkFVOX = Timeline.Window.f7818zyhKqkFVOX;
            }
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public Object mo7777qkFVOXoB(int i) {
            Object objMo7777qkFVOXoB = this.f10350oBRSAaY.mo7777qkFVOXoB(i);
            return Util.m8380ixm(objMo7777qkFVOXoB, this.f10390qkFVOXoBRSAaY) ? f10388puWeUzyhK : objMo7777qkFVOXoB;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public MaskingTimeline m10931ixm(Timeline timeline) {
            return new MaskingTimeline(timeline, this.f10389jtfZsNJMlC, this.f10390qkFVOXoBRSAaY);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            this.f10350oBRSAaY.mo7781qkFVOXoBRSAaY(i, period, z);
            if (Util.m8380ixm(period.f7794EcrQTnpuWeUzy, this.f10390qkFVOXoBRSAaY) && z) {
                period.f7794EcrQTnpuWeUzy = f10388puWeUzyhK;
            }
            return period;
        }
    }

    public static final class PlaceholderTimeline extends Timeline {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final MediaItem f10391oBRSAaY;

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.f10391oBRSAaY = mediaItem;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo7772EcrQTnpuWeUzy(Object obj) {
            return obj == MaskingTimeline.f10388puWeUzyhK ? 0 : -1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public int mo7774EcrQTnpuWeU() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo7775lCixm() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            window.m7875qkFVOXoBRSAaY(Timeline.Window.f7818zyhKqkFVOX, this.f10391oBRSAaY, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            window.f7832YbLdHgwGPDjtfZsN = true;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public Object mo7777qkFVOXoB(int i) {
            return MaskingTimeline.f10388puWeUzyhK;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            period.m7865xm(z ? 0 : null, z ? MaskingTimeline.f10388puWeUzyhK : null, 0, -9223372036854775807L, 0L, AdPlaybackState.f7111qkFVOXoBRSAaY, true);
            return period;
        }
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z) {
        super(mediaSource);
        this.f10383eUzyhK = z && mediaSource.mo10740xb13f1487();
        this.f10384OXoBRSAa = new Timeline.Window();
        this.f10386YbLdHgw = new Timeline.Period();
        Timeline timelineMo10754VOXoBRSAaYb = mediaSource.mo10754VOXoBRSAaYb();
        if (timelineMo10754VOXoBRSAaYb == null) {
            this.f10381OXoBRS = MaskingTimeline.m10928lCixm(mediaSource.mo10823OXoBRSAa());
        } else {
            this.f10381OXoBRS = MaskingTimeline.m10930xm(timelineMo10754VOXoBRSAaYb, null, null);
            this.f10382zyhKq = true;
        }
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public Timeline m10922lCixm() {
        return this.f10381OXoBRS;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() {
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        this.f10385sNJMlCixm = false;
        this.f10387VOXoBRSAaYb = false;
        super.mo10742AaYbLdH();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MaskingMediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
        maskingMediaPeriod.m10914sNJMlCixm(this.f10654Cixm);
        if (this.f10385sNJMlCixm) {
            maskingMediaPeriod.m10917puWeUzyhK(mediaPeriodId.m10937zyhKqkFVOX(m10924tfZsNJ(mediaPeriodId.f10408zyhKqkFVOX)));
            return maskingMediaPeriod;
        }
        this.f10380xb13f1487 = maskingMediaPeriod;
        if (!this.f10387VOXoBRSAaYb) {
            this.f10387VOXoBRSAaYb = true;
            m11164x9b5a29ab();
        }
        return maskingMediaPeriod;
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final Object m10924tfZsNJ(Object obj) {
        return (this.f10381OXoBRS.f10390qkFVOXoBRSAaY == null || !obj.equals(MaskingTimeline.f10388puWeUzyhK)) ? obj : this.f10381OXoBRS.f10390qkFVOXoBRSAaY;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo10792hKqkFVO(Timeline timeline) {
        long j;
        MediaSource.MediaPeriodId mediaPeriodIdM10937zyhKqkFVOX;
        if (this.f10385sNJMlCixm) {
            this.f10381OXoBRS = this.f10381OXoBRS.m10931ixm(timeline);
            MaskingMediaPeriod maskingMediaPeriod = this.f10380xb13f1487;
            if (maskingMediaPeriod != null) {
                m10927fZsNJMl(maskingMediaPeriod.m10912lCixm());
            }
        } else {
            if (!timeline.m7847zyhKqkFVOX()) {
                timeline.m7844zyhKq(0, this.f10384OXoBRSAa);
                long jM7872ixm = this.f10384OXoBRSAa.m7872ixm();
                Object obj = this.f10384OXoBRSAa.f7831zyhKqkFVOX;
                MaskingMediaPeriod maskingMediaPeriod2 = this.f10380xb13f1487;
                if (maskingMediaPeriod2 != null) {
                    long jM10911fZsNJMl = maskingMediaPeriod2.m10911fZsNJMl();
                    this.f10381OXoBRS.mo7779puWeUzyhK(this.f10380xb13f1487.f10379hKqkFVOX.f10408zyhKqkFVOX, this.f10386YbLdHgw);
                    long jM7853EcrQTnpuWeU = this.f10386YbLdHgw.m7853EcrQTnpuWeU() + jM10911fZsNJMl;
                    if (jM7853EcrQTnpuWeU != this.f10381OXoBRS.m7844zyhKq(0, this.f10384OXoBRSAa).m7872ixm()) {
                        j = jM7853EcrQTnpuWeU;
                    } else {
                        j = jM7872ixm;
                    }
                } else {
                    j = jM7872ixm;
                }
                Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(this.f10384OXoBRSAa, this.f10386YbLdHgw, 0, j);
                Object obj2 = pairM7842fZsNJMl.first;
                long jLongValue = ((Long) pairM7842fZsNJMl.second).longValue();
                this.f10381OXoBRS = this.f10382zyhKq ? this.f10381OXoBRS.m10931ixm(timeline) : MaskingTimeline.m10930xm(timeline, obj, obj2);
                MaskingMediaPeriod maskingMediaPeriod3 = this.f10380xb13f1487;
                if (maskingMediaPeriod3 != null && m10927fZsNJMl(jLongValue)) {
                    MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod3.f10379hKqkFVOX;
                    mediaPeriodIdM10937zyhKqkFVOX = mediaPeriodId.m10937zyhKqkFVOX(m10924tfZsNJ(mediaPeriodId.f10408zyhKqkFVOX));
                }
                this.f10382zyhKq = true;
                this.f10385sNJMlCixm = true;
                m10739x30d4d93a(this.f10381OXoBRS);
                if (mediaPeriodIdM10937zyhKqkFVOX != null) {
                    ((MaskingMediaPeriod) Assertions.m8066oBRSAaY(this.f10380xb13f1487)).m10917puWeUzyhK(mediaPeriodIdM10937zyhKqkFVOX);
                }
            }
            this.f10381OXoBRS = this.f10382zyhKq ? this.f10381OXoBRS.m10931ixm(timeline) : MaskingTimeline.m10930xm(timeline, Timeline.Window.f7818zyhKqkFVOX, MaskingTimeline.f10388puWeUzyhK);
        }
        mediaPeriodIdM10937zyhKqkFVOX = null;
        this.f10382zyhKq = true;
        this.f10385sNJMlCixm = true;
        m10739x30d4d93a(this.f10381OXoBRS);
        if (mediaPeriodIdM10937zyhKqkFVOX != null) {
            ((MaskingMediaPeriod) Assertions.m8066oBRSAaY(this.f10380xb13f1487)).m10917puWeUzyhK(mediaPeriodIdM10937zyhKqkFVOX);
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void mo10925zyhKq() {
        if (this.f10383eUzyhK) {
            return;
        }
        this.f10387VOXoBRSAaYb = true;
        m11164x9b5a29ab();
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final Object m10926qkFVOXoBRSAaY(Object obj) {
        return (this.f10381OXoBRS.f10390qkFVOXoBRSAaY == null || !this.f10381OXoBRS.f10390qkFVOXoBRSAaY.equals(obj)) ? obj : MaskingTimeline.f10388puWeUzyhK;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public MediaSource.MediaPeriodId mo10910bLdHgwGPDjtfZs(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.m10937zyhKqkFVOX(m10926qkFVOXoBRSAaY(mediaPeriodId.f10408zyhKqkFVOX));
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        ((MaskingMediaPeriod) mediaPeriod).m10919xm();
        if (mediaPeriod == this.f10380xb13f1487) {
            this.f10380xb13f1487 = null;
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final boolean m10927fZsNJMl(long j) {
        MaskingMediaPeriod maskingMediaPeriod = this.f10380xb13f1487;
        int iMo7772EcrQTnpuWeUzy = this.f10381OXoBRS.mo7772EcrQTnpuWeUzy(maskingMediaPeriod.f10379hKqkFVOX.f10408zyhKqkFVOX);
        if (iMo7772EcrQTnpuWeUzy == -1) {
            return false;
        }
        long j2 = this.f10381OXoBRS.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, this.f10386YbLdHgw).f7795RSAaYb;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        maskingMediaPeriod.m10913lCixm(j);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo10758hKqkFVOX(MediaItem mediaItem) {
        if (this.f10382zyhKq) {
            this.f10381OXoBRS = this.f10381OXoBRS.m10931ixm(new TimelineWithUpdatedMediaItem(this.f10381OXoBRS.f10350oBRSAaY, mediaItem));
        } else {
            this.f10381OXoBRS = MaskingTimeline.m10928lCixm(mediaItem);
        }
        this.f10654Cixm.mo10758hKqkFVOX(mediaItem);
    }
}
