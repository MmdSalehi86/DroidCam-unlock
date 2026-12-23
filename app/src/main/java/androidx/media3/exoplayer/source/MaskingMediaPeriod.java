package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f10371lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Allocator f10372VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MediaSource f10373RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public PrepareListener f10374zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public long f10375ZsNJMlCixm = -9223372036854775807L;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f10376EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public MediaPeriod f10377LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public MediaPeriod.Callback f10378jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediaSource.MediaPeriodId f10379hKqkFVOX;

    public interface PrepareListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo10920EcrQTnpuWeUzy(MediaSource.MediaPeriodId mediaPeriodId);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo10921zyhKqkFVOX(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException);
    }

    public MaskingMediaPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        this.f10379hKqkFVOX = mediaPeriodId;
        this.f10372VOXoBRSAa = allocator;
        this.f10376EcrQTnpuWeUz = j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10767EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10768DjtfZs(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m8338lCixm(this.f10378jtfZsNJMlC)).mo9139RSAaYb(this);
        PrepareListener prepareListener = this.f10374zyhKqkFVO;
        if (prepareListener != null) {
            prepareListener.mo10920EcrQTnpuWeUzy(this.f10379hKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long m10911fZsNJMl() {
        return this.f10376EcrQTnpuWeUz;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public long mo10770EcrQTnpuWeU() {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10770EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long m10912lCixm() {
        return this.f10375ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m10913lCixm(long j) {
        this.f10375ZsNJMlCixm = j;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m10914sNJMlCixm(MediaSource mediaSource) {
        Assertions.m8065qkFVOXoBRSAaY(this.f10373RSAaY == null);
        this.f10373RSAaY = mediaSource;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m8338lCixm(this.f10378jtfZsNJMlC)).mo9214qkFVOXoBRSAaY(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final long m10916RSAaYbLdHgwGP(long j) {
        long j2 = this.f10375ZsNJMlCixm;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo10774qkFVOXoB(long j) {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10774qkFVOXoB(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo10775ixm(long j, boolean z) {
        ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10775ixm(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        MediaPeriod mediaPeriod = this.f10377LdHgwGPDjtfZsNJM;
        return mediaPeriod != null && mediaPeriod.mo10776ixm();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m10917puWeUzyhK(MediaSource.MediaPeriodId mediaPeriodId) {
        long jM10916RSAaYbLdHgwGP = m10916RSAaYbLdHgwGP(this.f10376EcrQTnpuWeUz);
        MediaPeriod mediaPeriodMo10791XoBRSAaYbLdHgw = ((MediaSource) Assertions.m8066oBRSAaY(this.f10373RSAaY)).mo10791XoBRSAaYbLdHgw(mediaPeriodId, this.f10372VOXoBRSAa, jM10916RSAaYbLdHgwGP);
        this.f10377LdHgwGPDjtfZsNJM = mediaPeriodMo10791XoBRSAaYbLdHgw;
        if (this.f10378jtfZsNJMlC != null) {
            mediaPeriodMo10791XoBRSAaYbLdHgw.mo10783zyhKqkFVOX(this, jM10916RSAaYbLdHgwGP);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        MediaPeriod mediaPeriod = this.f10377LdHgwGPDjtfZsNJM;
        return mediaPeriod != null && mediaPeriod.mo10778zyhKqkFVOX(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10779YbLdHgwGPDjtfZsN() throws IOException {
        try {
            MediaPeriod mediaPeriod = this.f10377LdHgwGPDjtfZsNJM;
            if (mediaPeriod != null) {
                mediaPeriod.mo10779YbLdHgwGPDjtfZsN();
                return;
            }
            MediaSource mediaSource = this.f10373RSAaY;
            if (mediaSource != null) {
                mediaSource.mo10789OXoBRS();
            }
        } catch (IOException e) {
            PrepareListener prepareListener = this.f10374zyhKqkFVO;
            if (prepareListener == null) {
                throw e;
            }
            if (this.f10371lCixm) {
                return;
            }
            this.f10371lCixm = true;
            prepareListener.mo10921zyhKqkFVOX(this.f10379hKqkFVOX, e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        long j2 = this.f10375ZsNJMlCixm;
        long j3 = (j2 == -9223372036854775807L || j != this.f10376EcrQTnpuWeUz) ? j : j2;
        this.f10375ZsNJMlCixm = -9223372036854775807L;
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m10918AaYbLdHgwGPDjtfZ(PrepareListener prepareListener) {
        this.f10374zyhKqkFVO = prepareListener;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
        ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10781jtfZsNJMlC(j);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m10919xm() {
        if (this.f10377LdHgwGPDjtfZsNJM != null) {
            ((MediaSource) Assertions.m8066oBRSAaY(this.f10373RSAaY)).mo10793tfZsNJMlCixm(this.f10377LdHgwGPDjtfZsNJM);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10782OXoBRSAaYbL();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        this.f10378jtfZsNJMlC = callback;
        MediaPeriod mediaPeriod = this.f10377LdHgwGPDjtfZsNJM;
        if (mediaPeriod != null) {
            mediaPeriod.mo10783zyhKqkFVOX(this, m10916RSAaYbLdHgwGP(this.f10376EcrQTnpuWeUz));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        return ((MediaPeriod) Util.m8338lCixm(this.f10377LdHgwGPDjtfZsNJM)).mo10784oBRSAaY();
    }
}
