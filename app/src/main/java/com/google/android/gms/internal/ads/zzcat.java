package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcat extends zzbef implements zzcau {
    public zzcat() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzbeg.m30906EcrQTnpuWeUzy(parcel, ParcelFileDescriptor.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo32052dHgwGPDjtfZsNJM(parcelFileDescriptor);
        } else if (i == 2) {
            com.google.android.gms.ads.internal.util.zzba zzbaVar = (com.google.android.gms.ads.internal.util.zzba) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.util.zzba.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo32051ZsNJMl(zzbaVar);
        } else {
            if (i != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) zzbeg.m30906EcrQTnpuWeUzy(parcel, ParcelFileDescriptor.CREATOR);
            zzcbd zzcbdVar = (zzcbd) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcbd.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo32050TnpuWeUzyh(parcelFileDescriptor2, zzcbdVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
