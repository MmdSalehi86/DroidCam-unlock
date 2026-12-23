package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgo implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzcgr f31570hKqkFVOX;

    public zzcgo(zzcgr zzcgrVar) {
        Objects.requireNonNull(zzcgrVar);
        this.f31570hKqkFVOX = zzcgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcgr zzcgrVar = this.f31570hKqkFVOX;
        if (zzcgrVar.m32348XoBRSAaYbLdHgw() != null) {
            if (!zzcgrVar.m32351eUzyhK()) {
                zzcgrVar.m32348XoBRSAaYbLdHgw().mo32369fZsNJMl();
                zzcgrVar.m32355OXoBRSAa(true);
            }
            zzcgrVar.m32348XoBRSAaYbLdHgw().zzc();
        }
    }
}
