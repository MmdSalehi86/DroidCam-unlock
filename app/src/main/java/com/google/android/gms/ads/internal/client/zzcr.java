package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcr extends zzbef implements zzcs {
    public zzcr() {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            zze zzeVar = (zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, zze.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo26572puWeUzyhKq(zzeVar);
        } else if (i == 2) {
            zzc();
        } else if (i == 3) {
            mo26573qkFVOXoBRSAaY();
        } else if (i == 4) {
            mo26571ixm();
        } else {
            if (i != 5) {
                return false;
            }
            mo26570RSAaYb();
        }
        parcel2.writeNoException();
        return true;
    }
}
