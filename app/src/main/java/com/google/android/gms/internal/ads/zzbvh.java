package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvh extends zzbef implements zzbvi {
    public zzbvh() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbvi m31835hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface : new zzbvg(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                mo31823ixm();
                break;
            case 2:
                mo31815RSAaYb();
                break;
            case 3:
                int i3 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31814fZsNJMlCixm(i3);
                break;
            case 4:
                mo31831jtfZsNJMlC();
                break;
            case 5:
                mo31827YbLdHgwGPDjtfZsN();
                break;
            case 6:
                mo31825puWeUzyhK();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface(NIUmUeJA.vKYZUavghU);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 8:
                mo31816fZsNJMl();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31824eUzyh(string, string2);
                break;
            case 10:
                zzbmu.m31562hKqkFVOXoBRS(parcel.readStrongBinder());
                parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 11:
                mo31830zyhKq();
                break;
            case 12:
                parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 13:
                mo31817EcrQTnpuWeU();
                break;
            case 14:
                zzccb zzccbVar = (zzccb) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzccb.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31822RSAaYbL(zzccbVar);
                break;
            case 15:
                mo31813DjtfZs();
                break;
            case 16:
                zzccf zzccfVarM32132hKqkFVOXoBRS = zzcce.m32132hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31828puWeUzyhKqkFV(zzccfVarM32132hKqkFVOXoBRS);
                break;
            case 17:
                int i4 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31826zyhK(i4);
                break;
            case 18:
                mo31832zyhKqkFVOX();
                break;
            case 19:
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 20:
                mo31820DjtfZsNJMl();
                break;
            case 21:
                String string3 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31818Cixm(string3);
                break;
            case 22:
                int i5 = parcel.readInt();
                String string4 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31819GPDjtfZsNJMlC(i5, string4);
                break;
            case 23:
                com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31833ixm(zzeVar);
                break;
            case 24:
                com.google.android.gms.ads.internal.client.zze zzeVar2 = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31821gwGPDjtfZsNJM(zzeVar2);
                break;
            case 25:
                mo31834hKqkFVOX();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
