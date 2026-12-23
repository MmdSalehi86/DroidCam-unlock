package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyc implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbyd f31083hKqkFVOX;

    public zzbyc(zzbyd zzbydVar) {
        Objects.requireNonNull(zzbydVar);
        this.f31083hKqkFVOX = zzbydVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f31083hKqkFVOX.m31991EcrQTnpuWeUzy("User canceled the download.");
    }
}
