package com.inmobi.media;

import android.content.Context;
import android.os.Looper;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1803YbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2598aYbLdHgwGPDj;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class D8 {
    public final HtmlVideoPlayerRequest a;
    public final Hi b;
    public final InterfaceC3213x9 c;
    public final InterfaceC2206gwGPDjtfZsNJM d;
    public final InterfaceC2206gwGPDjtfZsNJM e;
    public InterfaceC0912m0 f;
    public final AtomicBoolean g;
    public final WeakReference h;
    public boolean i;
    public final HtmlVideoPlayerConfig j;
    public final V7 k;
    public boolean l;
    public C3015pi m;
    public C3170vi n;
    public boolean o;
    public Mf p;
    public final AtomicReference q;

    public D8(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, AdConfig.HybridNativeConfig hybridNativeConfig, HtmlVideoPlayerRequest htmlVideoPlayerRequest, C3170vi c3170vi, Hi hi, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hybridNativeConfig, "hybridNativeConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlayerRequest, "videoRequestConfig");
        this.a = htmlVideoPlayerRequest;
        this.b = hi;
        this.c = interfaceC3213x9;
        C8 c8 = new C8(InterfaceC2598aYbLdHgwGPDj.f23654jtfZsNJMlC, this);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy().plus(c8));
        this.d = interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
        this.e = X4.a(interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, c8);
        this.g = new AtomicBoolean(false);
        this.h = new WeakReference(gestureDetectorOnGestureListenerC3222xi.getContext());
        this.j = htmlVideoPlayerRequest.getConfig();
        Context context = gestureDetectorOnGestureListenerC3222xi.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        this.k = new V7(context, hybridNativeConfig, interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, htmlVideoPlayerRequest, interfaceC3213x9);
        this.n = c3170vi;
        this.q = new AtomicReference(A8.INIT);
    }

    public static /* synthetic */ boolean a(D8 d8, A8[] a8Arr, String str, String str2, A8 a8, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            a8 = null;
        }
        return d8.a(a8Arr, str, str2, a8);
    }

    public final void b(boolean z) throws JSONException {
        if (this.g.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", z ? "show" : "hide");
        A8[] a8Arr = {A8.LOADED, A8.PLAYING, A8.f, A8.COMPLETED, A8.ERROR};
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        if (a(this, a8Arr, "executeVideoPlayerActions", jSONObject.toString(), null, 8)) {
            V7 v7 = this.k;
            if (v7.h.get()) {
                return;
            }
            if (z) {
                v7.e();
            } else {
                v7.f();
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                v7.n.setVisibility(z ? 0 : 8);
            } else {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(v7.c, null, null, new G7(null, v7, z), 3, null);
            }
        }
    }

    public final boolean a(A8[] a8Arr, String str, String str2, A8 a8) {
        A8 a9 = (A8) this.q.get();
        boolean z = false;
        if (AbstractC1803YbLdHgwGPDjtf.m23627EcrQTnpuWeUz(a8Arr, a9)) {
            if (a8 != null && !a(a8, str, str2)) {
                z = true;
            }
            return !z;
        }
        if (str != null) {
            String str3 = String.format("Invalid state (%s) for %s. Allowed: %s", Arrays.copyOf(new Object[]{a9, str2, AbstractC1803YbLdHgwGPDjtf.m23610xb13f1487(a8Arr, null, null, null, 0, null, null, 63, null)}, 3));
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "format(...)");
            a(str, str3, str2);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:75:0x00b7  */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r7 == com.inmobi.media.A8.i) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r7 != com.inmobi.media.A8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003a, code lost:
    
        if (r7 != com.inmobi.media.A8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r7 != com.inmobi.media.A8.i) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0052, code lost:
    
        if (r7 == com.inmobi.media.A8.i) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0063, code lost:
    
        if (r7 != com.inmobi.media.A8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0074, code lost:
    
        if (r7 != com.inmobi.media.A8.i) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x007d, code lost:
    
        if (r7 != com.inmobi.media.A8.i) goto L61;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x00b7, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(A8 a8, String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9;
        A8 a9 = (A8) this.q.get();
        if (a9 == a8) {
            return true;
        }
        com.dev47apps.obsdroidcam.N.m18273ixm(a9);
        switch (a9.ordinal()) {
            case 0:
                if (a8 != A8.LOADING) {
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 1:
                if (a8 != A8.LOADED) {
                    if (a8 != A8.LOAD_FAILED) {
                        if (a8 != A8.ERROR) {
                        }
                    }
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 2:
                if (a8 != A8.PLAYING) {
                    if (a8 != A8.f) {
                        if (a8 != A8.DESTROYED) {
                        }
                    }
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 3:
                break;
            case 4:
                if (a8 != A8.f) {
                    if (a8 != A8.COMPLETED) {
                        if (a8 != A8.ERROR) {
                        }
                    }
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 5:
                if (a8 != A8.PLAYING) {
                    if (a8 != A8.DESTROYED) {
                    }
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 6:
                if (a8 != A8.PLAYING) {
                    if (a8 != A8.DESTROYED) {
                    }
                    break;
                }
                interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "State transition: " + a9 + " -> " + a8 + " (cause=" + str2 + ")");
                }
                this.q.set(a8);
                return true;
            case 7:
                break;
            case 8:
                if (str != null) {
                    String str3 = String.format("Illegal state transition from %s to %s for %s", Arrays.copyOf(new Object[]{a9, a8, str2 == null ? "state transition" : str2}, 3));
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "format(...)");
                    a(str, str3, str2);
                }
                A8 a10 = A8.ERROR;
                if (a9 != a10 && a9 != A8.DESTROYED) {
                    this.q.set(a10);
                }
                return false;
            default:
                throw new C0572ea();
        }
    }

    public final void a(String str, String str2, String str3) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HybridVideoPlayerHandler", "Manager error (" + str + "): " + str2);
        }
        if (this.g.get()) {
            return;
        }
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, AppLovinMediationProvider.UNKNOWN)) {
            return;
        }
        C2746f8 c2746f8 = new C2746f8(str3);
        C3170vi c3170vi = this.n;
        if (c3170vi != null) {
            EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_COMMAND_ERROR;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2746f8, "obj");
            JSONObject jSONObjectA = AbstractC3240ya.a(c2746f8, C2746f8.class);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x8, "htmlVideoTemplateEvents");
            c3170vi.a.a(enumC3212x8, jSONObjectA);
        }
    }

    public final void a(boolean z) throws JSONException {
        if (this.g.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", z ? "mute" : "unmute");
        A8[] a8Arr = {A8.LOADED, A8.PLAYING, A8.f};
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        if (a(this, a8Arr, "executeVideoPlayerActions", jSONObject.toString(), null, 8)) {
            V7 v7 = this.k;
            if (v7.h.get()) {
                return;
            }
            if (z) {
                C2617a8 c2617a8 = v7.y;
                c2617a8.a();
                c2617a8.d.a();
            } else {
                C2617a8 c2617a9 = v7.y;
                X4.a(c2617a9.a, new Z7(c2617a9, null));
            }
        }
    }

    public final void a() throws JSONException {
        ViewGroup viewGroup;
        if (this.g.getAndSet(true)) {
            return;
        }
        A8 a8 = A8.DESTROYED;
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        a(a8, "executeVideoPlayerActions", (String) null);
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("HybridVideoPlayerHandler", "destroy video player");
        }
        V7 v7 = this.k;
        if (!v7.h.getAndSet(true)) {
            InterfaceC3213x9 interfaceC3213x10 = v7.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("HtmlMediaPlayer", "destroy called");
            }
            InterfaceC0912m0 interfaceC0912m0 = v7.v;
            if (interfaceC0912m0 != null) {
                InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
            }
            v7.v = null;
            v7.l.set(Jg.STATE_DESTROYED);
            v7.g.set(false);
            X4.a(v7.k);
            v7.x.a();
            if (v7.f.get()) {
                v7.f.set(false);
                if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(v7.c, null, null, new Q7(null, v7), 3, null);
                } else {
                    v7.p.mo7667zyhKqkFVO(v7.B);
                }
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(v7.c, null, null, new P7(null, v7), 3, null);
            } else {
                v7.p.stop();
                v7.p.mo7331DjtfZs();
                v7.p.mo8980ixm();
                v7.z.a();
                v7.y.d.d();
            }
            v7.n.setOnPositionChangeListener(null);
            v7.n.removeAllViews();
            WeakReference weakReference = v7.r;
            if (weakReference != null && (viewGroup = (ViewGroup) weakReference.get()) != null) {
                viewGroup.removeView(v7.n);
            }
            WeakReference weakReference2 = v7.r;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            AbstractC2145VOXoBRSAa.m25058ixm(v7.c, null, 1, null);
            AbstractC2145VOXoBRSAa.m25058ixm(v7.d, null, 1, null);
        }
        V7 v8 = this.k;
        v8.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalDuration", v8.p.getDuration());
        jSONObject.put("playbackTime", v8.p.getCurrentPosition());
        jSONObject.put("bufferTime", v8.p.mo7672AaYbLdHgwGPDjtfZ());
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        Hi hi = this.b;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "durationPayload");
            Map mapA = hi.a();
            mapA.put("payload", string);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("VideoDestroyed", mapA, EnumC3276zk.SDK);
        }
        C3170vi c3170vi = this.n;
        if (c3170vi != null) {
            EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_PLAYER_DESTROYED;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x8, "htmlVideoTemplateEvents");
            c3170vi.a.a(enumC3212x8, (Object) null);
        }
        InterfaceC0912m0 interfaceC0912m1 = this.f;
        if (interfaceC0912m1 != null) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m1, null, 1, null);
        }
        this.f = null;
        this.m = null;
        this.n = null;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    public final void a(AbstractC3045qm abstractC3045qm) throws JSONException {
        D8 d8;
        Hi hi;
        C3170vi c3170vi;
        C3170vi c3170vi2;
        C3015pi c3015pi;
        C3170vi c3170vi3;
        Mf mf;
        Oe oe;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HybridVideoPlayerHandler", "handleMediaEvent: " + abstractC3045qm);
        }
        boolean z = abstractC3045qm instanceof Wm;
        if (z) {
            C3170vi c3170vi4 = this.n;
            if (c3170vi4 != null) {
                EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_QUARTILES_EVENT;
                EnumC2798h8[] enumC2798h8Arr = EnumC2798h8.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x8, "htmlVideoTemplateEvents");
                c3170vi4.a.a(enumC3212x8, "q1");
            }
        } else if (abstractC3045qm instanceof Hn) {
            C3170vi c3170vi5 = this.n;
            if (c3170vi5 != null) {
                EnumC3212x8 enumC3212x9 = EnumC3212x8.VIDEO_QUARTILES_EVENT;
                EnumC2798h8[] enumC2798h8Arr2 = EnumC2798h8.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x9, "htmlVideoTemplateEvents");
                c3170vi5.a.a(enumC3212x9, "q2");
            }
        } else if (abstractC3045qm instanceof Qn) {
            C3170vi c3170vi6 = this.n;
            if (c3170vi6 != null) {
                EnumC3212x8 enumC3212x10 = EnumC3212x8.VIDEO_QUARTILES_EVENT;
                EnumC2798h8[] enumC2798h8Arr3 = EnumC2798h8.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x10, "htmlVideoTemplateEvents");
                c3170vi6.a.a(enumC3212x10, "q3");
            }
        } else if (abstractC3045qm instanceof Xm) {
            C3170vi c3170vi7 = this.n;
            if (c3170vi7 != null) {
                EnumC3212x8 enumC3212x11 = EnumC3212x8.VIDEO_QUARTILES_EVENT;
                EnumC2798h8[] enumC2798h8Arr4 = EnumC2798h8.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x11, "htmlVideoTemplateEvents");
                c3170vi7.a.a(enumC3212x11, "q4");
            }
        } else {
            if (abstractC3045qm instanceof C2993om) {
                if (a(A8.COMPLETED, (String) null, (String) null) && (c3170vi3 = this.n) != null) {
                    EnumC3212x8 enumC3212x12 = EnumC3212x8.VIDEO_COMPLETE;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x12, "htmlVideoTemplateEvents");
                    c3170vi3.a.a(enumC3212x12, (Object) null);
                }
            } else if (abstractC3045qm instanceof C2979o8) {
                d8 = this;
                if (a(d8, new A8[]{A8.LOADING}, null, null, A8.LOADED, 6)) {
                    C3015pi c3015pi2 = d8.m;
                    if (c3015pi2 != null) {
                        HtmlVideoPlaybackState htmlVideoPlaybackState = ((C2979o8) abstractC3045qm).a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlaybackState, "videoInfo");
                        InterfaceC3213x9 interfaceC3213x10 = c3015pi2.a.i;
                        if (interfaceC3213x10 != null) {
                            ((C3239y9) interfaceC3213x10).b("HtmlVideoPlayer", "onVideoLoadSuccess");
                        }
                        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c3015pi2.a;
                        EnumC3212x8 enumC3212x13 = EnumC3212x8.VIDEO_READY;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlaybackState, "obj");
                        gestureDetectorOnGestureListenerC3222xi.a(enumC3212x13, AbstractC3240ya.a(htmlVideoPlaybackState, HtmlVideoPlaybackState.class));
                    }
                    if (d8.o) {
                        d8.k.e();
                    }
                }
            } else {
                d8 = this;
                if (abstractC3045qm instanceof C2849j8) {
                    if (a(d8, new A8[]{A8.LOADING}, null, null, A8.LOAD_FAILED, 6) && (c3015pi = d8.m) != null) {
                        c3015pi.a((C2849j8) abstractC3045qm);
                    }
                } else if (abstractC3045qm instanceof C3031q8) {
                    a(A8.ERROR, (String) null, (String) null);
                    C3170vi c3170vi8 = d8.n;
                    if (c3170vi8 != null) {
                        EnumC3212x8 enumC3212x14 = EnumC3212x8.VIDEO_PLAYBACK_ERROR;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "obj");
                        JSONObject jSONObjectA = AbstractC3240ya.a(abstractC3045qm, abstractC3045qm.getClass());
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x14, "htmlVideoTemplateEvents");
                        c3170vi8.a.a(enumC3212x14, jSONObjectA);
                    }
                } else if (abstractC3045qm instanceof C2968nn) {
                    A8[] a8Arr = {A8.PLAYING};
                    A8 a8 = A8.f;
                    a(d8, a8Arr, null, null, a8, 6);
                    if (d8.q.get() == a8 && (c3170vi2 = d8.n) != null) {
                        EnumC3212x8 enumC3212x15 = EnumC3212x8.VIDEO_PLAYBACK_STATE;
                        HtmlVideoPlaybackState htmlVideoPlaybackStateA = d8.k.a();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlaybackStateA, "obj");
                        JSONObject jSONObjectA2 = AbstractC3240ya.a(htmlVideoPlaybackStateA, HtmlVideoPlaybackState.class);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x15, "htmlVideoTemplateEvents");
                        c3170vi2.a.a(enumC3212x15, jSONObjectA2);
                    }
                } else if (abstractC3045qm instanceof Gn) {
                    A8[] a8Arr2 = {A8.LOADED, A8.f, A8.COMPLETED};
                    A8 a9 = A8.PLAYING;
                    a(d8, a8Arr2, null, null, a9, 6);
                    if (d8.q.get() == a9 && (c3170vi = d8.n) != null) {
                        EnumC3212x8 enumC3212x16 = EnumC3212x8.VIDEO_PLAYBACK_STATE;
                        HtmlVideoPlaybackState htmlVideoPlaybackStateA2 = d8.k.a();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlaybackStateA2, "obj");
                        JSONObject jSONObjectA3 = AbstractC3240ya.a(htmlVideoPlaybackStateA2, HtmlVideoPlaybackState.class);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x16, "htmlVideoTemplateEvents");
                        c3170vi.a.a(enumC3212x16, jSONObjectA3);
                    }
                } else if (abstractC3045qm instanceof Jn) {
                    C3170vi c3170vi9 = d8.n;
                    if (c3170vi9 != null) {
                        EnumC3212x8 enumC3212x17 = EnumC3212x8.VIDEO_QUARTILES_EVENT;
                        EnumC2798h8[] enumC2798h8Arr5 = EnumC2798h8.a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x17, "htmlVideoTemplateEvents");
                        c3170vi9.a.a(enumC3212x17, "q0");
                    }
                } else if (abstractC3045qm instanceof C3108t8) {
                    C3108t8 c3108t8 = (C3108t8) abstractC3045qm;
                    float f = c3108t8.a / 1000.0f;
                    float f2 = c3108t8.b / 1000.0f;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", Float.valueOf(f));
                    jSONObject.put("duration", Float.valueOf(f2));
                    C3170vi c3170vi10 = d8.n;
                    if (c3170vi10 != null) {
                        EnumC3212x8 enumC3212x18 = EnumC3212x8.VIDEO_PLAYBACK_UPDATE;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x18, "htmlVideoTemplateEvents");
                        c3170vi10.a.a(enumC3212x18, jSONObject);
                    }
                } else if (abstractC3045qm instanceof C3082s8) {
                    C3170vi c3170vi11 = d8.n;
                    if (c3170vi11 != null) {
                        EnumC3212x8 enumC3212x19 = EnumC3212x8.VIDEO_PLAYER_POSITION;
                        VideoViewPosition videoViewPosition = ((C3082s8) abstractC3045qm).a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoViewPosition, "obj");
                        JSONObject jSONObjectA4 = AbstractC3240ya.a(videoViewPosition, VideoViewPosition.class);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x19, "htmlVideoTemplateEvents");
                        c3170vi11.a.a(enumC3212x19, jSONObjectA4);
                    }
                } else if (abstractC3045qm instanceof C2720e8) {
                    C3170vi c3170vi12 = d8.n;
                    if (c3170vi12 != null) {
                        EnumC3212x8 enumC3212x20 = EnumC3212x8.VIDEO_CAN_PLAY_THROUGH;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x20, "htmlVideoTemplateEvents");
                        c3170vi12.a.a(enumC3212x20, (Object) null);
                    }
                } else if (abstractC3045qm instanceof C3005p8) {
                    C3170vi c3170vi13 = d8.n;
                    if (c3170vi13 != null) {
                        EnumC3212x8 enumC3212x21 = EnumC3212x8.VIDEO_LOADED_METADATA;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x21, "htmlVideoTemplateEvents");
                        c3170vi13.a.a(enumC3212x21, (Object) null);
                    }
                } else if (abstractC3045qm instanceof W1) {
                    C3170vi c3170vi14 = d8.n;
                    if (c3170vi14 != null) {
                        EnumC3212x8 enumC3212x22 = EnumC3212x8.VIDEO_PLAYBACK_STATE;
                        HtmlVideoPlaybackState htmlVideoPlaybackStateA3 = d8.k.a();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlaybackStateA3, "obj");
                        JSONObject jSONObjectA5 = AbstractC3240ya.a(htmlVideoPlaybackStateA3, HtmlVideoPlaybackState.class);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3212x22, "htmlVideoTemplateEvents");
                        c3170vi14.a.a(enumC3212x22, jSONObjectA5);
                    }
                } else if ((abstractC3045qm instanceof C3238y8) && (hi = d8.b) != null) {
                    Map mapA = hi.a();
                    C3172vk c3172vk = C3172vk.a;
                    C3172vk.b("ViewStateOnParentAttached", mapA, EnumC3276zk.SDK);
                }
            }
            if ((!z || (abstractC3045qm instanceof Hn) || (abstractC3045qm instanceof Qn) || (abstractC3045qm instanceof C2993om) || (abstractC3045qm instanceof Jn) || (abstractC3045qm instanceof C2968nn) || (abstractC3045qm instanceof Gn) || (abstractC3045qm instanceof C3031q8) || (abstractC3045qm instanceof W1)) && (mf = d8.p) != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "videoEvent");
                oe = mf.e;
                if (oe != null) {
                    oe.a(abstractC3045qm);
                }
            }
            return;
        }
        d8 = this;
        if (z) {
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "videoEvent");
        oe = mf.e;
        if (oe != null) {
            oe.a(abstractC3045qm);
        }
    }
}
