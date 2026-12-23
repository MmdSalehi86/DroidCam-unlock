package com.inmobi.ads;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.media.C3231y1;
import com.inmobi.media.C3257z1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final Animation a(InMobiBanner.AnimationType animationType, float f, float f2) {
        N.m18278jtfZsNJMlC(animationType, "animationType");
        int i = a.a[animationType.ordinal()];
        if (i == 1) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.5f);
            alphaAnimation.setDuration(1000L);
            alphaAnimation.setFillAfter(false);
            alphaAnimation.setInterpolator(new DecelerateInterpolator());
            return alphaAnimation;
        }
        if (i == 2) {
            C3231y1 c3231y1 = new C3231y1(f / 2.0f, f2 / 2.0f);
            c3231y1.setDuration(500L);
            c3231y1.setFillAfter(false);
            c3231y1.setInterpolator(new AccelerateInterpolator());
            return c3231y1;
        }
        if (i != 3) {
            return null;
        }
        C3257z1 c3257z1 = new C3257z1(f / 2.0f, f2 / 2.0f);
        c3257z1.setDuration(500L);
        c3257z1.setFillAfter(false);
        c3257z1.setInterpolator(new AccelerateInterpolator());
        return c3257z1;
    }
}
