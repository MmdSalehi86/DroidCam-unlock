package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.vungle.ads.internal.r1;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends FrameLayout implements TextureView.SurfaceTextureListener {
    public boolean a;
    public final ViewTreeObserver.OnScrollChangedListener b;
    public final ViewTreeObserver.OnGlobalLayoutListener c;
    public float d;
    public TextureView e;
    public Surface f;
    public MediaPlayer g;
    public Uri h;
    public AtomicBoolean i;
    public AtomicBoolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public com.vungle.ads.nativead.b t;
    public b u;
    public int v;
    public final Handler w;
    public final a x;
    public gwGPDjtfZ y;

    public /* synthetic */ d(Context context) {
        this(context, null);
    }

    public static final void a(d dVar) {
        N.m18278jtfZsNJMlC(dVar, "this$0");
        dVar.c();
    }

    public static final void b(d dVar) {
        N.m18278jtfZsNJMlC(dVar, "this$0");
        dVar.c();
    }

    public static /* synthetic */ void getMediaPlayerFactory$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getSurface$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTexture$vungle_ads_release$annotations() {
    }

    public final void c() {
        MediaPlayer mediaPlayer;
        Surface surface;
        if (this.a) {
            if (!e() || !this.k || this.l) {
                if (this.i.get() && (mediaPlayer = this.g) != null && mediaPlayer.isPlaying()) {
                    boolean z = u.a;
                    t.a("NativeAd-Video", "auto-pause: visibility NOT enough");
                    g();
                    return;
                }
                return;
            }
            if (!this.i.get() || (surface = this.f) == null || !surface.isValid()) {
                k();
                return;
            }
            MediaPlayer mediaPlayer2 = this.g;
            if ((mediaPlayer2 == null || !mediaPlayer2.isPlaying()) && !this.q) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("auto-resume: visibility OK, start() at pos=");
                MediaPlayer mediaPlayer3 = this.g;
                sbA.append(mediaPlayer3 != null ? Integer.valueOf(mediaPlayer3.getCurrentPosition()) : null);
                sbA.append(" ms");
                t.a("NativeAd-Video", sbA.toString());
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.start();
                }
                f();
            }
        }
    }

    public final void d() {
        if (this.g != null) {
            return;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) this.y.invoke();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.dev47apps.obsdroidcam.Vu
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                com.vungle.ads.internal.ui.view.d.a(this.f18063hKqkFVOX, mediaPlayer2);
            }
        });
        mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.dev47apps.obsdroidcam.Xu
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                com.vungle.ads.internal.ui.view.d.a(this.f18178hKqkFVOX, mediaPlayer2, i, i2);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.dev47apps.obsdroidcam.Zu
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                com.vungle.ads.internal.ui.view.d.b(this.f18337hKqkFVOX, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.dev47apps.obsdroidcam.av
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return com.vungle.ads.internal.ui.view.d.b(this.f18442hKqkFVOX, mediaPlayer2, i, i2);
            }
        });
        this.g = mediaPlayer;
    }

    public final boolean e() {
        if (!isShown()) {
            return false;
        }
        Rect rect = new Rect();
        if (!getGlobalVisibleRect(rect)) {
            return false;
        }
        long jHeight = ((long) rect.height()) * ((long) rect.width());
        long height = ((long) getHeight()) * ((long) getWidth());
        return height > 0 && ((float) jHeight) / ((float) height) >= this.d;
    }

    public final void f() {
        NativeVideoListener nativeVideoListener;
        this.w.removeCallbacks(this.x);
        this.w.post(this.x);
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar == null || (nativeVideoListener = ((n) bVar).getNativeVideoListener()) == null) {
            return;
        }
        nativeVideoListener.onVideoPlay();
    }

    public final int getCurrentPositionMs() {
        Object objM17575EcrQTnpuWeUzy;
        if (!this.i.get()) {
            return AbstractC0218Fe.m17451EcrQTnpuWeUzy(this.m, 0);
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaPlayer mediaPlayer = this.g;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = numValueOf;
        }
        return AbstractC0218Fe.m17451EcrQTnpuWeUzy(((Number) objM17575EcrQTnpuWeUzy).intValue(), 0);
    }

    public final int getDurationMs() {
        return this.n;
    }

    public final gwGPDjtfZ getMediaPlayerFactory$vungle_ads_release() {
        return this.y;
    }

    public final Surface getSurface$vungle_ads_release() {
        return this.f;
    }

    public final TextureView getTexture$vungle_ads_release() {
        return this.e;
    }

    public final void h() {
        this.l = true;
        g();
    }

    public final void i() {
        Surface surface;
        this.k = true;
        this.l = false;
        this.q = false;
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("play(): prepared=");
        sbA.append(this.i);
        sbA.append(", surfaceValid=");
        Surface surface2 = this.f;
        sbA.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        sbA.append(", visible=");
        sbA.append(e());
        t.a("NativeAd-Video", sbA.toString());
        if (!this.i.get() || (surface = this.f) == null || !surface.isValid() || !e()) {
            k();
            return;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("play(): pos=");
            MediaPlayer mediaPlayer2 = this.g;
            sbA2.append(mediaPlayer2 != null ? Integer.valueOf(mediaPlayer2.getCurrentPosition()) : null);
            sbA2.append(KLiisXuGtUW.UwXxFiq);
            t.a("NativeAd-Video", sbA2.toString());
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.start();
            }
            f();
        }
    }

    public final void j() {
        if (this.k && this.l && !this.q) {
            i();
        }
    }

    public final void k() {
        Object objM17575EcrQTnpuWeUzy;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Uri uri = this.h;
            if (uri != null && !this.i.get() && !this.j.get()) {
                d();
                this.j.set(true);
                this.i.set(false);
                MediaPlayer mediaPlayer = this.g;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                }
                MediaPlayer mediaPlayer2 = this.g;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLooping(this.p);
                }
                MediaPlayer mediaPlayer3 = this.g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setSurface(this.f);
                }
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setDataSource(getContext(), uri);
                }
                boolean z = u.a;
                StringBuilder sb = new StringBuilder();
                sb.append("prepareAsync(): uri=");
                sb.append(uri);
                sb.append(", surfaceValid=");
                Surface surface = this.f;
                Ho ho = null;
                sb.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
                t.a("NativeAd-Video", sb.toString());
                MediaPlayer mediaPlayer5 = this.g;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.prepareAsync();
                    ho = Ho.f16996zyhKqkFVOX;
                }
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(ho);
                Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
                if (thM17583oBRSAaY != null) {
                    String strValueOf = String.valueOf(thM17583oBRSAaY.getLocalizedMessage());
                    com.vungle.ads.nativead.b bVar = this.t;
                    if (bVar != null) {
                        ((n) bVar).a(strValueOf, -1);
                    }
                }
            }
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void m() {
        boolean z = u.a;
        t.a("NativeAd-Video", "setAutoVisibility enabled=true threshold=0.01");
        this.a = true;
        this.d = AbstractC0218Fe.m17458jtfZsNJMlC(0.01f, 0.0f, 1.0f);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z = u.a;
        t.a("NativeAd-Video", "onAttachedToWindow()");
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.b);
        getViewTreeObserver().addOnGlobalLayoutListener(this.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z = u.a;
        t.a("NativeAd-Video", "onDetachedFromWindow()");
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.b);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.c);
        g();
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object objM17575EcrQTnpuWeUzy;
        Ho ho;
        N.m18278jtfZsNJMlC(surfaceTexture, "st");
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f = surface2;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface2);
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z = u.a;
            t.a("NativeAd-Video", "Failed to set surface", thM17583oBRSAaY);
        }
        boolean zM17579puWeUzyhK = C0227Gf.m17579puWeUzyhK(objM17575EcrQTnpuWeUzy);
        boolean z2 = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureAvailable(): " + i + " x " + i2 + ", prepared=" + this.i + ", wantPlay=" + this.k + ", surfaceRet=" + zM17579puWeUzyhK);
        if (zM17579puWeUzyhK && this.i.get() && this.k) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSurfaceTextureAvailable and videoCompleted=");
            sbA.append(this.q);
            t.a("NativeAd-Video", sbA.toString());
            if (this.q) {
                this.m = AbstractC0218Fe.m17451EcrQTnpuWeUzy(this.n, 0);
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("seekTo ");
                sbA2.append(this.m);
                t.a("NativeAd-Video", sbA2.toString());
                if (this.i.get()) {
                    MediaPlayer mediaPlayer2 = this.g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(this.m);
                    }
                    b();
                }
                MediaPlayer mediaPlayer3 = this.g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.start();
                }
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.pause();
                }
            } else {
                MediaPlayer mediaPlayer5 = this.g;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.start();
                }
                f();
            }
        } else {
            k();
        }
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Object objM17575EcrQTnpuWeUzy;
        Ho ho;
        N.m18278jtfZsNJMlC(surfaceTexture, "st");
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureDestroyed()");
        g();
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(null);
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear surface", thM17583oBRSAaY);
        }
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.w.removeCallbacks(this.x);
        b();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        N.m18278jtfZsNJMlC(surfaceTexture, "st");
    }

    public final void setLooping(boolean z) {
        boolean z2 = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("setLooping to ");
        sbA.append(this.p);
        t.a("NativeAd-Video", sbA.toString());
        this.p = z;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setLooping(z);
    }

    public final void setMediaPlayerFactory$vungle_ads_release(gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "<set-?>");
        this.y = gwgpdjtfz;
    }

    public final void setMuted(boolean z) {
        boolean z2 = u.a;
        t.a("NativeAd-Video", "setMuted to " + z);
        this.o = z;
        float f = z ? 0.0f : 1.0f;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            n nVar = (n) bVar;
            if (z) {
                r1.a(nVar.getInternal(), "video.mute");
                nVar.getInternal().a(9, (Map) null);
                NativeVideoListener nativeVideoListener = nVar.getNativeVideoListener();
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoMute();
                    return;
                }
                return;
            }
            r1.a(nVar.getInternal(), "video.unmute");
            nVar.getInternal().a(10, (Map) null);
            NativeVideoListener nativeVideoListener2 = nVar.getNativeVideoListener();
            if (nativeVideoListener2 != null) {
                nativeVideoListener2.onVideoUnmute();
            }
        }
    }

    public final void setSource(Uri uri) {
        N.m18278jtfZsNJMlC(uri, "uri");
        this.h = uri;
        this.i.set(false);
        this.j.set(false);
        this.r = 0;
        this.s = 0;
        k();
    }

    public final void setSurface$vungle_ads_release(Surface surface) {
        this.f = surface;
    }

    public final void setTexture$vungle_ads_release(TextureView textureView) {
        N.m18278jtfZsNJMlC(textureView, "<set-?>");
        this.e = textureView;
    }

    public final void setVideoLifecycleCallback(com.vungle.ads.nativead.b bVar) {
        N.m18278jtfZsNJMlC(bVar, "lifecycleCallback");
        this.t = bVar;
    }

    public final void setVideoTransformCallback$vungle_ads_release(b bVar) {
        this.u = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        N.m18278jtfZsNJMlC(context, "context");
        this.b = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.dev47apps.obsdroidcam.bv
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                com.vungle.ads.internal.ui.view.d.b(this.f18499hKqkFVOX);
            }
        };
        this.c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.dev47apps.obsdroidcam.cv
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                com.vungle.ads.internal.ui.view.d.a(this.f18783hKqkFVOX);
            }
        };
        this.d = 0.01f;
        TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(this);
        this.e = textureView;
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.v = -1;
        this.w = new Handler(Looper.getMainLooper());
        this.x = new a(this);
        this.y = c.a;
        setClickable(false);
        setFocusable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer) {
        Surface surface;
        N.m18278jtfZsNJMlC(dVar, "this$0");
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((n) bVar).b();
        }
        dVar.n = mediaPlayer.getDuration();
        dVar.j.set(false);
        dVar.i.set(true);
        int i = dVar.m;
        if (i > 0) {
            mediaPlayer.seekTo(i);
        }
        float f = dVar.o ? 0.0f : 1.0f;
        MediaPlayer mediaPlayer2 = dVar.g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(f, f);
        }
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onPrepared(): duration=");
        sbA.append(dVar.n);
        sbA.append(" ms lastPos=");
        sbA.append(dVar.m);
        sbA.append(" wantPlay=");
        sbA.append(dVar.k);
        t.a("NativeAd-Video", sbA.toString());
        if (dVar.k && (surface = dVar.f) != null && surface.isValid()) {
            t.a("NativeAd-Video", "start video on prepared.");
            mediaPlayer.start();
            dVar.f();
        }
    }

    public static final void b(d dVar, MediaPlayer mediaPlayer) {
        N.m18278jtfZsNJMlC(dVar, "this$0");
        boolean z = u.a;
        t.a("NativeAd-Video", "onCompletion()");
        dVar.m = dVar.n;
        dVar.q = true;
        dVar.w.removeCallbacks(dVar.x);
        dVar.b();
        dVar.v = 100;
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((n) bVar).a(100);
        }
        com.vungle.ads.nativead.b bVar2 = dVar.t;
        if (bVar2 != null) {
            n nVar = (n) bVar2;
            r1.a(nVar.getInternal(), "video.close");
            nVar.getInternal().a(3, (Map) null);
            NativeVideoListener nativeVideoListener = nVar.getNativeVideoListener();
            if (nativeVideoListener != null) {
                nativeVideoListener.onVideoEnd();
            }
        }
    }

    public final void g() {
        Object objM17575EcrQTnpuWeUzy;
        NativeVideoListener nativeVideoListener;
        MediaPlayer mediaPlayer = this.g;
        String str = NucPvexsjct.BEZGqsLTuTpJIc;
        if (mediaPlayer != null && this.i.get() && mediaPlayer.isPlaying()) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("pauseInternal(): pos=");
            sbA.append(mediaPlayer.getCurrentPosition());
            sbA.append(" ms");
            t.a(str, sbA.toString());
            mediaPlayer.pause();
            this.w.removeCallbacks(this.x);
            b();
            com.vungle.ads.nativead.b bVar = this.t;
            if (bVar != null && (nativeVideoListener = ((n) bVar).getNativeVideoListener()) != null) {
                nativeVideoListener.onVideoPause();
            }
        } else {
            boolean z2 = u.a;
            t.a(str, "pauseInternal(): no-op (not playing or no player)");
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = numValueOf;
        }
        this.m = ((Number) objM17575EcrQTnpuWeUzy).intValue();
    }

    public final void l() {
        Object objM17575EcrQTnpuWeUzy;
        Object objM17575EcrQTnpuWeUzy2;
        Object objM17575EcrQTnpuWeUzy3;
        Ho ho;
        Ho ho2;
        Ho ho3;
        boolean z = u.a;
        t.a("NativeAd-Video", "release()");
        StringBuilder sb = new StringBuilder();
        sb.append(IlwauBJaofeFM.xfNCuyoqN);
        MediaPlayer mediaPlayer = this.g;
        sb.append(mediaPlayer != null ? Integer.valueOf(mediaPlayer.getCurrentPosition()) : null);
        sb.append(" ms");
        t.a("NativeAd-Video", sb.toString());
        this.l = true;
        this.k = false;
        g();
        this.w.removeCallbacks(this.x);
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaPlayer mediaPlayer2 = this.g;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setSurface(null);
                ho3 = Ho.f16996zyhKqkFVOX;
            } else {
                ho3 = null;
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(ho3);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear Surface", thM17583oBRSAaY);
        }
        try {
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.stop();
                ho2 = Ho.f16996zyhKqkFVOX;
            } else {
                ho2 = null;
            }
            objM17575EcrQTnpuWeUzy2 = C0227Gf.m17575EcrQTnpuWeUzy(ho2);
        } catch (Throwable th2) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy2 = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
        }
        Throwable thM17583oBRSAaY2 = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy2);
        if (thM17583oBRSAaY2 != null) {
            boolean z3 = u.a;
            t.a("NativeAd-Video", "Failed to stop MediaPlayer", thM17583oBRSAaY2);
        }
        try {
            MediaPlayer mediaPlayer4 = this.g;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            objM17575EcrQTnpuWeUzy3 = C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th3) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy3 = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3));
        }
        Throwable thM17583oBRSAaY3 = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy3);
        if (thM17583oBRSAaY3 != null) {
            boolean z4 = u.a;
            t.a("NativeAd-Video", "Failed to release MediaPlayer", thM17583oBRSAaY3);
        }
        this.g = null;
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.i.set(false);
        this.j.set(false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        N.m18278jtfZsNJMlC(surfaceTexture, SnuEYR.LiCTDqiMCkTch);
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureSizeChanged() width=" + i + " height=" + i2);
        a();
    }

    public static final boolean b(d dVar, MediaPlayer mediaPlayer, int i, int i2) {
        N.m18278jtfZsNJMlC(dVar, "this$0");
        boolean z = u.a;
        t.c("NativeAd-Video", "onError(): what=" + i + ", extra=" + i2);
        dVar.j.set(false);
        dVar.i.set(false);
        String strValueOf = String.valueOf(i2);
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar == null) {
            return true;
        }
        ((n) bVar).a(strValueOf, i);
        return true;
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer, int i, int i2) {
        N.m18278jtfZsNJMlC(dVar, "this$0");
        if (i <= 0 || i2 <= 0) {
            return;
        }
        dVar.r = i;
        dVar.s = i2;
        SurfaceTexture surfaceTexture = dVar.e.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        dVar.a();
    }

    public final void b() {
        int iM17459qkFVOXoBRSAaY;
        int i = this.n;
        if (i <= 0 || !this.i.get() || (iM17459qkFVOXoBRSAaY = AbstractC0218Fe.m17459qkFVOXoBRSAaY((int) ((((long) getCurrentPositionMs()) * ((long) 100)) / ((long) i)), 0, 100)) == this.v) {
            return;
        }
        this.v = iM17459qkFVOXoBRSAaY;
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            ((n) bVar).a(iM17459qkFVOXoBRSAaY);
        }
    }

    public final void a() {
        float f;
        if (this.r <= 0 || this.s <= 0) {
            return;
        }
        int width = this.e.getWidth();
        int height = this.e.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f2 = width;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = this.r / this.s;
        Matrix matrix = new Matrix();
        if (f4 > f5) {
            f = f3 / this.s;
        } else {
            f = f2 / this.r;
        }
        matrix.setScale((this.r * f) / f2, (this.s * f) / f3, f2 / 2.0f, f3 / 2.0f);
        this.e.setTransform(matrix);
        this.e.invalidate();
        float f6 = (f2 - (this.r * f)) / 2.0f;
        float f7 = (f3 - (this.s * f)) / 2.0f;
        b bVar = this.u;
        if (bVar != null) {
            bVar.a(this.e.getX() + f6, this.e.getY() + f7);
        }
    }
}
