package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmo implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48605VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zznk f48606RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48607EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbg f48608hKqkFVOX;

    public zzmo(zznk zznkVar, zzbg zzbgVar, String str, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48608hKqkFVOX = zzbgVar;
        this.f48607EcrQTnpuWeUz = str;
        this.f48605VOXoBRSAa = zzcuVar;
        Objects.requireNonNull(zznkVar);
        this.f48606RSAaY = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.zzcu zzcuVar;
        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM;
        byte[] bArrMo44848aYbLdHgwGPDjt = null;
        try {
            try {
                zznk zznkVar = this.f48606RSAaY;
                zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                if (zzgaVarM45321OXoBRS == null) {
                    zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Discarding data. Failed to send event to service to bundle");
                    zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar.m45152LdHgwGPDjtfZsNJM();
                    zzcuVar = this.f48605VOXoBRSAa;
                } else {
                    bArrMo44848aYbLdHgwGPDjt = zzgaVarM45321OXoBRS.mo44848aYbLdHgwGPDjt(this.f48608hKqkFVOX, this.f48607EcrQTnpuWeUz);
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    zznk zznkVar2 = this.f48606RSAaY;
                    zzcuVar = this.f48605VOXoBRSAa;
                    zzpoVarM45152LdHgwGPDjtfZsNJM = zznkVar2.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM();
                }
            } catch (RemoteException e) {
                this.f48606RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy(bSkeQy.ZNH, e);
            }
            zzpoVarM45152LdHgwGPDjtfZsNJM.m45640MlCixm(zzcuVar, bArrMo44848aYbLdHgwGPDjt);
        } catch (Throwable th) {
            zznk zznkVar3 = this.f48606RSAaY;
            zznkVar3.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45640MlCixm(this.f48605VOXoBRSAa, null);
            throw th;
        }
    }
}
