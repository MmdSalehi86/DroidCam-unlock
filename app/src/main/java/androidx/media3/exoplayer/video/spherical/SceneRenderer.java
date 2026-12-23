package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public SurfaceTexture f11562EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public byte[] f11567eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f11568ZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AtomicBoolean f11573hKqkFVOX = new AtomicBoolean();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AtomicBoolean f11570EcrQTnpuWeUz = new AtomicBoolean(true);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ProjectionRenderer f11563VOXoBRSAa = new ProjectionRenderer();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final FrameRotationQueue f11564RSAaY = new FrameRotationQueue();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final TimedValueQueue f11571LdHgwGPDjtfZsNJM = new TimedValueQueue();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final TimedValueQueue f11572jtfZsNJMlC = new TimedValueQueue();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final float[] f11566zyhKqkFVO = new float[16];

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final float[] f11561lCixm = new float[16];

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public volatile int f11569Cixm = 0;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f11565XoBRSAaYbLdHgw = -1;

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo9104RSAaYb() {
        this.f11571LdHgwGPDjtfZsNJM.m8294ixm();
        this.f11564RSAaY.m11966RSAaYb();
        this.f11570EcrQTnpuWeUz.set(true);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m11996ixm(float[] fArr, boolean z) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            GlUtil.m8121EcrQTnpuWeUzy();
        } catch (GlUtil.GlException e) {
            Log.m8163RSAaYb("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.f11573hKqkFVOX.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.m8066oBRSAaY(this.f11562EcrQTnpuWeU)).updateTexImage();
            try {
                GlUtil.m8121EcrQTnpuWeUzy();
            } catch (GlUtil.GlException e2) {
                Log.m8163RSAaYb("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.f11570EcrQTnpuWeUz.compareAndSet(true, false)) {
                GlUtil.m8128YbLdHgwGPDjtfZsN(this.f11566zyhKqkFVO);
            }
            long timestamp = this.f11562EcrQTnpuWeU.getTimestamp();
            Long l = (Long) this.f11571LdHgwGPDjtfZsNJM.m8298qkFVOXoBRSAaY(timestamp);
            if (l != null) {
                this.f11564RSAaY.m11967ixm(this.f11566zyhKqkFVO, l.longValue());
            }
            Projection projection = (Projection) this.f11572jtfZsNJMlC.m8292fZsNJMl(timestamp);
            if (projection != null) {
                this.f11563VOXoBRSAa.m11989RSAaYb(projection);
            }
        }
        Matrix.multiplyMM(this.f11561lCixm, 0, fArr, 0, this.f11566zyhKqkFVO, 0);
        this.f11563VOXoBRSAa.m11990zyhKqkFVOX(this.f11568ZsNJMlCixm, this.f11561lCixm, z);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m11997puWeUzyhK(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.f11567eUzyhK;
        int i2 = this.f11565XoBRSAaYbLdHgw;
        this.f11567eUzyhK = bArr;
        if (i == -1) {
            i = this.f11569Cixm;
        }
        this.f11565XoBRSAaYbLdHgw = i;
        if (i2 == i && Arrays.equals(bArr2, this.f11567eUzyhK)) {
            return;
        }
        byte[] bArr3 = this.f11567eUzyhK;
        Projection projectionM11983zyhKqkFVOX = bArr3 != null ? ProjectionDecoder.m11983zyhKqkFVOX(bArr3, this.f11565XoBRSAaYbLdHgw) : null;
        if (projectionM11983zyhKqkFVOX == null || !ProjectionRenderer.m11987ixm(projectionM11983zyhKqkFVOX)) {
            projectionM11983zyhKqkFVOX = Projection.m11975EcrQTnpuWeUzy(this.f11565XoBRSAaYbLdHgw);
        }
        this.f11572jtfZsNJMlC.m8296zyhKqkFVOX(j, projectionM11983zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo9105zyhKqkFVOX(long j, float[] fArr) {
        this.f11564RSAaY.m11968oBRSAaY(j, fArr);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SurfaceTexture m11998jtfZsNJMlC() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.m8121EcrQTnpuWeUzy();
            this.f11563VOXoBRSAa.m11988EcrQTnpuWeUzy();
            GlUtil.m8121EcrQTnpuWeUzy();
            this.f11568ZsNJMlCixm = GlUtil.m8129jtfZsNJMlC();
        } catch (GlUtil.GlException e) {
            Log.m8163RSAaYb("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f11568ZsNJMlCixm);
        this.f11562EcrQTnpuWeU = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f11602hKqkFVOX.f11573hKqkFVOX.set(true);
            }
        });
        return this.f11562EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m11999qkFVOXoBRSAaY(int i) {
        this.f11569Cixm = i;
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo9106oBRSAaY(long j, long j2, Format format, MediaFormat mediaFormat) {
        this.f11571LdHgwGPDjtfZsNJM.m8296zyhKqkFVOX(j2, Long.valueOf(j));
        m11997puWeUzyhK(format.f7282hKqkFVOX, format.f7268EcrQTnpuWeUz, j2);
    }
}
