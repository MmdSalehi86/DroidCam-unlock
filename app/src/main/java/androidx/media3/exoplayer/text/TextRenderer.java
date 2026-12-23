package androidx.media3.exoplayer.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.text.CueDecoder;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final Handler f10912vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public long f10913RSAaYbLdHg;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final TextOutput f10914;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public long f10915Cixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public CuesResolver f10916zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public SubtitleOutputBuffer f10917LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public long f10918kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f10919SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f10920x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final SubtitleDecoderFactory f10921YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final FormatHolder f10922Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final DecoderInputBuffer f10923sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f10924YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public Format f10925zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f10926MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public SubtitleDecoder f10927ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean f10928JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final CueDecoder f10929VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f10930Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public SubtitleInputBuffer f10931Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public SubtitleOutputBuffer f10932tfZsNJMlCixm;

    public TextRenderer(TextOutput textOutput, Looper looper) {
        this(textOutput, looper, SubtitleDecoderFactory.f10910zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static boolean m11388x30d4d93a(Format format) {
        return Objects.equals(format.f7273zyhKq, "application/x-media3-cues");
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    private long m11389JMlC(long j) {
        Assertions.m8065qkFVOXoBRSAaY(j != -9223372036854775807L);
        Assertions.m8065qkFVOXoBRSAaY(this.f10915Cixm != -9223372036854775807L);
        return j - this.f10915Cixm;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        m11404jtfZsNJMl((CueGroup) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f10919SAaYbLdH;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f10915Cixm = j2;
        Format format = formatArr[0];
        this.f10925zyhK = format;
        if (m11388x30d4d93a(format)) {
            this.f10916zyhKq = this.f10925zyhK.f7252EcrQTnpuWeU == 1 ? new MergingCuesResolver() : new ReplacingCuesResolver();
            return;
        }
        m11400zyhK();
        if (this.f10927ixm != null) {
            this.f10920x6428a58a = 1;
        } else {
            m11391hKqkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final long m11390RSAaYbLdHg(long j) {
        int iMo12766RSAaYb = this.f10917LdHgwGPDjtfZ.mo12766RSAaYb(j);
        if (iMo12766RSAaYb == 0 || this.f10917LdHgwGPDjtfZ.mo12767lCixm() == 0) {
            return this.f10917LdHgwGPDjtfZ.f8659EcrQTnpuWeUz;
        }
        if (iMo12766RSAaYb != -1) {
            return this.f10917LdHgwGPDjtfZ.mo12769oBRSAaY(iMo12766RSAaYb - 1);
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f10917LdHgwGPDjtfZ;
        return subtitleOutputBuffer.mo12769oBRSAaY(subtitleOutputBuffer.mo12767lCixm() - 1);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void m11391hKqkFVOXoB() {
        this.f10930Cixm = true;
        SubtitleDecoder subtitleDecoderMo11386EcrQTnpuWeUzy = this.f10921YbLdHgwGPDjtfZsN.mo11386EcrQTnpuWeUzy((Format) Assertions.m8066oBRSAaY(this.f10925zyhK));
        this.f10927ixm = subtitleDecoderMo11386EcrQTnpuWeUzy;
        subtitleDecoderMo11386EcrQTnpuWeUzy.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m11392fZsNJMlCixm(long j) {
        boolean z;
        this.f10913RSAaYbLdHg = j;
        if (this.f10932tfZsNJMlCixm == null) {
            ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo12777RSAaYb(j);
            try {
                this.f10932tfZsNJMlCixm = (SubtitleOutputBuffer) ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo8790zyhKqkFVOX();
            } catch (SubtitleDecoderException e) {
                m11393EcrQTnpuW(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f10917LdHgwGPDjtfZ != null) {
            long jM11396kFVOXoBRSAaY = m11396kFVOXoBRSAaY();
            z = false;
            while (jM11396kFVOXoBRSAaY <= j) {
                this.f10924YbLdHgwG++;
                jM11396kFVOXoBRSAaY = m11396kFVOXoBRSAaY();
                z = true;
            }
        } else {
            z = false;
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f10932tfZsNJMlCixm;
        if (subtitleOutputBuffer != null) {
            if (subtitleOutputBuffer.m8776EcrQTnpuWeU()) {
                if (!z && m11396kFVOXoBRSAaY() == Long.MAX_VALUE) {
                    if (this.f10920x6428a58a == 2) {
                        m11401sNJMlC();
                    } else {
                        m11403oBRSAaYb();
                        this.f10919SAaYbLdH = true;
                    }
                }
            } else if (subtitleOutputBuffer.f8659EcrQTnpuWeUz <= j) {
                SubtitleOutputBuffer subtitleOutputBuffer2 = this.f10917LdHgwGPDjtfZ;
                if (subtitleOutputBuffer2 != null) {
                    subtitleOutputBuffer2.mo8799lCixm();
                }
                this.f10924YbLdHgwG = subtitleOutputBuffer.mo12766RSAaYb(j);
                this.f10917LdHgwGPDjtfZ = subtitleOutputBuffer;
                this.f10932tfZsNJMlCixm = null;
                z = true;
            }
        }
        if (z) {
            Assertions.m8066oBRSAaY(this.f10917LdHgwGPDjtfZ);
            m11402oBRSAaYbLdHgwGPD(new CueGroup(this.f10917LdHgwGPDjtfZ.mo12768puWeUzyhK(j), m11389JMlC(m11390RSAaYbLdHg(j))));
        }
        if (this.f10920x6428a58a == 2) {
            return;
        }
        while (!this.f10926MlCixm) {
            try {
                SubtitleInputBuffer subtitleInputBuffer = this.f10931Cixm;
                if (subtitleInputBuffer == null) {
                    subtitleInputBuffer = (SubtitleInputBuffer) ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo8792oBRSAaY();
                    if (subtitleInputBuffer == null) {
                        return;
                    } else {
                        this.f10931Cixm = subtitleInputBuffer;
                    }
                }
                if (this.f10920x6428a58a == 1) {
                    subtitleInputBuffer.m8779ixm(4);
                    ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo8791qkFVOXoBRSAaY(subtitleInputBuffer);
                    this.f10931Cixm = null;
                    this.f10920x6428a58a = 2;
                    return;
                }
                int iM8878Cixm = m8878Cixm(this.f10922Cixm, subtitleInputBuffer, 0);
                if (iM8878Cixm == -4) {
                    if (subtitleInputBuffer.m8776EcrQTnpuWeU()) {
                        this.f10926MlCixm = true;
                        this.f10930Cixm = false;
                    } else {
                        Format format = this.f10922Cixm.f9013EcrQTnpuWeUzy;
                        if (format == null) {
                            return;
                        }
                        subtitleInputBuffer.f12663EcrQTnpuWeU = format.f7261DjtfZsNJMl;
                        subtitleInputBuffer.m8795sNJMlCixm();
                        this.f10930Cixm &= !subtitleInputBuffer.m8781OXoBRSAaYbL();
                    }
                    if (!this.f10930Cixm) {
                        ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo8791qkFVOXoBRSAaY(subtitleInputBuffer);
                        this.f10931Cixm = null;
                    }
                } else if (iM8878Cixm == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                m11393EcrQTnpuW(e2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m11393EcrQTnpuW(SubtitleDecoderException subtitleDecoderException) {
        Log.m8163RSAaYb("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f10925zyhK, subtitleDecoderException);
        m11394Cixm();
        m11401sNJMlC();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m11394Cixm() {
        m11402oBRSAaYbLdHgwGPD(new CueGroup(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), m11389JMlC(this.f10913RSAaYbLdHg)));
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m11395AaYbLdH(long j) {
        if (this.f10926MlCixm || m8878Cixm(this.f10922Cixm, this.f10923sNJMlCixm, 0) != -4) {
            return false;
        }
        if (this.f10923sNJMlCixm.m8776EcrQTnpuWeU()) {
            this.f10926MlCixm = true;
            return false;
        }
        this.f10923sNJMlCixm.m8795sNJMlCixm();
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(this.f10923sNJMlCixm.f8649RSAaY);
        CuesWithTiming cuesWithTimingM12761zyhKqkFVOX = this.f10929VOXoBRSAaYb.m12761zyhKqkFVOX(this.f10923sNJMlCixm.f8654jtfZsNJMlC, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f10923sNJMlCixm.mo8780YbLdHgwGPDjtfZsN();
        return this.f10916zyhKq.mo11379ixm(cuesWithTimingM12761zyhKqkFVOX, j);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f10925zyhK = null;
        this.f10918kFVOXoBRSAaY = -9223372036854775807L;
        m11394Cixm();
        this.f10915Cixm = -9223372036854775807L;
        this.f10913RSAaYbLdHg = -9223372036854775807L;
        if (this.f10927ixm != null) {
            m11398xm();
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final long m11396kFVOXoBRSAaY() {
        if (this.f10924YbLdHgwG == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.m8066oBRSAaY(this.f10917LdHgwGPDjtfZ);
        if (this.f10924YbLdHgwG >= this.f10917LdHgwGPDjtfZ.mo12767lCixm()) {
            return Long.MAX_VALUE;
        }
        return this.f10917LdHgwGPDjtfZ.mo12769oBRSAaY(this.f10924YbLdHgwG);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) {
        this.f10913RSAaYbLdHg = j;
        CuesResolver cuesResolver = this.f10916zyhKq;
        if (cuesResolver != null) {
            cuesResolver.clear();
        }
        m11394Cixm();
        this.f10926MlCixm = false;
        this.f10919SAaYbLdH = false;
        this.f10918kFVOXoBRSAaY = -9223372036854775807L;
        Format format = this.f10925zyhK;
        if (format == null || m11388x30d4d93a(format)) {
            return;
        }
        if (this.f10920x6428a58a != 0) {
            m11401sNJMlC();
            return;
        }
        m11403oBRSAaYb();
        SubtitleDecoder subtitleDecoder = (SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm);
        subtitleDecoder.flush();
        subtitleDecoder.mo8788EcrQTnpuWeUzy(m8860OXoBRS());
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public void m11397HgwGPDjtf(long j) {
        Assertions.m8065qkFVOXoBRSAaY(mo8856lCixm());
        this.f10918kFVOXoBRSAaY = j;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m11398xm() {
        m11403oBRSAaYb();
        ((SubtitleDecoder) Assertions.m8066oBRSAaY(this.f10927ixm)).mo8789ixm();
        this.f10927ixm = null;
        this.f10920x6428a58a = 0;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m11399qkFVOXoB(long j) {
        boolean zM11395AaYbLdH = m11395AaYbLdH(j);
        long jMo11380zyhKqkFVOX = this.f10916zyhKq.mo11380zyhKqkFVOX(this.f10913RSAaYbLdHg);
        if (jMo11380zyhKqkFVOX == Long.MIN_VALUE && this.f10926MlCixm && !zM11395AaYbLdH) {
            this.f10919SAaYbLdH = true;
        }
        if (jMo11380zyhKqkFVOX != Long.MIN_VALUE && jMo11380zyhKqkFVOX <= j) {
            zM11395AaYbLdH = true;
        }
        if (zM11395AaYbLdH) {
            TnpuWeUzyhK tnpuWeUzyhKMo11377EcrQTnpuWeUzy = this.f10916zyhKq.mo11377EcrQTnpuWeUzy(j);
            long jMo11378RSAaYb = this.f10916zyhKq.mo11378RSAaYb(j);
            m11402oBRSAaYbLdHgwGPD(new CueGroup(tnpuWeUzyhKMo11377EcrQTnpuWeUzy, m11389JMlC(jMo11378RSAaYb)));
            this.f10916zyhKq.mo11381oBRSAaY(jMo11378RSAaYb);
        }
        this.f10913RSAaYbLdHg = j;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo9423zyhKqkFVOX(Format format) {
        if (m11388x30d4d93a(format) || this.f10921YbLdHgwGPDjtfZsN.mo11387zyhKqkFVOX(format)) {
            return AbstractC0845kf.m20635ixm(format.f7258eUzyhK == 0 ? 4 : 2);
        }
        return MimeTypes.m7650qkFVOXoB(format.f7273zyhKq) ? AbstractC0845kf.m20635ixm(1) : AbstractC0845kf.m20635ixm(0);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m11400zyhK() {
        Assertions.m8062puWeUzyhK(this.f10928JMlC || Objects.equals(this.f10925zyhK.f7273zyhKq, "application/cea-608") || Objects.equals(this.f10925zyhK.f7273zyhKq, "application/x-mp4-cea-608") || Objects.equals(this.f10925zyhK.f7273zyhKq, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f10925zyhK.f7273zyhKq + " samples (expected application/x-media3-cues).");
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m11401sNJMlC() {
        m11398xm();
        m11391hKqkFVOXoB();
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) {
        if (mo8856lCixm()) {
            long j3 = this.f10918kFVOXoBRSAaY;
            if (j3 != -9223372036854775807L && j >= j3) {
                m11403oBRSAaYb();
                this.f10919SAaYbLdH = true;
            }
        }
        if (this.f10919SAaYbLdH) {
            return;
        }
        if (m11388x30d4d93a((Format) Assertions.m8066oBRSAaY(this.f10925zyhK))) {
            Assertions.m8066oBRSAaY(this.f10916zyhKq);
            m11399qkFVOXoB(j);
        } else {
            m11400zyhK();
            m11392fZsNJMlCixm(j);
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m11402oBRSAaYbLdHgwGPD(CueGroup cueGroup) {
        Handler handler = this.f10912vIEcrQTnpuWeU;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            m11404jtfZsNJMl(cueGroup);
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m11403oBRSAaYb() {
        this.f10931Cixm = null;
        this.f10924YbLdHgwG = -1;
        SubtitleOutputBuffer subtitleOutputBuffer = this.f10917LdHgwGPDjtfZ;
        if (subtitleOutputBuffer != null) {
            subtitleOutputBuffer.mo8799lCixm();
            this.f10917LdHgwGPDjtfZ = null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.f10932tfZsNJMlCixm;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.mo8799lCixm();
            this.f10932tfZsNJMlCixm = null;
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m11404jtfZsNJMl(CueGroup cueGroup) {
        this.f10914.onCues(cueGroup.f8106zyhKqkFVOX);
        this.f10914.onCues(cueGroup);
    }

    public TextRenderer(TextOutput textOutput, Looper looper, SubtitleDecoderFactory subtitleDecoderFactory) {
        super(3);
        this.f10914 = (TextOutput) Assertions.m8066oBRSAaY(textOutput);
        this.f10912vIEcrQTnpuWeU = looper == null ? null : Util.m8381EcrQTnpuWeUz(looper, this);
        this.f10921YbLdHgwGPDjtfZsN = subtitleDecoderFactory;
        this.f10929VOXoBRSAaYb = new CueDecoder();
        this.f10923sNJMlCixm = new DecoderInputBuffer(1);
        this.f10922Cixm = new FormatHolder();
        this.f10918kFVOXoBRSAaY = -9223372036854775807L;
        this.f10915Cixm = -9223372036854775807L;
        this.f10913RSAaYbLdHg = -9223372036854775807L;
        this.f10928JMlC = false;
    }
}
