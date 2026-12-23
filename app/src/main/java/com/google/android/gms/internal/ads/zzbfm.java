package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbfm implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbfq f29246EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ View f29247hKqkFVOX;

    public zzbfm(zzbfq zzbfqVar, View view) {
        this.f29247hKqkFVOX = view;
        Objects.requireNonNull(zzbfqVar);
        this.f29246EcrQTnpuWeUz = zzbfqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29246EcrQTnpuWeUz.m30991EcrQTnpuWeUzy(this.f29247hKqkFVOX);
    }
}
