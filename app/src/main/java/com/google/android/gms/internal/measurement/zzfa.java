package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfa implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzfb f46381hKqkFVOX;

    public zzfa(zzfb zzfbVar) {
        Objects.requireNonNull(zzfbVar);
        this.f46381hKqkFVOX = zzfbVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzet(this, bundle, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzez(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzew(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzev(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zzco zzcoVar = new zzco();
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzey(this, activity, zzcoVar));
        Bundle bundleM42352xa7fb02d5 = zzcoVar.m42352xa7fb02d5(50L);
        if (bundleM42352xa7fb02d5 != null) {
            bundle.putAll(bundleM42352xa7fb02d5);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzeu(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f46381hKqkFVOX.m42385jtfZsNJMlC(new zzex(this, activity));
    }
}
