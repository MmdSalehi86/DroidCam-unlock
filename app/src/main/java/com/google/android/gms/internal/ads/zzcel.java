package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcel extends zzbef implements zzcem {
    public zzcel() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzcem m32229hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        return iInterfaceQueryLocalInterface instanceof zzcem ? (zzcem) iInterfaceQueryLocalInterface : new zzcek(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzcej zzcehVar = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzceq zzceqVar = (zzceq) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzceq.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    zzcehVar = iInterfaceQueryLocalInterface instanceof zzcej ? (zzcej) iInterfaceQueryLocalInterface : new zzceh(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo27654DjtfZsNJMl(iObjectWrapperM28857AaYbLdH, zzceqVar, zzcehVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzf(iObjectWrapperM28857AaYbLdH2);
                parcel2.writeNoException();
                return true;
            case 3:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 4:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbzq zzbzqVarM32021hKqkFVOXoBRS = zzbzp.m32021hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo27637Cixm(arrayListCreateTypedArrayList, iObjectWrapperM28857AaYbLdH3, zzbzqVarM32021hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbzq zzbzqVarM32021hKqkFVOXoBRS2 = zzbzp.m32021hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo27635gwGPDjtfZ(arrayListCreateTypedArrayList2, iObjectWrapperM28857AaYbLdH4, zzbzqVarM32021hKqkFVOXoBRS2);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbzt zzbztVar = (zzbzt) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzbzt.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo27669zyhKqkFVO(zzbztVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo27666oBRSAaYb(iObjectWrapperM28857AaYbLdH5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                IObjectWrapper iObjectWrapperM28857AaYbLdH6 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbzq zzbzqVarM32021hKqkFVOXoBRS3 = zzbzp.m32021hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo27659ixm(arrayListCreateTypedArrayList3, iObjectWrapperM28857AaYbLdH6, zzbzqVarM32021hKqkFVOXoBRS3);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                IObjectWrapper iObjectWrapperM28857AaYbLdH7 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbzq zzbzqVarM32021hKqkFVOXoBRS4 = zzbzp.m32021hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo27651x1b24b20c(arrayListCreateTypedArrayList4, iObjectWrapperM28857AaYbLdH7, zzbzqVarM32021hKqkFVOXoBRS4);
                parcel2.writeNoException();
                return true;
            case 11:
                IObjectWrapper iObjectWrapperM28857AaYbLdH8 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH9 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                String string = parcel.readString();
                IObjectWrapper iObjectWrapperM28857AaYbLdH10 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                IObjectWrapper iObjectWrapperMo27663AaYbLdH = mo27663AaYbLdH(iObjectWrapperM28857AaYbLdH8, iObjectWrapperM28857AaYbLdH9, string, iObjectWrapperM28857AaYbLdH10);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo27663AaYbLdH);
                return true;
            default:
                return false;
        }
    }
}
