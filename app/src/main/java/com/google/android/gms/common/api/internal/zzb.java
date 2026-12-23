package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzb implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzc f25588VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f25589EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ LifecycleCallback f25590hKqkFVOX;

    public zzb(zzc zzcVar, LifecycleCallback lifecycleCallback, String str) {
        this.f25590hKqkFVOX = lifecycleCallback;
        this.f25589EcrQTnpuWeUz = str;
        Objects.requireNonNull(zzcVar);
        this.f25588VOXoBRSAa = zzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        zzc zzcVar = this.f25588VOXoBRSAa;
        if (zzcVar.m28327YbLdHgwGPDjtfZsN() > 0) {
            LifecycleCallback lifecycleCallback = this.f25590hKqkFVOX;
            if (zzcVar.m28320DjtfZs() != null) {
                bundle = zzcVar.m28320DjtfZs().getBundle(this.f25589EcrQTnpuWeUz);
            } else {
                bundle = null;
            }
            lifecycleCallback.onCreate(bundle);
        }
        if (zzcVar.m28327YbLdHgwGPDjtfZsN() >= 2) {
            this.f25590hKqkFVOX.onStart();
        }
        if (zzcVar.m28327YbLdHgwGPDjtfZsN() >= 3) {
            this.f25590hKqkFVOX.onResume();
        }
        if (zzcVar.m28327YbLdHgwGPDjtfZsN() >= 4) {
            this.f25590hKqkFVOX.onStop();
        }
        if (zzcVar.m28327YbLdHgwGPDjtfZsN() >= 5) {
            this.f25590hKqkFVOX.onDestroy();
        }
    }
}
