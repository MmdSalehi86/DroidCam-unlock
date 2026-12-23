package com.inmobi.media;

import android.content.Context;
import android.os.Looper;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.AbstractC1298ui;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoFile;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class V7 {
    public final T7 A;
    public final N7 B;
    public final com.dev47apps.obsdroidcam.S8 C;
    public final HtmlVideoPlayerRequest a;
    public final InterfaceC3213x9 b;
    public final InterfaceC2206gwGPDjtfZsNJM c;
    public final InterfaceC2206gwGPDjtfZsNJM d;
    public final HtmlVideoPlayerConfig e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public volatile int i;
    public volatile int j;
    public final List k;
    public final AtomicReference l;
    public final com.dev47apps.obsdroidcam.S8 m;
    public final K1 n;
    public final ProgressBar o;
    public final ExoPlayer p;
    public String q;
    public WeakReference r;
    public final List s;
    public Jg t;
    public long u;
    public InterfaceC0912m0 v;
    public final P2 w;
    public final C6 x;
    public final C2617a8 y;
    public final C3186w8 z;

    public V7(Context context, AdConfig.HybridNativeConfig hybridNativeConfig, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, HtmlVideoPlayerRequest htmlVideoPlayerRequest, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hybridNativeConfig, "hybridNativeConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlayerRequest, "htmlVideoPlayerRequest");
        this.a = htmlVideoPlayerRequest;
        this.b = interfaceC3213x9;
        this.c = X4.a(interfaceC2206gwGPDjtfZsNJM, new S7(InterfaceC2598aYbLdHgwGPDj.f23654jtfZsNJMlC, this));
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMA = X4.a(interfaceC2206gwGPDjtfZsNJM);
        this.d = interfaceC2206gwGPDjtfZsNJMA;
        HtmlVideoPlayerConfig config = htmlVideoPlayerRequest.getConfig();
        this.e = config;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(listSynchronizedList, "synchronizedList(...)");
        this.k = listSynchronizedList;
        Jg jg = Jg.STATE_INITIALIZED;
        this.l = new AtomicReference(jg);
        com.dev47apps.obsdroidcam.S8 s8M21604EcrQTnpuWeUzy = AbstractC1298ui.m21604EcrQTnpuWeUzy(0, 0, null, 7, null);
        this.m = s8M21604EcrQTnpuWeUzy;
        K1 k1 = new K1(context);
        this.n = k1;
        this.o = new ProgressBar(context);
        ExoPlayer exoPlayerM8989oBRSAaY = new ExoPlayer.Builder(context).m8989oBRSAaY();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(exoPlayerM8989oBRSAaY, "build(...)");
        this.p = exoPlayerM8989oBRSAaY;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(listSynchronizedList2, "synchronizedList(...)");
        this.s = listSynchronizedList2;
        this.t = jg;
        this.w = (P2) P2.g.getValue();
        this.x = new C6(exoPlayerM8989oBRSAaY, hybridNativeConfig, interfaceC2206gwGPDjtfZsNJMA, config.getPlaybackUpdateInterval(), s8M21604EcrQTnpuWeUzy, config.getTrackPercentages());
        Context context2 = k1.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context2, "getContext(...)");
        this.y = new C2617a8(context2, interfaceC2206gwGPDjtfZsNJMA, exoPlayerM8989oBRSAaY, config.getMuted(), s8M21604EcrQTnpuWeUzy);
        this.z = new C3186w8(interfaceC2206gwGPDjtfZsNJMA, exoPlayerM8989oBRSAaY, k1, interfaceC3213x9);
        this.A = new T7(this);
        this.B = new N7(this);
        this.C = s8M21604EcrQTnpuWeUzy;
    }

    public final void a(AbstractC3045qm abstractC3045qm) {
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new O7(this, abstractC3045qm, null), 3, null);
    }

    public final Jg b() {
        Object obj = this.l.get();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(obj, "get(...)");
        return (Jg) obj;
    }

    public final void c() {
        if (!this.h.get() && b() == Jg.STATE_PLAYING) {
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new L7(null, this), 3, null);
                return;
            }
            this.p.pause();
            this.x.a();
            C2617a8 c2617a8 = this.y;
            c2617a8.b.mo7494jtfZsNJMlC(0.0f);
            c2617a8.d.a();
            this.l.set(Jg.STATE_PAUSED);
            a(new C2968nn(this.p.getCurrentPosition()));
        }
    }

    public final void d() {
        if (this.h.get()) {
            return;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "playVideo called");
        }
        if (b() != Jg.STATE_PAUSED && b() != Jg.STATE_PREPARED && b() != Jg.STATE_PLAYBACK_COMPLETED) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).b("HtmlMediaPlayer", "playVideo: Player not in playable state");
                return;
            }
            return;
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new M7(null, this), 3, null);
            return;
        }
        if (b() == Jg.STATE_PLAYBACK_COMPLETED) {
            this.p.mo7341OXoBRSAaYbL(0L);
            this.l.set(Jg.STATE_PREPARED);
        }
        C2617a8 c2617a8 = this.y;
        if (c2617a8.e) {
            c2617a8.a();
            c2617a8.d.a();
        } else {
            X4.a(c2617a8.a, new Z7(c2617a8, null));
        }
        C6 c6 = this.x;
        if (!c6.d.getAndSet(true)) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = c6.b;
            long j = c6.k;
            A6 a6 = new A6(c6, null);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a6, "action");
            c6.e = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB(), null, new K3(j, null, a6), 2, null);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = c6.b;
            long j2 = c6.l;
            B6 b6 = new B6(c6, null);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM2, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(b6, "action");
            c6.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM2, C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB(), null, new K3(j2, null, b6), 2, null);
        }
        this.p.mo7340qkFVOXoBRSAaY();
        this.l.set(Jg.STATE_PLAYING);
        a(new Gn(this.p.getCurrentPosition()));
    }

    public final void e() {
        HtmlVideoFile htmlVideoFile;
        if (this.h.get()) {
            return;
        }
        String str = this.q;
        if (str == null) {
            htmlVideoFile = null;
            break;
        }
        Iterator it = this.s.iterator();
        do {
            if (!it.hasNext()) {
                htmlVideoFile = null;
                break;
            }
            htmlVideoFile = (HtmlVideoFile) it.next();
        } while (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(htmlVideoFile.getUrl(), str));
        if (htmlVideoFile == null) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "start() called before successful load – ignoring");
                return;
            }
            return;
        }
        if (!this.g.get()) {
            this.g.set(true);
            InterfaceC0912m0 interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new C7(new F7(this.C), null, this), 3, null);
            List list = this.k;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M24308RSAaYb, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "activeJobs");
            list.add(interfaceC0912m0M24308RSAaYb);
        }
        if (!this.f.get()) {
            this.f.set(true);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                this.p.mo7670Cixm(this.B);
            } else {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new A7(null, this), 3, null);
            }
        }
        if (this.e.getAutoplay()) {
            d();
        }
    }

    public final void f() {
        if (this.h.get()) {
            return;
        }
        if (b() == Jg.STATE_PLAYING) {
            c();
        }
        if (this.f.get()) {
            this.f.set(false);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                this.p.mo7667zyhKqkFVO(this.B);
            } else {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new Q7(null, this), 3, null);
            }
        }
        this.x.a();
        this.g.set(false);
        X4.a(this.k);
    }

    public final void a(RelativeLayout relativeLayout) {
        InterfaceC3213x9 interfaceC3213x9;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "parentView");
        if (this.h.get()) {
            return;
        }
        this.r = new WeakReference(relativeLayout);
        C3186w8 c3186w8 = this.z;
        T7 t7 = this.A;
        c3186w8.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t7, "surfaceViewabilityListener");
        X4.a(c3186w8.a, new C3134u8(c3186w8, t7, null));
        K1 k1 = this.n;
        VideoViewPosition videoViewPosition = new VideoViewPosition();
        VideoViewPosition videoViewPosition2 = this.e.getVideoViewPosition();
        if (this.e.getFullscreenEnabled()) {
            videoViewPosition.setX(0);
            videoViewPosition.setY(0);
            videoViewPosition.setWidth(-1);
            videoViewPosition.setHeight(-1);
        } else {
            videoViewPosition.setX(videoViewPosition2 != null ? (int) (R5.b() * videoViewPosition2.getX()) : 0);
            videoViewPosition.setY(videoViewPosition2 != null ? (int) (R5.b() * videoViewPosition2.getY()) : 0);
            videoViewPosition.setWidth(videoViewPosition2 != null ? (int) (R5.b() * videoViewPosition2.getWidth()) : -2);
            videoViewPosition.setHeight(videoViewPosition2 != null ? (int) (R5.b() * videoViewPosition2.getHeight()) : -2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(videoViewPosition.getWidth(), videoViewPosition.getHeight());
        if (this.e.getFullscreenEnabled()) {
            layoutParams.addRule(13, -1);
        } else {
            layoutParams.setMargins(videoViewPosition.getX(), videoViewPosition.getY(), 0, 0);
        }
        k1.setLayoutParams(layoutParams);
        this.n.setOnPositionChangeListener(new J7(this));
        ViewParent parent = this.o.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.o);
        }
        ProgressBar progressBar = this.o;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(100, 100);
        layoutParams2.gravity = 17;
        progressBar.setLayoutParams(layoutParams2);
        progressBar.setVisibility(0);
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
            this.n.addView(this.o, 0);
        } else {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new R7(null, this), 3, null);
        }
        K1 k2 = this.n;
        if (ViewCompat.m4941xb13f1487(k2)) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("HtmlMediaPlayer", "inflate: MediaPlayerLayout is attached to window");
            }
            a(C3238y8.a);
        } else {
            k2.addOnAttachStateChangeListener(new I7(k2, this));
        }
        relativeLayout.addView(this.n, 0);
        if (b() == Jg.STATE_PREPARED || (interfaceC3213x9 = this.b) == null) {
            return;
        }
        ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "inflate() called before successful load – waiting for load to complete");
    }

    public final HtmlVideoPlaybackState a() {
        String str;
        HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
        int iOrdinal = b().ordinal();
        if (iOrdinal == 2) {
            EnumC3056r8[] enumC3056r8Arr = EnumC3056r8.a;
            str = "ready";
        } else if (iOrdinal == 3) {
            EnumC3056r8[] enumC3056r8Arr2 = EnumC3056r8.a;
            str = "playing";
        } else if (iOrdinal == 4) {
            EnumC3056r8[] enumC3056r8Arr3 = EnumC3056r8.a;
            str = "paused";
        } else if (iOrdinal == 5) {
            EnumC3056r8[] enumC3056r8Arr4 = EnumC3056r8.a;
            str = "stopped";
        } else if (iOrdinal != 6) {
            EnumC3056r8[] enumC3056r8Arr5 = EnumC3056r8.a;
            str = "loading";
        } else {
            EnumC3056r8[] enumC3056r8Arr6 = EnumC3056r8.a;
            str = "failed";
        }
        htmlVideoPlaybackState.setState(str);
        htmlVideoPlaybackState.setDuration(this.p.getDuration() / 1000.0f);
        htmlVideoPlaybackState.setTime(this.p.getCurrentPosition() / 1000.0f);
        htmlVideoPlaybackState.setMuted(this.y.e);
        return htmlVideoPlaybackState;
    }

    public final void a(VideoViewPosition videoViewPosition) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoViewPosition, "newVideoViewPosition");
        if (this.h.get()) {
            return;
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new U7(null, this, videoViewPosition), 3, null);
            return;
        }
        TransitionManager.beginDelayedTransition(this.n);
        this.e.setVideoViewPosition(videoViewPosition);
        int iB = (int) (R5.b() * videoViewPosition.getWidth());
        int iB2 = (int) (R5.b() * videoViewPosition.getHeight());
        K1 k1 = this.n;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB, iB2);
        if (this.e.getVideoViewPosition() != null) {
            layoutParams.setMargins((int) (R5.b() * videoViewPosition.getX()), (int) (R5.b() * videoViewPosition.getY()), 0, 0);
        }
        k1.setLayoutParams(layoutParams);
        if (this.i > 0 && this.j > 0) {
            K1 k2 = this.n;
            int i = this.i;
            int i2 = this.j;
            k2.getClass();
            if (i > 0 && i2 > 0) {
                k2.a = i / i2;
                k2.requestLayout();
            }
        }
        this.n.requestLayout();
    }

    public final void a(AbstractC2927m8 abstractC2927m8) {
        Surface surface;
        if (abstractC2927m8 instanceof C2953n8) {
            C2953n8 c2953n8 = (C2953n8) abstractC2927m8;
            this.q = c2953n8.a;
            this.v = null;
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.c, null, null, new H7(null, this, c2953n8), 3, null);
                return;
            }
            this.l.set(Jg.STATE_PREPARED);
            this.p.mo7341OXoBRSAaYbL(0L);
            C3186w8 c3186w8 = this.z;
            if (!c3186w8.g && (surface = c3186w8.e) != null) {
                c3186w8.g = true;
                c3186w8.b.mo7490puWeUzyhK(surface);
            }
            HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
            htmlVideoPlaybackState.setDuration(c2953n8.b / 1000.0f);
            htmlVideoPlaybackState.setVideoUrl(c2953n8.a);
            htmlVideoPlaybackState.setLatency(Long.valueOf(System.currentTimeMillis() - this.u));
            htmlVideoPlaybackState.setMuted(this.y.e);
            EnumC3056r8[] enumC3056r8Arr = EnumC3056r8.a;
            htmlVideoPlaybackState.setState("ready");
            htmlVideoPlaybackState.setTime(this.p.getCurrentPosition() / 1000.0f);
            a(new C2979o8(htmlVideoPlaybackState, c2953n8.c));
            return;
        }
        if (abstractC2927m8 instanceof C2875k8) {
            this.l.set(Jg.STATE_ERROR);
            this.v = null;
            a(new C2849j8(this.a, ((C2875k8) abstractC2927m8).a.a.a));
            return;
        }
        throw new C0572ea();
    }
}
