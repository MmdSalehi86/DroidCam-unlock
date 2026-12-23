package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.applovin.sdk.AppLovinMediationProvider;

/* JADX INFO: loaded from: classes2.dex */
final class zzp implements Handler.Callback {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzq f25876hKqkFVOX;

    public /* synthetic */ zzp(zzq zzqVar, byte[] bArr) {
        java.util.Objects.requireNonNull(zzqVar);
        this.f25876hKqkFVOX = zzqVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            zzq zzqVar = this.f25876hKqkFVOX;
            synchronized (zzqVar.m28653qkFVOXoBRSAaY()) {
                try {
                    zzn zznVar = (zzn) message.obj;
                    zzo zzoVar = (zzo) zzqVar.m28653qkFVOXoBRSAaY().get(zznVar);
                    if (zzoVar != null && zzoVar.m28647qkFVOXoBRSAaY()) {
                        if (zzoVar.m28640RSAaYb()) {
                            zzoVar.m28645zyhKqkFVOX("GmsClientSupervisor");
                        }
                        zzqVar.m28653qkFVOXoBRSAaY().remove(zznVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        zzq zzqVar2 = this.f25876hKqkFVOX;
        synchronized (zzqVar2.m28653qkFVOXoBRSAaY()) {
            try {
                zzn zznVar2 = (zzn) message.obj;
                zzo zzoVar2 = (zzo) zzqVar2.m28653qkFVOXoBRSAaY().get(zznVar2);
                if (zzoVar2 != null && zzoVar2.m28648oBRSAaY() == 3) {
                    String strValueOf = String.valueOf(zznVar2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentNameM28642lCixm = zzoVar2.m28642lCixm();
                    if (componentNameM28642lCixm == null) {
                        componentNameM28642lCixm = zznVar2.m28637ixm();
                    }
                    if (componentNameM28642lCixm == null) {
                        String strM28635EcrQTnpuWeUzy = zznVar2.m28635EcrQTnpuWeUzy();
                        Preconditions.m28484qkFVOXoB(strM28635EcrQTnpuWeUzy);
                        componentNameM28642lCixm = new ComponentName(strM28635EcrQTnpuWeUzy, AppLovinMediationProvider.UNKNOWN);
                    }
                    zzoVar2.onServiceDisconnected(componentNameM28642lCixm);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
