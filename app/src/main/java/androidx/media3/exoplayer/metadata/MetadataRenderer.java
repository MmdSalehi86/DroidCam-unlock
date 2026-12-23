package androidx.media3.exoplayer.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.metadata.MetadataDecoder;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final Handler f10028zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public long f10029LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public MetadataDecoder f10030x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final MetadataInputBuffer f10031YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final MetadataOutput f10032sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public long f10033YbLdHgwG;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f10034ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final MetadataDecoderFactory f10035VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean f10036Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f10037Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Metadata f10038tfZsNJMlCixm;

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper) {
        this(metadataOutput, looper, MetadataDecoderFactory.f10027zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        m10548kFVOXoBRSAaY((Metadata) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f10037Cixm;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f10030x6428a58a = this.f10035VOXoBRSAaYb.mo10543EcrQTnpuWeUzy(formatArr[0]);
        Metadata metadata = this.f10038tfZsNJMlCixm;
        if (metadata != null) {
            this.f10038tfZsNJMlCixm = metadata.m7635ixm((metadata.f7600EcrQTnpuWeUz + this.f10033YbLdHgwG) - j2);
        }
        this.f10033YbLdHgwG = j2;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m10545RSAaYbLdHg(Metadata metadata) {
        Handler handler = this.f10028zyhKq;
        if (handler != null) {
            handler.obtainMessage(1, metadata).sendToTarget();
        } else {
            m10548kFVOXoBRSAaY(metadata);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m10546EcrQTnpuW() {
        if (this.f10034ixm || this.f10038tfZsNJMlCixm != null) {
            return;
        }
        this.f10031YbLdHgwGPDjtfZsN.mo8780YbLdHgwGPDjtfZsN();
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f10031YbLdHgwGPDjtfZsN, 0);
        if (iM8878Cixm != -4) {
            if (iM8878Cixm == -5) {
                this.f10029LdHgwGPDjtfZ = ((Format) Assertions.m8066oBRSAaY(formatHolderM8875OXoBRSAa.f9013EcrQTnpuWeUzy)).f7261DjtfZsNJMl;
                return;
            }
            return;
        }
        if (this.f10031YbLdHgwGPDjtfZsN.m8776EcrQTnpuWeU()) {
            this.f10034ixm = true;
            return;
        }
        if (this.f10031YbLdHgwGPDjtfZsN.f8654jtfZsNJMlC >= m8860OXoBRS()) {
            MetadataInputBuffer metadataInputBuffer = this.f10031YbLdHgwGPDjtfZsN;
            metadataInputBuffer.f12067EcrQTnpuWeU = this.f10029LdHgwGPDjtfZ;
            metadataInputBuffer.m8795sNJMlCixm();
            Metadata metadataMo12329zyhKqkFVOX = ((MetadataDecoder) Util.m8338lCixm(this.f10030x6428a58a)).mo12329zyhKqkFVOX(this.f10031YbLdHgwGPDjtfZsN);
            if (metadataMo12329zyhKqkFVOX != null) {
                ArrayList arrayList = new ArrayList(metadataMo12329zyhKqkFVOX.m7637jtfZsNJMlC());
                m10549zyhK(metadataMo12329zyhKqkFVOX, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f10038tfZsNJMlCixm = new Metadata(m10547Cixm(this.f10031YbLdHgwGPDjtfZsN.f8654jtfZsNJMlC), arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final long m10547Cixm(long j) {
        Assertions.m8065qkFVOXoBRSAaY(j != -9223372036854775807L);
        Assertions.m8065qkFVOXoBRSAaY(this.f10033YbLdHgwG != -9223372036854775807L);
        return j - this.f10033YbLdHgwG;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f10038tfZsNJMlCixm = null;
        this.f10030x6428a58a = null;
        this.f10033YbLdHgwG = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m10548kFVOXoBRSAaY(Metadata metadata) {
        this.f10032sNJMlCixm.onMetadata(metadata);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) {
        this.f10038tfZsNJMlCixm = null;
        this.f10034ixm = false;
        this.f10037Cixm = false;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo9423zyhKqkFVOX(Format format) {
        if (this.f10035VOXoBRSAaYb.mo10544zyhKqkFVOX(format)) {
            return AbstractC0845kf.m20635ixm(format.f7258eUzyhK == 0 ? 4 : 2);
        }
        return AbstractC0845kf.m20635ixm(0);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m10549zyhK(Metadata metadata, List list) {
        for (int i = 0; i < metadata.m7637jtfZsNJMlC(); i++) {
            Format formatMo7641RSAaYb = metadata.m7638oBRSAaY(i).mo7641RSAaYb();
            if (formatMo7641RSAaYb == null || !this.f10035VOXoBRSAaYb.mo10544zyhKqkFVOX(formatMo7641RSAaYb)) {
                list.add(metadata.m7638oBRSAaY(i));
            } else {
                MetadataDecoder metadataDecoderMo10543EcrQTnpuWeUzy = this.f10035VOXoBRSAaYb.mo10543EcrQTnpuWeUzy(formatMo7641RSAaYb);
                byte[] bArr = (byte[]) Assertions.m8066oBRSAaY(metadata.m7638oBRSAaY(i).mo7642());
                this.f10031YbLdHgwGPDjtfZsN.mo8780YbLdHgwGPDjtfZsN();
                this.f10031YbLdHgwGPDjtfZsN.m8798xm(bArr.length);
                ((ByteBuffer) Util.m8338lCixm(this.f10031YbLdHgwGPDjtfZsN.f8649RSAaY)).put(bArr);
                this.f10031YbLdHgwGPDjtfZsN.m8795sNJMlCixm();
                Metadata metadataMo12329zyhKqkFVOX = metadataDecoderMo10543EcrQTnpuWeUzy.mo12329zyhKqkFVOX(this.f10031YbLdHgwGPDjtfZsN);
                if (metadataMo12329zyhKqkFVOX != null) {
                    m10549zyhK(metadataMo12329zyhKqkFVOX, list);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) {
        boolean zM10550JMlC = true;
        while (zM10550JMlC) {
            m10546EcrQTnpuW();
            zM10550JMlC = m10550JMlC(j);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final boolean m10550JMlC(long j) {
        boolean z;
        Metadata metadata = this.f10038tfZsNJMlCixm;
        if (metadata == null || (!this.f10036Cixm && metadata.f7600EcrQTnpuWeUz > m10547Cixm(j))) {
            z = false;
        } else {
            m10545RSAaYbLdHg(this.f10038tfZsNJMlCixm);
            this.f10038tfZsNJMlCixm = null;
            z = true;
        }
        if (this.f10034ixm && this.f10038tfZsNJMlCixm == null) {
            this.f10037Cixm = true;
        }
        return z;
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory) {
        this(metadataOutput, looper, metadataDecoderFactory, false);
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory, boolean z) {
        super(5);
        this.f10032sNJMlCixm = (MetadataOutput) Assertions.m8066oBRSAaY(metadataOutput);
        this.f10028zyhKq = looper == null ? null : Util.m8381EcrQTnpuWeUz(looper, this);
        this.f10035VOXoBRSAaYb = (MetadataDecoderFactory) Assertions.m8066oBRSAaY(metadataDecoderFactory);
        this.f10036Cixm = z;
        this.f10031YbLdHgwGPDjtfZsN = new MetadataInputBuffer();
        this.f10033YbLdHgwG = -9223372036854775807L;
    }
}
