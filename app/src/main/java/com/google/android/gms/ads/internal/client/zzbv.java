package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbvc;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbv extends zzbee implements IInterface {
    public zzbv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final IBinder m26648ZsNJMlCi(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbvc zzbvcVar, int i, int i2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzrVar);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        parcelM30905Cixm.writeInt(i2);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        parcelM30903AaYbLdH.recycle();
        return strongBinder;
    }
}
