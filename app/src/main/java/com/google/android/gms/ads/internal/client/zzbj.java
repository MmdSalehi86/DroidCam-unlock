package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbj extends zzbef implements zzbk {
    public zzbj() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            mo26584EcrQTnpuWeUzy();
        } else {
            if (i != 2) {
                return false;
            }
            zze zzeVar = (zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, zze.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26585XoBRSAaYbLdH(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
