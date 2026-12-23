package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class zze implements ServiceConnection {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ BaseGmsClient f25854EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25855hKqkFVOX;

    public zze(BaseGmsClient baseGmsClient, int i) {
        java.util.Objects.requireNonNull(baseGmsClient);
        this.f25854EcrQTnpuWeUz = baseGmsClient;
        this.f25855hKqkFVOX = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        BaseGmsClient baseGmsClient = this.f25854EcrQTnpuWeUz;
        if (iBinder == null) {
            baseGmsClient.m28417MlCixm(16);
            return;
        }
        synchronized (baseGmsClient.m28414zyhK()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                baseGmsClient.m28387Cixm((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzaa(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25854EcrQTnpuWeUz.m28410YbLdHgwG(0, null, this.f25855hKqkFVOX);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        BaseGmsClient baseGmsClient = this.f25854EcrQTnpuWeUz;
        synchronized (baseGmsClient.m28414zyhK()) {
            baseGmsClient.m28387Cixm(null);
        }
        BaseGmsClient baseGmsClient2 = this.f25854EcrQTnpuWeUz;
        int i = this.f25855hKqkFVOX;
        Handler handler = baseGmsClient2.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
