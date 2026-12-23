package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzinl extends CustomTabsServiceConnection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WeakReference f43720hKqkFVOX;

    public zzinl(zzbjr zzbjrVar) {
        this.f43720hKqkFVOX = new WeakReference(zzbjrVar);
    }

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        zzbjr zzbjrVar = (zzbjr) this.f43720hKqkFVOX.get();
        if (zzbjrVar != null) {
            zzbjrVar.m31433jtfZsNJMlC(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzbjr zzbjrVar = (zzbjr) this.f43720hKqkFVOX.get();
        if (zzbjrVar != null) {
            zzbjrVar.m31434qkFVOXoBRSAaY();
        }
    }
}
