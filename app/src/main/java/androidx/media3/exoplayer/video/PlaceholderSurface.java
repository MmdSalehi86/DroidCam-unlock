package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int f11439RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean f11440LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f11441VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final PlaceholderSurfaceThread f11442EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f11443hKqkFVOX;

    public static class PlaceholderSurfaceThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public Error f11444VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public RuntimeException f11445RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Handler f11446EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public PlaceholderSurface f11447LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public EGLSurfaceTexture f11448hKqkFVOX;

        public PlaceholderSurfaceThread() {
            super("ExoPlayer:PlaceholderSurface");
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        m11871RSAaYb();
                    } catch (Throwable th) {
                        try {
                            Log.m8163RSAaYb("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m11870EcrQTnpuWeUzy(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e) {
                    Log.m8163RSAaYb("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                    this.f11445RSAaY = new IllegalStateException(e);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e2) {
                    Log.m8163RSAaYb("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.f11444VOXoBRSAa = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    Log.m8163RSAaYb("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f11445RSAaY = e3;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m11870EcrQTnpuWeUzy(int i) throws GlUtil.GlException {
            Assertions.m8066oBRSAaY(this.f11448hKqkFVOX);
            this.f11448hKqkFVOX.m8106puWeUzyhK(i);
            this.f11447LdHgwGPDjtfZsNJM = new PlaceholderSurface(this, this.f11448hKqkFVOX.m8107qkFVOXoBRSAaY(), i != 0);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m11871RSAaYb() {
            Assertions.m8066oBRSAaY(this.f11448hKqkFVOX);
            this.f11448hKqkFVOX.m8105lCixm();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m11872ixm() {
            Assertions.m8066oBRSAaY(this.f11446EcrQTnpuWeUz);
            this.f11446EcrQTnpuWeUz.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PlaceholderSurface m11873zyhKqkFVOX(int i) {
            boolean z;
            start();
            this.f11446EcrQTnpuWeUz = new Handler(getLooper(), this);
            this.f11448hKqkFVOX = new EGLSurfaceTexture(this.f11446EcrQTnpuWeUz);
            synchronized (this) {
                z = false;
                this.f11446EcrQTnpuWeUz.obtainMessage(1, i, 0).sendToTarget();
                while (this.f11447LdHgwGPDjtfZsNJM == null && this.f11445RSAaY == null && this.f11444VOXoBRSAa == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f11445RSAaY;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f11444VOXoBRSAa;
            if (error == null) {
                return (PlaceholderSurface) Assertions.m8066oBRSAaY(this.f11447LdHgwGPDjtfZsNJM);
            }
            throw error;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized boolean m11867EcrQTnpuWeUzy(Context context) {
        try {
            if (!f11440LdHgwGPDjtfZsNJM) {
                f11439RSAaY = m11869zyhKqkFVOX(context);
                f11440LdHgwGPDjtfZsNJM = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11439RSAaY != 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static PlaceholderSurface m11868ixm(Context context, boolean z) {
        Assertions.m8065qkFVOXoBRSAaY(!z || m11867EcrQTnpuWeUzy(context));
        return new PlaceholderSurfaceThread().m11873zyhKqkFVOX(z ? f11439RSAaY : 0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m11869zyhKqkFVOX(Context context) {
        if (GlUtil.m8124lCixm(context)) {
            return GlUtil.m8123fZsNJMl() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f11442EcrQTnpuWeUz) {
            try {
                if (!this.f11441VOXoBRSAa) {
                    this.f11442EcrQTnpuWeUz.m11872ixm();
                    this.f11441VOXoBRSAa = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PlaceholderSurface(PlaceholderSurfaceThread placeholderSurfaceThread, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f11442EcrQTnpuWeUz = placeholderSurfaceThread;
        this.f11443hKqkFVOX = z;
    }
}
