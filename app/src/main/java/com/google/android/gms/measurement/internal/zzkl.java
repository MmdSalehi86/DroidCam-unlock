package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkl implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48436EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48437hKqkFVOX;

    public zzkl(zzli zzliVar, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48437hKqkFVOX = zzcuVar;
        Objects.requireNonNull(zzliVar);
        this.f48436EcrQTnpuWeUz = zzliVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        zzli zzliVar = this.f48436EcrQTnpuWeUz;
        zzib zzibVar = zzliVar.f48345zyhKqkFVOX.m45147EcrQTnpuWeUz().f48345zyhKqkFVOX;
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45047sNJMlCixm().m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
            if (!zzibVar.m45154AaYbLdHgwGPDjtfZ().m45045VOXoBRSAa(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX()) && zzibVar.m45154AaYbLdHgwGPDjtfZ().f48172OXoBRSAaYbL.m45036zyhKqkFVOX() != 0) {
                lValueOf = Long.valueOf(zzibVar.m45154AaYbLdHgwGPDjtfZ().f48172OXoBRSAaYbL.m45036zyhKqkFVOX());
            }
            if (lValueOf == null) {
                zzliVar.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45606(this.f48437hKqkFVOX, lValueOf.longValue());
            } else {
                try {
                    this.f48437hKqkFVOX.mo42354TnpuWeUzyhK(null);
                    return;
                } catch (RemoteException e) {
                    this.f48436EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("getSessionId failed with exception", e);
                    return;
                }
            }
        }
        zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf == null) {
            this.f48437hKqkFVOX.mo42354TnpuWeUzyhK(null);
            return;
        }
        zzliVar.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45606(this.f48437hKqkFVOX, lValueOf.longValue());
    }
}
