package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcc extends zzbee implements zzce {
    public zzcc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    /* JADX INFO: renamed from: ᶺÂἄq㹗Í㚟kㆻFᘅVᘍçᶄO㳷ÕᶚØ㻖X㡖ÞᳫöᇢÒ㪊äㆤo㕒B㧖í㫨üቤÎẁÔⱬýᶍR㕙S㹡A㴕ÑẎa, reason: contains not printable characters */
    public final void mo26653qkFVOXoBRSAa(String str, zze zzeVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        zzbeg.m30908ixm(parcelM30905Cixm, zzeVar);
        m30904DjtfZsNJ(3, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo26654ixm(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    /* JADX INFO: renamed from: 㕕Í㮲k㛍F㵞Vⳗç㬥OᥳÕ㥬ØሯX㿨Þ㵁öⰁÒゥäぺoᒔBᘱíⅮüᦴÎ㖴Ô㭃ýᰈRᴄS㼾AᙡÑ㥉a㧨êጺã, reason: contains not printable characters */
    public final void mo26655kFVOXoBRSAa(String str, zzdx zzdxVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzdxVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
