package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcbz extends zzbef implements zzcca {
    public zzcbz() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzcca m32124hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzcca ? (zzcca) iInterfaceQueryLocalInterface : new zzcby(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32117YbLdHgwGPDjtfZsN(iObjectWrapperM28857AaYbLdH);
                break;
            case 2:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo32128EcrQTnpuWeUzyhK(iObjectWrapperM28857AaYbLdH2, i3);
                break;
            case 3:
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32123x9b5a29ab(iObjectWrapperM28857AaYbLdH3);
                break;
            case 4:
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32114fZsNJMlCix(iObjectWrapperM28857AaYbLdH4);
                break;
            case 5:
                IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32119npuWeUzy(iObjectWrapperM28857AaYbLdH5);
                break;
            case 6:
                IObjectWrapper iObjectWrapperM28857AaYbLdH6 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32122oBRSAaYb(iObjectWrapperM28857AaYbLdH6);
                break;
            case 7:
                IObjectWrapper iObjectWrapperM28857AaYbLdH7 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzccb zzccbVar = (zzccb) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzccb.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo32116vIEcrQTnpuWeUz(iObjectWrapperM28857AaYbLdH7, zzccbVar);
                break;
            case 8:
                IObjectWrapper iObjectWrapperM28857AaYbLdH8 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32115kFVOXoB(iObjectWrapperM28857AaYbLdH8);
                break;
            case 9:
                IObjectWrapper iObjectWrapperM28857AaYbLdH9 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo32118eUzyhKqk(iObjectWrapperM28857AaYbLdH9, i4);
                break;
            case 10:
                IObjectWrapper iObjectWrapperM28857AaYbLdH10 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32127SAaYbLdH(iObjectWrapperM28857AaYbLdH10);
                break;
            case 11:
                IObjectWrapper iObjectWrapperM28857AaYbLdH11 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32121hKqkFVOX(iObjectWrapperM28857AaYbLdH11);
                break;
            case 12:
                zzbeg.m30909puWeUzyhK(parcel);
                break;
            case 13:
                IObjectWrapper iObjectWrapperM28857AaYbLdH12 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo32120qkFVOXoBRSAaY(iObjectWrapperM28857AaYbLdH12);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
