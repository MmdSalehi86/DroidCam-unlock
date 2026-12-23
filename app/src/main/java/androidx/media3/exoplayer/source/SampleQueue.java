package androidx.media3.exoplayer.source;

import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import com.dev47apps.obsdroidcam.Um;

/* JADX INFO: loaded from: classes.dex */
public class SampleQueue implements TrackOutput {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f10536lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final DrmSessionManager f10537RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f10539EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Format f10541VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Format f10542RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f10543zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f10545ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f10546sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f10547DjtfZsNJMl;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f10552EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public DrmSession f10553puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SampleDataQueue f10554zyhKqkFVOX;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f10556LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public UpstreamFormatChangedListener f10559jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Format f10561qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f10562OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f10563zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f10564oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SampleExtrasHolder f10534EcrQTnpuWeUzy = new SampleExtrasHolder();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f10540lCixm = 1000;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long[] f10538fZsNJMl = new long[1000];

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long[] f10555YbLdHgwGPDjtfZsN = new long[1000];

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long[] f10557zyhKq = new long[1000];

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int[] f10549qkFVOXoB = new int[1000];

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int[] f10535DjtfZs = new int[1000];

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public TrackOutput.CryptoData[] f10548RSAaYbLdHgwGP = new TrackOutput.CryptoData[1000];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SpannedData f10551ixm = new SpannedData(new Consumer() { // from class: androidx.media3.exoplayer.source.㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N
        @Override // androidx.media3.common.util.Consumer
        public final void accept(Object obj) {
            ((SampleQueue.SharedSampleMetadata) obj).f10570EcrQTnpuWeUzy.mo10196ixm();
        }
    });

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f10550ixm = Long.MIN_VALUE;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f10544lCixm = Long.MIN_VALUE;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long f10560xm = Long.MIN_VALUE;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f10566hKqkFVOX = true;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f10558AaYbLdHgwGPDjtfZ = true;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f10565jtfZsNJMlC = true;

    public static final class SampleExtrasHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f10567EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public TrackOutput.CryptoData f10568ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f10569zyhKqkFVOX;
    }

    public static final class SharedSampleMetadata {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final DrmSessionManager.DrmSessionReference f10570EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Format f10571zyhKqkFVOX;

        public SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.f10571zyhKqkFVOX = format;
            this.f10570EcrQTnpuWeUzy = drmSessionReference;
        }
    }

    public interface UpstreamFormatChangedListener {
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        void mo11001fZsNJMl(Format format);
    }

    public SampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.f10537RSAaYb = drmSessionManager;
        this.f10564oBRSAaY = eventDispatcher;
        this.f10554zyhKqkFVOX = new SampleDataQueue(allocator);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static SampleQueue m11065YbLdHgwGPDjtfZsN(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return new SampleQueue(allocator, (DrmSessionManager) Assertions.m8066oBRSAaY(drmSessionManager), (DrmSessionEventListener.EventDispatcher) Assertions.m8066oBRSAaY(eventDispatcher));
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public /* synthetic */ int mo11067EcrQTnpuWeUzy(DataReader dataReader, int i, boolean z) {
        return Um.m19084zyhKqkFVOX(this, dataReader, i, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized long m11068DjtfZs(long j, boolean z, boolean z2) throws Throwable {
        Throwable th;
        try {
            try {
                int i = this.f10539EcrQTnpuWeU;
                if (i != 0) {
                    long[] jArr = this.f10557zyhKq;
                    int i2 = this.f10562OXoBRSAaYbL;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.f10547DjtfZsNJMl;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iM11094ixm = m11094ixm(i2, i, j, z);
                        if (iM11094ixm == -1) {
                            return -1L;
                        }
                        return m11103zyhKq(iM11094ixm);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m11069lCixm() {
        this.f10552EcrQTnpuWeUz = true;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public /* synthetic */ void mo11070RSAaYb(ParsableByteArray parsableByteArray, int i) {
        Um.m19083EcrQTnpuWeUzy(this, parsableByteArray, i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m11071fZsNJMl(long j) {
        int i = this.f10539EcrQTnpuWeU;
        int iM11078VOXoBRSAa = m11078VOXoBRSAa(i - 1);
        while (i > this.f10547DjtfZsNJMl && this.f10557zyhKq[iM11078VOXoBRSAa] >= j) {
            i--;
            iM11078VOXoBRSAa--;
            if (iM11078VOXoBRSAa == -1) {
                iM11078VOXoBRSAa = this.f10540lCixm - 1;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m11072xb13f1487() {
        m11076zyhKq(true);
        m11109VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m11073EcrQTnpuWeU() {
        this.f10554zyhKqkFVOX.m11048EcrQTnpuWeUzy(m11091qkFVOXoB());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int m11074OXoBRS(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i, boolean z) {
        int iM11088OXoBRSAa = m11088OXoBRSAa(formatHolder, decoderInputBuffer, (i & 2) != 0, z, this.f10534EcrQTnpuWeUzy);
        if (iM11088OXoBRSAa == -4 && !decoderInputBuffer.m8776EcrQTnpuWeU()) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z2) {
                    this.f10554zyhKqkFVOX.m11056jtfZsNJMlC(decoderInputBuffer, this.f10534EcrQTnpuWeUzy);
                } else {
                    this.f10554zyhKqkFVOX.m11051qkFVOXoB(decoderInputBuffer, this.f10534EcrQTnpuWeUzy);
                }
            }
            if (!z2) {
                this.f10547DjtfZsNJMl++;
            }
        }
        return iM11088OXoBRSAa;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized void m11075lCixm(long j, int i, long j2, int i2, TrackOutput.CryptoData cryptoData) {
        try {
            int i3 = this.f10539EcrQTnpuWeU;
            if (i3 > 0) {
                int iM11078VOXoBRSAa = m11078VOXoBRSAa(i3 - 1);
                Assertions.m8063zyhKqkFVOX(this.f10555YbLdHgwGPDjtfZsN[iM11078VOXoBRSAa] + ((long) this.f10535DjtfZs[iM11078VOXoBRSAa]) <= j2);
            }
            this.f10546sNJMlCixm = (536870912 & i) != 0;
            this.f10560xm = Math.max(this.f10560xm, j);
            int iM11078VOXoBRSAa2 = m11078VOXoBRSAa(this.f10539EcrQTnpuWeU);
            this.f10557zyhKq[iM11078VOXoBRSAa2] = j;
            this.f10555YbLdHgwGPDjtfZsN[iM11078VOXoBRSAa2] = j2;
            this.f10535DjtfZs[iM11078VOXoBRSAa2] = i2;
            this.f10549qkFVOXoB[iM11078VOXoBRSAa2] = i;
            this.f10548RSAaYbLdHgwGP[iM11078VOXoBRSAa2] = cryptoData;
            this.f10538fZsNJMl[iM11078VOXoBRSAa2] = this.f10556LdHgwGPDjtfZsNJM;
            if (this.f10551ixm.m11146puWeUzyhK() || !((SharedSampleMetadata) this.f10551ixm.m11148qkFVOXoBRSAaY()).f10571zyhKqkFVOX.equals(this.f10542RSAaY)) {
                Format format = (Format) Assertions.m8066oBRSAaY(this.f10542RSAaY);
                DrmSessionManager drmSessionManager = this.f10537RSAaYb;
                this.f10551ixm.m11143EcrQTnpuWeUzy(m11111jtfZsNJMlC(), new SharedSampleMetadata(format, drmSessionManager != null ? drmSessionManager.mo10182jtfZsNJMlC(this.f10564oBRSAaY, format) : DrmSessionManager.DrmSessionReference.f9799zyhKqkFVOX));
            }
            int i4 = this.f10539EcrQTnpuWeU + 1;
            this.f10539EcrQTnpuWeU = i4;
            int i5 = this.f10540lCixm;
            if (i4 == i5) {
                int i6 = i5 + 1000;
                long[] jArr = new long[i6];
                long[] jArr2 = new long[i6];
                long[] jArr3 = new long[i6];
                int[] iArr = new int[i6];
                int[] iArr2 = new int[i6];
                TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i6];
                int i7 = this.f10562OXoBRSAaYbL;
                int i8 = i5 - i7;
                System.arraycopy(this.f10555YbLdHgwGPDjtfZsN, i7, jArr2, 0, i8);
                System.arraycopy(this.f10557zyhKq, this.f10562OXoBRSAaYbL, jArr3, 0, i8);
                System.arraycopy(this.f10549qkFVOXoB, this.f10562OXoBRSAaYbL, iArr, 0, i8);
                System.arraycopy(this.f10535DjtfZs, this.f10562OXoBRSAaYbL, iArr2, 0, i8);
                System.arraycopy(this.f10548RSAaYbLdHgwGP, this.f10562OXoBRSAaYbL, cryptoDataArr, 0, i8);
                System.arraycopy(this.f10538fZsNJMl, this.f10562OXoBRSAaYbL, jArr, 0, i8);
                int i9 = this.f10562OXoBRSAaYbL;
                System.arraycopy(this.f10555YbLdHgwGPDjtfZsN, 0, jArr2, i8, i9);
                System.arraycopy(this.f10557zyhKq, 0, jArr3, i8, i9);
                System.arraycopy(this.f10549qkFVOXoB, 0, iArr, i8, i9);
                System.arraycopy(this.f10535DjtfZs, 0, iArr2, i8, i9);
                System.arraycopy(this.f10548RSAaYbLdHgwGP, 0, cryptoDataArr, i8, i9);
                System.arraycopy(this.f10538fZsNJMl, 0, jArr, i8, i9);
                this.f10555YbLdHgwGPDjtfZsN = jArr2;
                this.f10557zyhKq = jArr3;
                this.f10549qkFVOXoB = iArr;
                this.f10535DjtfZs = iArr2;
                this.f10548RSAaYbLdHgwGP = cryptoDataArr;
                this.f10538fZsNJMl = jArr;
                this.f10562OXoBRSAaYbL = 0;
                this.f10540lCixm = i6;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m11076zyhKq(boolean z) {
        this.f10554zyhKqkFVOX.m11055zyhKq();
        this.f10539EcrQTnpuWeU = 0;
        this.f10563zyhKqkFVOX = 0;
        this.f10562OXoBRSAaYbL = 0;
        this.f10547DjtfZsNJMl = 0;
        this.f10558AaYbLdHgwGPDjtfZ = true;
        this.f10550ixm = Long.MIN_VALUE;
        this.f10544lCixm = Long.MIN_VALUE;
        this.f10560xm = Long.MIN_VALUE;
        this.f10546sNJMlCixm = false;
        this.f10551ixm.m11145ixm();
        if (z) {
            this.f10541VOXoBRSAa = null;
            this.f10542RSAaY = null;
            this.f10566hKqkFVOX = true;
            this.f10565jtfZsNJMlC = true;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public synchronized boolean m11077EcrQTnpuWeU(boolean z) {
        Format format;
        boolean z2 = true;
        if (m11082zyhKqkFVO()) {
            if (((SharedSampleMetadata) this.f10551ixm.m11147jtfZsNJMlC(m11096EcrQTnpuWeUz())).f10571zyhKqkFVOX != this.f10561qkFVOXoBRSAaY) {
                return true;
            }
            return m11093Cixm(m11078VOXoBRSAa(this.f10547DjtfZsNJMl));
        }
        if (!z && !this.f10546sNJMlCixm && ((format = this.f10542RSAaY) == null || format == this.f10561qkFVOXoBRSAaY)) {
            z2 = false;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int m11078VOXoBRSAa(int i) {
        int i2 = this.f10562OXoBRSAaYbL + i;
        int i3 = this.f10540lCixm;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final synchronized boolean m11079LdHgwGPDjtfZ(Format format) {
        try {
            this.f10566hKqkFVOX = false;
            if (Util.m8380ixm(format, this.f10542RSAaY)) {
                return false;
            }
            if (this.f10551ixm.m11146puWeUzyhK() || !((SharedSampleMetadata) this.f10551ixm.m11148qkFVOXoBRSAaY()).f10571zyhKqkFVOX.equals(format)) {
                this.f10542RSAaY = format;
            } else {
                this.f10542RSAaY = ((SharedSampleMetadata) this.f10551ixm.m11148qkFVOXoBRSAaY()).f10571zyhKqkFVOX;
            }
            boolean z = this.f10565jtfZsNJMlC;
            Format format2 = this.f10542RSAaY;
            this.f10565jtfZsNJMlC = z & MimeTypes.m7653zyhKqkFVOX(format2.f7273zyhKq, format2.f7249fZsNJMl);
            this.f10543zyhKqkFVO = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final synchronized int m11080RSAaY(long j, boolean z) throws Throwable {
        Throwable th;
        try {
            try {
                int iM11078VOXoBRSAa = m11078VOXoBRSAa(this.f10547DjtfZsNJMl);
                if (!m11082zyhKqkFVO() || j < this.f10557zyhKq[iM11078VOXoBRSAa]) {
                    return 0;
                }
                if (j <= this.f10560xm || !z) {
                    int iM11094ixm = m11094ixm(iM11078VOXoBRSAa, this.f10539EcrQTnpuWeU - this.f10547DjtfZsNJMl, j, true);
                    if (iM11094ixm == -1) {
                        return 0;
                    }
                    return iM11094ixm;
                }
                try {
                    return this.f10539EcrQTnpuWeU - this.f10547DjtfZsNJMl;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m11081XoBRSAaYbLdHgw() throws DrmSession.DrmSessionException {
        DrmSession drmSession = this.f10553puWeUzyhK;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.m8066oBRSAaY(this.f10553puWeUzyhK.getError()));
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m11082zyhKqkFVO() {
        return this.f10547DjtfZsNJMl != this.f10539EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public Format mo9273lCixm(Format format) {
        return (this.f10536lCixm == 0 || format.f7261DjtfZsNJMl == Long.MAX_VALUE) ? format : format.m7402zyhKqkFVOX().m7443fZsNJMlCixm(format.f7261DjtfZsNJMl + this.f10536lCixm).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m11083eUzyhK(Format format, FormatHolder formatHolder) {
        Format format2 = this.f10561qkFVOXoBRSAaY;
        boolean z = format2 == null;
        DrmInitData drmInitData = format2 == null ? null : format2.f7278OXoBRSAaYbL;
        this.f10561qkFVOXoBRSAaY = format;
        DrmInitData drmInitData2 = format.f7278OXoBRSAaYbL;
        DrmSessionManager drmSessionManager = this.f10537RSAaYb;
        formatHolder.f9013EcrQTnpuWeUzy = drmSessionManager != null ? format.m7399EcrQTnpuWeUzy(drmSessionManager.mo10169RSAaYb(format)) : format;
        formatHolder.f9014zyhKqkFVOX = this.f10553puWeUzyhK;
        if (this.f10537RSAaYb == null) {
            return;
        }
        if (z || !Util.m8380ixm(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f10553puWeUzyhK;
            DrmSession drmSessionMo10167EcrQTnpuWeUzy = this.f10537RSAaYb.mo10167EcrQTnpuWeUzy(this.f10564oBRSAaY, format);
            this.f10553puWeUzyhK = drmSessionMo10167EcrQTnpuWeUzy;
            formatHolder.f9014zyhKqkFVOX = drmSessionMo10167EcrQTnpuWeUzy;
            if (drmSession != null) {
                drmSession.mo10140oBRSAaY(this.f10564oBRSAaY);
            }
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final synchronized boolean m11084ZsNJMlCixm() {
        return this.f10546sNJMlCixm;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final synchronized long m11085sNJMlCixm() {
        return this.f10560xm;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m11086DjtfZsNJMl(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f10557zyhKq[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.f10540lCixm) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final synchronized boolean m11087x6428a58a(long j, boolean z) throws Throwable {
        SampleQueue sampleQueue;
        long j2;
        int iM11094ixm;
        try {
            try {
                m11089YbLdHgwGPDjtfZsN();
                int iM11078VOXoBRSAa = m11078VOXoBRSAa(this.f10547DjtfZsNJMl);
                if (!m11082zyhKqkFVO() || j < this.f10557zyhKq[iM11078VOXoBRSAa] || (j > this.f10560xm && !z)) {
                    return false;
                }
                if (this.f10565jtfZsNJMlC) {
                    sampleQueue = this;
                    j2 = j;
                    iM11094ixm = sampleQueue.m11086DjtfZsNJMl(iM11078VOXoBRSAa, this.f10539EcrQTnpuWeU - this.f10547DjtfZsNJMl, j2, z);
                } else {
                    sampleQueue = this;
                    j2 = j;
                    iM11094ixm = sampleQueue.m11094ixm(iM11078VOXoBRSAa, sampleQueue.f10539EcrQTnpuWeU - sampleQueue.f10547DjtfZsNJMl, j2, true);
                }
                if (iM11094ixm == -1) {
                    return false;
                }
                sampleQueue.f10550ixm = j2;
                sampleQueue.f10547DjtfZsNJMl += iM11094ixm;
                return true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final synchronized int m11088OXoBRSAa(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, SampleExtrasHolder sampleExtrasHolder) {
        try {
            decoderInputBuffer.f8653LdHgwGPDjtfZsNJM = false;
            if (!m11082zyhKqkFVO()) {
                if (!z2 && !this.f10546sNJMlCixm) {
                    Format format = this.f10542RSAaY;
                    if (format == null || (!z && format == this.f10561qkFVOXoBRSAaY)) {
                        return -3;
                    }
                    m11083eUzyhK((Format) Assertions.m8066oBRSAaY(format), formatHolder);
                    return -5;
                }
                decoderInputBuffer.m8779ixm(4);
                decoderInputBuffer.f8654jtfZsNJMlC = Long.MIN_VALUE;
                return -4;
            }
            Format format2 = ((SharedSampleMetadata) this.f10551ixm.m11147jtfZsNJMlC(m11096EcrQTnpuWeUz())).f10571zyhKqkFVOX;
            if (!z && format2 == this.f10561qkFVOXoBRSAaY) {
                int iM11078VOXoBRSAa = m11078VOXoBRSAa(this.f10547DjtfZsNJMl);
                if (!m11093Cixm(iM11078VOXoBRSAa)) {
                    decoderInputBuffer.f8653LdHgwGPDjtfZsNJM = true;
                    return -3;
                }
                decoderInputBuffer.m8779ixm(this.f10549qkFVOXoB[iM11078VOXoBRSAa]);
                if (this.f10547DjtfZsNJMl == this.f10539EcrQTnpuWeU - 1 && (z2 || this.f10546sNJMlCixm)) {
                    decoderInputBuffer.m8775fZsNJMl(536870912);
                }
                decoderInputBuffer.f8654jtfZsNJMlC = this.f10557zyhKq[iM11078VOXoBRSAa];
                sampleExtrasHolder.f10569zyhKqkFVOX = this.f10535DjtfZs[iM11078VOXoBRSAa];
                sampleExtrasHolder.f10567EcrQTnpuWeUzy = this.f10555YbLdHgwGPDjtfZsN[iM11078VOXoBRSAa];
                sampleExtrasHolder.f10568ixm = this.f10548RSAaYbLdHgwGP[iM11078VOXoBRSAa];
                return -4;
            }
            m11083eUzyhK(format2, formatHolder);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final synchronized void m11089YbLdHgwGPDjtfZsN() {
        this.f10547DjtfZsNJMl = 0;
        this.f10554zyhKqkFVOX.m11050RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m11090RSAaYbLdHgwGP(long j, boolean z, boolean z2) {
        this.f10554zyhKqkFVOX.m11048EcrQTnpuWeUzy(m11068DjtfZs(j, z, z2));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized long m11091qkFVOXoB() {
        int i = this.f10539EcrQTnpuWeU;
        if (i == 0) {
            return -1L;
        }
        return m11103zyhKq(i);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m11092sNJMlCixm() {
        m11076zyhKq(false);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m11093Cixm(int i) {
        DrmSession drmSession = this.f10553puWeUzyhK;
        if (drmSession == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.f10549qkFVOXoB[i] & 1073741824) == 0 && this.f10553puWeUzyhK.mo10130ixm();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m11094ixm(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.f10557zyhKq[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.f10549qkFVOXoB[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f10540lCixm) {
                i = 0;
            }
        }
        return i3;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo11095ixm(DataReader dataReader, int i, boolean z, int i2) {
        return this.f10554zyhKqkFVOX.m11049EcrQTnpuWeU(dataReader, i, z);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m11096EcrQTnpuWeUz() {
        return this.f10563zyhKqkFVOX + this.f10547DjtfZsNJMl;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final synchronized void m11097YbLdHgwG(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f10547DjtfZsNJMl + i <= this.f10539EcrQTnpuWeU) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        Assertions.m8063zyhKqkFVOX(z);
        this.f10547DjtfZsNJMl += i;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m11098YbLdHgw() {
        m11073EcrQTnpuWeU();
        m11109VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized boolean m11099puWeUzyhK(long j) {
        if (this.f10539EcrQTnpuWeU == 0) {
            return j > this.f10544lCixm;
        }
        if (m11104AaYbLdHgwGPDjtfZ() >= j) {
            return false;
        }
        m11107zyhKqkFVOX(this.f10563zyhKqkFVOX + m11071fZsNJMl(j));
        return true;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo11100zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2) {
        this.f10554zyhKqkFVOX.m11058zyhKqkFVOX(parsableByteArray, i);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final synchronized Format m11101LdHgwGPDjtfZsNJM() {
        return this.f10566hKqkFVOX ? null : this.f10542RSAaY;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m11102ixm(long j) {
        if (this.f10536lCixm != j) {
            this.f10536lCixm = j;
            m11069lCixm();
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final long m11103zyhKq(int i) {
        this.f10544lCixm = Math.max(this.f10544lCixm, m11114hKqkFVOX(i));
        this.f10539EcrQTnpuWeU -= i;
        int i2 = this.f10563zyhKqkFVOX + i;
        this.f10563zyhKqkFVOX = i2;
        int i3 = this.f10562OXoBRSAaYbL + i;
        this.f10562OXoBRSAaYbL = i3;
        int i4 = this.f10540lCixm;
        if (i3 >= i4) {
            this.f10562OXoBRSAaYbL = i3 - i4;
        }
        int i5 = this.f10547DjtfZsNJMl - i;
        this.f10547DjtfZsNJMl = i5;
        if (i5 < 0) {
            this.f10547DjtfZsNJMl = 0;
        }
        this.f10551ixm.m11149oBRSAaY(i2);
        if (this.f10539EcrQTnpuWeU != 0) {
            return this.f10555YbLdHgwGPDjtfZsN[this.f10562OXoBRSAaYbL];
        }
        int i6 = this.f10562OXoBRSAaYbL;
        if (i6 == 0) {
            i6 = this.f10540lCixm;
        }
        int i7 = i6 - 1;
        return this.f10555YbLdHgwGPDjtfZsN[i7] + ((long) this.f10535DjtfZs[i7]);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final synchronized long m11104AaYbLdHgwGPDjtfZ() {
        return Math.max(this.f10544lCixm, m11114hKqkFVOX(this.f10547DjtfZsNJMl));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9274jtfZsNJMlC(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        int i4;
        if (this.f10552EcrQTnpuWeUz) {
            mo11108oBRSAaY((Format) Assertions.m8060lCixm(this.f10541VOXoBRSAa));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.f10558AaYbLdHgwGPDjtfZ) {
            if (!z) {
                return;
            } else {
                this.f10558AaYbLdHgwGPDjtfZ = false;
            }
        }
        long j2 = this.f10536lCixm + j;
        if (!this.f10565jtfZsNJMlC) {
            i4 = i;
        } else {
            if (j2 < this.f10550ixm) {
                return;
            }
            if (i5 == 0) {
                if (!this.f10543zyhKqkFVO) {
                    Log.m8166puWeUzyhK("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f10542RSAaY);
                    this.f10543zyhKqkFVO = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.f10545ZsNJMlCixm) {
            if (!z || !m11099puWeUzyhK(j2)) {
                return;
            } else {
                this.f10545ZsNJMlCixm = false;
            }
        }
        m11075lCixm(j2, i4, (this.f10554zyhKqkFVOX.m11059oBRSAaY() - ((long) i2)) - ((long) i3), i2, cryptoData);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m11105xm() {
        return this.f10563zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m11106OXoBRSAaYbL(int i) {
        this.f10554zyhKqkFVOX.m11052ixm(m11107zyhKqkFVOX(i));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final long m11107zyhKqkFVOX(int i) {
        int iM11111jtfZsNJMlC = m11111jtfZsNJMlC() - i;
        boolean z = false;
        Assertions.m8063zyhKqkFVOX(iM11111jtfZsNJMlC >= 0 && iM11111jtfZsNJMlC <= this.f10539EcrQTnpuWeU - this.f10547DjtfZsNJMl);
        int i2 = this.f10539EcrQTnpuWeU - iM11111jtfZsNJMlC;
        this.f10539EcrQTnpuWeU = i2;
        this.f10560xm = Math.max(this.f10544lCixm, m11114hKqkFVOX(i2));
        if (iM11111jtfZsNJMlC == 0 && this.f10546sNJMlCixm) {
            z = true;
        }
        this.f10546sNJMlCixm = z;
        this.f10551ixm.m11144RSAaYb(i);
        int i3 = this.f10539EcrQTnpuWeU;
        if (i3 == 0) {
            return 0L;
        }
        int iM11078VOXoBRSAa = m11078VOXoBRSAa(i3 - 1);
        return this.f10555YbLdHgwGPDjtfZsN[iM11078VOXoBRSAa] + ((long) this.f10535DjtfZs[iM11078VOXoBRSAa]);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo11108oBRSAaY(Format format) {
        Format formatMo9273lCixm = mo9273lCixm(format);
        this.f10552EcrQTnpuWeUz = false;
        this.f10541VOXoBRSAa = format;
        boolean zM11079LdHgwGPDjtfZ = m11079LdHgwGPDjtfZ(formatMo9273lCixm);
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.f10559jtfZsNJMlC;
        if (upstreamFormatChangedListener == null || !zM11079LdHgwGPDjtfZ) {
            return;
        }
        upstreamFormatChangedListener.mo11001fZsNJMl(formatMo9273lCixm);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m11109VOXoBRSAaYb() {
        DrmSession drmSession = this.f10553puWeUzyhK;
        if (drmSession != null) {
            drmSession.mo10140oBRSAaY(this.f10564oBRSAaY);
            this.f10553puWeUzyhK = null;
            this.f10561qkFVOXoBRSAaY = null;
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final synchronized boolean m11110Cixm(int i) {
        m11089YbLdHgwGPDjtfZsN();
        int i2 = this.f10563zyhKqkFVOX;
        if (i >= i2 && i <= this.f10539EcrQTnpuWeU + i2) {
            this.f10550ixm = Long.MIN_VALUE;
            this.f10547DjtfZsNJMl = i - i2;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int m11111jtfZsNJMlC() {
        return this.f10563zyhKqkFVOX + this.f10539EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m11112Cixm(long j) {
        this.f10550ixm = j;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m11113tfZsNJMlCixm(UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.f10559jtfZsNJMlC = upstreamFormatChangedListener;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long m11114hKqkFVOX(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iM11078VOXoBRSAa = m11078VOXoBRSAa(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.f10557zyhKq[iM11078VOXoBRSAa]);
            if ((this.f10549qkFVOXoB[iM11078VOXoBRSAa] & 1) != 0) {
                return jMax;
            }
            iM11078VOXoBRSAa--;
            if (iM11078VOXoBRSAa == -1) {
                iM11078VOXoBRSAa = this.f10540lCixm - 1;
            }
        }
        return jMax;
    }
}
