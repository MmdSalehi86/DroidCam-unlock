package androidx.media3.exoplayer.video;

import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC1586lCixm;
import com.inmobi.media.core.config.models.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class DecoderVideoRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public Object f11348vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f11349RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f11350hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f11351fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public long f11352EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Surface f11353;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f11354x30d4d93a;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int f11355Cixm;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public VideoSize f11356AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final VideoRendererEventListener.EventDispatcher f11357zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public DecoderInputBuffer f11358LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public int f11359kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public DrmSession f11360SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Format f11361x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final TimedValueQueue f11362YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public VideoDecoderOutputBufferRenderer f11363Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public long f11364HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final int f11365sNJMlCixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f11366xm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f11367YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f11368qkFVOXoB;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public DrmSession f11369zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public long f11370sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public VideoFrameMetadataListener f11371MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Format f11372ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public long f11373JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final long f11374VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final DecoderInputBuffer f11375Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public Decoder f11376Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public VideoDecoderOutputBuffer f11377tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public DecoderCounters f11378oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public long f11379oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f11380jtfZsNJMl;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    private boolean m11756RSAaYbLdHg(long j, long j2) throws ExoPlaybackException {
        if (this.f11377tfZsNJMlCixm == null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm)).mo8790zyhKqkFVOX();
            this.f11377tfZsNJMlCixm = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            DecoderCounters decoderCounters = this.f11378oBRSAaYbLdHgwGPD;
            int i = decoderCounters.f8730jtfZsNJMlC;
            int i2 = videoDecoderOutputBuffer.f8657VOXoBRSAa;
            decoderCounters.f8730jtfZsNJMlC = i + i2;
            this.f11351fZsNJMlCixm -= i2;
        }
        if (!this.f11377tfZsNJMlCixm.m8776EcrQTnpuWeU()) {
            boolean zM11787Cixm = m11787Cixm(j, j2);
            if (zM11787Cixm) {
                m11773LdHgwGPDj(((VideoDecoderOutputBuffer) Assertions.m8066oBRSAaY(this.f11377tfZsNJMlCixm)).f8659EcrQTnpuWeUz);
                this.f11377tfZsNJMlCixm = null;
            }
            return zM11787Cixm;
        }
        if (this.f11355Cixm == 2) {
            m11778puWeUzyh();
            m11761xm();
        } else {
            this.f11377tfZsNJMlCixm.mo8799lCixm();
            this.f11377tfZsNJMlCixm = null;
            this.f11354x30d4d93a = true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    private void m11757fZsNJMlCixm() {
        if (this.f11359kFVOXoBRSAaY != 3) {
            this.f11359kFVOXoBRSAaY = 3;
            Object obj = this.f11348vIEcrQTnpuWeU;
            if (obj != null) {
                this.f11357zyhKq.m11961zyhKqkFVOX(obj);
            }
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static boolean m11758x30d4d93a(long j) {
        return j < -500000;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    private void m11759AaYbLdH(int i) {
        this.f11359kFVOXoBRSAaY = Math.min(this.f11359kFVOXoBRSAaY, i);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    private void m11760HgwGPDjtf() {
        Object obj;
        if (this.f11359kFVOXoBRSAaY != 3 || (obj = this.f11348vIEcrQTnpuWeU) == null) {
            return;
        }
        this.f11357zyhKq.m11961zyhKqkFVOX(obj);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m11761xm() throws ExoPlaybackException {
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY;
        if (this.f11376Cixm != null) {
            return;
        }
        m11763EcrQTnpuWeUzyhK(this.f11369zyhK);
        DrmSession drmSession = this.f11360SAaYbLdH;
        if (drmSession != null) {
            cryptoConfigMo10137qkFVOXoBRSAaY = drmSession.mo10137qkFVOXoBRSAaY();
            if (cryptoConfigMo10137qkFVOXoBRSAaY == null && this.f11360SAaYbLdH.getError() == null) {
                return;
            }
        } else {
            cryptoConfigMo10137qkFVOXoBRSAaY = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Decoder decoderM11774Cixm = m11774Cixm((Format) Assertions.m8066oBRSAaY(this.f11361x6428a58a), cryptoConfigMo10137qkFVOXoBRSAaY);
            this.f11376Cixm = decoderM11774Cixm;
            decoderM11774Cixm.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
            m11793x9b5a29ab(this.f11367YbLdHgwG);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f11357zyhKq.m11958YbLdHgwGPDjtfZsN(((Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm)).getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f11378oBRSAaYbLdHgwGPD.f8728zyhKqkFVOX++;
        } catch (DecoderException e) {
            Log.m8163RSAaYb("DecoderVideoRenderer", "Video codec error", e);
            this.f11357zyhKq.m11954DjtfZsNJMl(e);
            throw m8863EcrQTnpuWeU(e, this.f11361x6428a58a, 4001);
        } catch (OutOfMemoryError e2) {
            throw m8863EcrQTnpuWeU(e2, this.f11361x6428a58a, 4001);
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    private void m11762qkFVOXoB() {
        if (this.f11366xm > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f11357zyhKq.m11959zyhKq(this.f11366xm, jElapsedRealtime - this.f11379oBRSAaYb);
            this.f11366xm = 0;
            this.f11379oBRSAaYb = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    private void m11763EcrQTnpuWeUzyhK(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f11360SAaYbLdH, drmSession);
        this.f11360SAaYbLdH = drmSession;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    private void m11764qkFVOXoBRSAaY(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f11369zyhK, drmSession);
        this.f11369zyhK = drmSession;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    private boolean m11765JMlC() throws ExoPlaybackException {
        Decoder decoder = this.f11376Cixm;
        if (decoder == null || this.f11355Cixm == 2 || this.f11380jtfZsNJMl) {
            return false;
        }
        if (this.f11358LdHgwGPDjtfZ == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.mo8792oBRSAaY();
            this.f11358LdHgwGPDjtfZ = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        DecoderInputBuffer decoderInputBuffer2 = (DecoderInputBuffer) Assertions.m8066oBRSAaY(this.f11358LdHgwGPDjtfZ);
        if (this.f11355Cixm == 1) {
            decoderInputBuffer2.m8779ixm(4);
            ((Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm)).mo8791qkFVOXoBRSAaY(decoderInputBuffer2);
            this.f11358LdHgwGPDjtfZ = null;
            this.f11355Cixm = 2;
            return false;
        }
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, decoderInputBuffer2, 0);
        if (iM8878Cixm == -5) {
            m11769yhKqkFVOXoB(formatHolderM8875OXoBRSAa);
            return true;
        }
        if (iM8878Cixm != -4) {
            if (iM8878Cixm == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (decoderInputBuffer2.m8776EcrQTnpuWeU()) {
            this.f11380jtfZsNJMl = true;
            ((Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm)).mo8791qkFVOXoBRSAaY(decoderInputBuffer2);
            this.f11358LdHgwGPDjtfZ = null;
            return false;
        }
        if (this.f11350hKqkFVOXoB) {
            this.f11362YbLdHgwGPDjtfZsN.m8296zyhKqkFVOX(decoderInputBuffer2.f8654jtfZsNJMlC, (Format) Assertions.m8066oBRSAaY(this.f11361x6428a58a));
            this.f11350hKqkFVOXoB = false;
        }
        decoderInputBuffer2.m8795sNJMlCixm();
        decoderInputBuffer2.f8652EcrQTnpuWeUz = this.f11361x6428a58a;
        m11788HgwGPDjtfZsNJMl(decoderInputBuffer2);
        ((Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm)).mo8791qkFVOXoBRSAaY(decoderInputBuffer2);
        this.f11351fZsNJMlCixm++;
        this.f11349RSAaYbLdHg = true;
        this.f11378oBRSAaYbLdHgwGPD.f8726ixm++;
        this.f11358LdHgwGPDjtfZ = null;
        return true;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    private void m11766oBRSAaYbLdHgwGPD() {
        VideoSize videoSize = this.f11356AaYbLdH;
        if (videoSize != null) {
            this.f11357zyhKq.m11957ixm(videoSize);
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static boolean m11767jtfZsNJMl(long j) {
        return j < -30000;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        if (this.f11361x6428a58a != null && ((m8880sNJMlCixm() || this.f11377tfZsNJMlCixm != null) && (this.f11359kFVOXoBRSAaY == 3 || !m11770hKqkFVOXoB()))) {
            this.f11352EcrQTnpuW = -9223372036854775807L;
            return true;
        }
        if (this.f11352EcrQTnpuW == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f11352EcrQTnpuW) {
            return true;
        }
        this.f11352EcrQTnpuW = -9223372036854775807L;
        return false;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f11354x30d4d93a;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f11364HgwGPDjtf = j2;
        super.mo8854vIEcrQTnpuWeU(formatArr, j, j2, mediaPeriodId);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m11768yhKqkFVOX() {
        this.f11356AaYbLdH = null;
        m11759AaYbLdH(1);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public void m11769yhKqkFVOXoB(FormatHolder formatHolder) throws ExoPlaybackException {
        this.f11350hKqkFVOXoB = true;
        Format format = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
        m11764qkFVOXoBRSAaY(formatHolder.f9014zyhKqkFVOX);
        Format format2 = this.f11361x6428a58a;
        this.f11361x6428a58a = format;
        Decoder decoder = this.f11376Cixm;
        if (decoder == null) {
            m11761xm();
            this.f11357zyhKq.m11953EcrQTnpuWeU((Format) Assertions.m8066oBRSAaY(this.f11361x6428a58a), null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f11369zyhK != this.f11360SAaYbLdH ? new DecoderReuseEvaluation(decoder.getName(), (Format) Assertions.m8066oBRSAaY(format2), format, 0, 128) : m11784zyhK(decoder.getName(), (Format) Assertions.m8066oBRSAaY(format2), format);
        if (decoderReuseEvaluation.f8734RSAaYb == 0) {
            if (this.f11349RSAaYbLdHg) {
                this.f11355Cixm = 1;
            } else {
                m11778puWeUzyh();
                m11761xm();
            }
        }
        this.f11357zyhKq.m11953EcrQTnpuWeU((Format) Assertions.m8066oBRSAaY(this.f11361x6428a58a), decoderReuseEvaluation);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m11770hKqkFVOXoB() {
        return this.f11367YbLdHgwG != -1;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public void m11771EcrQTnpuW() throws ExoPlaybackException {
        this.f11351fZsNJMlCixm = 0;
        if (this.f11355Cixm != 0) {
            m11778puWeUzyh();
            m11761xm();
            return;
        }
        this.f11358LdHgwGPDjtfZ = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f11377tfZsNJMlCixm;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.mo8799lCixm();
            this.f11377tfZsNJMlCixm = null;
        }
        Decoder decoder = (Decoder) Assertions.m8066oBRSAaY(this.f11376Cixm);
        decoder.flush();
        decoder.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
        this.f11349RSAaYbLdHg = false;
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public boolean m11772lCixm(long j, long j2) {
        return m11767jtfZsNJMl(j);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public void m11773LdHgwGPDj(long j) {
        this.f11351fZsNJMlCixm--;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public abstract Decoder m11774Cixm(Format format, CryptoConfig cryptoConfig);

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void m11775kFVOXoB(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f11378oBRSAaYbLdHgwGPD.f8730jtfZsNJMlC++;
        videoDecoderOutputBuffer.mo8799lCixm();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f11361x6428a58a = null;
        this.f11356AaYbLdH = null;
        m11759AaYbLdH(0);
        try {
            m11764qkFVOXoBRSAaY(null);
            m11778puWeUzyh();
        } finally {
            this.f11357zyhKq.m11956qkFVOXoB(this.f11378oBRSAaYbLdHgwGPD);
        }
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m11776fZsNJMlCix(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f11371MlCixm;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo9106oBRSAaY(j, m8867XoBRSAaYbLdHgw().nanoTime(), format, null);
        }
        this.f11370sNJMlC = Util.m8364zyhKq(SystemClock.elapsedRealtime());
        int i = videoDecoderOutputBuffer.f8682LdHgwGPDjtfZsNJM;
        boolean z = i == 1 && this.f11353 != null;
        boolean z2 = i == 0 && this.f11363Cixm != null;
        if (!z2 && !z) {
            m11780kFVOXoBRSAaY(videoDecoderOutputBuffer);
            return;
        }
        m11786sNJMlC(videoDecoderOutputBuffer.f8683jtfZsNJMlC, videoDecoderOutputBuffer.f8679zyhKqkFVO);
        if (z2) {
            ((VideoDecoderOutputBufferRenderer) Assertions.m8066oBRSAaY(this.f11363Cixm)).setOutputBuffer(videoDecoderOutputBuffer);
        } else {
            m11782hKqkFVO(videoDecoderOutputBuffer, (Surface) Assertions.m8066oBRSAaY(this.f11353));
        }
        this.f11368qkFVOXoB = 0;
        this.f11378oBRSAaYbLdHgwGPD.f8732oBRSAaY++;
        m11757fZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m11777JMlC(Object obj) {
        if (obj instanceof Surface) {
            this.f11353 = (Surface) obj;
            this.f11363Cixm = null;
            this.f11367YbLdHgwG = 1;
        } else if (obj instanceof VideoDecoderOutputBufferRenderer) {
            this.f11353 = null;
            this.f11363Cixm = (VideoDecoderOutputBufferRenderer) obj;
            this.f11367YbLdHgwG = 0;
        } else {
            this.f11353 = null;
            this.f11363Cixm = null;
            this.f11367YbLdHgwG = -1;
            obj = null;
        }
        if (this.f11348vIEcrQTnpuWeU == obj) {
            if (obj != null) {
                m11790bLdHgwGPDjtfZs();
                return;
            }
            return;
        }
        this.f11348vIEcrQTnpuWeU = obj;
        if (obj == null) {
            m11768yhKqkFVOX();
            return;
        }
        if (this.f11376Cixm != null) {
            m11793x9b5a29ab(this.f11367YbLdHgwG);
        }
        m11789Cixm();
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m11778puWeUzyh() {
        this.f11358LdHgwGPDjtfZ = null;
        this.f11377tfZsNJMlCixm = null;
        this.f11355Cixm = 0;
        this.f11349RSAaYbLdHg = false;
        this.f11351fZsNJMlCixm = 0;
        Decoder decoder = this.f11376Cixm;
        if (decoder != null) {
            this.f11378oBRSAaYbLdHgwGPD.f8721EcrQTnpuWeUzy++;
            decoder.mo8789ixm();
            this.f11357zyhKq.m11952DjtfZs(this.f11376Cixm.getName());
            this.f11376Cixm = null;
        }
        m11763EcrQTnpuWeUzyhK(null);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public boolean m11779tfZsNJ(long j, long j2) {
        return m11758x30d4d93a(j);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void m11780kFVOXoBRSAaY(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        m11781TnpuWeUzyhK(0, 1);
        videoDecoderOutputBuffer.mo8799lCixm();
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public void m11781TnpuWeUzyhK(int i, int i2) {
        DecoderCounters decoderCounters = this.f11378oBRSAaYbLdHgwGPD;
        decoderCounters.f8727puWeUzyhK += i;
        int i3 = i + i2;
        decoderCounters.f8731qkFVOXoBRSAaY += i3;
        this.f11366xm += i3;
        int i4 = this.f11368qkFVOXoB + i3;
        this.f11368qkFVOXoB = i4;
        decoderCounters.f8725lCixm = Math.max(i4, decoderCounters.f8725lCixm);
        int i5 = this.f11365sNJMlCixm;
        if (i5 <= 0 || this.f11366xm < i5) {
            return;
        }
        m11762qkFVOXoB();
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public abstract void m11782hKqkFVO(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface);

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m11783zyhKq() {
        this.f11352EcrQTnpuW = this.f11374VOXoBRSAaYb > 0 ? SystemClock.elapsedRealtime() + this.f11374VOXoBRSAaYb : -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) throws ExoPlaybackException {
        this.f11380jtfZsNJMl = false;
        this.f11354x30d4d93a = false;
        m11759AaYbLdH(1);
        this.f11373JMlC = -9223372036854775807L;
        this.f11368qkFVOXoB = 0;
        if (this.f11376Cixm != null) {
            m11771EcrQTnpuW();
        }
        if (z) {
            m11783zyhKq();
        } else {
            this.f11352EcrQTnpuW = -9223372036854775807L;
        }
        this.f11362YbLdHgwGPDjtfZsN.m8294ixm();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f11378oBRSAaYbLdHgwGPD = decoderCounters;
        this.f11357zyhKq.m11955RSAaYbLdHgwGP(decoderCounters);
        this.f11359kFVOXoBRSAaY = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo8884YbLdHgwG() {
        this.f11352EcrQTnpuW = -9223372036854775807L;
        m11762qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public DecoderReuseEvaluation m11784zyhK(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public boolean m11785EcrQTnpuWeUzy(long j, long j2) {
        return m11767jtfZsNJMl(j) && j2 > 100000;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m11786sNJMlC(int i, int i2) {
        VideoSize videoSize = this.f11356AaYbLdH;
        if (videoSize != null && videoSize.f7968zyhKqkFVOX == i && videoSize.f7965EcrQTnpuWeUzy == i2) {
            return;
        }
        VideoSize videoSize2 = new VideoSize(i, i2);
        this.f11356AaYbLdH = videoSize2;
        this.f11357zyhKq.m11957ixm(videoSize2);
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final boolean m11787Cixm(long j, long j2) {
        if (this.f11373JMlC == -9223372036854775807L) {
            this.f11373JMlC = j;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) Assertions.m8066oBRSAaY(this.f11377tfZsNJMlCixm);
        long j3 = videoDecoderOutputBuffer.f8659EcrQTnpuWeUz;
        long j4 = j3 - j;
        if (!m11770hKqkFVOXoB()) {
            if (!m11767jtfZsNJMl(j4)) {
                return false;
            }
            m11775kFVOXoB(videoDecoderOutputBuffer);
            return true;
        }
        Format format = (Format) this.f11362YbLdHgwGPDjtfZsN.m8292fZsNJMl(j3);
        if (format != null) {
            this.f11372ixm = format;
        } else if (this.f11372ixm == null) {
            this.f11372ixm = (Format) this.f11362YbLdHgwGPDjtfZsN.m8293lCixm();
        }
        long j5 = j3 - this.f11364HgwGPDjtf;
        if (m11791fZsNJMl(j4)) {
            m11776fZsNJMlCix(videoDecoderOutputBuffer, j5, (Format) Assertions.m8066oBRSAaY(this.f11372ixm));
            return true;
        }
        if (getState() != 2 || j == this.f11373JMlC || (m11779tfZsNJ(j4, j2) && m11792oBRSAaYb(j))) {
            return false;
        }
        if (m11772lCixm(j4, j2)) {
            m11780kFVOXoBRSAaY(videoDecoderOutputBuffer);
            return true;
        }
        if (j4 < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            m11776fZsNJMlCix(videoDecoderOutputBuffer, j5, (Format) Assertions.m8066oBRSAaY(this.f11372ixm));
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public void m11788HgwGPDjtfZsNJMl(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo8893jtfZsNJMlC() {
        if (this.f11359kFVOXoBRSAaY == 0) {
            this.f11359kFVOXoBRSAaY = 1;
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) throws ExoPlaybackException {
        if (this.f11354x30d4d93a) {
            return;
        }
        if (this.f11361x6428a58a == null) {
            FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
            this.f11375Cixm.mo8780YbLdHgwGPDjtfZsN();
            int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f11375Cixm, 2);
            if (iM8878Cixm != -5) {
                if (iM8878Cixm == -4) {
                    Assertions.m8065qkFVOXoBRSAaY(this.f11375Cixm.m8776EcrQTnpuWeU());
                    this.f11380jtfZsNJMl = true;
                    this.f11354x30d4d93a = true;
                    return;
                }
                return;
            }
            m11769yhKqkFVOXoB(formatHolderM8875OXoBRSAa);
        }
        m11761xm();
        if (this.f11376Cixm != null) {
            try {
                TraceUtil.m8312zyhKqkFVOX("drainAndFeed");
                while (m11756RSAaYbLdHg(j, j2)) {
                }
                while (m11765JMlC()) {
                }
                TraceUtil.m8311EcrQTnpuWeUzy();
                this.f11378oBRSAaYbLdHgwGPD.m8902ixm();
            } catch (DecoderException e) {
                Log.m8163RSAaYb("DecoderVideoRenderer", "Video codec error", e);
                this.f11357zyhKq.m11954DjtfZsNJMl(e);
                throw m8863EcrQTnpuWeU(e, this.f11361x6428a58a, 4003);
            }
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m11789Cixm() {
        m11766oBRSAaYbLdHgwGPD();
        m11759AaYbLdH(1);
        if (getState() == 2) {
            m11783zyhKq();
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m11790bLdHgwGPDjtfZs() {
        m11766oBRSAaYbLdHgwGPD();
        m11760HgwGPDjtf();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo8899tfZsNJMlCixm() {
        this.f11366xm = 0;
        this.f11379oBRSAaYb = SystemClock.elapsedRealtime();
        this.f11370sNJMlC = Util.m8364zyhKq(SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final boolean m11791fZsNJMl(long j) {
        boolean z = getState() == 2;
        int i = this.f11359kFVOXoBRSAaY;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return z && m11785EcrQTnpuWeUzy(j, Util.m8364zyhKq(SystemClock.elapsedRealtime()) - this.f11370sNJMlC);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean m11792oBRSAaYb(long j) throws ExoPlaybackException {
        int iM8871SAaYbLdH = m8871SAaYbLdH(j);
        if (iM8871SAaYbLdH == 0) {
            return false;
        }
        this.f11378oBRSAaYbLdHgwGPD.f8724fZsNJMl++;
        m11781TnpuWeUzyhK(iM8871SAaYbLdH, this.f11351fZsNJMlCixm);
        m11771EcrQTnpuW();
        return true;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public abstract void m11793x9b5a29ab(int i);

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i == 1) {
            m11777JMlC(obj);
        } else if (i == 7) {
            this.f11371MlCixm = (VideoFrameMetadataListener) obj;
        } else {
            super.mo8900hKqkFVOX(i, obj);
        }
    }
}
