package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbyt extends zzbef implements zzbyu {
    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbyu m32008hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        return iInterfaceQueryLocalInterface instanceof zzbyu ? (zzbyu) iInterfaceQueryLocalInterface : new zzbys(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                Intent intent = (Intent) zzbeg.m30906EcrQTnpuWeUzy(parcel, Intent.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo32003sNJMl(intent);
                break;
            case 2:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo32009sNJMlCixm(iObjectWrapperM28857AaYbLdH, string, string2);
                break;
            case 3:
                mo32007oBRSAaY();
                break;
            case 4:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32004fZsNJMlCix(iObjectWrapperM28857AaYbLdH2);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32005zyhKqkFVO(strArrCreateStringArray, iArrCreateIntArray, iObjectWrapperM28857AaYbLdH3);
                break;
            case 6:
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.offline.buffering.zza zzaVar = (com.google.android.gms.ads.internal.offline.buffering.zza) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.offline.buffering.zza.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo32006(iObjectWrapperM28857AaYbLdH4, zzaVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public zzbyt() {
        super(IlwauBJaofeFM.oEzrthawfmtiAMh);
    }
}
