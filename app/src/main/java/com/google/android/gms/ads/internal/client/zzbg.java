package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbg extends zzbef implements zzbh {
    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                mo26575EcrQTnpuWeUzy();
                break;
            case 2:
                int i3 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26578x6428a58a(i3);
                break;
            case 3:
                break;
            case 4:
                mo26576RSAaYb();
                break;
            case 5:
                mo26583oBRSAaY();
                break;
            case 6:
                mo26582jtfZsNJMlC();
                break;
            case 7:
                mo26580puWeUzyhK();
                break;
            case 8:
                zze zzeVar = (zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, zze.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26577kFVOXoBRSAaY(zzeVar);
                break;
            case 9:
                mo26581YbLdHgwGPDjtfZsN();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public zzbg() {
        super(KLiisXuGtUW.vkjCyzCGpO);
    }
}
