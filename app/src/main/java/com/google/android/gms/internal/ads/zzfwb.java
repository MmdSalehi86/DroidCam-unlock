package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfwb implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzfwc f40130EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WebView f40131hKqkFVOX;

    public zzfwb(zzfwc zzfwcVar) {
        Objects.requireNonNull(zzfwcVar);
        this.f40130EcrQTnpuWeUz = zzfwcVar;
        this.f40131hKqkFVOX = zzfwcVar.m36422zyhKqkFVOX();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f40131hKqkFVOX.destroy();
    }
}
