package androidx.media3.exoplayer.video.spherical;

import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Surface f11574lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f11575EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Sensor f11576VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final OrientationListener f11577RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public SurfaceTexture f11578zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f11579ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f11580Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final SensorManager f11581EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Handler f11582LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final SceneRenderer f11583jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f11584hKqkFVOX;

    public final class Renderer implements GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public float f11585lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final float[] f11586EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final float[] f11587VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final float[] f11588RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public float f11589zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final float[] f11590ZsNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final /* synthetic */ SphericalGLSurfaceView f11591Cixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final float[] f11592EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final float[] f11593LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final float[] f11594jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SceneRenderer f11595hKqkFVOX;

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f11586EcrQTnpuWeU, 0, this.f11588RSAaY, 0, this.f11594jtfZsNJMlC, 0);
                Matrix.multiplyMM(this.f11590ZsNJMlCixm, 0, this.f11593LdHgwGPDjtfZsNJM, 0, this.f11586EcrQTnpuWeU, 0);
            }
            Matrix.multiplyMM(this.f11587VOXoBRSAa, 0, this.f11592EcrQTnpuWeUz, 0, this.f11590ZsNJMlCixm, 0);
            this.f11595hKqkFVOX.m11996ixm(this.f11587VOXoBRSAa, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return this.f11591Cixm.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f11592EcrQTnpuWeUz, 0, m12009ixm(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            this.f11591Cixm.m12004RSAaYb(this.f11595hKqkFVOX.m11998jtfZsNJMlC());
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public synchronized void mo12007EcrQTnpuWeUzy(PointF pointF) {
            this.f11589zyhKqkFVO = pointF.y;
            m12008RSAaYb();
            Matrix.setRotateM(this.f11594jtfZsNJMlC, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m12008RSAaYb() {
            Matrix.setRotateM(this.f11593LdHgwGPDjtfZsNJM, 0, -this.f11589zyhKqkFVO, (float) Math.cos(this.f11585lCixm), (float) Math.sin(this.f11585lCixm), 0.0f);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float m12009ixm(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d);
            }
            return 90.0f;
        }

        @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public synchronized void mo11974zyhKqkFVOX(float[] fArr, float f) {
            float[] fArr2 = this.f11588RSAaY;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f11585lCixm = -f;
            m12008RSAaYb();
        }
    }

    public interface VideoSurfaceListener {
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        void mo9100VOXoBRSAa(Surface surface);

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
        void mo9103hKqkFVOX(Surface surface);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m12000EcrQTnpuWeUzy(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.f11578zyhKqkFVO;
        Surface surface = sphericalGLSurfaceView.f11574lCixm;
        Surface surface2 = new Surface(surfaceTexture);
        sphericalGLSurfaceView.f11578zyhKqkFVO = surfaceTexture;
        sphericalGLSurfaceView.f11574lCixm = surface2;
        Iterator it = sphericalGLSurfaceView.f11584hKqkFVOX.iterator();
        while (it.hasNext()) {
            ((VideoSurfaceListener) it.next()).mo9100VOXoBRSAa(surface2);
        }
        m12003oBRSAaY(surfaceTexture2, surface);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m12002zyhKqkFVOX(SphericalGLSurfaceView sphericalGLSurfaceView) {
        Surface surface = sphericalGLSurfaceView.f11574lCixm;
        if (surface != null) {
            Iterator it = sphericalGLSurfaceView.f11584hKqkFVOX.iterator();
            while (it.hasNext()) {
                ((VideoSurfaceListener) it.next()).mo9103hKqkFVOX(surface);
            }
        }
        m12003oBRSAaY(sphericalGLSurfaceView.f11578zyhKqkFVO, surface);
        sphericalGLSurfaceView.f11578zyhKqkFVO = null;
        sphericalGLSurfaceView.f11574lCixm = null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m12003oBRSAaY(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    public CameraMotionListener getCameraMotionListener() {
        return this.f11583jtfZsNJMlC;
    }

    public VideoFrameMetadataListener getVideoFrameMetadataListener() {
        return this.f11583jtfZsNJMlC;
    }

    public Surface getVideoSurface() {
        return this.f11574lCixm;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f11582LdHgwGPDjtfZsNJM.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Sj
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m12002zyhKqkFVOX(this.f17769hKqkFVOX);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f11575EcrQTnpuWeU = false;
        m12006qkFVOXoBRSAaY();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f11575EcrQTnpuWeU = true;
        m12006qkFVOXoBRSAaY();
    }

    public void setDefaultStereoMode(int i) {
        this.f11583jtfZsNJMlC.m11999qkFVOXoBRSAaY(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.f11579ZsNJMlCixm = z;
        m12006qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m12004RSAaYb(final SurfaceTexture surfaceTexture) {
        this.f11582LdHgwGPDjtfZsNJM.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Tj
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m12000EcrQTnpuWeUzy(this.f17818hKqkFVOX, surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m12005jtfZsNJMlC(VideoSurfaceListener videoSurfaceListener) {
        this.f11584hKqkFVOX.remove(videoSurfaceListener);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m12006qkFVOXoBRSAaY() {
        boolean z = this.f11579ZsNJMlCixm && this.f11575EcrQTnpuWeU;
        Sensor sensor = this.f11576VOXoBRSAa;
        if (sensor == null || z == this.f11580Cixm) {
            return;
        }
        if (z) {
            this.f11581EcrQTnpuWeUz.registerListener(this.f11577RSAaY, sensor, 0);
        } else {
            this.f11581EcrQTnpuWeUz.unregisterListener(this.f11577RSAaY);
        }
        this.f11580Cixm = z;
    }
}
