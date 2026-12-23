package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcei extends zzbef implements zzcej {
    public zzcei() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.readString();
            parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
        } else if (i == 2) {
            String string = parcel.readString();
            zzbeg.m30909puWeUzyhK(parcel);
            mo32023xm(string);
        } else {
            if (i != 3) {
                return false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo32022xd714511d(string2, string3, bundle);
        }
        parcel2.writeNoException();
        return true;
    }
}
