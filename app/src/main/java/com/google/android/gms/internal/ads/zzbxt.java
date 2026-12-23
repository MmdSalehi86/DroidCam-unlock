package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbxt implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbxu f31045EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AdOverlayInfoParcel f31046hKqkFVOX;

    public zzbxt(zzbxu zzbxuVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f31046hKqkFVOX = adOverlayInfoParcel;
        Objects.requireNonNull(zzbxuVar);
        this.f31045EcrQTnpuWeUz = zzbxuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzt.m27414jtfZsNJMlC();
        com.google.android.gms.ads.internal.overlay.zzn.m26949zyhKqkFVOX(this.f31045EcrQTnpuWeUz.m31965zyhKqkFVOX(), this.f31046hKqkFVOX, true, null);
    }
}
