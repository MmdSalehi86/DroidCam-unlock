package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzih implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48274EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzah f48275hKqkFVOX;

    public zzih(zzjc zzjcVar, zzah zzahVar) {
        this.f48275hKqkFVOX = zzahVar;
        Objects.requireNonNull(zzjcVar);
        this.f48274EcrQTnpuWeUz = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjc zzjcVar = this.f48274EcrQTnpuWeUz;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzah zzahVar = this.f48275hKqkFVOX;
        if (zzahVar.f47661VOXoBRSAa.m45587zyhKqkFVOX() == null) {
            zzjcVar.m45170zyhKqkFV().m45452EcrQTnpuW(zzahVar);
        } else {
            zzjcVar.m45170zyhKqkFV().m45476kFVOXoBRSAaY(zzahVar);
        }
    }
}
