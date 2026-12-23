package com.google.android.gms.ads.internal.overlay;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzd implements View.OnClickListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzm f24272hKqkFVOX;

    public zzd(zzm zzmVar) {
        Objects.requireNonNull(zzmVar);
        this.f24272hKqkFVOX = zzmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zzm zzmVar = this.f24272hKqkFVOX;
        zzmVar.f24305Cixm = 2;
        zzmVar.f24307hKqkFVOX.finish();
    }
}
