package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> {

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final MediaItem f10254x6428a58a = new MediaItem.Builder().m7502fZsNJMl(Uri.EMPTY).m7506zyhKqkFVOX();

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Set f10255xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final Map f10256OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f10257zyhKq;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Set f10258XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Handler f10259eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final List f10260OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public Set f10261YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean f10262sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final List f10263Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final IdentityHashMap f10264YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean f10265VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ShuffleOrder f10266Cixm;

    public static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final Timeline[] f10267DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int[] f10268fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f10269lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final Object[] f10270qkFVOXoB;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f10271puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int[] f10272YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final HashMap f10273zyhKq;

        public ConcatenatedTimeline(Collection collection, ShuffleOrder shuffleOrder, boolean z) {
            super(z, shuffleOrder);
            int size = collection.size();
            this.f10268fZsNJMl = new int[size];
            this.f10272YbLdHgwGPDjtfZsN = new int[size];
            this.f10267DjtfZs = new Timeline[size];
            this.f10270qkFVOXoB = new Object[size];
            this.f10273zyhKq = new HashMap();
            Iterator it = collection.iterator();
            int iMo7774EcrQTnpuWeU = 0;
            int iMo7775lCixm = 0;
            int i = 0;
            while (it.hasNext()) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
                this.f10267DjtfZs[i] = mediaSourceHolder.f10279zyhKqkFVOX.m10922lCixm();
                this.f10272YbLdHgwGPDjtfZsN[i] = iMo7774EcrQTnpuWeU;
                this.f10268fZsNJMl[i] = iMo7775lCixm;
                iMo7774EcrQTnpuWeU += this.f10267DjtfZs[i].mo7774EcrQTnpuWeU();
                iMo7775lCixm += this.f10267DjtfZs[i].mo7775lCixm();
                Object[] objArr = this.f10270qkFVOXoB;
                Object obj = mediaSourceHolder.f10276EcrQTnpuWeUzy;
                objArr[i] = obj;
                this.f10273zyhKq.put(obj, Integer.valueOf(i));
                i++;
            }
            this.f10271puWeUzyhK = iMo7774EcrQTnpuWeU;
            this.f10269lCixm = iMo7775lCixm;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public int mo7774EcrQTnpuWeU() {
            return this.f10271puWeUzyhK;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo7775lCixm() {
            return this.f10269lCixm;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        public int mo8822VOXoBRSAa(int i) {
            return this.f10272YbLdHgwGPDjtfZsN[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public int mo8824lCixm(int i) {
            return Util.m8408qkFVOXoBRSAaY(this.f10272YbLdHgwGPDjtfZsN, i + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public int mo8825DjtfZsNJMl(Object obj) {
            Integer num = (Integer) this.f10273zyhKq.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public int mo8826ixm(int i) {
            return Util.m8408qkFVOXoBRSAaY(this.f10268fZsNJMl, i + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
        public int mo8827EcrQTnpuWeUz(int i) {
            return this.f10268fZsNJMl[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
        public Object mo8829AaYbLdHgwGPDjtfZ(int i) {
            return this.f10270qkFVOXoB[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
        public Timeline mo8830jtfZsNJMlC(int i) {
            return this.f10267DjtfZs[i];
        }
    }

    public static final class FakeMediaSource extends BaseMediaSource {
        private FakeMediaSource() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
        public void mo10789OXoBRS() {
        }

        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
        public void mo10742AaYbLdH() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
        public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
        public MediaItem mo10823OXoBRSAa() {
            return ConcatenatingMediaSource.f10254x6428a58a;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
        public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        }

        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
        public void mo10757jtfZsNJMl(TransferListener transferListener) {
        }
    }

    public static final class HandlerAndRunnable {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Runnable f10274EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f10275zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10832zyhKqkFVOX() {
            this.f10275zyhKqkFVOX.post(this.f10274EcrQTnpuWeUzy);
        }
    }

    public static final class MediaSourceHolder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f10277RSAaYb;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MaskingMediaSource f10279zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f10280jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f10281oBRSAaY;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f10278ixm = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Object f10276EcrQTnpuWeUzy = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.f10279zyhKqkFVOX = new MaskingMediaSource(mediaSource, z);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10833zyhKqkFVOX(int i, int i2) {
            this.f10277RSAaYb = i;
            this.f10281oBRSAaY = i2;
            this.f10280jtfZsNJMlC = false;
            this.f10278ixm.clear();
        }
    }

    public static final class MessageData<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Object f10282EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final HandlerAndRunnable f10283ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10284zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    private void m10809fZsNJMlCix() {
        Iterator it = this.f10255xb13f1487.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f10278ixm.isEmpty()) {
                m10800qkFVOXoB(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public static Object m10810JMlC(Object obj) {
        return AbstractConcatenatedTimeline.m8819sNJMlCixm(obj);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    private void m10811XoBRSAaYbLdH() {
        m10825qkFVOXoBRSAaY(null);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public static Object m10812qkFVOXoBRSAaY(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m8821hKqkFVOX(mediaSourceHolder.f10276EcrQTnpuWeUzy, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public boolean m10814fZsNJMl(Message message) {
        switch (message.what) {
            case 1:
                MessageData messageData = (MessageData) Util.m8338lCixm(message.obj);
                this.f10266Cixm = this.f10266Cixm.mo11121oBRSAaY(messageData.f10284zyhKqkFVOX, ((Collection) messageData.f10282EcrQTnpuWeUzy).size());
                m10829Cixm(messageData.f10284zyhKqkFVOX, (Collection) messageData.f10282EcrQTnpuWeUzy);
                m10825qkFVOXoBRSAaY(messageData.f10283ixm);
                return true;
            case 2:
                MessageData messageData2 = (MessageData) Util.m8338lCixm(message.obj);
                int i = messageData2.f10284zyhKqkFVOX;
                int iIntValue = ((Integer) messageData2.f10282EcrQTnpuWeUzy).intValue();
                if (i == 0 && iIntValue == this.f10266Cixm.getLength()) {
                    this.f10266Cixm = this.f10266Cixm.mo11120qkFVOXoBRSAaY();
                } else {
                    this.f10266Cixm = this.f10266Cixm.mo11118zyhKqkFVOX(i, iIntValue);
                }
                for (int i2 = iIntValue - 1; i2 >= i; i2--) {
                    m10828npuWeUzy(i2);
                }
                m10825qkFVOXoBRSAaY(messageData2.f10283ixm);
                return true;
            case 3:
                MessageData messageData3 = (MessageData) Util.m8338lCixm(message.obj);
                ShuffleOrder shuffleOrder = this.f10266Cixm;
                int i3 = messageData3.f10284zyhKqkFVOX;
                ShuffleOrder shuffleOrderMo11118zyhKqkFVOX = shuffleOrder.mo11118zyhKqkFVOX(i3, i3 + 1);
                this.f10266Cixm = shuffleOrderMo11118zyhKqkFVOX;
                this.f10266Cixm = shuffleOrderMo11118zyhKqkFVOX.mo11121oBRSAaY(((Integer) messageData3.f10282EcrQTnpuWeUzy).intValue(), 1);
                m10817kFVOXoB(messageData3.f10284zyhKqkFVOX, ((Integer) messageData3.f10282EcrQTnpuWeUzy).intValue());
                m10825qkFVOXoBRSAaY(messageData3.f10283ixm);
                return true;
            case 4:
                MessageData messageData4 = (MessageData) Util.m8338lCixm(message.obj);
                this.f10266Cixm = (ShuffleOrder) messageData4.f10282EcrQTnpuWeUzy;
                m10825qkFVOXoBRSAaY(messageData4.f10283ixm);
                return true;
            case 5:
                m10830();
                return true;
            case 6:
                m10821hKqkFVO((Set) Util.m8338lCixm(message.obj));
                return true;
            default:
                throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    private static Object m10815x9b5a29ab(Object obj) {
        return AbstractConcatenatedTimeline.m8820xm(obj);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo10735RSAaYbLdHg() {
        super.mo10735RSAaYbLdHg();
        this.f10255xb13f1487.clear();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo10803oBRSAaYbLdHgwGPD(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.f10281oBRSAaY;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public boolean mo10740xb13f1487() {
        return false;
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final void m10817kFVOXoB(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iMo7774EcrQTnpuWeU = ((MediaSourceHolder) this.f10260OXoBRSAa.get(iMin)).f10281oBRSAaY;
        List list = this.f10260OXoBRSAa;
        list.add(i2, (MediaSourceHolder) list.remove(i));
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10260OXoBRSAa.get(iMin);
            mediaSourceHolder.f10277RSAaYb = iMin;
            mediaSourceHolder.f10281oBRSAaY = iMo7774EcrQTnpuWeU;
            iMo7774EcrQTnpuWeU += mediaSourceHolder.f10279zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU();
            iMin++;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public synchronized void mo10742AaYbLdH() {
        try {
            super.mo10742AaYbLdH();
            this.f10260OXoBRSAa.clear();
            this.f10255xb13f1487.clear();
            this.f10256OXoBRS.clear();
            this.f10266Cixm = this.f10266Cixm.mo11120qkFVOXoBRSAaY();
            Handler handler = this.f10259eUzyhK;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f10259eUzyhK = null;
            }
            this.f10257zyhKq = false;
            this.f10261YbLdHgwGPDjtfZsN.clear();
            m10821hKqkFVO(this.f10258XoBRSAaYbLdHgw);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m10818puWeUzyh(int i, int i2, int i3) {
        while (i < this.f10260OXoBRSAa.size()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10260OXoBRSAa.get(i);
            mediaSourceHolder.f10277RSAaYb += i2;
            mediaSourceHolder.f10281oBRSAaY += i3;
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object objM10810JMlC = m10810JMlC(mediaPeriodId.f10408zyhKqkFVOX);
        MediaSource.MediaPeriodId mediaPeriodIdM10937zyhKqkFVOX = mediaPeriodId.m10937zyhKqkFVOX(m10815x9b5a29ab(mediaPeriodId.f10408zyhKqkFVOX));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10256OXoBRS.get(objM10810JMlC);
        if (mediaSourceHolder == null) {
            mediaSourceHolder = new MediaSourceHolder(new FakeMediaSource(), this.f10262sNJMlCixm);
            mediaSourceHolder.f10280jtfZsNJMlC = true;
            m10802Cixm(mediaSourceHolder, mediaSourceHolder.f10279zyhKqkFVOX);
        }
        m10826EcrQTnpuWeUzyhK(mediaSourceHolder);
        mediaSourceHolder.f10278ixm.add(mediaPeriodIdM10937zyhKqkFVOX);
        MaskingMediaPeriod maskingMediaPeriodMo10791XoBRSAaYbLdHgw = mediaSourceHolder.f10279zyhKqkFVOX.mo10791XoBRSAaYbLdHgw(mediaPeriodIdM10937zyhKqkFVOX, allocator, j);
        this.f10264YbLdHgw.put(maskingMediaPeriodMo10791XoBRSAaYbLdHgw, mediaSourceHolder);
        m10809fZsNJMlCix();
        return maskingMediaPeriodMo10791XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final Handler m10819tfZsNJ() {
        return (Handler) Assertions.m8066oBRSAaY(this.f10259eUzyhK);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public void mo10744kFVOXoBRSAaY() {
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo10797yhKqkFVOXoB(MediaSourceHolder mediaSourceHolder, MediaSource mediaSource, Timeline timeline) {
        m10824RSAaYbLdHgwGPDjt(mediaSourceHolder, timeline);
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final synchronized void m10821hKqkFVO(Set set) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((HandlerAndRunnable) it.next()).m10832zyhKqkFVOX();
            }
            this.f10258XoBRSAaYbLdHgw.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo10801sNJMlC(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < mediaSourceHolder.f10278ixm.size(); i++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f10278ixm.get(i)).f10406RSAaYb == mediaPeriodId.f10406RSAaYb) {
                return mediaPeriodId.m10937zyhKqkFVOX(m10812qkFVOXoBRSAaY(mediaSourceHolder, mediaPeriodId.f10408zyhKqkFVOX));
            }
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public MediaItem mo10823OXoBRSAa() {
        return f10254x6428a58a;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m10824RSAaYbLdHgwGPDjt(MediaSourceHolder mediaSourceHolder, Timeline timeline) {
        if (mediaSourceHolder.f10277RSAaYb + 1 < this.f10260OXoBRSAa.size()) {
            int iMo7774EcrQTnpuWeU = timeline.mo7774EcrQTnpuWeU() - (((MediaSourceHolder) this.f10260OXoBRSAa.get(mediaSourceHolder.f10277RSAaYb + 1)).f10281oBRSAaY - mediaSourceHolder.f10281oBRSAaY);
            if (iMo7774EcrQTnpuWeU != 0) {
                m10818puWeUzyh(mediaSourceHolder.f10277RSAaYb + 1, 0, iMo7774EcrQTnpuWeU);
            }
        }
        m10811XoBRSAaYbLdH();
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m10825qkFVOXoBRSAaY(HandlerAndRunnable handlerAndRunnable) {
        if (!this.f10257zyhKq) {
            m10819tfZsNJ().obtainMessage(5).sendToTarget();
            this.f10257zyhKq = true;
        }
        if (handlerAndRunnable != null) {
            this.f10261YbLdHgwGPDjtfZsN.add(handlerAndRunnable);
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m10826EcrQTnpuWeUzyhK(MediaSourceHolder mediaSourceHolder) {
        this.f10255xb13f1487.add(mediaSourceHolder);
        m10798fZsNJMlCixm(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final void m10827EcrQTnpuWeUzy(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f10280jtfZsNJMlC && mediaSourceHolder.f10278ixm.isEmpty()) {
            this.f10255xb13f1487.remove(mediaSourceHolder);
            m10796yhKqkFVOX(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m10828npuWeUzy(int i) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10260OXoBRSAa.remove(i);
        this.f10256OXoBRS.remove(mediaSourceHolder.f10276EcrQTnpuWeUzy);
        m10818puWeUzyh(i, -1, -mediaSourceHolder.f10279zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
        mediaSourceHolder.f10280jtfZsNJMlC = true;
        m10827EcrQTnpuWeUzy(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m10829Cixm(int i, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m10831HgwGPDjtfZsNJMl(i, (MediaSourceHolder) it.next());
            i++;
        }
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m10830() {
        this.f10257zyhKq = false;
        Set set = this.f10261YbLdHgwGPDjtfZsN;
        this.f10261YbLdHgwGPDjtfZsN = new HashSet();
        m10739x30d4d93a(new ConcatenatedTimeline(this.f10260OXoBRSAa, this.f10266Cixm, this.f10265VOXoBRSAaYb));
        m10819tfZsNJ().obtainMessage(6, set).sendToTarget();
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m10831HgwGPDjtfZsNJMl(int i, MediaSourceHolder mediaSourceHolder) {
        if (i > 0) {
            MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f10260OXoBRSAa.get(i - 1);
            mediaSourceHolder.m10833zyhKqkFVOX(i, mediaSourceHolder2.f10281oBRSAaY + mediaSourceHolder2.f10279zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
        } else {
            mediaSourceHolder.m10833zyhKqkFVOX(i, 0);
        }
        m10818puWeUzyh(i, 1, mediaSourceHolder.f10279zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
        this.f10260OXoBRSAa.add(i, mediaSourceHolder);
        this.f10256OXoBRS.put(mediaSourceHolder.f10276EcrQTnpuWeUzy, mediaSourceHolder);
        m10802Cixm(mediaSourceHolder, mediaSourceHolder.f10279zyhKqkFVOX);
        if (m10737EcrQTnpuW() && this.f10264YbLdHgw.isEmpty()) {
            this.f10255xb13f1487.add(mediaSourceHolder);
        } else {
            m10800qkFVOXoB(mediaSourceHolder);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public synchronized Timeline mo10754VOXoBRSAaYb() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new ConcatenatedTimeline(this.f10263Cixm, this.f10266Cixm.getLength() != this.f10263Cixm.size() ? this.f10266Cixm.mo11120qkFVOXoBRSAaY().mo11121oBRSAaY(0, this.f10263Cixm.size()) : this.f10266Cixm, this.f10265VOXoBRSAaYb);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f10264YbLdHgw.remove(mediaPeriod));
        mediaSourceHolder.f10279zyhKqkFVOX.mo10793tfZsNJMlCixm(mediaPeriod);
        mediaSourceHolder.f10278ixm.remove(((MaskingMediaPeriod) mediaPeriod).f10379hKqkFVOX);
        if (!this.f10264YbLdHgw.isEmpty()) {
            m10809fZsNJMlCix();
        }
        m10827EcrQTnpuWeUzy(mediaSourceHolder);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public synchronized void mo10757jtfZsNJMl(TransferListener transferListener) {
        try {
            super.mo10757jtfZsNJMl(transferListener);
            this.f10259eUzyhK = new Handler(new Handler.Callback() { // from class: com.dev47apps.obsdroidcam.ⱤÕᅢØᭆXⴵÞᝨöጹÒ㡬ä㑏oᾺBㆳíᴘü㪀ÎᮻÔᆥýᾫR㓹S㑢A㒀Ñ㷾aⱓêᜮã㳏æ㜯Y㡣Ð㥎bႺÓ㨊Lᆂd
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f22072hKqkFVOX.m10814fZsNJMl(message);
                }
            });
            if (this.f10263Cixm.isEmpty()) {
                m10830();
            } else {
                this.f10266Cixm = this.f10266Cixm.mo11121oBRSAaY(0, this.f10263Cixm.size());
                m10829Cixm(0, this.f10263Cixm);
                m10811XoBRSAaYbLdH();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
