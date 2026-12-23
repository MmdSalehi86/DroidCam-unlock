package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgsc implements ServiceConnection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgsi f41671hKqkFVOX;

    public /* synthetic */ zzgsc(zzgsi zzgsiVar, byte[] bArr) {
        Objects.requireNonNull(zzgsiVar);
        this.f41671hKqkFVOX = zzgsiVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        Object[] objArr = {componentName};
        zzgsi zzgsiVar = this.f41671hKqkFVOX;
        zzgsiVar.m37329lCixm().m37344zyhKqkFVOX("LmdServiceConnectionManager.onServiceConnected(%s)", objArr);
        zzgsiVar.m37333puWeUzyhK(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgqm zzgqmVarM37266hKqkFVOXoBRS = zzgql.m37266hKqkFVOXoBRS(iBinder);
                zzgsc zzgscVar = this.f41670hKqkFVOX;
                zzgsi zzgsiVar2 = zzgscVar.f41671hKqkFVOX;
                zzgsiVar2.m37336zyhKq(zzgqmVarM37266hKqkFVOXoBRS);
                zzgsiVar2.m37329lCixm().m37344zyhKqkFVOX("linkToDeath", new Object[0]);
                try {
                    IInterface iInterfaceM37331qkFVOXoB = zzgsiVar2.m37331qkFVOXoB();
                    if (iInterfaceM37331qkFVOXoB == null) {
                        throw null;
                    }
                    iInterfaceM37331qkFVOXoB.asBinder().linkToDeath(zzgsiVar2.m37326DjtfZs(), 0);
                    zzgsi zzgsiVar3 = zzgscVar.f41671hKqkFVOX;
                    zzgsiVar3.m37335YbLdHgwGPDjtfZsN(false);
                    synchronized (zzgsiVar3.m37328fZsNJMl()) {
                        try {
                            Iterator it = zzgsiVar3.m37328fZsNJMl().iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            zzgsiVar3.m37328fZsNJMl().clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (RemoteException e) {
                    zzgscVar.f41671hKqkFVOX.m37329lCixm().m37342RSAaYb(e, "linkToDeath failed", new Object[0]);
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object[] objArr = {componentName};
        zzgsi zzgsiVar = this.f41671hKqkFVOX;
        zzgsiVar.m37329lCixm().m37344zyhKqkFVOX("LmdServiceConnectionManager.onServiceDisconnected(%s)", objArr);
        zzgsiVar.m37333puWeUzyhK(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgsi zzgsiVar2 = this.f41668hKqkFVOX.f41671hKqkFVOX;
                zzgsiVar2.m37329lCixm().m37344zyhKqkFVOX("unlinkToDeath", new Object[0]);
                IInterface iInterfaceM37331qkFVOXoB = zzgsiVar2.m37331qkFVOXoB();
                iInterfaceM37331qkFVOXoB.getClass();
                iInterfaceM37331qkFVOXoB.asBinder().unlinkToDeath(zzgsiVar2.m37326DjtfZs(), 0);
                zzgsiVar2.m37336zyhKq(null);
                zzgsiVar2.m37335YbLdHgwGPDjtfZsN(false);
            }
        });
    }
}
