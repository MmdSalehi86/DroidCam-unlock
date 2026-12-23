package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import androidx.fragment.app.zb.TmKfQlOa;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.Z0;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.InteractionType;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.adsession.media.Position;
import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.f3;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final boolean a;
    public AdSession b;
    public AdEvents c;
    public MediaEvents d;

    public b(String str, String str2, boolean z) {
        Object objM17575EcrQTnpuWeUzy;
        f3 f3Var;
        N.m18278jtfZsNJMlC(str, "omSdkData");
        N.m18278jtfZsNJMlC(str2, "omSdkJS");
        this.a = z;
        A0 a0M19447EcrQTnpuWeUzy = Z0.m19447EcrQTnpuWeUzy(null, a.a, 1, null);
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            AdSessionConfiguration adSessionConfigurationA = z ? a(CreativeType.VIDEO) : a(CreativeType.NATIVE_DISPLAY);
            Partner partnerCreatePartner = Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME);
            byte[] bArrDecode = Base64.decode(str, 0);
            if (bArrDecode != null) {
                N.m18281oBRSAaY(bArrDecode, "decoded");
                String str3 = new String(bArrDecode, EcrQTnpu.f22756EcrQTnpuWeUzy);
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0M19447EcrQTnpuWeUzy.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(f3.class));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                f3Var = (f3) a0M19447EcrQTnpuWeUzy.mo16914ixm(s1M18910EcrQTnpuWeUzy, str3);
            } else {
                f3Var = null;
            }
            if ((f3Var != null ? f3Var.c() : null) == null) {
                boolean z2 = u.a;
                t.b("NativeAd-OMTracker", "Invalid OMSDK data: missing vendorURL");
            } else {
                VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(f3Var.b(), new URL(f3Var.c()), f3Var.a());
                N.m18281oBRSAaY(verificationScriptResourceCreateVerificationScriptResourceWithParameters, "verificationScriptResource");
                this.b = AdSession.createAdSession(adSessionConfigurationA, AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, str2, AbstractC1959MlCi.m24248RSAaYb(verificationScriptResourceCreateVerificationScriptResourceWithParameters), null, null));
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z3 = u.a;
            t.a("NativeAd-OMTracker", "error occured when create omsdk adSession:", thM17583oBRSAaY);
        }
    }

    public final void a(View view) {
        Object objM17575EcrQTnpuWeUzy;
        Integer numValueOf;
        N.m18278jtfZsNJMlC(view, "view");
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "start OM tracker");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            AdSession adSession = this.b;
            if (adSession != null) {
                this.c = AdEvents.createAdEvents(adSession);
                if (this.a) {
                    this.d = MediaEvents.createMediaEvents(adSession);
                }
                adSession.registerAdView(view);
                adSession.start();
                if (this.a) {
                    VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(false, Position.STANDALONE);
                    AdEvents adEvents = this.c;
                    if (adEvents != null) {
                        adEvents.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
                    }
                } else {
                    AdEvents adEvents2 = this.c;
                    if (adEvents2 != null) {
                        adEvents2.loaded();
                    }
                }
                numValueOf = Integer.valueOf(t.a("NativeAd-OMTracker", "track event: loaded"));
            } else {
                numValueOf = null;
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(numValueOf);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z2 = u.a;
            t.a("NativeAd-OMTracker", "error occured when start omsdk adSession:", thM17583oBRSAaY);
        }
    }

    public final void b() {
        Ho ho;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStateCompleted");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.complete();
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void c() {
        Ho ho;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStatePaused");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.pause();
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void e() {
        Ho ho;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onUserInteraction");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.adUserInteraction(InteractionType.CLICK);
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void d() {
        Ho ho;
        boolean z = u.a;
        t.a(TmKfQlOa.MKBeEbkc, "track event: onStatePlay");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.resume();
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void a(float f, float f2) {
        Ho ho;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileStart duration=" + f + " volume=" + f2);
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.start(f, f2);
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public final void a(int i) {
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileChanged quartile=" + i);
        Ho ho = null;
        if (i == 5) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.firstQuartile();
                    ho = Ho.f16996zyhKqkFVOX;
                }
                C0227Gf.m17575EcrQTnpuWeUzy(ho);
                return;
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                return;
            }
        }
        if (i == 6) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                MediaEvents mediaEvents2 = this.d;
                if (mediaEvents2 != null) {
                    mediaEvents2.midpoint();
                    ho = Ho.f16996zyhKqkFVOX;
                }
                C0227Gf.m17575EcrQTnpuWeUzy(ho);
                return;
            } catch (Throwable th2) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
                return;
            }
        }
        if (i != 7) {
            return;
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox5 = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents3 = this.d;
            if (mediaEvents3 != null) {
                mediaEvents3.thirdQuartile();
                ho = Ho.f16996zyhKqkFVOX;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th3) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox6 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3));
        }
    }

    public final void a(boolean z) {
        boolean z2 = u.a;
        t.a(bSkeQy.MTYloGgVcl, "track event: onMuteChanged muted=" + z);
        Ho ho = null;
        if (z) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(0.0f);
                    ho = Ho.f16996zyhKqkFVOX;
                }
                C0227Gf.m17575EcrQTnpuWeUzy(ho);
                return;
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                return;
            }
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
            MediaEvents mediaEvents2 = this.d;
            if (mediaEvents2 != null) {
                mediaEvents2.volumeChange(1.0f);
                ho = Ho.f16996zyhKqkFVOX;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th2) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
        }
    }

    public final void a() {
        Ho ho;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: impressionOccurred");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            AdEvents adEvents = this.c;
            if (adEvents != null) {
                adEvents.impressionOccurred();
                ho = Ho.f16996zyhKqkFVOX;
            } else {
                ho = null;
            }
            C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public static AdSessionConfiguration a(CreativeType creativeType) {
        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
        Owner owner = Owner.NATIVE;
        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, creativeType == CreativeType.NATIVE_DISPLAY ? Owner.NONE : owner, false);
        N.m18281oBRSAaY(adSessionConfigurationCreateAdSessionConfiguration, "createAdSessionConfigura…          false\n        )");
        return adSessionConfigurationCreateAdSessionConfiguration;
    }
}
