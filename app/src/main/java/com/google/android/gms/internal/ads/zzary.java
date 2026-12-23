package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzary implements ServiceConnection {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzarz f28285EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzasa f28286hKqkFVOX;

    public /* synthetic */ zzary(zzarz zzarzVar, zzasa zzasaVar, byte[] bArr) {
        Objects.requireNonNull(zzarzVar);
        this.f28285EcrQTnpuWeUz = zzarzVar;
        this.f28286hKqkFVOX = zzasaVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Install Referrer service connected.");
        zzarz zzarzVar = this.f28285EcrQTnpuWeUz;
        zzarzVar.m30060jtfZsNJMlC(zzbei.m30915hKqkFVOXoBRS(iBinder));
        zzarzVar.m30061oBRSAaY(2);
        this.f28286hKqkFVOX.mo30072ZsNJMlCixm(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "Install Referrer service disconnected.");
        zzarz zzarzVar = this.f28285EcrQTnpuWeUz;
        zzarzVar.m30060jtfZsNJMlC(null);
        zzarzVar.m30061oBRSAaY(0);
    }
}
