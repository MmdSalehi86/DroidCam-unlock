package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.inmobi.media.core.config.models.CrashConfig;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public class ImageRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public ImageDecoder f9840vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public int f9841RSAaYbLdHg;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public DecoderInputBuffer f9842;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public TileInfo f9843Cixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final ArrayDeque f9844zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f9845LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f9846SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public OutputStreamInfo f9847x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f9848YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public ImageOutput f9849Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final DecoderInputBuffer f9850sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Format f9851YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public TileInfo f9852zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public Bitmap f9853MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public long f9854ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final ImageDecoder.Factory f9855VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f9856Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public long f9857Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f9858tfZsNJMlCixm;

    public static final class OutputStreamInfo {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final OutputStreamInfo f9859ixm = new OutputStreamInfo(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f9860EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f9861zyhKqkFVOX;

        public OutputStreamInfo(long j, long j2) {
            this.f9861zyhKqkFVOX = j;
            this.f9860EcrQTnpuWeUzy = j2;
        }
    }

    public static class TileInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f9862EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Bitmap f9863ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f9864zyhKqkFVOX;

        public TileInfo(int i, long j) {
            this.f9864zyhKqkFVOX = i;
            this.f9862EcrQTnpuWeUzy = j;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Bitmap m10296EcrQTnpuWeUzy() {
            return this.f9863ixm;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m10297RSAaYb() {
            return this.f9863ixm != null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m10298ixm() {
            return this.f9864zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long m10299zyhKqkFVOX() {
            return this.f9862EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m10300oBRSAaY(Bitmap bitmap) {
            this.f9863ixm = bitmap;
        }
    }

    public ImageRenderer(ImageDecoder.Factory factory, ImageOutput imageOutput) {
        super(4);
        this.f9855VOXoBRSAaYb = factory;
        this.f9849Cixm = m10283JMlC(imageOutput);
        this.f9850sNJMlCixm = DecoderInputBuffer.m8793hKqkFVOX();
        this.f9847x6428a58a = OutputStreamInfo.f9859ixm;
        this.f9844zyhKq = new ArrayDeque();
        this.f9857Cixm = -9223372036854775807L;
        this.f9854ixm = -9223372036854775807L;
        this.f9845LdHgwGPDjtfZ = 0;
        this.f9858tfZsNJMlCixm = 1;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    private void m10282AaYbLdH(long j) {
        this.f9854ixm = j;
        while (!this.f9844zyhKq.isEmpty() && j >= ((OutputStreamInfo) this.f9844zyhKq.peek()).f9861zyhKqkFVOX) {
            this.f9847x6428a58a = (OutputStreamInfo) this.f9844zyhKq.removeFirst();
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static ImageOutput m10283JMlC(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f9838zyhKqkFVOX : imageOutput;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        int i = this.f9858tfZsNJMlCixm;
        if (i != 3) {
            return i == 0 && this.f9846SAaYbLdH;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f9856Cixm;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        super.mo8854vIEcrQTnpuWeU(formatArr, j, j2, mediaPeriodId);
        if (this.f9847x6428a58a.f9860EcrQTnpuWeUzy != -9223372036854775807L) {
            if (this.f9844zyhKq.isEmpty()) {
                long j3 = this.f9857Cixm;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.f9854ixm;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            this.f9844zyhKq.add(new OutputStreamInfo(this.f9857Cixm, j2));
            return;
        }
        this.f9847x6428a58a = new OutputStreamInfo(-9223372036854775807L, j2);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final boolean m10284RSAaYbLdHg(long j, long j2) throws ExoPlaybackException {
        if (this.f9853MlCixm != null && this.f9852zyhK == null) {
            return false;
        }
        if (this.f9858tfZsNJMlCixm == 0 && getState() != 2) {
            return false;
        }
        if (this.f9853MlCixm == null) {
            Assertions.m8060lCixm(this.f9840vIEcrQTnpuWeU);
            ImageOutputBuffer imageOutputBufferMo8790zyhKqkFVOX = this.f9840vIEcrQTnpuWeU.mo8790zyhKqkFVOX();
            if (imageOutputBufferMo8790zyhKqkFVOX == null) {
                return false;
            }
            if (((ImageOutputBuffer) Assertions.m8060lCixm(imageOutputBufferMo8790zyhKqkFVOX)).m8776EcrQTnpuWeU()) {
                if (this.f9845LdHgwGPDjtfZ == 3) {
                    m10291xm();
                    Assertions.m8060lCixm(this.f9851YbLdHgwG);
                    m10287EcrQTnpuW();
                } else {
                    ((ImageOutputBuffer) Assertions.m8060lCixm(imageOutputBufferMo8790zyhKqkFVOX)).mo8799lCixm();
                    if (this.f9844zyhKq.isEmpty()) {
                        this.f9856Cixm = true;
                    }
                }
                return false;
            }
            Assertions.m8059fZsNJMl(imageOutputBufferMo8790zyhKqkFVOX.f9839LdHgwGPDjtfZsNJM, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f9853MlCixm = imageOutputBufferMo8790zyhKqkFVOX.f9839LdHgwGPDjtfZsNJM;
            ((ImageOutputBuffer) Assertions.m8060lCixm(imageOutputBufferMo8790zyhKqkFVOX)).mo8799lCixm();
        }
        if (!this.f9846SAaYbLdH || this.f9853MlCixm == null || this.f9852zyhK == null) {
            return false;
        }
        Assertions.m8060lCixm(this.f9851YbLdHgwG);
        Format format = this.f9851YbLdHgwG;
        int i = format.f7265Cixm;
        boolean z = ((i == 1 && format.f7255XoBRSAaYbLdHgw == 1) || i == -1 || format.f7255XoBRSAaYbLdHgw == -1) ? false : true;
        if (!this.f9852zyhK.m10297RSAaYb()) {
            TileInfo tileInfo = this.f9852zyhK;
            tileInfo.m10300oBRSAaY(z ? m10289Cixm(tileInfo.m10298ixm()) : (Bitmap) Assertions.m8060lCixm(this.f9853MlCixm));
        }
        if (!m10294oBRSAaYb(j, j2, (Bitmap) Assertions.m8060lCixm(this.f9852zyhK.m10296EcrQTnpuWeUzy()), this.f9852zyhK.m10299zyhKqkFVOX())) {
            return false;
        }
        m10282AaYbLdH(((TileInfo) Assertions.m8060lCixm(this.f9852zyhK)).m10299zyhKqkFVOX());
        this.f9858tfZsNJMlCixm = 3;
        if (!z || ((TileInfo) Assertions.m8060lCixm(this.f9852zyhK)).m10298ixm() == (((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7255XoBRSAaYbLdHgw * ((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7265Cixm) - 1) {
            this.f9853MlCixm = null;
        }
        this.f9852zyhK = this.f9843Cixm;
        this.f9843Cixm = null;
        return true;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m10285hKqkFVOXoB(TileInfo tileInfo) {
        return ((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7265Cixm == -1 || this.f9851YbLdHgwG.f7255XoBRSAaYbLdHgw == -1 || tileInfo.m10298ixm() == (((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7255XoBRSAaYbLdHgw * this.f9851YbLdHgwG.f7265Cixm) - 1;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final boolean m10286fZsNJMlCixm() {
        boolean z = getState() == 2;
        int i = this.f9858tfZsNJMlCixm;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m10287EcrQTnpuW() throws ExoPlaybackException {
        if (!m10293zyhK(this.f9851YbLdHgwG)) {
            throw m8863EcrQTnpuWeU(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f9851YbLdHgwG, 4005);
        }
        ImageDecoder imageDecoder = this.f9840vIEcrQTnpuWeU;
        if (imageDecoder != null) {
            imageDecoder.mo8789ixm();
        }
        this.f9840vIEcrQTnpuWeU = this.f9855VOXoBRSAaYb.mo10276EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m10288x30d4d93a(long j, DecoderInputBuffer decoderInputBuffer) {
        boolean z = true;
        if (decoderInputBuffer.m8776EcrQTnpuWeU()) {
            this.f9846SAaYbLdH = true;
            return;
        }
        TileInfo tileInfo = new TileInfo(this.f9841RSAaYbLdHg, decoderInputBuffer.f8654jtfZsNJMlC);
        this.f9843Cixm = tileInfo;
        this.f9841RSAaYbLdHg++;
        if (!this.f9846SAaYbLdH) {
            long jM10299zyhKqkFVOX = tileInfo.m10299zyhKqkFVOX();
            boolean z2 = jM10299zyhKqkFVOX - CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL <= j && j <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL + jM10299zyhKqkFVOX;
            TileInfo tileInfo2 = this.f9852zyhK;
            boolean z3 = tileInfo2 != null && tileInfo2.m10299zyhKqkFVOX() <= j && j < jM10299zyhKqkFVOX;
            boolean zM10285hKqkFVOXoB = m10285hKqkFVOXoB((TileInfo) Assertions.m8060lCixm(this.f9843Cixm));
            if (!z2 && !z3 && !zM10285hKqkFVOXoB) {
                z = false;
            }
            this.f9846SAaYbLdH = z;
            if (z3 && !z2) {
                return;
            }
        }
        this.f9852zyhK = this.f9843Cixm;
        this.f9843Cixm = null;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final Bitmap m10289Cixm(int i) {
        Assertions.m8060lCixm(this.f9853MlCixm);
        int width = this.f9853MlCixm.getWidth() / ((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7265Cixm;
        int height = this.f9853MlCixm.getHeight() / ((Format) Assertions.m8060lCixm(this.f9851YbLdHgwG)).f7255XoBRSAaYbLdHgw;
        int i2 = this.f9851YbLdHgwG.f7265Cixm;
        return Bitmap.createBitmap(this.f9853MlCixm, (i % i2) * width, (i / i2) * height, width, height);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f9851YbLdHgwG = null;
        this.f9847x6428a58a = OutputStreamInfo.f9859ixm;
        this.f9844zyhKq.clear();
        m10291xm();
        this.f9849Cixm.mo10281zyhKqkFVOX();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public void mo8865LdHgwGPDjtfZ() {
        m10291xm();
        m10295jtfZsNJMl(1);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m10290kFVOXoBRSAaY(long j) {
        if (this.f9846SAaYbLdH && this.f9852zyhK != null) {
            return false;
        }
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        ImageDecoder imageDecoder = this.f9840vIEcrQTnpuWeU;
        if (imageDecoder == null || this.f9845LdHgwGPDjtfZ == 3 || this.f9848YbLdHgwGPDjtfZsN) {
            return false;
        }
        if (this.f9842 == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) imageDecoder.mo8792oBRSAaY();
            this.f9842 = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f9845LdHgwGPDjtfZ == 2) {
            Assertions.m8060lCixm(this.f9842);
            this.f9842.m8779ixm(4);
            ((ImageDecoder) Assertions.m8060lCixm(this.f9840vIEcrQTnpuWeU)).m10279jtfZsNJMlC(this.f9842);
            this.f9842 = null;
            this.f9845LdHgwGPDjtfZ = 3;
            return false;
        }
        int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9842, 0);
        if (iM8878Cixm == -5) {
            this.f9851YbLdHgwG = (Format) Assertions.m8060lCixm(formatHolderM8875OXoBRSAa.f9013EcrQTnpuWeUzy);
            this.f9845LdHgwGPDjtfZ = 2;
            return true;
        }
        if (iM8878Cixm != -4) {
            if (iM8878Cixm == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f9842.m8795sNJMlCixm();
        boolean z = ((ByteBuffer) Assertions.m8060lCixm(this.f9842.f8649RSAaY)).remaining() > 0 || ((DecoderInputBuffer) Assertions.m8060lCixm(this.f9842)).m8776EcrQTnpuWeU();
        if (z) {
            ((ImageDecoder) Assertions.m8060lCixm(this.f9840vIEcrQTnpuWeU)).m10279jtfZsNJMlC((DecoderInputBuffer) Assertions.m8060lCixm(this.f9842));
            this.f9841RSAaYbLdHg = 0;
        }
        m10288x30d4d93a(j, (DecoderInputBuffer) Assertions.m8060lCixm(this.f9842));
        if (((DecoderInputBuffer) Assertions.m8060lCixm(this.f9842)).m8776EcrQTnpuWeU()) {
            this.f9848YbLdHgwGPDjtfZsN = true;
            this.f9842 = null;
            return false;
        }
        this.f9857Cixm = Math.max(this.f9857Cixm, ((DecoderInputBuffer) Assertions.m8060lCixm(this.f9842)).f8654jtfZsNJMlC);
        if (z) {
            this.f9842 = null;
        } else {
            ((DecoderInputBuffer) Assertions.m8060lCixm(this.f9842)).mo8780YbLdHgwGPDjtfZsN();
        }
        return !this.f9846SAaYbLdH;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) {
        m10295jtfZsNJMl(1);
        this.f9856Cixm = false;
        this.f9848YbLdHgwGPDjtfZsN = false;
        this.f9853MlCixm = null;
        this.f9852zyhK = null;
        this.f9843Cixm = null;
        this.f9846SAaYbLdH = false;
        this.f9842 = null;
        ImageDecoder imageDecoder = this.f9840vIEcrQTnpuWeU;
        if (imageDecoder != null) {
            imageDecoder.flush();
        }
        this.f9844zyhKq.clear();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        this.f9858tfZsNJMlCixm = z2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m10291xm() {
        this.f9842 = null;
        this.f9845LdHgwGPDjtfZ = 0;
        this.f9857Cixm = -9223372036854775807L;
        ImageDecoder imageDecoder = this.f9840vIEcrQTnpuWeU;
        if (imageDecoder != null) {
            imageDecoder.mo8789ixm();
            this.f9840vIEcrQTnpuWeU = null;
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m10292qkFVOXoB(ImageOutput imageOutput) {
        this.f9849Cixm = m10283JMlC(imageOutput);
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo9423zyhKqkFVOX(Format format) {
        return this.f9855VOXoBRSAaYb.mo10278zyhKqkFVOX(format);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final boolean m10293zyhK(Format format) {
        int iMo10278zyhKqkFVOX = this.f9855VOXoBRSAaYb.mo10278zyhKqkFVOX(format);
        return iMo10278zyhKqkFVOX == AbstractC0845kf.m20635ixm(4) || iMo10278zyhKqkFVOX == AbstractC0845kf.m20635ixm(3);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public void mo8890ixm() {
        m10291xm();
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) throws ExoPlaybackException {
        if (this.f9856Cixm) {
            return;
        }
        if (this.f9851YbLdHgwG == null) {
            FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
            this.f9850sNJMlCixm.mo8780YbLdHgwGPDjtfZsN();
            int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9850sNJMlCixm, 2);
            if (iM8878Cixm != -5) {
                if (iM8878Cixm == -4) {
                    Assertions.m8065qkFVOXoBRSAaY(this.f9850sNJMlCixm.m8776EcrQTnpuWeU());
                    this.f9848YbLdHgwGPDjtfZsN = true;
                    this.f9856Cixm = true;
                    return;
                }
                return;
            }
            this.f9851YbLdHgwG = (Format) Assertions.m8060lCixm(formatHolderM8875OXoBRSAa.f9013EcrQTnpuWeUzy);
            m10287EcrQTnpuW();
        }
        try {
            TraceUtil.m8312zyhKqkFVOX("drainAndFeedDecoder");
            while (m10284RSAaYbLdHg(j, j2)) {
            }
            while (m10290kFVOXoBRSAaY(j)) {
            }
            TraceUtil.m8311EcrQTnpuWeUzy();
        } catch (ImageDecoderException e) {
            throw m8863EcrQTnpuWeU(e, null, 4003);
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean m10294oBRSAaYb(long j, long j2, Bitmap bitmap, long j3) {
        long j4 = j3 - j;
        if (!m10286fZsNJMlCixm() && j4 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            return false;
        }
        this.f9849Cixm.mo10280EcrQTnpuWeUzy(j3 - this.f9847x6428a58a.f9860EcrQTnpuWeUzy, bitmap);
        return true;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m10295jtfZsNJMl(int i) {
        this.f9858tfZsNJMlCixm = Math.min(this.f9858tfZsNJMlCixm, i);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i != 15) {
            super.mo8900hKqkFVOX(i, obj);
        } else {
            m10292qkFVOXoB(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }
}
