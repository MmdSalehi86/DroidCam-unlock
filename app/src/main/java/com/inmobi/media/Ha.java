package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0351We;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.media.GestureDetectorOnGestureListenerC3222xi;
import com.inmobi.media.InterfaceC2650bf;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Ha {
    public final GestureDetectorOnGestureListenerC3222xi a;
    public final int b;
    public InterfaceC3213x9 c;

    public Ha(int i, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "mRenderView");
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = i;
    }

    public static final void b(Ha ha, String str, String str2) {
        C2801hb.a(ha.a.getLandingPageHandler(), "open", str, str2, (C2904lb) null, 24);
    }

    public static final void c(Ha ha, String str, String str2) {
        C2904lb c2904lb;
        try {
            C2930mb c2930mb = ha.a.getLandingPageHandler().f;
            if (c2930mb != null) {
                String strA = AbstractC2672cb.a(str2);
                C2801hb landingPageHandler = ha.a.getLandingPageHandler();
                int i = landingPageHandler.i + 1;
                landingPageHandler.i = i;
                c2904lb = new C2904lb(c2930mb, strA, i, SystemClock.elapsedRealtime());
            } else {
                c2904lb = null;
            }
            if (c2904lb != null) {
                c2904lb.f = "IN_NATIVE";
            }
            ha.a.getLandingPageHandler().d("openEmbedded", str, str2, c2904lb);
        } catch (Exception e) {
            ha.a.a(str, "Unexpected error", "openEmbedded");
            Xb.a((byte) 1, xcsxTCsNzokgj.TSv, "Failed to open URL; SDK encountered unexpected error");
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "SDK encountered unexpected error in handling openEmbedded() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void e(Ha ha, String str, String str2) {
        try {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = ha.a;
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            gestureDetectorOnGestureListenerC3222xi.b(str, str2.subSequence(i, length + 1).toString());
        } catch (Exception e) {
            ha.a.a(str, "Unexpected error", "playVideo");
            Xb.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "SDK encountered unexpected error in handling playVideo() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void f(Ha ha, String str, String str2) {
        try {
            ha.a.getSiblingWebviewManager().b(ha.a.getRoute().b, str, str2);
        } catch (Exception e) {
            ha.a.a("sendMessage", Oi.a(str, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE));
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "SDK encountered unexpected error in handling sendMessage() request from creative; " + e.getMessage());
            }
        }
    }

    public final EnumC2994on a(String str) {
        try {
            for (Object obj : EnumC2994on.c) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((EnumC2994on) obj).a, str)) {
                    return (EnumC2994on) obj;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Exception unused) {
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 == null) {
                return null;
            }
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "No matching action found for - " + str);
            return null;
        }
    }

    @JavascriptInterface
    public final void asyncPing(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "asyncPing called: " + str2);
        }
        if (!URLUtil.isValidUrl(str2)) {
            this.a.a(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            InterfaceC2437x288c8471 interfaceC2437x288c8471A = ((F9) Ve.c.getValue()).a(new Xe(str2, null, null, null, null, false, 62));
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ᖣúᲱlᥢþᚗù㡋òⷓÿ㥫C㕬µ㻻ñ㺗åくiᇮxとm㣤Ë㞄ë㟵ⱀᮉ㑩㞍
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return com.inmobi.media.Ha.a(this.f20920hKqkFVOX, (InterfaceC2650bf) obj);
                }
            };
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2437x288c8471A, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onCompleted");
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new I3(interfaceC2437x288c8471A, interfaceC1907DjtfZs, null), 3, null);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "asyncPing");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "SDK encountered internal error in handling asyncPing() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void cancelSaveContent(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "mediaId");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "cancelSaveContent called. mediaId:" + str2);
        }
    }

    @JavascriptInterface
    public final void close(final String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "close called");
        }
        final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).a(str3, "webview not present cannot be closed");
                return;
            }
            return;
        }
        if (!gestureDetectorOnGestureListenerC3222xiA.P0) {
            ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㬔Öᱹß㴰vኃI㸬óォÊ㙕Ü㒇ÆቼªᒭºㅶE㟄cᯒr㫠î
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.a(gestureDetectorOnGestureListenerC3222xiA, this, str);
                }
            };
            executorC2853jc.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
            executorC2853jc.a.post(runnable);
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).b(str4, "close called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void closeAll(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "closeAll is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            gestureDetectorOnGestureListenerC3222xiA.h();
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void closeCustomExpand(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "closeCustomExpand called.");
        }
        if (this.b == 1) {
            if (this.a != null) {
                new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᑴÖ㮜ß㨁vᢓIእóᲣÊᤑÜញÆ㞋ªⰸºⵖE㻤cㅌrዞîᕳQ㸟ø㯹T㑵n㒁Ì㡸pᚨuṁW㠓õ
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.inmobi.media.Ha.a(this.f20832hKqkFVOX);
                    }
                });
                return;
            }
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).b(str4, "closeCustomExpand called in incorrect Ad type: " + this.b);
        }
    }

    @JavascriptInterface
    public final void createVideoPlayer(String str, String str2) throws JSONException {
        Object objM24308RSAaYb;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "createVideoPlayer is called with config - " + str2);
        }
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMessage", "Invalid config");
        jSONObject.put("jsCommand", "createVideoPlayer");
        jSONObject.put("params", "null");
        if (str2 != null) {
            Object obj = null;
            try {
                JSONObject jSONObject2 = new JSONObject(str2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject2, "jsonObject");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(HtmlVideoPlayerRequest.class, "type");
                HtmlVideoPlayerRequest htmlVideoPlayerRequest = (HtmlVideoPlayerRequest) HtmlVideoPlayerRequest.class.cast(AbstractC3240ya.a(jSONObject2, HtmlVideoPlayerRequest.class, null, null));
                if (htmlVideoPlayerRequest == null || (objM24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new Ba(this, htmlVideoPlayerRequest, null), 3, null)) == null) {
                    EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_READY;
                    a(str, jSONObject);
                    obj = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } else {
                    obj = objM24308RSAaYb;
                }
            } catch (JSONException e) {
                EnumC3212x8 enumC3212x9 = EnumC3212x8.VIDEO_READY;
                a(str, jSONObject);
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).a(str4, "Error while creating config Json.", e);
                    obj = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
            if (obj != null) {
                return;
            }
        }
        EnumC3212x8 enumC3212x10 = EnumC3212x8.VIDEO_READY;
        a(str, jSONObject);
        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @JavascriptInterface
    public final void customExpand(String str, String str2, int i, float f, boolean z, boolean z2) {
        C2904lb c2904lb;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "customExpand called");
        }
        if (this.a.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "customExpand called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b != 1) {
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str5, "customExpand called in incorrect Ad type: " + this.b);
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                boolean z4 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z3 ? i2 : length), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            if (str2.subSequence(i2, length + 1).toString().length() != 0) {
                if (i < 0 || i >= Z5.values().length) {
                    this.a.a(str, "Invalid inputType", "customExpand");
                    return;
                }
                if (f < 0.0f || f > 1.0f) {
                    this.a.a(str, "Invalid screenPercentage", "customExpand");
                    return;
                }
                C2930mb c2930mb = this.a.getLandingPageHandler().f;
                if (c2930mb != null) {
                    String strA = AbstractC2672cb.a(str2);
                    C2801hb landingPageHandler = this.a.getLandingPageHandler();
                    int i3 = landingPageHandler.i + 1;
                    landingPageHandler.i = i3;
                    c2904lb = new C2904lb(c2930mb, strA, i3, SystemClock.elapsedRealtime());
                } else {
                    c2904lb = null;
                }
                C2904lb c2904lb2 = c2904lb;
                if (c2904lb2 != null) {
                    c2904lb2.f = "IN_CUSTOM";
                }
                this.a.getLandingPageHandler().a(Za.LPClickStart, c2904lb2, (Integer) 8008);
                a(str, str2, i, f, z2, c2904lb2);
                return;
            }
        }
        this.a.a(str, "Invalid " + i, "customExpand");
    }

    @JavascriptInterface
    public final void customExpandInNative(final String str, final String str2, final float f, final boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "customExpandInNative called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "customExpandInNative called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b == 1) {
            if (f < 0.0f || f > 1.0f) {
                gestureDetectorOnGestureListenerC3222xi.a(str, "Invalid screenPercentage", "customExpandInNative");
                return;
            } else {
                AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.㟭Ùᓛs㧻NὓJ㫋ÀᣦðẾM㵢é㥪ú㖬lᦜþệùㅁòዮÿᎲCẩµ㳦ñ㞔å㠲iẦx㶫mᮊËṲëᯛㆃ㧟ᑭᄑᗢᘽₖⲇ㔗
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.inmobi.media.Ha.a(this.f22994hKqkFVOX, str, str2, f, z);
                    }
                });
                return;
            }
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str5 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).b(str5, "customExpandInNative called in incorrect Ad type: " + this.b);
        }
    }

    @JavascriptInterface
    public final void destroyVideoPlayer(String str) {
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new Ca(this, null), 3, null);
    }

    @JavascriptInterface
    public final void destroyWebView(String str, final String str2) throws JSONException {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "destroyWebView called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null && gestureDetectorOnGestureListenerC3222xiA.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "destroyWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC3222xi.a("destroyWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ⲊSᓆA㒷Ñⶭaᚔêᒣãጂæ㣓Y㠗Ð㿳b㒮Ó㯨LᇘdᖏHᥫì㪴g㸀w㤀á㹞GㆷPⰼDᆾj㦢Ç㐲t㻏âᒻÛᔕfᾳÁ㝩à
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.a(this.f22082hKqkFVOX, str2);
                }
            };
            executorC2853jc.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
            executorC2853jc.a.post(runnable);
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        InterfaceC1049p2 interfaceC1049p3 = Oi.a;
        JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
        gestureDetectorOnGestureListenerC3222xi2.a("destroyWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void disableBackButton(String str, final boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "disableBackButton called");
        }
        this.a.getWebViewFactory().a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.㰧éᓻúẹlᚹþᔄù㲗òㄓÿ㧮CㅎµㄖñミåᐹiᏇxㄎmắË㢜ë㛄ა㞼㮔㺜㘴㖅㧚㹏㶿㘓ቄᥒ㔭㴔㲿ジㄉ
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Ha.a(z, (GestureDetectorOnGestureListenerC3222xi) obj);
            }
        });
    }

    @JavascriptInterface
    public final void disableCloseRegion(final String str, final boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "disableCloseRegion called");
        }
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㥚º㠖EᔳcፕrᇏîᇇQ㚄ø㱏T㱮n㒾Ì㣱pⶍu㩘Wមõᴎe㸈U㾁ÈᾎÉᾜÚㅘzᴫûᗎy㻳ÅᯗÃ㭧ÄᮇïᳮÝᇫhἹô
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.a(this.f23053hKqkFVOX, z, str);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @JavascriptInterface
    public final void enableNativeGestures(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "enableNativeGestures called with enabled: " + z);
        }
        this.a.setEnableNativeGestures(z);
    }

    @JavascriptInterface
    public final void enableTouchEndCallback(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "enableTouchEndCallback called with enabled: " + z);
        }
        this.a.setEnableTouchEndCallback(z);
    }

    @JavascriptInterface
    public final void executeVideoPlayerActions(String str, String str2, String str3) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "action");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "executeVideoPlayerActions is called with action - " + str2 + ", " + str3);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoCommand", str2);
        jSONObject.put("config", str3);
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorMessage", "Invalid action");
        jSONObject2.put("jsCommand", "executeVideoPlayerActions");
        jSONObject2.put("params", String.valueOf(jSONObject));
        try {
            EnumC2994on enumC2994onA = a(str2);
            if (enumC2994onA != null && AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new Da(this, enumC2994onA, jSONObject, null), 3, null) != null) {
                return;
            }
            EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_READY;
            a(str, jSONObject2);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (JSONException e) {
            EnumC3212x8 enumC3212x9 = EnumC3212x8.VIDEO_READY;
            a(str, jSONObject2);
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).a(str5, "Error while creating action Json.", e);
            }
        }
    }

    @JavascriptInterface
    public final void fireAdFailed(String str) {
        fireAdFailed(str, "");
    }

    @JavascriptInterface
    public final void fireAdReady(String str) {
        try {
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).a(str2, "fireAdReady called.");
            }
            this.a.q();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdReady");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "SDK encountered unexpected error in handling fireAdReady() signal from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void fireComplete(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "fireComplete is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.i();
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void fireSkip(String str) {
        InterfaceC3213x9 interfaceC3213x9;
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).a(str2, "fireSkip is called");
        }
        if (this.a == null && (interfaceC3213x9 = this.c) != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).b(str3, "Found a null instance of render view!");
        }
        this.a.P();
    }

    @JavascriptInterface
    public final String getAdContext(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getAdContext is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            InterfaceC3204x0 adPodHandler = gestureDetectorOnGestureListenerC3222xiA.getAdPodHandler();
            if (adPodHandler != null) {
                return ((AbstractC2920m1) adPodHandler).v();
            }
            return null;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        }
        return null;
    }

    @JavascriptInterface
    public final void getBlob(String str, String str2) {
        J2 j2;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "getBlob is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x11 != null) {
            String str5 = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
            ((C3239y9) interfaceC3213x11).a(str5, "getBlob");
        }
        if (str == null || str2 == null || (j2 = gestureDetectorOnGestureListenerC3222xi.k0) == null) {
            return;
        }
        ((AbstractC2920m1) j2).a(str, str2, gestureDetectorOnGestureListenerC3222xi, gestureDetectorOnGestureListenerC3222xi.getImpressionId());
    }

    @JavascriptInterface
    public final String getCurrentPosition(String str) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getCurrentPosition called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
        if (gestureDetectorOnGestureListenerC3222xi2 == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 == null) {
                return "";
            }
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
            return "";
        }
        synchronized (gestureDetectorOnGestureListenerC3222xi2.getCurrentPositionMonitor()) {
            this.a.G = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᜉGᢾP㠙D㺠jᬤÇឋtἸâ㩾ÛራfⶱÁ㭘à㽍Zᴪè㜩Ù㷅s㬫NⲞJⴌÀⱘð㯎M㮟é㠊ú㠢lㅻþ㟡ùᎾòᮃÿ㡙C㚷µ㟉ñᦍåㆢiṬx㯈m
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.b(this.f21222hKqkFVOX);
                }
            });
            while (true) {
                gestureDetectorOnGestureListenerC3222xi = this.a;
                if (gestureDetectorOnGestureListenerC3222xi.G) {
                    try {
                        gestureDetectorOnGestureListenerC3222xi.getCurrentPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
        return gestureDetectorOnGestureListenerC3222xi.getCurrentPosition();
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getCurrentRenderingIndex is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            return gestureDetectorOnGestureListenerC3222xiA.getCurrentRenderingPodAdIndex();
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 == null) {
            return 0;
        }
        String str3 = Ia.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
        ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        return 0;
    }

    @JavascriptInterface
    public final String getDefaultPosition(String str) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getDefaultPosition called");
        }
        synchronized (this.a.getDefaultPositionMonitor()) {
            this.a.F = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ⰕË㭊ë㪚ᗙᰏ㭶㘫㡌ᾉ㢀ⵉ㮄㖕ᝁⰈ㱼ᙸ㹔ᣐᡀⱵ㕊ヹ㪦ᾲᄠᤎṹⴲ㢟ㆈⰰ
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.c(this.f22016hKqkFVOX);
                }
            });
            while (true) {
                gestureDetectorOnGestureListenerC3222xi = this.a;
                if (gestureDetectorOnGestureListenerC3222xi.F) {
                    try {
                        gestureDetectorOnGestureListenerC3222xi.getDefaultPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
        return gestureDetectorOnGestureListenerC3222xi.getDefaultPosition();
    }

    @JavascriptInterface
    public final int getDeviceVolume(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getDeviceVolume called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
            }
            return -1;
        }
        try {
            Jc mediaProcessor = gestureDetectorOnGestureListenerC3222xi.getMediaProcessor();
            if (mediaProcessor != null) {
                return mediaProcessor.a();
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getDeviceVolume");
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling getDeviceVolume() request from creative; " + e.getMessage());
            }
        }
        return -1;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getMaxDeviceVolume called");
        }
        try {
            F5 f5 = F5.a;
            f5.getClass();
            return ((Number) F5.f.getValue(f5, F5.b[0])).intValue();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getMaxDeviceVolume");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; " + e.getMessage());
            }
            return 0;
        }
    }

    @JavascriptInterface
    public final String getMaxSize(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getMaxSize called");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Activity fullScreenActivity = this.a.getFullScreenActivity();
            if (fullScreenActivity == null) {
                Context containerContext = this.a.getContainerContext();
                if ((containerContext instanceof Activity ? (Activity) containerContext : null) == null) {
                    return getScreenSize(str);
                }
                Context containerContext2 = this.a.getContainerContext();
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(containerContext2, "null cannot be cast to non-null type android.app.Activity");
                fullScreenActivity = (Activity) containerContext2;
            }
            FrameLayout frameLayout = (FrameLayout) fullScreenActivity.findViewById(R.id.content);
            C0351We c0351We = new C0351We();
            c0351We.f18110hKqkFVOX = N3.b(frameLayout.getWidth() / R5.b());
            C0351We c0351We2 = new C0351We();
            c0351We2.f18110hKqkFVOX = N3.b(frameLayout.getHeight() / R5.b());
            if (this.a.getFullScreenActivity() != null && (c0351We.f18110hKqkFVOX == 0 || c0351We2.f18110hKqkFVOX == 0)) {
                com.dev47apps.obsdroidcam.N.m18273ixm(frameLayout);
                Aa aa = new Aa(frameLayout, this.c);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(aa);
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new Ea(aa, c0351We, c0351We2, null), 3, null);
            }
            try {
                jSONObject.put("width", c0351We.f18110hKqkFVOX);
                jSONObject.put("height", c0351We2.f18110hKqkFVOX);
            } catch (JSONException e) {
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str3 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).a(str3, "Error while creating max size Json.", e);
                }
            }
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).a(str4, "getMaxSize called:" + jSONObject);
            }
        } catch (Exception e2) {
            this.a.a(str, "Unexpected error", "getMaxSize");
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in handling getMaxSize() request from creative; " + e2.getMessage());
            }
        }
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final String getOrientation(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getOrientation called");
        }
        byte bG = R5.g();
        if (bG == 1) {
            return "0";
        }
        if (bG == 3) {
            return "90";
        }
        if (bG == 2) {
            return "180";
        }
        return bG == 4 ? "270" : "-1";
    }

    @JavascriptInterface
    public final String getOrientationProperties(String str) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            gestureDetectorOnGestureListenerC3222xiA = this.a;
        }
        String str2 = gestureDetectorOnGestureListenerC3222xiA.getOrientationProperties().d;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "getOrientationProperties called: " + str2);
        }
        com.dev47apps.obsdroidcam.N.m18273ixm(str2);
        return str2;
    }

    @JavascriptInterface
    public final String getPlacementType(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getPlacementType called");
        }
        return 1 == this.b ? "interstitial" : "inline";
    }

    @JavascriptInterface
    public final String getPlatform(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 == null) {
            return "android";
        }
        String str2 = Ia.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
        ((C3239y9) interfaceC3213x9).a(str2, "getPlatform. Platform:android");
        return "android";
    }

    @JavascriptInterface
    public final String getPlatformVersion(String str) {
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getPlatformVersion. Version:" + strValueOf);
        }
        return strValueOf;
    }

    @JavascriptInterface
    public final String getPlaybackState(String str) {
        InterfaceC3213x9 interfaceC3213x9;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C0365Ye c0365Ye = new C0365Ye();
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new Fa(this, c0365Ye, countDownLatch, null), 3, null);
        if (!countDownLatch.await(1L, TimeUnit.SECONDS) && (interfaceC3213x9 = this.c) != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).b(str2, "getPlaybackState timed out waiting on main thread");
        }
        JSONObject jSONObject = (JSONObject) c0365Ye.f18220hKqkFVOX;
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return null;
    }

    @JavascriptInterface
    public final String getSafeArea(String str) {
        JSONObject safeArea = this.a.getSafeArea();
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getSafeArea called:" + safeArea);
        }
        if (safeArea != null) {
            return safeArea.toString();
        }
        return null;
    }

    @JavascriptInterface
    public final String getScreenSize(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", R5.h().a);
            jSONObject.put("height", R5.h().b);
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).c(str2, "Message:Width x Height : " + R5.h().a + "x" + R5.h().b);
            }
        } catch (JSONException unused) {
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getScreenSize");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "SDK encountered unexpected error while getting screen dimensions; " + e.getMessage());
            }
        }
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "getScreenSize called:" + string);
        }
        return string;
    }

    @JavascriptInterface
    public final String getSdkVersion(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 == null) {
            return "11.3.0";
        }
        String str2 = Ia.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
        ((C3239y9) interfaceC3213x9).a(str2, "getSdkVersion called. Version:11.3.0");
        return "11.3.0";
    }

    @JavascriptInterface
    public final long getShowTimeStamp(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "getShowTimeStamp is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 == null) {
                return 0L;
            }
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
            return 0L;
        }
        long showTimeStamp = gestureDetectorOnGestureListenerC3222xiA.getShowTimeStamp();
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "getShowTimeStamp is " + showTimeStamp);
        }
        return showTimeStamp;
    }

    @JavascriptInterface
    public final String getState(String str) {
        String viewState = this.a.getViewState();
        Locale locale = Locale.ENGLISH;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = viewState.toLowerCase(locale);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).c(str2, "getState called:" + lowerCase);
        }
        return lowerCase;
    }

    @JavascriptInterface
    public final String getVersion(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 == null) {
            return "2.0";
        }
        String str2 = Ia.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
        ((C3239y9) interfaceC3213x9).a(str2, "getVersion called. Version:2.0");
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "impressionFired is called");
        }
        this.a.C();
    }

    @JavascriptInterface
    public final void incentCompleted(String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "incentCompleted called. IncentData:" + str2);
        }
        if (str2 == null) {
            try {
                this.a.getListener().b(new HashMap());
                return;
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "incentCompleted");
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).b(str4, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e.getMessage());
                    return;
                }
                return;
            }
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(next, "null cannot be cast to non-null type kotlin.String");
                    String str5 = next;
                    map.put(str5, jSONObject.get(str5));
                }
                try {
                    this.a.getListener().b(map);
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } catch (Exception e2) {
                    this.a.a(str, "Unexpected error", "incentCompleted");
                    InterfaceC3213x9 interfaceC3213x11 = this.c;
                    if (interfaceC3213x11 != null) {
                        String str6 = Ia.a;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "access$getTAG$p(...)");
                        ((C3239y9) interfaceC3213x11).b(str6, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e2.getMessage());
                        com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            } catch (JSONException unused) {
                this.a.getListener().b(new HashMap());
                com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } catch (Exception e3) {
            this.a.a(str, "Unexpected error", "incentCompleted");
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str7 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str7, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str7, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e3.getMessage());
                com.dev47apps.obsdroidcam.Ho ho4 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "isBackButtonDisabled called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            gestureDetectorOnGestureListenerC3222xiA = this.a;
        }
        return gestureDetectorOnGestureListenerC3222xiA.L;
    }

    @JavascriptInterface
    public final String isDeviceMuted(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "isDeviceMuted called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 == null) {
                return "false";
            }
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
            return "false";
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "JavaScript called: isDeviceMuted()");
        }
        boolean z = false;
        try {
            Jc mediaProcessor = this.a.getMediaProcessor();
            com.dev47apps.obsdroidcam.N.m18273ixm(mediaProcessor);
            InterfaceC3213x9 interfaceC3213x12 = mediaProcessor.b;
            if (interfaceC3213x12 != null) {
                ((C3239y9) interfaceC3213x12).c("MraidMediaProcessor", "isVolumeMuted");
            }
            Context context = AbstractC2757fj.a;
            if (context != null) {
                AudioManager audioManager = null;
                try {
                    Object systemService = context.getSystemService("audio");
                    if (!(systemService instanceof AudioManager)) {
                        systemService = null;
                    }
                    audioManager = (AudioManager) systemService;
                } catch (Throwable unused) {
                }
                if (audioManager != null && 2 != audioManager.getRingerMode()) {
                    z = true;
                }
            }
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x13 = this.c;
            if (interfaceC3213x13 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x13).b(str5, "SDK encountered unexpected error in checking if device is muted; " + e.getMessage());
            }
        }
        return String.valueOf(z);
    }

    @JavascriptInterface
    public final boolean isViewable(String str) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            return gestureDetectorOnGestureListenerC3222xi.J == EnumC2814ho.VISIBLE;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).b(str2, "Found a null instance of render view!");
        }
        return false;
    }

    @JavascriptInterface
    public final void loadAd(String str, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "loadAd is called with index - " + i);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            gestureDetectorOnGestureListenerC3222xiA.b(i);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void loadWebView(String str, final String str2, final String str3) throws JSONException {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "loadWebView called with html: " + str3);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null && gestureDetectorOnGestureListenerC3222xiA.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str5, "loadWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC3222xi.a("loadWebView", jSONObjectA);
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA2 = a();
        if (gestureDetectorOnGestureListenerC3222xiA2 == null || gestureDetectorOnGestureListenerC3222xiA2.getPlacementType() != 1) {
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str6 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str6, "sibling creation not allowed for inline placement type");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p3 = Oi.a;
            JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
            gestureDetectorOnGestureListenerC3222xi2.a("loadWebView", jSONObjectA2);
            return;
        }
        if (str2 == null || com.dev47apps.obsdroidcam.Pk.m18528zyhK(str2)) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi3 = this.a;
            InterfaceC1049p2 interfaceC1049p4 = Oi.a;
            JSONObject jSONObjectA3 = AbstractC3067rj.a("", "targetViewId", "id", "");
            jSONObjectA3.put("errorCode", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            gestureDetectorOnGestureListenerC3222xi3.a("loadWebView", jSONObjectA3);
            return;
        }
        if (str3 == null || str3.length() == 0) {
            this.a.a("loadWebView", Oi.a(str2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE));
            return;
        }
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.უëḉၺጡፇᤃបဟ㷩ᰇᨿ㫬Მᐃᬒ㺼ᐸ㶪ㆉⲮ㡿ሳဥ㐭㰁ᇻ㩎㕁㼬㣜
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.a(this.f20504hKqkFVOX, str2, str3);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @JavascriptInterface
    public final void log(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).c(str3, "Log called. Message:" + str2);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        gestureDetectorOnGestureListenerC3222xi.getClass();
        C2705di c2705di = GestureDetectorOnGestureListenerC3222xi.g1;
        c2705di.getClass();
        if (!((Boolean) GestureDetectorOnGestureListenerC3222xi.j1.getValue(c2705di, C2705di.a[0])).booleanValue() || str2 == null) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi.getListener().a(str2);
    }

    @JavascriptInterface
    public final void logTelemetryEvent(String str, String str2, String str3) {
        if (str2 == null) {
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str4, "eventType is null");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str5 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).a(str5, "logTelemetryEvent is called: " + str2);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        gestureDetectorOnGestureListenerC3222xi.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "eventType");
        Hi hi = gestureDetectorOnGestureListenerC3222xi.e0;
        if (hi != null) {
            hi.a(str2, str3);
        }
    }

    @JavascriptInterface
    public final void onAudioStateChanged(String str, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "onAudioStateChanged is called: " + i);
        }
        Z1.b.getClass();
        Z1 z1 = (Z1) Z1.c.get(i);
        if (z1 == null) {
            z1 = Z1.d;
        }
        if (z1 != Z1.d) {
            this.a.getListener().a(z1);
        }
    }

    @JavascriptInterface
    public final void onOrientationChange(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, ">>> onOrientationChange() >>> This API is deprecated!");
        }
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "onAudioMuteInteraction is called: " + z);
        }
        this.a.getListener().a(z);
    }

    @JavascriptInterface
    public final void onUserInteraction(String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "onUserInteraction called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null && !gestureDetectorOnGestureListenerC3222xi.a()) {
            this.a.a("onUserInteraction");
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).a(str4, "onUserInteraction called. Params:" + str2);
        }
        if (str2 == null) {
            try {
                this.a.a(new HashMap());
                return;
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "onUserInteraction");
                InterfaceC3213x9 interfaceC3213x11 = this.c;
                if (interfaceC3213x11 != null) {
                    String str5 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x11).b(str5, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e.getMessage());
                    return;
                }
                return;
            }
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(next, "null cannot be cast to non-null type kotlin.String");
                    String str6 = next;
                    map.put(str6, jSONObject.get(str6));
                }
                try {
                    this.a.a(map);
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } catch (Exception e2) {
                    this.a.a(str, "Unexpected error", "onUserInteraction");
                    InterfaceC3213x9 interfaceC3213x12 = this.c;
                    if (interfaceC3213x12 != null) {
                        String str7 = Ia.a;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str7, "access$getTAG$p(...)");
                        ((C3239y9) interfaceC3213x12).b(str7, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e2.getMessage());
                        com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            } catch (Exception e3) {
                this.a.a(str, "Unexpected error", "onUserInteraction");
                InterfaceC3213x9 interfaceC3213x13 = this.c;
                if (interfaceC3213x13 != null) {
                    String str8 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str8, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x13).b(str8, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e3.getMessage());
                    com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        } catch (JSONException unused) {
            this.a.a(new HashMap());
            com.dev47apps.obsdroidcam.Ho ho4 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }

    @JavascriptInterface
    public final void openEmbedded(final String str, final String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "openEmbedded called");
        }
        if (!this.a.a()) {
            this.a.a("openEmbedded");
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (!gestureDetectorOnGestureListenerC3222xi.P0) {
            gestureDetectorOnGestureListenerC3222xi.s();
            AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.㡎ªṖº㫆E㲕cပrᐟî㳇Q㚶ø㓀TⰄn㭵Ìᄏp㑡u㪅W㯶õᾪe㽲U㾱ÈዜÉᢱÚᜥzẅûⴼy㪇Å㤘ÃᄲÄ㸗ï㮎Ý㛷h㳮ôၥK
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.c(this.f23008hKqkFVOX, str, str2);
                }
            });
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str4, "openEmbedded called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void openInlineInstaller(final String str, final String str2, boolean z, final String str3) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "openInlineInstaller called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str5, "openInlineInstaller called on unloaded ad");
                return;
            }
            return;
        }
        if (!z && !gestureDetectorOnGestureListenerC3222xi.a()) {
            this.a.a("openInlineInstaller");
        } else {
            this.a.s();
            AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ṸeᡴU㷻È㿉ÉሥÚṼzᄉûᶭyⵊÅᏣÃ㩊ÄⰬï㽄Ý㵌hẂô㬞K㾪ÏᧅÂ㑌q㣋Í㷿k㸭FἼVዕçᄌO㛨Õ㸝ØℼX㚢Þ㐎ö㝻Ò
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.a(this.f21721hKqkFVOX, str, str3, str2);
                }
            });
        }
    }

    @JavascriptInterface
    public final void openWithoutTracker(final String str, final String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "openWithoutTracker called");
        }
        if (!this.a.a()) {
            this.a.a("openWithoutTracker");
            return;
        }
        if (!this.a.P0) {
            AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᖴJኲÀ㦣ð㶊Mᑐéᒞú㕉lᭅþ㠞ù㭂òⅯÿ㪏CⲲµ㤴ñ㲍å㨛i㯵xᄩm㗮Ë㟭ëᓛ㧻ὓ㫋ᣦẾ㵢㥪㖬
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.d(this.f20926hKqkFVOX, str, str2);
                }
            });
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str4, "openWithoutTracker called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void ping(String str, String str2, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "ping called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC3213x9 interfaceC3213x11 = this.c;
                if (interfaceC3213x11 != null) {
                    String str5 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x11).a(str5, "JavaScript called ping() URL: >>> " + str2 + " <<<");
                }
                try {
                    E3 e3 = E3.a;
                    InterfaceC3213x9 interfaceC3213x12 = this.c;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
                    E3.a(str2, z, interfaceC3213x12);
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "ping");
                    Xb.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC3213x9 interfaceC3213x13 = this.c;
                    if (interfaceC3213x13 != null) {
                        String str6 = Ia.a;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "access$getTAG$p(...)");
                        ((C3239y9) interfaceC3213x13).b(str6, "SDK encountered unexpected error in handling ping() request from creative; " + e.getMessage());
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(String str, String str2, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "openInWebView called");
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).a(str4, "JavaScript called pingInWebView() URL: >>> " + str2 + " <<<");
                }
                try {
                    E3 e3 = E3.a;
                    InterfaceC3213x9 interfaceC3213x11 = this.c;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
                    Ug.a(Rg.REGULAR, new C3207x3(str2, z, interfaceC3213x11, null));
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "pingInWebView");
                    Xb.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC3213x9 interfaceC3213x12 = this.c;
                    if (interfaceC3213x12 != null) {
                        String str5 = Ia.a;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                        ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in handling pingInWebView() request from creative; " + e.getMessage());
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "pingInWebView");
    }

    @JavascriptInterface
    public final void pingV2(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "pingJson");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "pingV2 called with JSON: >>> " + str2 + " <<<");
        }
        try {
            this.a.g(str2);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "ping");
            this.a.a(e);
            Xb.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "SDK encountered unexpected error in handling ping() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void playVideo(final String str, final String str2) {
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str2, "http", false, 2, null) && (com.dev47apps.obsdroidcam.Mk.m18210hKqkFVOX(str2, "mp4", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18210hKqkFVOX(str2, "avi", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18210hKqkFVOX(str2, "m4v", false, 2, null))) {
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).a(str4, "JavaScript called: playVideo (" + str2 + ")");
                }
                new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㸂à㳽Zፊè㧼ÙᳵsᅈN㹓JⴴÀ㤽ðổM㰴éᐖú㺵lᚂþるùሺòቅÿᙀCㅮµやñ
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.inmobi.media.Ha.e(this.f23490hKqkFVOX, str, str2);
                    }
                });
                return;
            }
        }
        this.a.a(str, "Null or empty or invalid media playback URL supplied", "playVideo");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "registerBackButtonPressedEventListener called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            gestureDetectorOnGestureListenerC3222xi.l(str);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "registerBackButtonPressedEventListener");
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "registerDeviceMuteEventListener called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str != null) {
            try {
                Jc mediaProcessor = gestureDetectorOnGestureListenerC3222xi.getMediaProcessor();
                if (mediaProcessor != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
                    if (mediaProcessor.d == null) {
                        C2957nc c2957nc = new C2957nc(new Fc(mediaProcessor, str));
                        mediaProcessor.d = c2957nc;
                        c2957nc.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerDeviceMuteEventListener");
                InterfaceC3213x9 interfaceC3213x11 = this.c;
                if (interfaceC3213x11 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "registerDeviceVolumeChangeEventListener called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str != null) {
            try {
                Jc mediaProcessor = gestureDetectorOnGestureListenerC3222xi.getMediaProcessor();
                if (mediaProcessor != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
                    Context context = AbstractC2757fj.a;
                    if (context != null && mediaProcessor.e == null) {
                        C2957nc c2957nc = new C2957nc(new Hc(mediaProcessor, str, context, new Handler(Looper.getMainLooper())));
                        mediaProcessor.e = c2957nc;
                        c2957nc.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                InterfaceC3213x9 interfaceC3213x11 = this.c;
                if (interfaceC3213x11 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "registerHeadphonePluggedEventListener called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str != null) {
            try {
                Jc mediaProcessor = gestureDetectorOnGestureListenerC3222xi.getMediaProcessor();
                if (mediaProcessor != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
                    if (mediaProcessor.f == null) {
                        C2957nc c2957nc = new C2957nc(new Ec(mediaProcessor, str));
                        mediaProcessor.f = c2957nc;
                        c2957nc.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerHeadphonePluggedEventListener");
                InterfaceC3213x9 interfaceC3213x11 = this.c;
                if (interfaceC3213x11 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void saveBlob(String str, String str2) {
        J2 j2;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "saveBlob is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x11 != null) {
            String str5 = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "TAG");
            ((C3239y9) interfaceC3213x11).a(str5, "saveBlob");
        }
        if (str2 == null || (j2 = gestureDetectorOnGestureListenerC3222xi.k0) == null) {
            return;
        }
        ((AbstractC2920m1) j2).a(str2, gestureDetectorOnGestureListenerC3222xi.getImpressionId());
    }

    @JavascriptInterface
    public final void sendMessage(String str, final String str2, final String str3) throws JSONException {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "sendMessage called with message: " + str3);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null && gestureDetectorOnGestureListenerC3222xiA.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str5, "sendMessage called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC3222xi.a("sendMessage", jSONObjectA);
            return;
        }
        if (str2 == null || com.dev47apps.obsdroidcam.Pk.m18528zyhK(str2)) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p3 = Oi.a;
            JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            gestureDetectorOnGestureListenerC3222xi2.a("sendMessage", jSONObjectA2);
            return;
        }
        if (str3 == null || com.dev47apps.obsdroidcam.Pk.m18528zyhK(str3)) {
            this.a.a("sendMessage", Oi.a(str2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE));
            return;
        }
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ὮÍᐪk㡫FᐷV㛤ç㼃OⅦÕ㨤ØᶴX㖿ÞἱöὟÒ㪸äⅱoⱪBクí㯯üẵÎ㐬Ô㤯ýᖕRᅱS㜓AᚑÑ㽒aᢍêブãᑻæᝣYⰩÐᦑbⰋÓᓴLᨠd
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.f(this.f21846hKqkFVOX, str2, str3);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @JavascriptInterface
    public final void setAdContext(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "podAdContext");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "setAdContext is called " + str2);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            InterfaceC3204x0 adPodHandler = gestureDetectorOnGestureListenerC3222xiA.getAdPodHandler();
            if (adPodHandler != null) {
                ((AbstractC2920m1) adPodHandler).c(str2);
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str4, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void setOrientationProperties(String str, final String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "orientationPropertiesString");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "setOrientationProperties called: " + str2);
        }
        ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᒳñၔåᐒi㒞x㜿mᘉË㽋ëᔻ㱻ヱエᢪ㴝ᄍ㶒㱷㨀㜕㟀ᨲᲗᕘ㮉
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.b(this.f20844hKqkFVOX, str2);
            }
        };
        executorC2853jc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        executorC2853jc.a.post(runnable);
    }

    @JavascriptInterface
    public final void showAd(String str, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "showAd is called with index " + i);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            gestureDetectorOnGestureListenerC3222xiA.c(i);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void showAlert(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "alert");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "showAlert: " + str2);
        }
    }

    @JavascriptInterface
    public final void showWebView(String str, final String str2) throws JSONException {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "showEndCard called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null && gestureDetectorOnGestureListenerC3222xiA.P0) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "showWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
            if (str2 == null) {
                str2 = "";
            }
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC3222xi.a("showWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            ExecutorC2853jc executorC2853jc = (ExecutorC2853jc) AbstractC3184w6.e.getValue();
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㣈ZឍèᔝÙ㜄sᎄN㻦JⶻÀỶð㵈M㬋é㫪ú㛓lᾸþገùႬòᖥÿ㑚C㣖µ㽈ñ㯫åᾔiᘳxᄕm
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.c(this.f23026hKqkFVOX, str2);
                }
            };
            executorC2853jc.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
            executorC2853jc.a.post(runnable);
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        InterfaceC1049p2 interfaceC1049p3 = Oi.a;
        JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
        gestureDetectorOnGestureListenerC3222xi2.a("showWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void storePicture(String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "storePicture is deprecated and no-op. ");
        }
    }

    @JavascriptInterface
    public final void submitAdReport(String str, String str2, String str3, String str4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "adQualityUrl");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "enableUserAdReportScreenshot");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "templateInfo");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str5 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str5, "submitAdReport called");
        }
        this.a.a(str2, str4, com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str3, "1"));
    }

    @JavascriptInterface
    public final long timeSinceShow(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "timeSinceShow is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            return gestureDetectorOnGestureListenerC3222xiA.V();
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 == null) {
            return 0L;
        }
        String str3 = Ia.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
        ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of ad render view!");
        return 0L;
    }

    @JavascriptInterface
    public final void unload(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "unload called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            gestureDetectorOnGestureListenerC3222xiA = this.a;
        }
        try {
            gestureDetectorOnGestureListenerC3222xiA.E();
        } catch (Exception e) {
            gestureDetectorOnGestureListenerC3222xiA.a(str, "Unexpected error", "unload");
            Xb.a((byte) 1, "InMobi", "Failed to unload ad; SDK encountered an unexpected error");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "SDK encountered an expected error in handling the unload() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "unregisterBackButtonPressedEventListener called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            gestureDetectorOnGestureListenerC3222xi.X();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str4, "SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "unregisterDeviceMuteEventListener called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "Unregister device mute event listener ...");
        }
        try {
            Jc mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2957nc c2957nc = mediaProcessor.d;
                if (c2957nc != null) {
                    c2957nc.a();
                }
                mediaProcessor.d = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "unregisterDeviceVolumeChangeEventListener called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "Unregister device volume change listener ...");
        }
        try {
            Jc mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2957nc c2957nc = mediaProcessor.e;
                if (c2957nc != null) {
                    c2957nc.a();
                }
                mediaProcessor.e = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "unregisterHeadphonePluggedEventListener called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "Unregister headphone plugged event listener ...");
        }
        try {
            Jc mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2957nc c2957nc = mediaProcessor.f;
                if (c2957nc != null) {
                    c2957nc.a();
                }
                mediaProcessor.f = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void updateVideoPosition(String str, String str2) throws JSONException {
        Object objM24308RSAaYb;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "updateVideoPosition is called with position - " + str2);
        }
        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMessage", "Invalid position");
        jSONObject.put("jsCommand", "updateVideoPlayerPosition");
        jSONObject.put("params", "null");
        if (str2 != null) {
            Object obj = null;
            try {
                JSONObject jSONObject2 = new JSONObject(str2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject2, "jsonObject");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(VideoViewPosition.class, "type");
                VideoViewPosition videoViewPosition = (VideoViewPosition) VideoViewPosition.class.cast(AbstractC3240ya.a(jSONObject2, VideoViewPosition.class, null, null));
                if (videoViewPosition == null || (objM24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.f, null, null, new Ga(this, videoViewPosition, str2, null), 3, null)) == null) {
                    EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_READY;
                    a(str, jSONObject);
                    obj = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } else {
                    obj = objM24308RSAaYb;
                }
            } catch (JSONException e) {
                EnumC3212x8 enumC3212x9 = EnumC3212x8.VIDEO_READY;
                a(str, jSONObject);
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    String str4 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).a(str4, "Error while creating position Json.", e);
                    obj = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
            if (obj != null) {
                return;
            }
        }
        EnumC3212x8 enumC3212x10 = EnumC3212x8.VIDEO_READY;
        a(str, jSONObject);
        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @JavascriptInterface
    public final void useCustomClose(final String str, final boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "useCustomClose called:" + z);
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㚏Ò㶾äᗪo㓭Bᄢíᮿü㒝ÎᡔÔ㭄ýᲷRዀSቮA㿜Ñቖa㐫ê㠂ã㗟æ㯺YᦦÐᢞbⰕÓ㭊L㪚dᗙHᰏì㭶g㘫w㡌áᾉG㢀PⵉD
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.b(this.f22802hKqkFVOX, z, str);
            }
        });
    }

    @JavascriptInterface
    public final void zoom(String str, final int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "zoom is called " + str + " " + i);
        }
        AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ⶡÙⅾs㑉N㒋JᅺÀဃðᝤM㒲é㓩úᥭl㐱þᔧùẜòᇊÿ㰟C㮡µჁñⷘåℬi㩒xᕩm㧭Ë㴐ëざ㛰ሓḩᎶ㗲
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.a(this.f22179hKqkFVOX, i);
            }
        });
    }

    public static String b(String str) {
        return "TEMPLATE_" + str;
    }

    public static final void d(Ha ha, String str, String str2) {
        C2801hb.a(ha.a.getLandingPageHandler(), NSeizlmZ.Fobx, str, str2, (C2904lb) null, 8);
    }

    @JavascriptInterface
    public final void enableTouchBeginCallback(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, NSeizlmZ.ucRFuKbWUbqB);
            ((C3239y9) interfaceC3213x9).a(str2, "enableTouchBeginCallback called with enabled: " + z);
        }
        this.a.setEnableTouchBeginCallback(z);
    }

    @JavascriptInterface
    public final void fireAdFailed(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "errorCode");
        try {
            InterfaceC3213x9 interfaceC3213x9 = this.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).a(str3, "fireAdFailed called with ec " + str2 + ".");
            }
            if (com.dev47apps.obsdroidcam.Pk.m18528zyhK(str2)) {
                str2 = "3100";
            }
            this.a.d(b(str2));
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdFailed");
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str4, "SDK encountered unexpected error in handling fireAdFailed() signal from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final String getRenderableAdIndexes(String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        String str2 = MQgzfL.ewgbuTpuXPhfkzM;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, str2);
            ((C3239y9) interfaceC3213x9).a(str3, "getRenderableAdIndexes is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, str2);
                ((C3239y9) interfaceC3213x10).b(str4, "Found a null instance of ad render view!");
            }
            String string = new JSONArray().toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            return string;
        }
        JSONArray renderableAdIndexes = gestureDetectorOnGestureListenerC3222xiA.getRenderableAdIndexes();
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str5 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, str2);
            ((C3239y9) interfaceC3213x11).a(str5, "renderableAdIndexes called:" + renderableAdIndexes);
        }
        String string2 = renderableAdIndexes.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public final String isHeadphonePlugged(String str) {
        boolean zB;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "isHeadphonePlugged called");
        }
        if (this.a == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str3, "Found a null instance of render view!");
            }
            return NucPvexsjct.pfjHq;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.c;
        if (interfaceC3213x11 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x11).a(str4, "JavaScript called: isHeadphonePlugged()");
        }
        try {
            Jc mediaProcessor = this.a.getMediaProcessor();
            com.dev47apps.obsdroidcam.N.m18273ixm(mediaProcessor);
            mediaProcessor.getClass();
            zB = Jc.b();
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x12 = this.c;
            if (interfaceC3213x12 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x12).b(str5, "SDK encountered unexpected error in checking if headphones are plugged-in; " + e.getMessage());
            }
            zB = false;
        }
        return String.valueOf(zB);
    }

    @JavascriptInterface
    public final void open(final String str, final String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "open called");
        }
        if (!this.a.a()) {
            this.a.a(Rmgpdv.llpBhExEZth);
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (!gestureDetectorOnGestureListenerC3222xi.P0) {
            gestureDetectorOnGestureListenerC3222xi.s();
            AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.㬛úቈlᦩþ㯭ùἍò㗚ÿἤC㜐µⲩñⅨå㭻iᜩx㖳mᵟË㗃ë
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Ha.b(this.f23253hKqkFVOX, str, str2);
                }
            });
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).b(str4, "open called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void openExternal(String str, String str2, String str3) {
        C2904lb c2904lb;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "open External");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.c;
            if (interfaceC3213x10 != null) {
                String str5 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str5, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (gestureDetectorOnGestureListenerC3222xi.P0) {
            InterfaceC3213x9 interfaceC3213x11 = this.c;
            if (interfaceC3213x11 != null) {
                String str6 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x11).b(str6, "open called on unloaded ad");
                return;
            }
            return;
        }
        if (!gestureDetectorOnGestureListenerC3222xi.a()) {
            this.a.a("openExternal");
            return;
        }
        this.a.s();
        InterfaceC3213x9 interfaceC3213x12 = this.c;
        if (interfaceC3213x12 != null) {
            String str7 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str7, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x12).a(str7, "openExternal called with url: " + str2 + " , schema: " + AbstractC2672cb.a(str2) + ", fallback - " + str3);
        }
        C2930mb c2930mb = this.a.getLandingPageHandler().f;
        if (c2930mb != null) {
            String strA = AbstractC2672cb.a(str2);
            C2801hb landingPageHandler = this.a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            c2904lb = new C2904lb(c2930mb, strA, i, SystemClock.elapsedRealtime());
        } else {
            c2904lb = null;
        }
        if (c2904lb != null) {
            c2904lb.f = "EX_NATIVE";
        }
        this.a.getLandingPageHandler().a(Za.LPClickStart, c2904lb, (Integer) null);
        C2801hb landingPageHandler2 = this.a.getLandingPageHandler();
        landingPageHandler2.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("openExternal", "api");
        if (str2 != null) {
            landingPageHandler2.f(str, str2, str3, c2904lb);
            return;
        }
        if (str3 != null) {
            landingPageHandler2.f(str, str3, null, c2904lb);
            return;
        }
        landingPageHandler2.a(Za.e, c2904lb, (Integer) 2);
        Ya ya = landingPageHandler2.d;
        if (ya != null) {
            ya.a(str, "Empty url and fallback url", "openExternal");
        }
        InterfaceC3213x9 interfaceC3213x13 = landingPageHandler2.g;
        if (interfaceC3213x13 != null) {
            String str8 = TmKfQlOa.rGIdtPjcYCpkQK;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str8, "TAG");
            ((C3239y9) interfaceC3213x13).b(str8, "Empty deeplink and fallback urls");
        }
    }

    @JavascriptInterface
    public final String supports(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "feature");
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "Checking support for: " + str2);
        }
        String strValueOf = String.valueOf(this.a.n(str2));
        InterfaceC3213x9 interfaceC3213x10 = this.c;
        if (interfaceC3213x10 != null) {
            String str4 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x10).c(str4, xBrkh.mnhxogw + str2 + " support: " + strValueOf);
        }
        return strValueOf;
    }

    public static final void b(Ha ha) {
        try {
            ha.a.H();
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str, "SDK encountered unexpected error in getting/setting current position; " + e.getMessage());
            }
        }
    }

    public final GestureDetectorOnGestureListenerC3222xi a() {
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a.getRoute().b, "default")) {
            Jo webViewFactory = this.a.getWebViewFactory();
            webViewFactory.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
            return (GestureDetectorOnGestureListenerC3222xi) webViewFactory.b.get("default");
        }
        return this.a;
    }

    public static final void b(final Ha ha, String str) {
        Vf orientationProperties = ha.a.getOrientationProperties();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "json");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(orientationProperties, "op");
        final Vf vf = new Vf();
        vf.d = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("forceOrientation", orientationProperties.b);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strOptString, "optString(...)");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strOptString, "<set-?>");
            vf.b = strOptString;
            vf.a = jSONObject.optBoolean("allowOrientationChange", orientationProperties.a);
            String strOptString2 = jSONObject.optString("direction", orientationProperties.c);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strOptString2, "optString(...)");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strOptString2, "<set-?>");
            vf.c = strOptString2;
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(vf.b, SnuEYR.QbMuq) && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(vf.b, "landscape")) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("none", "<set-?>");
                vf.b = "none";
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(vf.c, "left") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(vf.c, "right")) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("right", "<set-?>");
                vf.c = "right";
            }
        } catch (JSONException unused) {
            vf = null;
        }
        if (vf != null) {
            ha.a.getWebViewFactory().a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.㰞OᙰÕ㵙ØᒒXⲅÞ㸔ö㒉Òᐼäⶬo㬒B㣹í㺬üᎌÎ㩻ÔᱣýᾡRἂS㜋A㷃Ñ㞡aᬊêへã㠈æ㧄YᙾÐᒴb㮊ÓᜆL
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return com.inmobi.media.Ha.a(this.f23300hKqkFVOX, vf, (GestureDetectorOnGestureListenerC3222xi) obj);
                }
            });
        }
    }

    public static final void a(Ha ha, String str, String str2, String str3) {
        C2904lb c2904lb;
        C2930mb c2930mb = ha.a.getLandingPageHandler().f;
        if (c2930mb != null) {
            String strA = AbstractC2672cb.a(str2);
            C2801hb landingPageHandler = ha.a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            c2904lb = new C2904lb(c2930mb, strA, i, SystemClock.elapsedRealtime());
        } else {
            c2904lb = null;
        }
        ha.a.getLandingPageHandler().a(Za.LPClickStart, c2904lb, (Integer) null);
        ha.a.getLandingPageHandler().a("openInlineInstaller", str, str2, str3, c2904lb);
    }

    public static final void c(Ha ha) {
        try {
            ha.a.I();
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str, "SDK encountered unexpected error in getting/setting default position; " + e.getMessage());
            }
        }
    }

    public static final void c(Ha ha, String str) {
        try {
            ha.a.getSiblingWebviewManager().b(ha.a.getRoute().b, str);
        } catch (Exception e) {
            ha.a.a("showWebView", Oi.a(str, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE));
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "SDK encountered unexpected error in handling showEndCard() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void a(Ha ha, String str, String str2, float f, boolean z) {
        C2904lb c2904lb;
        C2930mb c2930mb = ha.a.getLandingPageHandler().f;
        if (c2930mb != null) {
            String strA = AbstractC2672cb.a(str2);
            C2801hb landingPageHandler = ha.a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            c2904lb = new C2904lb(c2930mb, strA, i, SystemClock.elapsedRealtime());
        } else {
            c2904lb = null;
        }
        C2904lb c2904lb2 = c2904lb;
        if (c2904lb2 != null) {
            c2904lb2.f = "IN_NATIVE";
        }
        ha.a.getLandingPageHandler().a(Za.LPClickStart, c2904lb2, (Integer) 8010);
        int iA = ha.a.getLandingPageHandler().a("customExpandInNative", str, str2, c2904lb2, new U2(f, z));
        InterfaceC3213x9 interfaceC3213x9 = ha.c;
        if (interfaceC3213x9 != null) {
            String str3 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "customExpandInNativeRequest: " + iA);
        }
        if (iA == 3) {
            Z5 z5 = Z5.URL;
            ha.a(str, str2, 0, f, !z, c2904lb2);
        }
    }

    public static final void b(Ha ha, boolean z, String str) {
        try {
            ha.a.f(z);
        } catch (Exception e) {
            ha.a.a(str, "Unexpected error", "useCustomClose");
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "SDK encountered internal error in handling useCustomClose() request from creative; " + e.getMessage());
            }
        }
    }

    public final void a(final String str, String str2, final int i, final float f, final boolean z, final C2904lb c2904lb) {
        final C0365Ye c0365Ye = new C0365Ye();
        c0365Ye.f18220hKqkFVOX = str2;
        if (c2904lb != null) {
            c2904lb.f = "IN_CUSTOM";
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㜋ÿ㷃C㞡µᬊñへå㠈i㧄xᙾmᒴË㮊ëᜆᅯᰊᘄ㢦㺷ኍồ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ha.a(this.f22874hKqkFVOX, c2904lb, c0365Ye, i, str, f, z);
            }
        });
    }

    public static final void a(Ha ha, C2904lb c2904lb, C0365Ye c0365Ye, int i, String str, float f, boolean z) {
        String str2;
        C2904lb c2904lb2;
        C2904lb c2904lb3 = c2904lb;
        try {
            if (ha.a.getEmbeddedBrowserJsCallbacks() == null) {
                InterfaceC3213x9 interfaceC3213x9 = ha.c;
                if (interfaceC3213x9 != null) {
                    String str3 = Ia.a;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x9).b(str3, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");
                }
                ha.a.getLandingPageHandler().a(Za.e, c2904lb3, (Integer) 8002);
                return;
            }
            InterfaceC3213x9 interfaceC3213x10 = ha.c;
            if (interfaceC3213x10 != null) {
                String str4 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).a(str4, "Custom expand called. Url: " + c0365Ye.f18220hKqkFVOX);
            }
            Z5 z5 = Z5.values()[i];
            try {
                if (z5 == Z5.URL) {
                    try {
                        int iA = ha.a.getLandingPageHandler().a("customExpand", str, (String) c0365Ye.f18220hKqkFVOX, c2904lb3, (U2) null);
                        str2 = str;
                        try {
                            InterfaceC3213x9 interfaceC3213x11 = ha.c;
                            if (interfaceC3213x11 != null) {
                                String str5 = Ia.a;
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "access$getTAG$p(...)");
                                ((C3239y9) interfaceC3213x11).a(str5, "processCustomExpandRequest: " + iA);
                            }
                            if (iA == 3) {
                                InterfaceC2615a6 embeddedBrowserJsCallbacks = ha.a.getEmbeddedBrowserJsCallbacks();
                                if (embeddedBrowserJsCallbacks != null) {
                                    c2904lb2 = c2904lb;
                                    ((T8) embeddedBrowserJsCallbacks).a((String) c0365Ye.f18220hKqkFVOX, z5, f, z, ha.a.getViewTouchTimestamp(), c2904lb2);
                                } else {
                                    c2904lb2 = c2904lb;
                                }
                                ha.a.getLandingPageHandler().a(Za.LPStartSuccess, c2904lb2, (Integer) null);
                                Ya ya = ha.a.getLandingPageHandler().d;
                                if (ya != null) {
                                    ya.b("customExpand", str2, (String) c0365Ye.f18220hKqkFVOX);
                                    return;
                                }
                                return;
                            }
                            InterfaceC2615a6 embeddedBrowserJsCallbacks2 = ha.a.getEmbeddedBrowserJsCallbacks();
                            if (embeddedBrowserJsCallbacks2 != null) {
                                V8.a(((T8) embeddedBrowserJsCallbacks2).a);
                            }
                        } catch (Exception e) {
                            e = e;
                            c2904lb3 = c2904lb;
                            ha.a.a(str2, "Unexpected error", "customExpand");
                            ha.a.getLandingPageHandler().a(Za.e, c2904lb3, (Integer) 9);
                            Xb.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
                            InterfaceC3213x9 interfaceC3213x12 = ha.c;
                            if (interfaceC3213x12 != null) {
                                String str6 = Ia.a;
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str6, "access$getTAG$p(...)");
                                ((C3239y9) interfaceC3213x12).b(str6, "SDK encountered unexpected error in handling customExpand() request; " + e.getMessage());
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = str;
                        c2904lb3 = c2904lb3;
                    }
                } else {
                    InterfaceC2615a6 embeddedBrowserJsCallbacks3 = ha.a.getEmbeddedBrowserJsCallbacks();
                    if (embeddedBrowserJsCallbacks3 != null) {
                        ((T8) embeddedBrowserJsCallbacks3).a((String) c0365Ye.f18220hKqkFVOX, z5, f, z, ha.a.getViewTouchTimestamp(), c2904lb3);
                    }
                    ha.a.getLandingPageHandler().a(Za.LPStartSuccess, c2904lb3, (Integer) null);
                    Ya ya2 = ha.a.getLandingPageHandler().d;
                    if (ya2 != null) {
                        ya2.b("customExpand", str, (String) c0365Ye.f18220hKqkFVOX);
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            str2 = str;
        }
    }

    public static final void a(Ha ha) {
        if (ha.a.getEmbeddedBrowserJsCallbacks() == null) {
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
                return;
            }
            return;
        }
        InterfaceC2615a6 embeddedBrowserJsCallbacks = ha.a.getEmbeddedBrowserJsCallbacks();
        if (embeddedBrowserJsCallbacks != null) {
            V8.a(((T8) embeddedBrowserJsCallbacks).a);
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Ha ha, Vf vf, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "it");
        if (gestureDetectorOnGestureListenerC3222xi.P0) {
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str, "setOrientationProperties called on unloaded ad");
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        gestureDetectorOnGestureListenerC3222xi.a(vf);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Ha ha, String str) {
        try {
            gestureDetectorOnGestureListenerC3222xi.n();
        } catch (Exception e) {
            ha.a.a(str, "Unexpected error", "close");
            Xb.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "SDK encountered an expected error in handling the close() request from creative; " + e.getMessage());
            }
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Ha ha, InterfaceC2650bf interfaceC2650bf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "response");
        if (Fl.a(interfaceC2650bf)) {
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).a(str, UnvuQm.XdIWGmwL);
            }
        } else {
            InterfaceC3213x9 interfaceC3213x10 = ha.c;
            if (interfaceC3213x10 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str2, "asyncPing Failed");
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void a(Ha ha, boolean z, String str) {
        try {
            ha.a.e(z);
        } catch (Exception e) {
            ha.a.a(str, "Unexpected error", "disableCloseRegion");
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "SDK encountered unexpected error in handling disableCloseRegion() request from creative; " + e.getMessage());
            }
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(boolean z, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "it");
        gestureDetectorOnGestureListenerC3222xi.setDisableBackButton(z);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void a(Ha ha, int i) {
        ha.a.setInitialScale(i);
    }

    public static final void a(Ha ha, String str, String str2) {
        try {
            ha.a.getSiblingWebviewManager().a(ha.a.getRoute().b, str, str2);
        } catch (Exception e) {
            ha.a.a("loadWebView", Oi.a(str, 308));
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str3 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "SDK encountered unexpected error in handling loadWebView() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void a(Ha ha, String str) {
        try {
            ha.a.getSiblingWebviewManager().a(ha.a.getRoute().b, str);
        } catch (Exception e) {
            ha.a.a("destroyWebView", Oi.a(str, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE));
            InterfaceC3213x9 interfaceC3213x9 = ha.c;
            if (interfaceC3213x9 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "SDK encountered unexpected error in handling destroyWebView() request from creative; " + e.getMessage());
            }
        }
    }

    public final void a(String str, JSONObject jSONObject) {
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        if (interfaceC3213x9 != null) {
            String str2 = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str2, "fireVideoError " + this + " - " + jSONObject);
        }
        if (str != null) {
            this.a.a(str, "broadcastEvent('VideoCommandError'," + jSONObject + ")");
        }
    }
}
