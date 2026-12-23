package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbsd extends zzbef implements zzbse {
    public zzbsd() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbsh zzbsfVar;
        if (i == 3) {
            com.google.android.gms.ads.internal.client.zzea zzeaVarMo31695EcrQTnpuWeUzy = mo31695EcrQTnpuWeUzy();
            parcel2.writeNoException();
            zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31695EcrQTnpuWeUzy);
            return true;
        }
        if (i == 4) {
            zzc();
            parcel2.writeNoException();
            return true;
        }
        if (i == 5) {
            IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbsfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                zzbsfVar = iInterfaceQueryLocalInterface instanceof zzbsh ? (zzbsh) iInterfaceQueryLocalInterface : new zzbsf(strongBinder);
            }
            zzbeg.m30909puWeUzyhK(parcel);
            mo31698LdHgwGPDjtfZsNJMl(iObjectWrapperM28857AaYbLdH, zzbsfVar);
            parcel2.writeNoException();
            return true;
        }
        if (i == 6) {
            IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            mo31697YbLdHgwGPDjtfZsN(iObjectWrapperM28857AaYbLdH2);
            parcel2.writeNoException();
            return true;
        }
        if (i != 7) {
            return false;
        }
        zzbmb zzbmbVarMo31696RSAaYb = mo31696RSAaYb();
        parcel2.writeNoException();
        zzbeg.m30913oBRSAaY(parcel2, zzbmbVarMo31696RSAaYb);
        return true;
    }
}
