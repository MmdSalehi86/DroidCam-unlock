package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class LoopingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int f10364eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Map f10365OXoBRSAa;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Map f10366YbLdHgw;

    public static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public int mo7773DjtfZs(int i, int i2, boolean z) {
            int iMo7773DjtfZs = this.f10350oBRSAaY.mo7773DjtfZs(i, i2, z);
            return iMo7773DjtfZs == -1 ? mo7778ixm(z) : iMo7773DjtfZs;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo7782oBRSAaY(int i, int i2, boolean z) {
            int iMo7782oBRSAaY = this.f10350oBRSAaY.mo7782oBRSAaY(i, i2, z);
            return iMo7782oBRSAaY == -1 ? mo7780zyhKqkFVOX(z) : iMo7782oBRSAaY;
        }
    }

    public static final class LoopingTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f10367fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f10368lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Timeline f10369puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int f10370YbLdHgwGPDjtfZsN;

        public LoopingTimeline(Timeline timeline, int i) {
            super(false, new ShuffleOrder.UnshuffledShuffleOrder(i));
            this.f10369puWeUzyhK = timeline;
            int iMo7775lCixm = timeline.mo7775lCixm();
            this.f10368lCixm = iMo7775lCixm;
            this.f10367fZsNJMl = timeline.mo7774EcrQTnpuWeU();
            this.f10370YbLdHgwGPDjtfZsN = i;
            if (iMo7775lCixm > 0) {
                Assertions.m8062puWeUzyhK(i <= Integer.MAX_VALUE / iMo7775lCixm, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public int mo7774EcrQTnpuWeU() {
            return this.f10367fZsNJMl * this.f10370YbLdHgwGPDjtfZsN;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo7775lCixm() {
            return this.f10368lCixm * this.f10370YbLdHgwGPDjtfZsN;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        public int mo8822VOXoBRSAa(int i) {
            return i * this.f10367fZsNJMl;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public int mo8824lCixm(int i) {
            return i / this.f10367fZsNJMl;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public int mo8825DjtfZsNJMl(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public int mo8826ixm(int i) {
            return i / this.f10368lCixm;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
        public int mo8827EcrQTnpuWeUz(int i) {
            return i * this.f10368lCixm;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
        public Object mo8829AaYbLdHgwGPDjtfZ(int i) {
            return Integer.valueOf(i);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
        public Timeline mo8830jtfZsNJMlC(int i) {
            return this.f10369puWeUzyhK;
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public boolean mo10740xb13f1487() {
        return false;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (this.f10364eUzyhK == Integer.MAX_VALUE) {
            return this.f10654Cixm.mo10791XoBRSAaYbLdHgw(mediaPeriodId, allocator, j);
        }
        MediaSource.MediaPeriodId mediaPeriodIdM10937zyhKqkFVOX = mediaPeriodId.m10937zyhKqkFVOX(AbstractConcatenatedTimeline.m8820xm(mediaPeriodId.f10408zyhKqkFVOX));
        this.f10365OXoBRSAa.put(mediaPeriodIdM10937zyhKqkFVOX, mediaPeriodId);
        MediaPeriod mediaPeriodMo10791XoBRSAaYbLdHgw = this.f10654Cixm.mo10791XoBRSAaYbLdHgw(mediaPeriodIdM10937zyhKqkFVOX, allocator, j);
        this.f10366YbLdHgw.put(mediaPeriodMo10791XoBRSAaYbLdHgw, mediaPeriodIdM10937zyhKqkFVOX);
        return mediaPeriodMo10791XoBRSAaYbLdHgw;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo10792hKqkFVO(Timeline timeline) {
        m10739x30d4d93a(this.f10364eUzyhK != Integer.MAX_VALUE ? new LoopingTimeline(timeline, this.f10364eUzyhK) : new InfinitelyLoopingTimeline(timeline));
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public MediaSource.MediaPeriodId mo10910bLdHgwGPDjtfZs(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f10364eUzyhK != Integer.MAX_VALUE ? (MediaSource.MediaPeriodId) this.f10365OXoBRSAa.get(mediaPeriodId) : mediaPeriodId;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public Timeline mo10754VOXoBRSAaYb() {
        MaskingMediaSource maskingMediaSource = (MaskingMediaSource) this.f10654Cixm;
        return this.f10364eUzyhK != Integer.MAX_VALUE ? new LoopingTimeline(maskingMediaSource.m10922lCixm(), this.f10364eUzyhK) : new InfinitelyLoopingTimeline(maskingMediaSource.m10922lCixm());
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        this.f10654Cixm.mo10793tfZsNJMlCixm(mediaPeriod);
        MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) this.f10366YbLdHgw.remove(mediaPeriod);
        if (mediaPeriodId != null) {
            this.f10365OXoBRSAa.remove(mediaPeriodId);
        }
    }
}
