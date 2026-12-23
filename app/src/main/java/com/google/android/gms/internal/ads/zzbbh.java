package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzbbh implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f28991VOXoBRSAa = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final WeakReference f28992EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Application f28993hKqkFVOX;

    public zzbbh(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.f28992EcrQTnpuWeUz = new WeakReference(activityLifecycleCallbacks);
        this.f28993hKqkFVOX = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m30726zyhKqkFVOX(new zzbaz(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m30726zyhKqkFVOX(new zzbbf(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m30726zyhKqkFVOX(new zzbbc(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m30726zyhKqkFVOX(new zzbbb(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m30726zyhKqkFVOX(new zzbbe(this, activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m30726zyhKqkFVOX(new zzbba(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m30726zyhKqkFVOX(new zzbbd(this, activity));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30726zyhKqkFVOX(zzbbg zzbbgVar) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f28992EcrQTnpuWeUz.get();
            if (activityLifecycleCallbacks != null) {
                zzbbgVar.mo30697zyhKqkFVOX(activityLifecycleCallbacks);
            } else {
                if (this.f28991VOXoBRSAa) {
                    return;
                }
                this.f28993hKqkFVOX.unregisterActivityLifecycleCallbacks(this);
                this.f28991VOXoBRSAa = true;
            }
        } catch (Exception unused) {
        }
    }
}
