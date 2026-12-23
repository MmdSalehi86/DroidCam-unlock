package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqu extends zzbee implements zzbqw {
    public zzbqu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbqw
    /* JADX INFO: renamed from: ἫF㾆Vᵮç㝜OṽÕᏌØㅆXⵗÞ㦓ö㺆Ò㧠äლo㣺BᖍíᆵüⱃÎ㐦ÔᨒýᘫR, reason: contains not printable characters */
    public final zzbqt mo31680FVOXoBR(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i, zzbqq zzbqqVar) {
        zzbqt zzbqrVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbqqVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzbqrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
            zzbqrVar = iInterfaceQueryLocalInterface instanceof zzbqt ? (zzbqt) iInterfaceQueryLocalInterface : new zzbqr(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzbqrVar;
    }
}
