package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzjx implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48390EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ boolean f48391hKqkFVOX;

    public zzjx(zzli zzliVar, boolean z) {
        this.f48391hKqkFVOX = z;
        Objects.requireNonNull(zzliVar);
        this.f48390EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48390EcrQTnpuWeUz;
        zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
        boolean zM45157qkFVOXoBRSAaY = zzibVar.m45157qkFVOXoBRSAaY();
        boolean zM45129RSAaYb = zzibVar.m45129RSAaYb();
        boolean z = this.f48391hKqkFVOX;
        zzibVar.m45159VOXoBRSAaYb(z);
        if (zM45129RSAaYb == z) {
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Default data collection state already set to", Boolean.valueOf(z));
        }
        if (zzibVar.m45157qkFVOXoBRSAaY() == zM45157qkFVOXoBRSAaY || zzibVar.m45157qkFVOXoBRSAaY() != zzibVar.m45129RSAaYb()) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44910ixm("Default data collection is different than actual status", Boolean.valueOf(z), Boolean.valueOf(zM45157qkFVOXoBRSAaY));
        }
        zzliVar.m45233LdHgwGPDjtfZ();
    }
}
