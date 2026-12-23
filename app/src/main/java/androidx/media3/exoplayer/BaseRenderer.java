package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import com.dev47apps.obsdroidcam.AbstractC0800jf;
import com.dev47apps.obsdroidcam.AbstractC0845kf;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f8704lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public RendererCapabilities.Listener f8705xb13f1487;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Format[] f8707EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public RendererConfiguration f8709RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f8710XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Clock f8711zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public SampleStream f8713ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f8714OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public long f8715Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f8716EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f8717YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f8718LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public PlayerId f8719jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f8720hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final FormatHolder f8708VOXoBRSAa = new FormatHolder();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f8712eUzyhK = Long.MIN_VALUE;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Timeline f8706OXoBRS = Timeline.f7788zyhKqkFVOX;

    public BaseRenderer(int i) {
        this.f8716EcrQTnpuWeUz = i;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final int getState() {
        return this.f8704lCixm;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void reset() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 0);
        this.f8708VOXoBRSAa.m9251zyhKqkFVOX();
        mo8865LdHgwGPDjtfZ();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void start() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 1);
        this.f8704lCixm = 2;
        mo8899tfZsNJMlCixm();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void stop() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 2);
        this.f8704lCixm = 1;
        mo8884YbLdHgwG();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean mo8855DjtfZs() {
        return this.f8712eUzyhK == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean mo8856lCixm() {
        return this.f8714OXoBRSAa;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m8857(Timeline timeline) {
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final PlayerId m8858xb13f1487() {
        return (PlayerId) Assertions.m8066oBRSAaY(this.f8719jtfZsNJMlC);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo8859EcrQTnpuWeU(int i, PlayerId playerId, Clock clock) {
        this.f8718LdHgwGPDjtfZsNJM = i;
        this.f8719jtfZsNJMlC = playerId;
        this.f8711zyhKqkFVO = clock;
        mo8897Cixm();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final long m8860OXoBRS() {
        return this.f8710XoBRSAaYbLdHgw;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int mo8861lCixm() {
        return this.f8716EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void mo8862zyhKq() {
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final ExoPlaybackException m8863EcrQTnpuWeU(Throwable th, Format format, int i) {
        return m8881Cixm(th, format, false, i);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo8864VOXoBRSAa(Format[] formatArr, SampleStream sampleStream, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8714OXoBRSAa);
        this.f8713ZsNJMlCixm = sampleStream;
        if (this.f8712eUzyhK == Long.MIN_VALUE) {
            this.f8712eUzyhK = j;
        }
        this.f8707EcrQTnpuWeU = formatArr;
        this.f8715Cixm = j2;
        mo8854vIEcrQTnpuWeU(formatArr, j, j2, mediaPeriodId);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void mo8865LdHgwGPDjtfZ() {
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo8866RSAaY() {
        ((SampleStream) Assertions.m8066oBRSAaY(this.f8713ZsNJMlCixm)).mo10785RSAaYb();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Clock m8867XoBRSAaYbLdHgw() {
        return (Clock) Assertions.m8066oBRSAaY(this.f8711zyhKqkFVO);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo8868zyhKqkFVO(long j) {
        m8889MlCixm(j, false);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public /* synthetic */ void mo8869lCixm(float f, float f2) {
        AbstractC0800jf.m20578RSAaYb(this, f, f2);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final RendererConfiguration m8870eUzyhK() {
        return (RendererConfiguration) Assertions.m8066oBRSAaY(this.f8709RSAaY);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int m8871SAaYbLdH(long j) {
        return ((SampleStream) Assertions.m8066oBRSAaY(this.f8713ZsNJMlCixm)).mo10787lCixm(j - this.f8715Cixm);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public MediaClock mo8872ZsNJMlCixm() {
        return null;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo8873DjtfZsNJMl(RendererCapabilities.Listener listener) {
        synchronized (this.f8720hKqkFVOX) {
            this.f8705xb13f1487 = listener;
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void mo8874x6428a58a(long j, boolean z) {
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final FormatHolder m8875OXoBRSAa() {
        this.f8708VOXoBRSAa.m9251zyhKqkFVOX();
        return this.f8708VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo8877RSAaYbLdHgwGP(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j, boolean z, boolean z2, long j2, long j3, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 0);
        this.f8709RSAaY = rendererConfiguration;
        this.f8704lCixm = 1;
        mo8876YbLdHgwGPDjtfZsN(z, z2);
        mo8864VOXoBRSAa(formatArr, sampleStream, j2, j3, mediaPeriodId);
        m8889MlCixm(j2, z);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final int m8878Cixm(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        int iMo10786fZsNJMl = ((SampleStream) Assertions.m8066oBRSAaY(this.f8713ZsNJMlCixm)).mo10786fZsNJMl(formatHolder, decoderInputBuffer, i);
        if (iMo10786fZsNJMl != -4) {
            if (iMo10786fZsNJMl == -5) {
                Format format = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
                if (format.f7261DjtfZsNJMl != Long.MAX_VALUE) {
                    formatHolder.f9013EcrQTnpuWeUzy = format.m7402zyhKqkFVOX().m7443fZsNJMlCixm(format.f7261DjtfZsNJMl + this.f8715Cixm).m7454eUzyhK();
                }
            }
            return iMo10786fZsNJMl;
        }
        if (decoderInputBuffer.m8776EcrQTnpuWeU()) {
            this.f8712eUzyhK = Long.MIN_VALUE;
            return this.f8714OXoBRSAa ? -4 : -3;
        }
        long j = decoderInputBuffer.f8654jtfZsNJMlC + this.f8715Cixm;
        decoderInputBuffer.f8654jtfZsNJMlC = j;
        this.f8712eUzyhK = Math.max(this.f8712eUzyhK, j);
        return iMo10786fZsNJMl;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public /* synthetic */ long mo8879qkFVOXoB(long j, long j2) {
        return AbstractC0800jf.m20577EcrQTnpuWeUzy(this, j, j2);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m8880sNJMlCixm() {
        return mo8855DjtfZs() ? this.f8714OXoBRSAa : ((SampleStream) Assertions.m8066oBRSAaY(this.f8713ZsNJMlCixm)).isReady();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final ExoPlaybackException m8881Cixm(Throwable th, Format format, boolean z, int i) {
        int iM20638YbLdHgwGPDjtfZsN;
        if (format == null || this.f8717YbLdHgw) {
            iM20638YbLdHgwGPDjtfZsN = 4;
        } else {
            this.f8717YbLdHgw = true;
            try {
                iM20638YbLdHgwGPDjtfZsN = AbstractC0845kf.m20638YbLdHgwGPDjtfZsN(mo9423zyhKqkFVOX(format));
                this.f8717YbLdHgw = false;
            } catch (ExoPlaybackException unused) {
                this.f8717YbLdHgw = false;
                iM20638YbLdHgwGPDjtfZsN = 4;
            } catch (Throwable th2) {
                this.f8717YbLdHgw = false;
                throw th2;
            }
        }
        return ExoPlaybackException.m8972RSAaYb(th, getName(), m8885YbLdHgw(), format, iM20638YbLdHgwGPDjtfZsN, z, i);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo8882ixm() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 0);
        mo8890ixm();
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final SampleStream mo8883EcrQTnpuWeUz() {
        return this.f8713ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void mo8884YbLdHgwG() {
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m8885YbLdHgw() {
        return this.f8718LdHgwGPDjtfZsNJM;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo8886puWeUzyhK() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8704lCixm == 1);
        this.f8708VOXoBRSAa.m9251zyhKqkFVOX();
        this.f8704lCixm = 0;
        this.f8713ZsNJMlCixm = null;
        this.f8707EcrQTnpuWeU = null;
        this.f8714OXoBRSAa = false;
        mo8862zyhKq();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo8887YbLdHgwGPDjtfZsN() {
        synchronized (this.f8720hKqkFVOX) {
            this.f8705xb13f1487 = null;
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long mo8888LdHgwGPDjtfZsNJM() {
        return this.f8712eUzyhK;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m8889MlCixm(long j, boolean z) {
        this.f8714OXoBRSAa = false;
        this.f8710XoBRSAaYbLdHgw = j;
        this.f8712eUzyhK = j;
        mo8874x6428a58a(j, z);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void mo8890ixm() {
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo8891zyhKq(Timeline timeline) {
        if (Util.m8380ixm(this.f8706OXoBRS, timeline)) {
            return;
        }
        this.f8706OXoBRS = timeline;
        m8857(timeline);
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int mo8892AaYbLdHgwGPDjtfZ() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public /* synthetic */ void mo8893jtfZsNJMlC() {
        AbstractC0800jf.m20580zyhKqkFVOX(this);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final RendererCapabilities mo8894OXoBRSAaYbL() {
        return this;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo8895zyhKqkFVOX() {
        this.f8714OXoBRSAa = true;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Format[] m8896VOXoBRSAaYb() {
        return (Format[]) Assertions.m8066oBRSAaY(this.f8707EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void mo8897Cixm() {
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m8898Cixm() {
        RendererCapabilities.Listener listener;
        synchronized (this.f8720hKqkFVOX) {
            listener = this.f8705xb13f1487;
        }
        if (listener != null) {
            listener.mo9461zyhKqkFVOX(this);
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void mo8899tfZsNJMlCixm() {
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void mo8900hKqkFVOX(int i, Object obj) {
    }
}
