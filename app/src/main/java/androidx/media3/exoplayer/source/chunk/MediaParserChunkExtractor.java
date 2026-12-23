package androidx.media3.exoplayer.source.chunk;

import android.media.MediaParser;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.dev47apps.obsdroidcam.H7;

/* JADX INFO: loaded from: classes.dex */
public final class MediaParserChunkExtractor implements ChunkExtractor {

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final ChunkExtractor.Factory f10794ZsNJMlCixm = new ChunkExtractor.Factory() { // from class: com.dev47apps.obsdroidcam.E7
    };

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Format[] f10795lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final MediaParser f10796VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final TrackOutputProviderAdapter f10797RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ChunkExtractor.TrackOutputProvider f10798zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InputReaderAdapterV30 f10799EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final DiscardingTrackOutput f10800LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f10801jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final OutputConsumerAdapterV30 f10802hKqkFVOX;

    public class TrackOutputProviderAdapter implements ExtractorOutput {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ MediaParserChunkExtractor f10803hKqkFVOX;

        @Override // androidx.media3.extractor.ExtractorOutput
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public TrackOutput mo9268RSAaYb(int i, int i2) {
            return this.f10803hKqkFVOX.f10798zyhKqkFVO != null ? this.f10803hKqkFVOX.f10798zyhKqkFVO.mo11250RSAaYb(i, i2) : this.f10803hKqkFVOX.f10800LdHgwGPDjtfZsNJM;
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo9269lCixm(SeekMap seekMap) {
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo9270RSAaYbLdHgwGP() {
            MediaParserChunkExtractor mediaParserChunkExtractor = this.f10803hKqkFVOX;
            mediaParserChunkExtractor.f10795lCixm = mediaParserChunkExtractor.f10802hKqkFVOX.m11318qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11252EcrQTnpuWeUzy(ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.f10798zyhKqkFVO = trackOutputProvider;
        this.f10802hKqkFVOX.m11312qkFVOXoB(j2);
        this.f10802hKqkFVOX.m11309DjtfZs(this.f10797RSAaY);
        this.f10801jtfZsNJMlC = j;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo11253zyhKqkFVOX(ExtractorInput extractorInput) {
        m11296qkFVOXoBRSAaY();
        this.f10799EcrQTnpuWeUz.m11298ixm(extractorInput, extractorInput.getLength());
        return this.f10796VOXoBRSAa.advance(this.f10799EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m11296qkFVOXoBRSAaY() {
        MediaParser.SeekMap seekMapM11313ixm = this.f10802hKqkFVOX.m11313ixm();
        long j = this.f10801jtfZsNJMlC;
        if (j == -9223372036854775807L || seekMapM11313ixm == null) {
            return;
        }
        this.f10796VOXoBRSAa.seek(H7.m17622zyhKqkFVOX(seekMapM11313ixm.getSeekPoints(j).first));
        this.f10801jtfZsNJMlC = -9223372036854775807L;
    }
}
