package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class z2 {
    public static void a(Context context, final BidTokenCallback bidTokenCallback) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(bidTokenCallback, "callback");
        if (com.vungle.ads.internal.util.z.a()) {
            new SdkVersionTooLow("RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            bidTokenCallback.onBidTokenError("RTB: SDK is supported only for API versions 25 and above.");
            return;
        }
        if (!VungleAds.INSTANCE.isInitialized()) {
            PrivacyManager privacyManager = PrivacyManager.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            N.m18281oBRSAaY(applicationContext, "context.applicationContext");
            privacyManager.a(applicationContext);
        }
        A2 a2 = A2.SYNCHRONIZED;
        final InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new x2(context));
        ((com.vungle.ads.internal.executor.d) AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new y2(context)).getValue()).a().execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.dE
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                com.vungle.ads.internal.z2.a(bidTokenCallback, interfaceC1049p2M21560EcrQTnpuWeUzy);
            }
        });
    }

    public static final void a(BidTokenCallback bidTokenCallback, InterfaceC1049p2 interfaceC1049p2) throws Throwable {
        N.m18278jtfZsNJMlC(bidTokenCallback, "$callback");
        N.m18278jtfZsNJMlC(interfaceC1049p2, "$bidTokenEncoder$delegate");
        n2 n2Var = new n2(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        n2Var.e();
        com.vungle.ads.internal.bidding.b bVarB = ((com.vungle.ads.internal.bidding.e) interfaceC1049p2.getValue()).b();
        n2Var.d();
        if (bVarB.a().length() > 0) {
            bidTokenCallback.onBidTokenCollected(bVarB.a());
        } else {
            n2Var.a(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            n2Var.a(bVarB.b());
            bidTokenCallback.onBidTokenError(bVarB.b());
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, n2Var, (com.vungle.ads.internal.util.s) null, 6);
    }
}
