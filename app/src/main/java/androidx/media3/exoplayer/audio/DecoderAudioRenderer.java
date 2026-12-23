package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.dev47apps.obsdroidcam.AbstractC1586lCixm;
import com.dev47apps.obsdroidcam.AbstractC2310puWeUzyhKqkFV;
import com.dev47apps.obsdroidcam.C8;

/* JADX INFO: loaded from: classes.dex */
public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleDecoderOutputBuffer, ? extends DecoderException>> extends BaseRenderer implements MediaClock {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public DrmSession f9494vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f9495RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public int f9496hKqkFVOXoB;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final long[] f9497EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public DrmSession f9498;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean f9499Cixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final DecoderInputBuffer f9500zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public Decoder f9501LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f9502kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f9503SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f9504x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public DecoderCounters f9505YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f9506Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final AudioSink f9507sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public SimpleDecoderOutputBuffer f9508YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public long f9509zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f9510MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f9511ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public long f9512JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final AudioRendererEventListener.EventDispatcher f9513VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public Format f9514Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f9515Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public DecoderInputBuffer f9516tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f9517jtfZsNJMl;

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m9929zyhKqkFVOX(AudioSink audioSink, Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    public final class AudioSinkListener implements AudioSink.Listener {
        public AudioSinkListener() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z) {
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9820sNJMlCixm(z);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo9857EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig) {
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9818EcrQTnpuWeU(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9858RSAaYb(Exception exc) {
            Log.m8163RSAaYb("DecoderAudioRenderer", "Audio sink error", exc);
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9825zyhKq(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public /* synthetic */ void mo9859fZsNJMl() {
            AbstractC2310puWeUzyhKqkFV.m25501EcrQTnpuWeUzy(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo9860lCixm() {
            DecoderAudioRenderer.this.m9923xm();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo9861ixm(long j) {
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9827xm(j);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public /* synthetic */ void mo9862puWeUzyhK() {
            AbstractC2310puWeUzyhKqkFV.m25503zyhKqkFVOX(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo9863zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig) {
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9822RSAaYbLdHgwGP(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public /* synthetic */ void mo9864jtfZsNJMlC() {
            AbstractC2310puWeUzyhKqkFV.m25502ixm(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo9865qkFVOXoBRSAaY(int i, long j, long j2) {
            DecoderAudioRenderer.this.f9513VOXoBRSAaYb.m9826AaYbLdHgwGPDjtfZ(i, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo9866oBRSAaY() {
            DecoderAudioRenderer.this.f9517jtfZsNJMl = true;
        }
    }

    public DecoderAudioRenderer() {
        this((Handler) null, (AudioRendererEventListener) null, new AudioProcessor[0]);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    private void m9909hKqkFVOXoB() throws ExoPlaybackException {
        if (this.f9506Cixm != 0) {
            m9912sNJMlC();
            m9920AaYbLdH();
            return;
        }
        this.f9516tfZsNJMlCixm = null;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.f9508YbLdHgwG;
        if (simpleDecoderOutputBuffer != null) {
            simpleDecoderOutputBuffer.mo8799lCixm();
            this.f9508YbLdHgwG = null;
        }
        Decoder decoder = (Decoder) Assertions.m8066oBRSAaY(this.f9501LdHgwGPDjtfZ);
        decoder.flush();
        decoder.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
        this.f9510MlCixm = false;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    private void m9912sNJMlC() {
        this.f9516tfZsNJMlCixm = null;
        this.f9508YbLdHgwG = null;
        this.f9506Cixm = 0;
        this.f9510MlCixm = false;
        Decoder decoder = this.f9501LdHgwGPDjtfZ;
        if (decoder != null) {
            this.f9505YbLdHgwGPDjtfZsN.f8721EcrQTnpuWeUzy++;
            decoder.mo8789ixm();
            this.f9513VOXoBRSAaYb.m9828OXoBRSAaYbL(this.f9501LdHgwGPDjtfZ.getName());
            this.f9501LdHgwGPDjtfZ = null;
        }
        m9922HgwGPDjtf(null);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    private void m9913oBRSAaYb(FormatHolder formatHolder) throws ExoPlaybackException {
        Format format = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
        m9916yhKqkFVOXoB(formatHolder.f9014zyhKqkFVOX);
        Format format2 = this.f9514Cixm;
        this.f9514Cixm = format;
        this.f9504x6428a58a = format.f7256zyhKqkFVO;
        this.f9511ixm = format.f7247lCixm;
        Decoder decoder = this.f9501LdHgwGPDjtfZ;
        if (decoder == null) {
            m9920AaYbLdH();
            this.f9513VOXoBRSAaYb.m9819lCixm(this.f9514Cixm, null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f9498 != this.f9494vIEcrQTnpuWeU ? new DecoderReuseEvaluation(decoder.getName(), format2, format, 0, 128) : m9915RSAaYbLdHg(decoder.getName(), format2, format);
        if (decoderReuseEvaluation.f8734RSAaYb == 0) {
            if (this.f9510MlCixm) {
                this.f9506Cixm = 1;
            } else {
                m9912sNJMlC();
                m9920AaYbLdH();
                this.f9503SAaYbLdH = true;
            }
        }
        this.f9513VOXoBRSAaYb.m9819lCixm(this.f9514Cixm, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        if (this.f9507sNJMlCixm.mo9831DjtfZs()) {
            return true;
        }
        if (this.f9514Cixm != null) {
            return m8880sNJMlCixm() || this.f9508YbLdHgwG != null;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f9502kFVOXoBRSAaY && this.f9507sNJMlCixm.mo9830EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        super.mo8854vIEcrQTnpuWeU(formatArr, j, j2, mediaPeriodId);
        this.f9515Cixm = false;
        if (this.f9512JMlC == -9223372036854775807L) {
            m9927oBRSAaYbLdHgwGPD(j2);
            return;
        }
        int i = this.f9496hKqkFVOXoB;
        if (i == this.f9497EcrQTnpuW.length) {
            Log.m8166puWeUzyhK("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + this.f9497EcrQTnpuW[this.f9496hKqkFVOXoB - 1]);
        } else {
            this.f9496hKqkFVOXoB = i + 1;
        }
        this.f9497EcrQTnpuW[this.f9496hKqkFVOXoB - 1] = j2;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m9914yhKqkFVOX() {
        long jMo9854zyhKqkFVOX = this.f9507sNJMlCixm.mo9854zyhKqkFVOX(mo9418EcrQTnpuWeUzy());
        if (jMo9854zyhKqkFVOX != Long.MIN_VALUE) {
            if (!this.f9499Cixm) {
                jMo9854zyhKqkFVOX = Math.max(this.f9509zyhK, jMo9854zyhKqkFVOX);
            }
            this.f9509zyhK = jMo9854zyhKqkFVOX;
            this.f9499Cixm = false;
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public DecoderReuseEvaluation m9915RSAaYbLdHg(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m9916yhKqkFVOXoB(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f9498, drmSession);
        this.f9498 = drmSession;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m9917fZsNJMlCixm() {
        this.f9507sNJMlCixm.mo9837lCixm();
        if (this.f9496hKqkFVOXoB != 0) {
            m9927oBRSAaYbLdHgwGPD(this.f9497EcrQTnpuW[0]);
            int i = this.f9496hKqkFVOXoB - 1;
            this.f9496hKqkFVOXoB = i;
            long[] jArr = this.f9497EcrQTnpuW;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m9918EcrQTnpuW() throws ExoPlaybackException {
        Decoder decoder = this.f9501LdHgwGPDjtfZ;
        if (decoder == null || this.f9506Cixm == 2 || this.f9495RSAaYbLdHg) {
            return false;
        }
        if (this.f9516tfZsNJMlCixm == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.mo8792oBRSAaY();
            this.f9516tfZsNJMlCixm = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f9506Cixm == 1) {
            this.f9516tfZsNJMlCixm.m8779ixm(4);
            this.f9501LdHgwGPDjtfZ.mo8791qkFVOXoBRSAaY(this.f9516tfZsNJMlCixm);
            this.f9516tfZsNJMlCixm = null;
            this.f9506Cixm = 2;
            return false;
        }
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9516tfZsNJMlCixm, 0);
        if (iM8878Cixm == -5) {
            m9913oBRSAaYb(formatHolderM8875OXoBRSAa);
            return true;
        }
        if (iM8878Cixm != -4) {
            if (iM8878Cixm == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.f9516tfZsNJMlCixm.m8776EcrQTnpuWeU()) {
            this.f9495RSAaYbLdHg = true;
            this.f9501LdHgwGPDjtfZ.mo8791qkFVOXoBRSAaY(this.f9516tfZsNJMlCixm);
            this.f9516tfZsNJMlCixm = null;
            return false;
        }
        if (!this.f9515Cixm) {
            this.f9515Cixm = true;
            this.f9516tfZsNJMlCixm.m8775fZsNJMl(134217728);
        }
        this.f9516tfZsNJMlCixm.m8795sNJMlCixm();
        DecoderInputBuffer decoderInputBuffer2 = this.f9516tfZsNJMlCixm;
        decoderInputBuffer2.f8652EcrQTnpuWeUz = this.f9514Cixm;
        this.f9501LdHgwGPDjtfZ.mo8791qkFVOXoBRSAaY(decoderInputBuffer2);
        this.f9510MlCixm = true;
        this.f9505YbLdHgwGPDjtfZsN.f8726ixm++;
        this.f9516tfZsNJMlCixm = null;
        return true;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo8931RSAaYb() {
        return this.f9507sNJMlCixm.mo9832RSAaYb();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public abstract Format m9919x30d4d93a(Decoder decoder);

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m9920AaYbLdH() throws ExoPlaybackException {
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY;
        if (this.f9501LdHgwGPDjtfZ != null) {
            return;
        }
        m9922HgwGPDjtf(this.f9498);
        DrmSession drmSession = this.f9494vIEcrQTnpuWeU;
        if (drmSession != null) {
            cryptoConfigMo10137qkFVOXoBRSAaY = drmSession.mo10137qkFVOXoBRSAaY();
            if (cryptoConfigMo10137qkFVOXoBRSAaY == null && this.f9494vIEcrQTnpuWeU.getError() == null) {
                return;
            }
        } else {
            cryptoConfigMo10137qkFVOXoBRSAaY = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            TraceUtil.m8312zyhKqkFVOX("createAudioDecoder");
            Decoder decoderM9921kFVOXoBRSAaY = m9921kFVOXoBRSAaY(this.f9514Cixm, cryptoConfigMo10137qkFVOXoBRSAaY);
            this.f9501LdHgwGPDjtfZ = decoderM9921kFVOXoBRSAaY;
            decoderM9921kFVOXoBRSAaY.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
            TraceUtil.m8311EcrQTnpuWeUzy();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f9513VOXoBRSAaYb.m9829zyhKqkFVOX(this.f9501LdHgwGPDjtfZ.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f9505YbLdHgwGPDjtfZsN.f8728zyhKqkFVOX++;
        } catch (DecoderException e) {
            Log.m8163RSAaYb("DecoderAudioRenderer", "Audio codec error", e);
            this.f9513VOXoBRSAaYb.m9823qkFVOXoB(e);
            throw m8863EcrQTnpuWeU(e, this.f9514Cixm, 4001);
        } catch (OutOfMemoryError e2) {
            throw m8863EcrQTnpuWeU(e2, this.f9514Cixm, 4001);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f9514Cixm = null;
        this.f9503SAaYbLdH = true;
        m9927oBRSAaYbLdHgwGPD(-9223372036854775807L);
        this.f9517jtfZsNJMl = false;
        try {
            m9916yhKqkFVOXoB(null);
            m9912sNJMlC();
            this.f9507sNJMlCixm.reset();
        } finally {
            this.f9513VOXoBRSAaYb.m9821DjtfZsNJMl(this.f9505YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public abstract Decoder m9921kFVOXoBRSAaY(Format format, CryptoConfig cryptoConfig);

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public MediaClock mo8872ZsNJMlCixm() {
        return this;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public boolean mo8934sNJMlCixm() {
        boolean z = this.f9517jtfZsNJMl;
        this.f9517jtfZsNJMl = false;
        return z;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) throws ExoPlaybackException {
        this.f9507sNJMlCixm.flush();
        this.f9509zyhK = j;
        this.f9517jtfZsNJMl = false;
        this.f9499Cixm = true;
        this.f9495RSAaYbLdHg = false;
        this.f9502kFVOXoBRSAaY = false;
        if (this.f9501LdHgwGPDjtfZ != null) {
            m9909hKqkFVOXoB();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f9505YbLdHgwGPDjtfZsN = decoderCounters;
        this.f9513VOXoBRSAaYb.m9824ixm(decoderCounters);
        if (m8870eUzyhK().f9169EcrQTnpuWeUzy) {
            this.f9507sNJMlCixm.mo9851xm();
        } else {
            this.f9507sNJMlCixm.mo9853OXoBRSAaYbL();
        }
        this.f9507sNJMlCixm.mo9839DjtfZsNJMl(m8858xb13f1487());
        this.f9507sNJMlCixm.mo9836VOXoBRSAa(m8867XoBRSAaYbLdHgw());
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m9922HgwGPDjtf(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f9494vIEcrQTnpuWeU, drmSession);
        this.f9494vIEcrQTnpuWeU = drmSession;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public void m9923xm() {
        this.f9499Cixm = true;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public long mo8935ixm() {
        if (getState() == 2) {
            m9914yhKqkFVOX();
        }
        return this.f9509zyhK;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo8884YbLdHgwG() {
        m9914yhKqkFVOX();
        this.f9507sNJMlCixm.pause();
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m9924qkFVOXoB() {
        this.f9502kFVOXoBRSAaY = true;
        this.f9507sNJMlCixm.mo9847YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo9423zyhKqkFVOX(Format format) {
        if (!MimeTypes.m7654YbLdHgwGPDjtfZsN(format.f7273zyhKq)) {
            return AbstractC0845kf.m20635ixm(0);
        }
        int iM9926Cixm = m9926Cixm(format);
        if (iM9926Cixm <= 2) {
            return AbstractC0845kf.m20635ixm(iM9926Cixm);
        }
        return AbstractC0845kf.m20631RSAaYb(iM9926Cixm, 8, Util.f8239zyhKqkFVOX >= 21 ? 32 : 0);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) throws ExoPlaybackException {
        if (this.f9502kFVOXoBRSAaY) {
            try {
                this.f9507sNJMlCixm.mo9847YbLdHgwGPDjtfZsN();
                return;
            } catch (AudioSink.WriteException e) {
                throw m8881Cixm(e, e.f9440VOXoBRSAa, e.f9441EcrQTnpuWeUz, 5002);
            }
        }
        if (this.f9514Cixm == null) {
            FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
            this.f9500zyhKq.mo8780YbLdHgwGPDjtfZsN();
            int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9500zyhKq, 2);
            if (iM8878Cixm != -5) {
                if (iM8878Cixm == -4) {
                    Assertions.m8065qkFVOXoBRSAaY(this.f9500zyhKq.m8776EcrQTnpuWeU());
                    this.f9495RSAaYbLdHg = true;
                    try {
                        m9924qkFVOXoB();
                        return;
                    } catch (AudioSink.WriteException e2) {
                        throw m8863EcrQTnpuWeU(e2, null, 5002);
                    }
                }
                return;
            }
            m9913oBRSAaYb(formatHolderM8875OXoBRSAa);
        }
        m9920AaYbLdH();
        if (this.f9501LdHgwGPDjtfZ != null) {
            try {
                TraceUtil.m8312zyhKqkFVOX("drainAndFeed");
                while (m9925JMlC()) {
                }
                while (m9918EcrQTnpuW()) {
                }
                TraceUtil.m8311EcrQTnpuWeUzy();
                this.f9505YbLdHgwGPDjtfZsN.m8902ixm();
            } catch (DecoderException e3) {
                Log.m8163RSAaYb("DecoderAudioRenderer", "Audio codec error", e3);
                this.f9513VOXoBRSAaYb.m9823qkFVOXoB(e3);
                throw m8863EcrQTnpuWeU(e3, this.f9514Cixm, 4003);
            } catch (AudioSink.ConfigurationException e4) {
                throw m8863EcrQTnpuWeU(e4, e4.f9434hKqkFVOX, 5001);
            } catch (AudioSink.InitializationException e5) {
                throw m8881Cixm(e5, e5.f9435VOXoBRSAa, e5.f9436EcrQTnpuWeUz, 5001);
            } catch (AudioSink.WriteException e6) {
                throw m8881Cixm(e6, e6.f9440VOXoBRSAa, e6.f9441EcrQTnpuWeUz, 5002);
            }
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final boolean m9925JMlC() throws ExoPlaybackException {
        if (this.f9508YbLdHgwG == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.f9501LdHgwGPDjtfZ.mo8790zyhKqkFVOX();
            this.f9508YbLdHgwG = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.f8657VOXoBRSAa;
            if (i > 0) {
                this.f9505YbLdHgwGPDjtfZsN.f8730jtfZsNJMlC += i;
                this.f9507sNJMlCixm.mo9837lCixm();
            }
            if (this.f9508YbLdHgwG.m8782zyhKqkFVOX()) {
                m9917fZsNJMlCixm();
            }
        }
        if (this.f9508YbLdHgwG.m8776EcrQTnpuWeU()) {
            if (this.f9506Cixm == 2) {
                m9912sNJMlC();
                m9920AaYbLdH();
                this.f9503SAaYbLdH = true;
            } else {
                this.f9508YbLdHgwG.mo8799lCixm();
                this.f9508YbLdHgwG = null;
                try {
                    m9924qkFVOXoB();
                } catch (AudioSink.WriteException e) {
                    throw m8881Cixm(e, e.f9440VOXoBRSAa, e.f9441EcrQTnpuWeUz, 5002);
                }
            }
            return false;
        }
        if (this.f9503SAaYbLdH) {
            this.f9507sNJMlCixm.mo9845puWeUzyhK(m9919x30d4d93a(this.f9501LdHgwGPDjtfZ).m7402zyhKqkFVOX().m7469ixm(this.f9504x6428a58a).m7473Cixm(this.f9511ixm).m7441RSAaYbLdHg(this.f9514Cixm.f7271YbLdHgwGPDjtfZsN).m7472Cixm(this.f9514Cixm.f7246DjtfZs).m7440vIEcrQTnpuWeU(this.f9514Cixm.f7270zyhKqkFVOX).m7459Cixm(this.f9514Cixm.f7245EcrQTnpuWeUzy).m7468MlCixm(this.f9514Cixm.f7267ixm).m7455SAaYbLdH(this.f9514Cixm.f7248RSAaYb).m7462xm(this.f9514Cixm.f7280oBRSAaY).m7477jtfZsNJMl(this.f9514Cixm.f7275jtfZsNJMlC).m7454eUzyhK(), 0, m9928jtfZsNJMl(this.f9501LdHgwGPDjtfZ));
            this.f9503SAaYbLdH = false;
        }
        AudioSink audioSink = this.f9507sNJMlCixm;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.f9508YbLdHgwG;
        if (!audioSink.mo9849AaYbLdHgwGPDjtfZ(simpleDecoderOutputBuffer2.f8676jtfZsNJMlC, simpleDecoderOutputBuffer2.f8659EcrQTnpuWeUz, 1)) {
            return false;
        }
        this.f9505YbLdHgwGPDjtfZsN.f8732oBRSAaY++;
        this.f9508YbLdHgwG.mo8799lCixm();
        this.f9508YbLdHgwG = null;
        return true;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public abstract int m9926Cixm(Format format);

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo8941oBRSAaY(PlaybackParameters playbackParameters) {
        this.f9507sNJMlCixm.mo9855oBRSAaY(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo8899tfZsNJMlCixm() {
        this.f9507sNJMlCixm.mo9852qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m9927oBRSAaYbLdHgwGPD(long j) {
        this.f9512JMlC = j;
        if (j != -9223372036854775807L) {
            this.f9507sNJMlCixm.mo9842ixm(j);
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public int[] m9928jtfZsNJMl(Decoder decoder) {
        return null;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i == 2) {
            this.f9507sNJMlCixm.mo9850jtfZsNJMlC(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.f9507sNJMlCixm.mo9835lCixm((AudioAttributes) obj);
            return;
        }
        if (i == 6) {
            this.f9507sNJMlCixm.mo9844EcrQTnpuWeUz((AuxEffectInfo) obj);
            return;
        }
        if (i == 12) {
            if (Util.f8239zyhKqkFVOX >= 23) {
                Api23.m9929zyhKqkFVOX(this.f9507sNJMlCixm, obj);
            }
        } else if (i == 9) {
            this.f9507sNJMlCixm.mo9856hKqkFVOX(((Boolean) obj).booleanValue());
        } else if (i != 10) {
            super.mo8900hKqkFVOX(i, obj);
        } else {
            this.f9507sNJMlCixm.mo9841qkFVOXoB(((Integer) obj).intValue());
        }
    }

    public DecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioProcessor... audioProcessorArr) {
        this(handler, audioRendererEventListener, null, audioProcessorArr);
    }

    public DecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioCapabilities audioCapabilities, AudioProcessor... audioProcessorArr) {
        this(handler, audioRendererEventListener, new DefaultAudioSink.Builder().m9992fZsNJMl((AudioCapabilities) C8.m17166zyhKqkFVOX(audioCapabilities, AudioCapabilities.f9395ixm)).m9991DjtfZs(audioProcessorArr).m9993lCixm());
    }

    public DecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1);
        this.f9513VOXoBRSAaYb = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.f9507sNJMlCixm = audioSink;
        audioSink.mo9840RSAaYbLdHgwGP(new AudioSinkListener());
        this.f9500zyhKq = DecoderInputBuffer.m8793hKqkFVOX();
        this.f9506Cixm = 0;
        this.f9503SAaYbLdH = true;
        m9927oBRSAaYbLdHgwGPD(-9223372036854775807L);
        this.f9497EcrQTnpuW = new long[10];
    }
}
