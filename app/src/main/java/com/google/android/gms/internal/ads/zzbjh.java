package com.google.android.gms.internal.ads;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbjh extends zzbef implements zzbji {
    public zzbjh() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String strMo31417EcrQTnpuWeUzy = mo31417EcrQTnpuWeUzy();
            parcel2.writeNoException();
            parcel2.writeString(strMo31417EcrQTnpuWeUzy);
        } else if (i == 2) {
            String strZzc = zzc();
            parcel2.writeNoException();
            parcel2.writeString(strZzc);
        } else if (i == 3) {
            IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            mo31419xm(iObjectWrapperM28857AaYbLdH);
            parcel2.writeNoException();
        } else if (i == 4) {
            mo31420ixm();
            parcel2.writeNoException();
        } else {
            if (i != 5) {
                return false;
            }
            mo31418RSAaYb();
            parcel2.writeNoException();
        }
        return true;
    }
}
