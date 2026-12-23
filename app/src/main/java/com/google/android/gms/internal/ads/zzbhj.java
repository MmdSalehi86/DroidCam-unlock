package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhj implements BaseGmsClient.BaseConnectionCallbacks {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzbhl f29348VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f29349EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbhb f29350hKqkFVOX;

    public zzbhj(zzbhl zzbhlVar, zzbhb zzbhbVar, zzcfw zzcfwVar) {
        this.f29350hKqkFVOX = zzbhbVar;
        this.f29349EcrQTnpuWeUz = zzcfwVar;
        Objects.requireNonNull(zzbhlVar);
        this.f29348VOXoBRSAa = zzbhlVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbhl zzbhlVar = this.f29348VOXoBRSAa;
        synchronized (zzbhlVar.m31065jtfZsNJMlC()) {
            try {
                if (zzbhlVar.m31062RSAaYb()) {
                    return;
                }
                zzbhlVar.m31066oBRSAaY(true);
                final zzbha zzbhaVarM31063ixm = zzbhlVar.m31063ixm();
                if (zzbhaVarM31063ixm == null) {
                    return;
                }
                zzhcg zzhcgVar = zzcfr.f31541zyhKqkFVOX;
                final zzbhb zzbhbVar = this.f29350hKqkFVOX;
                final zzcfw zzcfwVar = this.f29349EcrQTnpuWeUz;
                final InterfaceFutureC0647g3 interfaceFutureC0647g3Mo37762JMlC = zzhcgVar.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbhi
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcfw zzcfwVar2 = zzcfwVar;
                        zzbha zzbhaVar = zzbhaVarM31063ixm;
                        zzbhj zzbhjVar = this.f29347hKqkFVOX;
                        try {
                            zzbhd zzbhdVarM31056oBRSAaYb = zzbhaVar.m31056oBRSAaYb();
                            boolean zM31055AaYbLdH = zzbhaVar.m31055AaYbLdH();
                            zzbhb zzbhbVar2 = zzbhbVar;
                            zzbgy zzbgyVarM31058Cixm = zM31055AaYbLdH ? zzbhdVarM31056oBRSAaYb.m31058Cixm(zzbhbVar2) : zzbhdVarM31056oBRSAaYb.m31060ZsNJMlCi(zzbhbVar2);
                            if (!zzbgyVarM31058Cixm.m31052zyhKqkFVOX()) {
                                zzcfwVar2.m32325ixm(new RuntimeException("No entry contents."));
                                zzbhjVar.f29348VOXoBRSAa.m31061EcrQTnpuWeUzy();
                                return;
                            }
                            zzbhg zzbhgVar = new zzbhg(zzbhjVar, zzbgyVarM31058Cixm.m31048x30d4d93a(), 1);
                            int i = zzbhgVar.read();
                            if (i == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzbhgVar.unread(i);
                            zzcfwVar2.m32324EcrQTnpuWeUzy(zzbhn.m31068zyhKqkFVOX(zzbhgVar, zzbgyVarM31058Cixm.m31054oBRSAaYb(), zzbgyVarM31058Cixm.m31053sNJMlC(), zzbgyVarM31058Cixm.m31051qkFVOXoB(), zzbgyVarM31058Cixm.m31050xm()));
                        } catch (RemoteException e) {
                            e = e;
                            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to obtain a cache service instance.", e);
                            zzcfwVar2.m32325ixm(e);
                            zzbhjVar.f29348VOXoBRSAa.m31061EcrQTnpuWeUzy();
                        } catch (IOException e2) {
                            e = e2;
                            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to obtain a cache service instance.", e);
                            zzcfwVar2.m32325ixm(e);
                            zzbhjVar.f29348VOXoBRSAa.m31061EcrQTnpuWeUzy();
                        }
                    }
                });
                zzcfwVar.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbhh
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        if (zzcfwVar.isCancelled()) {
                            interfaceFutureC0647g3Mo37762JMlC.cancel(true);
                        }
                    }
                }, zzcfr.f31540puWeUzyhK);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
