package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzasp implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzasq f28314EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzate f28315hKqkFVOX;

    public zzasp(zzasq zzasqVar, zzate zzateVar) {
        this.f28315hKqkFVOX = zzateVar;
        Objects.requireNonNull(zzasqVar);
        this.f28314EcrQTnpuWeUz = zzasqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f28314EcrQTnpuWeUz.m30112EcrQTnpuWeUzy().put(this.f28315hKqkFVOX);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
