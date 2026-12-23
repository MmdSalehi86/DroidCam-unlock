package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmj extends zzbee implements zzbml {
    public zzbmj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbml
    /* JADX INFO: renamed from: ṴOḐÕ㵔Ø㹻XᣠÞᗌö㝯Òងä㮸oṨB㥚í㠖üᔳÎፕÔᇏýᇇR㚄S㱏A, reason: contains not printable characters */
    public final IBinder mo31522OXoBRSA(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3, int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper2);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper3);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        parcelM30903AaYbLdH.recycle();
        return strongBinder;
    }
}
