package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbb implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbe f45481EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Activity f45482hKqkFVOX;

    public zzbb(zzbe zzbeVar, Activity activity) {
        Objects.requireNonNull(zzbeVar);
        this.f45481EcrQTnpuWeUz = zzbeVar;
        this.f45482hKqkFVOX = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zzbe zzbeVar = this.f45481EcrQTnpuWeUz;
        if (zzbeVar.f45497qkFVOXoBRSAaY == null || !zzbeVar.f45490qkFVOXoB) {
            return;
        }
        zzbeVar.f45497qkFVOXoBRSAaY.setOwnerActivity(activity);
        if (zzbeVar.f45485EcrQTnpuWeUzy != null) {
            zzbeVar.f45485EcrQTnpuWeUzy.m41560zyhKqkFVOX(activity);
        }
        zzbb zzbbVar = (zzbb) zzbeVar.f45486DjtfZs.getAndSet(null);
        if (zzbbVar != null) {
            zzbbVar.m41529EcrQTnpuWeUzy();
            zzbb zzbbVar2 = new zzbb(zzbeVar, activity);
            zzbeVar.f45493zyhKqkFVOX.registerActivityLifecycleCallbacks(zzbbVar2);
            zzbeVar.f45486DjtfZs.set(zzbbVar2);
        }
        if (zzbeVar.f45497qkFVOXoBRSAaY != null) {
            zzbeVar.f45497qkFVOXoBRSAaY.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity != this.f45482hKqkFVOX) {
            return;
        }
        if (activity.isChangingConfigurations()) {
            zzbe zzbeVar = this.f45481EcrQTnpuWeUz;
            if (zzbeVar.f45490qkFVOXoB && zzbeVar.f45497qkFVOXoBRSAaY != null) {
                zzbeVar.f45497qkFVOXoBRSAaY.dismiss();
                return;
            }
        }
        this.f45481EcrQTnpuWeUz.m41538puWeUzyhK(new zzg(3, "Activity is destroyed."));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41529EcrQTnpuWeUzy() {
        this.f45481EcrQTnpuWeUz.f45493zyhKqkFVOX.unregisterActivityLifecycleCallbacks(this);
    }
}
