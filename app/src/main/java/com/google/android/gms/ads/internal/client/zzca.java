package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzca extends zzbef implements zzcb {
    public zzca() {
        super("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            zzfp zzfpVar = (zzfp) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzfp.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26651puWeUzyhKq(zzfpVar);
        } else {
            if (i != 2) {
                return false;
            }
            zzfp zzfpVar2 = (zzfp) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzfp.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26652hKqkFVOXoB(zzfpVar2);
        }
        parcel2.writeNoException();
        return true;
    }
}
