package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2937mi implements Ya {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;
    public final /* synthetic */ Context b;

    public C2937mi(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Context context) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = context;
    }

    @Override // com.inmobi.media.Ya
    public final void a() {
        this.a.getListener().a();
    }

    @Override // com.inmobi.media.Ya
    public final void b(String str, String str2, String str3) {
        this.a.b(str, str2, str3);
    }

    @Override // com.inmobi.media.Ya
    public final void a(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        this.a.a(str, str2, str3);
    }

    @Override // com.inmobi.media.Ya
    public final void a(Intent intent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        intent.putExtra("creativeId", this.a.getCreativeId());
        intent.putExtra("impressionId", this.a.getImpressionId());
        intent.putExtra("placementId", this.a.getPlacementId());
        intent.putExtra("isImmersive", this.a.X0);
        SparseArray sparseArray = InMobiAdActivity.t;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        InMobiAdActivity.u = gestureDetectorOnGestureListenerC3222xi;
        if (gestureDetectorOnGestureListenerC3222xi.getPlacementType() == 0) {
            Context context = AbstractC2757fj.a;
            Activity activity = this.a.getBannerHolderActivity().get();
            if (activity == null) {
                activity = this.b;
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "context");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
            if (!(activity instanceof Activity)) {
                intent.setFlags(268435456);
            }
            activity.startActivity(intent);
            return;
        }
        intent.putExtra("supportBrowserLoader", true);
        Context context2 = AbstractC2757fj.a;
        Context containerContext = this.a.getContainerContext();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(containerContext, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        if (!(containerContext instanceof Activity)) {
            intent.setFlags(268435456);
        }
        containerContext.startActivity(intent);
    }

    @Override // com.inmobi.media.Ya
    public final void a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi.e) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi.b(str, map);
    }
}
