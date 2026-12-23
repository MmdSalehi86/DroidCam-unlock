package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.chunk.ChunkSource;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.Callback<Chunk>, Loader.ReleaseCallback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Loader f10757lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public ReleaseCallback f10758xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Format f10759OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f10760zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final ArrayList f10761EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Format[] f10762VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ChunkSource f10763RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final SampleQueue f10764XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f10765zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final SampleQueue[] f10766eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ChunkHolder f10767ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final BaseMediaChunkOutput f10768OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public BaseMediaChunk f10769YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public long f10770sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final List f10771Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int[] f10772EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public Chunk f10773YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final SequenceableLoader.Callback f10774LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public long f10775VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f10776Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f10777jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f10778hKqkFVOX;

    public final class EmbeddedSampleStream implements SampleStream {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f10779VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final /* synthetic */ ChunkSampleStream f10780RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final int f10781EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SampleQueue f10782hKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        private void m11277zyhKqkFVOX() {
            if (this.f10779VOXoBRSAa) {
                return;
            }
            this.f10780RSAaY.f10777jtfZsNJMlC.m10953puWeUzyhK(this.f10780RSAaY.f10772EcrQTnpuWeUz[this.f10781EcrQTnpuWeUz], this.f10780RSAaY.f10762VOXoBRSAa[this.f10781EcrQTnpuWeUz], 0, null, this.f10780RSAaY.f10770sNJMlCixm);
            this.f10779VOXoBRSAa = true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return !this.f10780RSAaY.m11269zyhKqkFVO() && this.f10782hKqkFVOX.m11077EcrQTnpuWeU(this.f10780RSAaY.f10776Cixm);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo10785RSAaYb() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (this.f10780RSAaY.m11269zyhKqkFVO()) {
                return -3;
            }
            if (this.f10780RSAaY.f10769YbLdHgwGPDjtfZsN != null && this.f10780RSAaY.f10769YbLdHgwGPDjtfZsN.m11247jtfZsNJMlC(this.f10781EcrQTnpuWeUz + 1) <= this.f10782hKqkFVOX.m11096EcrQTnpuWeUz()) {
                return -3;
            }
            m11277zyhKqkFVOX();
            return this.f10782hKqkFVOX.m11074OXoBRS(formatHolder, decoderInputBuffer, i, this.f10780RSAaY.f10776Cixm);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo10787lCixm(long j) throws Throwable {
            if (this.f10780RSAaY.m11269zyhKqkFVO()) {
                return 0;
            }
            int iM11080RSAaY = this.f10782hKqkFVOX.m11080RSAaY(j, this.f10780RSAaY.f10776Cixm);
            if (this.f10780RSAaY.f10769YbLdHgwGPDjtfZsN != null) {
                iM11080RSAaY = Math.min(iM11080RSAaY, this.f10780RSAaY.f10769YbLdHgwGPDjtfZsN.m11247jtfZsNJMlC(this.f10781EcrQTnpuWeUz + 1) - this.f10782hKqkFVOX.m11096EcrQTnpuWeUz());
            }
            this.f10782hKqkFVOX.m11097YbLdHgwG(iM11080RSAaY);
            if (iM11080RSAaY > 0) {
                m11277zyhKqkFVOX();
            }
            return iM11080RSAaY;
        }
    }

    public interface ReleaseCallback<T extends ChunkSource> {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m11278zyhKqkFVOX(ChunkSampleStream chunkSampleStream);
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public boolean isReady() {
        return !m11269zyhKqkFVO() && this.f10764XoBRSAaYbLdHgw.m11077EcrQTnpuWeU(this.f10776Cixm);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        if (m11269zyhKqkFVO()) {
            return this.f10775VOXoBRSAaYb;
        }
        if (this.f10776Cixm) {
            return Long.MIN_VALUE;
        }
        return m11267RSAaY().f10750puWeUzyhK;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m11264lCixm() {
        int iM11270eUzyhK = m11270eUzyhK(this.f10764XoBRSAaYbLdHgw.m11096EcrQTnpuWeUz(), this.f10760zyhKq - 1);
        while (true) {
            int i = this.f10760zyhKq;
            if (i > iM11270eUzyhK) {
                return;
            }
            this.f10760zyhKq = i + 1;
            m11271ZsNJMlCixm(i);
        }
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo10785RSAaYb() throws IOException {
        this.f10757lCixm.m11588fZsNJMl();
        this.f10764XoBRSAaYbLdHgw.m11081XoBRSAaYbLdHgw();
        if (this.f10757lCixm.m11589lCixm()) {
            return;
        }
        this.f10763RSAaY.m11280RSAaYb();
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if (m11269zyhKqkFVO()) {
            return -3;
        }
        BaseMediaChunk baseMediaChunk = this.f10769YbLdHgwGPDjtfZsN;
        if (baseMediaChunk != null && baseMediaChunk.m11247jtfZsNJMlC(0) <= this.f10764XoBRSAaYbLdHgw.m11096EcrQTnpuWeUz()) {
            return -3;
        }
        m11264lCixm();
        return this.f10764XoBRSAaYbLdHgw.m11074OXoBRS(formatHolder, decoderInputBuffer, i, this.f10776Cixm);
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo10787lCixm(long j) throws Throwable {
        if (m11269zyhKqkFVO()) {
            return 0;
        }
        int iM11080RSAaY = this.f10764XoBRSAaYbLdHgw.m11080RSAaY(j, this.f10776Cixm);
        BaseMediaChunk baseMediaChunk = this.f10769YbLdHgwGPDjtfZsN;
        if (baseMediaChunk != null) {
            iM11080RSAaY = Math.min(iM11080RSAaY, baseMediaChunk.m11247jtfZsNJMlC(0) - this.f10764XoBRSAaYbLdHgw.m11096EcrQTnpuWeUz());
        }
        this.f10764XoBRSAaYbLdHgw.m11097YbLdHgwG(iM11080RSAaY);
        m11264lCixm();
        return iM11080RSAaY;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11008lCixm(Chunk chunk, long j, long j2, boolean z) {
        this.f10773YbLdHgw = null;
        this.f10769YbLdHgwGPDjtfZsN = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f10751zyhKqkFVOX, chunk.f10746EcrQTnpuWeUzy, chunk.m11255RSAaYb(), chunk.m11256ixm(), j, j2, chunk.m11257zyhKqkFVOX());
        this.f10765zyhKqkFVO.mo11579EcrQTnpuWeUzy(chunk.f10751zyhKqkFVOX);
        this.f10777jtfZsNJMlC.m10945fZsNJMl(loadEventInfo, chunk.f10749ixm, this.f10778hKqkFVOX, chunk.f10747RSAaYb, chunk.f10754oBRSAaY, chunk.f10752jtfZsNJMlC, chunk.f10753qkFVOXoBRSAaY, chunk.f10750puWeUzyhK);
        if (z) {
            return;
        }
        if (m11269zyhKqkFVO()) {
            m11272OXoBRSAa();
        } else if (m11276jtfZsNJMlC(chunk)) {
            m11266VOXoBRSAa(this.f10761EcrQTnpuWeU.size() - 1);
            if (this.f10761EcrQTnpuWeU.isEmpty()) {
                this.f10775VOXoBRSAaYb = this.f10770sNJMlCixm;
            }
        }
        this.f10774LdHgwGPDjtfZsNJM.mo9214qkFVOXoBRSAaY(this);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final BaseMediaChunk m11266VOXoBRSAa(int i) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f10761EcrQTnpuWeU.get(i);
        ArrayList arrayList = this.f10761EcrQTnpuWeU;
        Util.m8358TnpuWeUzyhK(arrayList, i, arrayList.size());
        this.f10760zyhKq = Math.max(this.f10760zyhKq, this.f10761EcrQTnpuWeU.size());
        int i2 = 0;
        this.f10764XoBRSAaYbLdHgw.m11106OXoBRSAaYbL(baseMediaChunk.m11247jtfZsNJMlC(0));
        while (true) {
            SampleQueue[] sampleQueueArr = this.f10766eUzyhK;
            if (i2 >= sampleQueueArr.length) {
                return baseMediaChunk;
            }
            SampleQueue sampleQueue = sampleQueueArr[i2];
            i2++;
            sampleQueue.m11106OXoBRSAaYbL(baseMediaChunk.m11247jtfZsNJMlC(i2));
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final BaseMediaChunk m11267RSAaY() {
        ArrayList arrayList = this.f10761EcrQTnpuWeU;
        return (BaseMediaChunk) arrayList.get(arrayList.size() - 1);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo11017puWeUzyhK(Chunk chunk, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionM11586qkFVOXoBRSAaY;
        long jM11257zyhKqkFVOX = chunk.m11257zyhKqkFVOX();
        boolean zM11276jtfZsNJMlC = m11276jtfZsNJMlC(chunk);
        int size = this.f10761EcrQTnpuWeU.size() - 1;
        boolean z = (jM11257zyhKqkFVOX != 0 && zM11276jtfZsNJMlC && m11275LdHgwGPDjtfZsNJM(size)) ? false : true;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f10751zyhKqkFVOX, chunk.f10746EcrQTnpuWeUzy, chunk.m11255RSAaYb(), chunk.m11256ixm(), j, j2, jM11257zyhKqkFVOX);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f10749ixm, this.f10778hKqkFVOX, chunk.f10747RSAaYb, chunk.f10754oBRSAaY, chunk.f10752jtfZsNJMlC, Util.m8357npuWeUzy(chunk.f10753qkFVOXoBRSAaY), Util.m8357npuWeUzy(chunk.f10750puWeUzyhK)), iOException, i);
        if (!this.f10763RSAaY.m11285oBRSAaY(chunk, z, loadErrorInfo, this.f10765zyhKqkFVO)) {
            loadErrorActionM11586qkFVOXoBRSAaY = null;
        } else if (z) {
            loadErrorActionM11586qkFVOXoBRSAaY = Loader.f11182jtfZsNJMlC;
            if (zM11276jtfZsNJMlC) {
                Assertions.m8065qkFVOXoBRSAaY(m11266VOXoBRSAa(size) == chunk);
                if (this.f10761EcrQTnpuWeU.isEmpty()) {
                    this.f10775VOXoBRSAaYb = this.f10770sNJMlCixm;
                }
            }
        } else {
            Log.m8166puWeUzyhK("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            loadErrorActionM11586qkFVOXoBRSAaY = null;
        }
        if (loadErrorActionM11586qkFVOXoBRSAaY == null) {
            long jMo11581zyhKqkFVOX = this.f10765zyhKqkFVO.mo11581zyhKqkFVOX(loadErrorInfo);
            loadErrorActionM11586qkFVOXoBRSAaY = jMo11581zyhKqkFVOX != -9223372036854775807L ? Loader.m11586qkFVOXoBRSAaY(false, jMo11581zyhKqkFVOX) : Loader.f11183qkFVOXoBRSAaY;
        }
        boolean zM11598ixm = loadErrorActionM11586qkFVOXoBRSAaY.m11598ixm();
        this.f10777jtfZsNJMlC.m10955zyhKq(loadEventInfo, chunk.f10749ixm, this.f10778hKqkFVOX, chunk.f10747RSAaYb, chunk.f10754oBRSAaY, chunk.f10752jtfZsNJMlC, chunk.f10753qkFVOXoBRSAaY, chunk.f10750puWeUzyhK, iOException, !zM11598ixm);
        if (!zM11598ixm) {
            this.f10773YbLdHgw = null;
            this.f10765zyhKqkFVO.mo11579EcrQTnpuWeUzy(chunk.f10751zyhKqkFVOX);
            this.f10774LdHgwGPDjtfZsNJM.mo9214qkFVOXoBRSAaY(this);
        }
        return loadErrorActionM11586qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m11269zyhKqkFVO() {
        return this.f10775VOXoBRSAaYb != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int m11270eUzyhK(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f10761EcrQTnpuWeU.size()) {
                return this.f10761EcrQTnpuWeU.size() - 1;
            }
        } while (((BaseMediaChunk) this.f10761EcrQTnpuWeU.get(i2)).m11247jtfZsNJMlC(0) <= i);
        return i2 - 1;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m11271ZsNJMlCixm(int i) {
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f10761EcrQTnpuWeU.get(i);
        Format format = baseMediaChunk.f10747RSAaYb;
        if (!format.equals(this.f10759OXoBRS)) {
            this.f10777jtfZsNJMlC.m10953puWeUzyhK(this.f10778hKqkFVOX, format, baseMediaChunk.f10754oBRSAaY, baseMediaChunk.f10752jtfZsNJMlC, baseMediaChunk.f10753qkFVOXoBRSAaY);
        }
        this.f10759OXoBRS = format;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m11272OXoBRSAa() {
        this.f10764XoBRSAaYbLdHgw.m11092sNJMlCixm();
        for (SampleQueue sampleQueue : this.f10766eUzyhK) {
            sampleQueue.m11092sNJMlCixm();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11011DjtfZsNJMl(Chunk chunk, long j, long j2) {
        this.f10773YbLdHgw = null;
        this.f10763RSAaY.m11282zyhKqkFVOX(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f10751zyhKqkFVOX, chunk.f10746EcrQTnpuWeUzy, chunk.m11255RSAaYb(), chunk.m11256ixm(), j, j2, chunk.m11257zyhKqkFVOX());
        this.f10765zyhKqkFVO.mo11579EcrQTnpuWeUzy(chunk.f10751zyhKqkFVOX);
        this.f10777jtfZsNJMlC.m10944DjtfZs(loadEventInfo, chunk.f10749ixm, this.f10778hKqkFVOX, chunk.f10747RSAaYb, chunk.f10754oBRSAaY, chunk.f10752jtfZsNJMlC, chunk.f10753qkFVOXoBRSAaY, chunk.f10750puWeUzyhK);
        this.f10774LdHgwGPDjtfZsNJM.mo9214qkFVOXoBRSAaY(this);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        return this.f10757lCixm.m11589lCixm();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m11274EcrQTnpuWeUz(int i) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f10757lCixm.m11589lCixm());
        int size = this.f10761EcrQTnpuWeU.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!m11275LdHgwGPDjtfZsNJM(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m11267RSAaY().f10750puWeUzyhK;
        BaseMediaChunk baseMediaChunkM11266VOXoBRSAa = m11266VOXoBRSAa(i);
        if (this.f10761EcrQTnpuWeU.isEmpty()) {
            this.f10775VOXoBRSAaYb = this.f10770sNJMlCixm;
        }
        this.f10776Cixm = false;
        this.f10777jtfZsNJMlC.m10952ixm(this.f10778hKqkFVOX, baseMediaChunkM11266VOXoBRSAa.f10753qkFVOXoBRSAaY, j);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        List list;
        long j;
        if (this.f10776Cixm || this.f10757lCixm.m11589lCixm() || this.f10757lCixm.m11591puWeUzyhK()) {
            return false;
        }
        boolean zM11269zyhKqkFVO = m11269zyhKqkFVO();
        if (zM11269zyhKqkFVO) {
            list = Collections.EMPTY_LIST;
            j = this.f10775VOXoBRSAaYb;
        } else {
            list = this.f10771Cixm;
            j = m11267RSAaY().f10750puWeUzyhK;
        }
        this.f10763RSAaY.m11279EcrQTnpuWeUzy(loadingInfo, j, list, this.f10767ZsNJMlCixm);
        ChunkHolder chunkHolder = this.f10767ZsNJMlCixm;
        boolean z = chunkHolder.f10755EcrQTnpuWeUzy;
        Chunk chunk = chunkHolder.f10756zyhKqkFVOX;
        chunkHolder.m11258zyhKqkFVOX();
        if (z) {
            this.f10775VOXoBRSAaYb = -9223372036854775807L;
            this.f10776Cixm = true;
            return true;
        }
        if (chunk == null) {
            return false;
        }
        this.f10773YbLdHgw = chunk;
        if (m11276jtfZsNJMlC(chunk)) {
            BaseMediaChunk baseMediaChunk = (BaseMediaChunk) chunk;
            if (zM11269zyhKqkFVO) {
                long j2 = baseMediaChunk.f10753qkFVOXoBRSAaY;
                long j3 = this.f10775VOXoBRSAaYb;
                if (j2 != j3) {
                    this.f10764XoBRSAaYbLdHgw.m11112Cixm(j3);
                    for (SampleQueue sampleQueue : this.f10766eUzyhK) {
                        sampleQueue.m11112Cixm(this.f10775VOXoBRSAaYb);
                    }
                }
                this.f10775VOXoBRSAaYb = -9223372036854775807L;
            }
            baseMediaChunk.m11246puWeUzyhK(this.f10768OXoBRSAa);
            this.f10761EcrQTnpuWeU.add(baseMediaChunk);
        } else if (chunk instanceof InitializationChunk) {
            ((InitializationChunk) chunk).m11291oBRSAaY(this.f10768OXoBRSAa);
        }
        this.f10777jtfZsNJMlC.m10959zyhKqkFVOX(new LoadEventInfo(chunk.f10751zyhKqkFVOX, chunk.f10746EcrQTnpuWeUzy, this.f10757lCixm.m11593zyhKq(chunk, this, this.f10765zyhKqkFVO.mo11580ixm(chunk.f10749ixm))), chunk.f10749ixm, this.f10778hKqkFVOX, chunk.f10747RSAaYb, chunk.f10754oBRSAaY, chunk.f10752jtfZsNJMlC, chunk.f10753qkFVOXoBRSAaY, chunk.f10750puWeUzyhK);
        return true;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m11275LdHgwGPDjtfZsNJM(int i) {
        int iM11096EcrQTnpuWeUz;
        BaseMediaChunk baseMediaChunk = (BaseMediaChunk) this.f10761EcrQTnpuWeU.get(i);
        if (this.f10764XoBRSAaYbLdHgw.m11096EcrQTnpuWeUz() > baseMediaChunk.m11247jtfZsNJMlC(0)) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.f10766eUzyhK;
            if (i2 >= sampleQueueArr.length) {
                return false;
            }
            iM11096EcrQTnpuWeUz = sampleQueueArr[i2].m11096EcrQTnpuWeUz();
            i2++;
        } while (iM11096EcrQTnpuWeUz <= baseMediaChunk.m11247jtfZsNJMlC(i2));
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
        if (this.f10757lCixm.m11591puWeUzyhK() || m11269zyhKqkFVO()) {
            return;
        }
        if (!this.f10757lCixm.m11589lCixm()) {
            int iM11283jtfZsNJMlC = this.f10763RSAaY.m11283jtfZsNJMlC(j, this.f10771Cixm);
            if (iM11283jtfZsNJMlC < this.f10761EcrQTnpuWeU.size()) {
                m11274EcrQTnpuWeUz(iM11283jtfZsNJMlC);
                return;
            }
            return;
        }
        Chunk chunk = (Chunk) Assertions.m8066oBRSAaY(this.f10773YbLdHgw);
        if (!(m11276jtfZsNJMlC(chunk) && m11275LdHgwGPDjtfZsNJM(this.f10761EcrQTnpuWeU.size() - 1)) && this.f10763RSAaY.m11284qkFVOXoBRSAaY(j, chunk, this.f10771Cixm)) {
            this.f10757lCixm.m11595oBRSAaY();
            if (m11276jtfZsNJMlC(chunk)) {
                this.f10769YbLdHgwGPDjtfZsN = (BaseMediaChunk) chunk;
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo11021qkFVOXoBRSAaY() {
        this.f10764XoBRSAaYbLdHgw.m11072xb13f1487();
        for (SampleQueue sampleQueue : this.f10766eUzyhK) {
            sampleQueue.m11072xb13f1487();
        }
        this.f10763RSAaY.m11281ixm();
        ReleaseCallback releaseCallback = this.f10758xb13f1487;
        if (releaseCallback != null) {
            releaseCallback.m11278zyhKqkFVOX(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        if (this.f10776Cixm) {
            return Long.MIN_VALUE;
        }
        if (m11269zyhKqkFVO()) {
            return this.f10775VOXoBRSAaYb;
        }
        long jMax = this.f10770sNJMlCixm;
        BaseMediaChunk baseMediaChunkM11267RSAaY = m11267RSAaY();
        if (!baseMediaChunkM11267RSAaY.mo11288oBRSAaY()) {
            if (this.f10761EcrQTnpuWeU.size() > 1) {
                ArrayList arrayList = this.f10761EcrQTnpuWeU;
                baseMediaChunkM11267RSAaY = (BaseMediaChunk) arrayList.get(arrayList.size() - 2);
            } else {
                baseMediaChunkM11267RSAaY = null;
            }
        }
        if (baseMediaChunkM11267RSAaY != null) {
            jMax = Math.max(jMax, baseMediaChunkM11267RSAaY.f10750puWeUzyhK);
        }
        return Math.max(jMax, this.f10764XoBRSAaYbLdHgw.m11085sNJMlCixm());
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m11276jtfZsNJMlC(Chunk chunk) {
        return chunk instanceof BaseMediaChunk;
    }
}
