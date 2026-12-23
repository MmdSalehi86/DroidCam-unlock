package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;

/* JADX INFO: loaded from: classes2.dex */
final class zzes extends zzdj {
    private zzes() {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdk
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final void mo26702zyhKq(zze zzeVar) {
        OnAdInspectorClosedListener onAdInspectorClosedListenerM26827zyhKqkFVOX = zzeu.m26817jtfZsNJMlC().m26827zyhKqkFVOX();
        if (onAdInspectorClosedListenerM26827zyhKqkFVOX != null) {
            onAdInspectorClosedListenerM26827zyhKqkFVOX.m26424zyhKqkFVOX(zzeVar == null ? null : new AdInspectorError(zzeVar.f24039hKqkFVOX, zzeVar.f24037EcrQTnpuWeUz, zzeVar.f24035VOXoBRSAa));
        }
    }
}
