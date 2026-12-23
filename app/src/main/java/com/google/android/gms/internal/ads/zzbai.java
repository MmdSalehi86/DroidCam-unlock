package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbai implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbaj f28925hKqkFVOX;

    public zzbai(zzbaj zzbajVar) {
        Objects.requireNonNull(zzbajVar);
        this.f28925hKqkFVOX = zzbajVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        zzbaj zzbajVar = this.f28925hKqkFVOX;
        if (zzbajVar.f28929EcrQTnpuWeUzy != null) {
            return;
        }
        synchronized (zzbaj.f28927ixm) {
            if (zzbajVar.f28929EcrQTnpuWeUzy != null) {
                return;
            }
            boolean z = false;
            try {
                zBooleanValue = ((Boolean) zzbiq.f29875vIEcr.m31482oBRSAaY()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zzbaj.f28926RSAaYb = zzfzc.m36598EcrQTnpuWeUzy(this.f28925hKqkFVOX.m30666EcrQTnpuWeUzy().f29026zyhKqkFVOX, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z = zBooleanValue;
            this.f28925hKqkFVOX.f28929EcrQTnpuWeUzy = Boolean.valueOf(z);
            zzbaj.f28927ixm.open();
        }
    }
}
