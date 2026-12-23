package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfo extends zzdp {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final OnPaidEventListener f24129hKqkFVOX;

    public zzfo(OnPaidEventListener onPaidEventListener) {
        this.f24129hKqkFVOX = onPaidEventListener;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    /* JADX INFO: renamed from: ኃÍ㸬kォF㙕V㒇çቼOᒭÕㅶØ㟄XᯒÞ㫠ö㕷Ò㰯äᆌoⲶB */
    public final void mo26705kFVOXoB(zzt zztVar) {
        OnPaidEventListener onPaidEventListener = this.f24129hKqkFVOX;
        if (onPaidEventListener != null) {
            onPaidEventListener.m26425zyhKqkFVOX(AdValue.m26401zyhKqkFVOX(zztVar.f24208EcrQTnpuWeUz, zztVar.f24206VOXoBRSAa, zztVar.f24207RSAaY));
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo26706RSAaYb() {
        return this.f24129hKqkFVOX == null;
    }
}
