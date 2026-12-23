package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.EngagementSignalsCallback;

/* JADX INFO: renamed from: com.inmobi.media.bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2654bj implements EngagementSignalsCallback {
    public final V2 a;
    public final W2 b;
    public final X2 c;

    public C2654bj(V2 v2, W2 w2, X2 x2) {
        this.a = v2;
        this.b = w2;
        this.c = x2;
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        try {
            this.b.a(i);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onSessionEnded(boolean z, Bundle bundle) {
        try {
            this.c.a(z);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onVerticalScrollEvent(boolean z, Bundle bundle) {
        try {
            Y2 y2 = this.a.a;
            if (y2.h) {
                return;
            }
            y2.h = true;
            C2833ii c2833ii = (C2833ii) y2.i.get();
            if (c2833ii != null) {
                GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                c2833ii.a(C2705di.a("IN_NATIVE_BROWSER", "onScroll"));
            }
        } catch (Exception unused) {
        }
    }
}
