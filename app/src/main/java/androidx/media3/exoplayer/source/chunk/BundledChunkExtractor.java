package androidx.media3.exoplayer.source.chunk;

import android.util.SparseArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Um;

/* JADX INFO: loaded from: classes.dex */
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final Factory f10727EcrQTnpuWeU = new Factory();

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final PositionHolder f10728Cixm = new PositionHolder();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public SeekMap f10729lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Format f10730VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final SparseArray f10731RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long f10732zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Format[] f10733ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f10734EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f10735LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ChunkExtractor.TrackOutputProvider f10736jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Extractor f10737hKqkFVOX;

    public static final class BindingTrackOutput implements TrackOutput {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f10738EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final DiscardingTrackOutput f10739RSAaYb = new DiscardingTrackOutput();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Format f10740ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10741zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public TrackOutput f10742jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public long f10743qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Format f10744oBRSAaY;

        public BindingTrackOutput(int i, int i2, Format format) {
            this.f10741zyhKqkFVOX = i;
            this.f10738EcrQTnpuWeUzy = i2;
            this.f10740ixm = format;
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public /* synthetic */ int mo11067EcrQTnpuWeUzy(DataReader dataReader, int i, boolean z) {
            return Um.m19084zyhKqkFVOX(this, dataReader, i, z);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ void mo11070RSAaYb(ParsableByteArray parsableByteArray, int i) {
            Um.m19083EcrQTnpuWeUzy(this, parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public int mo11095ixm(DataReader dataReader, int i, boolean z, int i2) {
            return ((TrackOutput) Util.m8338lCixm(this.f10742jtfZsNJMlC)).mo11067EcrQTnpuWeUzy(dataReader, i, z);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo11100zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2) {
            ((TrackOutput) Util.m8338lCixm(this.f10742jtfZsNJMlC)).mo11070RSAaYb(parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo9274jtfZsNJMlC(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            long j2 = this.f10743qkFVOXoBRSAaY;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f10742jtfZsNJMlC = this.f10739RSAaYb;
            }
            ((TrackOutput) Util.m8338lCixm(this.f10742jtfZsNJMlC)).mo9274jtfZsNJMlC(j, i, i2, i3, cryptoData);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m11254qkFVOXoBRSAaY(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j) {
            if (trackOutputProvider == null) {
                this.f10742jtfZsNJMlC = this.f10739RSAaYb;
                return;
            }
            this.f10743qkFVOXoBRSAaY = j;
            TrackOutput trackOutputMo11250RSAaYb = trackOutputProvider.mo11250RSAaYb(this.f10741zyhKqkFVOX, this.f10738EcrQTnpuWeUzy);
            this.f10742jtfZsNJMlC = trackOutputMo11250RSAaYb;
            Format format = this.f10744oBRSAaY;
            if (format != null) {
                trackOutputMo11250RSAaYb.mo11108oBRSAaY(format);
            }
        }

        @Override // androidx.media3.extractor.TrackOutput
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo11108oBRSAaY(Format format) {
            Format format2 = this.f10740ixm;
            if (format2 != null) {
                format = format.m7401puWeUzyhK(format2);
            }
            this.f10744oBRSAaY = format;
            ((TrackOutput) Util.m8338lCixm(this.f10742jtfZsNJMlC)).mo11108oBRSAaY(this.f10744oBRSAaY);
        }
    }

    public static final class Factory implements ChunkExtractor.Factory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SubtitleParser.Factory f10745zyhKqkFVOX = new DefaultSubtitleParserFactory();
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo11252EcrQTnpuWeUzy(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.f10736jtfZsNJMlC = trackOutputProvider;
        this.f10732zyhKqkFVO = j2;
        if (!this.f10735LdHgwGPDjtfZsNJM) {
            this.f10737hKqkFVOX.mo10895puWeUzyhK(this);
            if (j != -9223372036854775807L) {
                this.f10737hKqkFVOX.mo10896zyhKqkFVOX(0L, j);
            }
            this.f10735LdHgwGPDjtfZsNJM = true;
            return;
        }
        Extractor extractor = this.f10737hKqkFVOX;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        extractor.mo10896zyhKqkFVOX(0L, j);
        for (int i = 0; i < this.f10731RSAaY.size(); i++) {
            ((BindingTrackOutput) this.f10731RSAaY.valueAt(i)).m11254qkFVOXoBRSAaY(trackOutputProvider, j2);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public TrackOutput mo9268RSAaYb(int i, int i2) {
        BindingTrackOutput bindingTrackOutput = (BindingTrackOutput) this.f10731RSAaY.get(i);
        if (bindingTrackOutput == null) {
            Assertions.m8065qkFVOXoBRSAaY(this.f10733ZsNJMlCixm == null);
            bindingTrackOutput = new BindingTrackOutput(i, i2, i2 == this.f10734EcrQTnpuWeUz ? this.f10730VOXoBRSAa : null);
            bindingTrackOutput.m11254qkFVOXoBRSAaY(this.f10736jtfZsNJMlC, this.f10732zyhKqkFVO);
            this.f10731RSAaY.put(i, bindingTrackOutput);
        }
        return bindingTrackOutput;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9269lCixm(SeekMap seekMap) {
        this.f10729lCixm = seekMap;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo9270RSAaYbLdHgwGP() {
        Format[] formatArr = new Format[this.f10731RSAaY.size()];
        for (int i = 0; i < this.f10731RSAaY.size(); i++) {
            formatArr[i] = (Format) Assertions.m8060lCixm(((BindingTrackOutput) this.f10731RSAaY.valueAt(i)).f10744oBRSAaY);
        }
        this.f10733ZsNJMlCixm = formatArr;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo11253zyhKqkFVOX(ExtractorInput extractorInput) {
        int iMo10892fZsNJMl = this.f10737hKqkFVOX.mo10892fZsNJMl(extractorInput, f10728Cixm);
        Assertions.m8065qkFVOXoBRSAaY(iMo10892fZsNJMl != 1);
        return iMo10892fZsNJMl == 0;
    }
}
