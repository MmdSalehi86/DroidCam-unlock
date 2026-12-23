package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbrm implements BaseGmsClient.BaseConnectionCallbacks {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbro f30817EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f30818hKqkFVOX;

    public zzbrm(zzbro zzbroVar, zzcfw zzcfwVar) {
        this.f30818hKqkFVOX = zzcfwVar;
        Objects.requireNonNull(zzbroVar);
        this.f30817EcrQTnpuWeUz = zzbroVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        try {
            this.f30818hKqkFVOX.m32324EcrQTnpuWeUzy(this.f30817EcrQTnpuWeUz.m31690ixm().m31686AaYbLdH());
        } catch (DeadObjectException e) {
            this.f30818hKqkFVOX.m32325ixm(e);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 23);
        sb.append("onConnectionSuspended: ");
        sb.append(i);
        this.f30818hKqkFVOX.m32325ixm(new RuntimeException(sb.toString()));
    }
}
