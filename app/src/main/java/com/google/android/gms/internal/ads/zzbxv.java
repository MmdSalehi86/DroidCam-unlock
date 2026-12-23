package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbxv implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbxx f31050hKqkFVOX;

    public zzbxv(zzbxx zzbxxVar) {
        Objects.requireNonNull(zzbxxVar);
        this.f31050hKqkFVOX = zzbxxVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        zzbxx zzbxxVar = this.f31050hKqkFVOX;
        Intent intentM31968lCixm = zzbxxVar.m31968lCixm();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        com.google.android.gms.ads.internal.util.zzs.m27315hKqkFVOX(zzbxxVar.m31967fZsNJMl(), intentM31968lCixm);
    }
}
