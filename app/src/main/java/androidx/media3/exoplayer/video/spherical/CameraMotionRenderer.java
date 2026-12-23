package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class CameraMotionRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public long f11518zyhKq;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public CameraMotionListener f11519YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final ParsableByteArray f11520sNJMlCixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final DecoderInputBuffer f11521VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public long f11522Cixm;

    public CameraMotionRenderer() {
        super(6);
        this.f11521VOXoBRSAaYb = new DecoderInputBuffer(1);
        this.f11520sNJMlCixm = new ParsableByteArray();
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return mo8855DjtfZs();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f11518zyhKq = j2;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m11962Cixm() {
        CameraMotionListener cameraMotionListener = this.f11519YbLdHgwGPDjtfZsN;
        if (cameraMotionListener != null) {
            cameraMotionListener.mo9104RSAaYb();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        m11962Cixm();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) {
        this.f11522Cixm = Long.MIN_VALUE;
        m11962Cixm();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo9423zyhKqkFVOX(Format format) {
        return "application/x-camera-motion".equals(format.f7273zyhKq) ? AbstractC0845kf.m20635ixm(4) : AbstractC0845kf.m20635ixm(0);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final float[] m11963zyhK(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f11520sNJMlCixm.m8248YbLdHgwGPDjtfZsN(byteBuffer.array(), byteBuffer.limit());
        this.f11520sNJMlCixm.m8246x6428a58a(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f11520sNJMlCixm.m8241lCixm());
        }
        return fArr;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) {
        while (!mo8855DjtfZs() && this.f11522Cixm < 100000 + j) {
            this.f11521VOXoBRSAaYb.mo8780YbLdHgwGPDjtfZsN();
            if (m8878Cixm(m8875OXoBRSAa(), this.f11521VOXoBRSAaYb, 0) != -4 || this.f11521VOXoBRSAaYb.m8776EcrQTnpuWeU()) {
                return;
            }
            long j3 = this.f11521VOXoBRSAaYb.f8654jtfZsNJMlC;
            this.f11522Cixm = j3;
            boolean z = j3 < m8860OXoBRS();
            if (this.f11519YbLdHgwGPDjtfZsN != null && !z) {
                this.f11521VOXoBRSAaYb.m8795sNJMlCixm();
                float[] fArrM11963zyhK = m11963zyhK((ByteBuffer) Util.m8338lCixm(this.f11521VOXoBRSAaYb.f8649RSAaY));
                if (fArrM11963zyhK != null) {
                    ((CameraMotionListener) Util.m8338lCixm(this.f11519YbLdHgwGPDjtfZsN)).mo9105zyhKqkFVOX(this.f11522Cixm - this.f11518zyhKq, fArrM11963zyhK);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i == 8) {
            this.f11519YbLdHgwGPDjtfZsN = (CameraMotionListener) obj;
        } else {
            super.mo8900hKqkFVOX(i, obj);
        }
    }
}
