package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbvc;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcf extends zzbee implements zzch {
    public zzcf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    /* JADX INFO: renamed from: ᶄì㳷gᶚw㻖á㡖GᳫPᇢD㪊jㆤÇ㕒t㧖â㫨ÛቤfẁÁⱬà, reason: contains not printable characters */
    public final void mo26656gwGPDjtf(zzbvc zzbvcVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        m30904DjtfZsNJ(8, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.ads.internal.client.zzch
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void mo26657bLdHgwGPDjtfZs(int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeInt(i);
        m30904DjtfZsNJ(18, parcelM30905Cixm);
    }
}
