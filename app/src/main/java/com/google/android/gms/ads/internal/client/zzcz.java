package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcz extends zzbee implements IInterface {
    public zzcz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final IBinder m26696ZsNJMlCi(IObjectWrapper iObjectWrapper, int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        parcelM30903AaYbLdH.recycle();
        return strongBinder;
    }
}
