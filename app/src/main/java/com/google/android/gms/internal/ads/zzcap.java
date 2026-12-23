package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcap extends zzbef implements zzcaq {
    public zzcap() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzcau zzcasVar = null;
        zzcav zzcavVar = null;
        zzcau zzcasVar2 = null;
        zzcau zzcasVar3 = null;
        zzcau zzcasVar4 = null;
        switch (i) {
            case 1:
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, null);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                }
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzcbd zzcbdVar = (zzcbd) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcbd.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcasVar = iInterfaceQueryLocalInterface instanceof zzcau ? (zzcau) iInterfaceQueryLocalInterface : new zzcas(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32048TnpuWeUzyhK(zzcbdVar, zzcasVar);
                parcel2.writeNoException();
                return true;
            case 5:
                zzcbd zzcbdVar2 = (zzcbd) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcbd.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcasVar4 = iInterfaceQueryLocalInterface2 instanceof zzcau ? (zzcau) iInterfaceQueryLocalInterface2 : new zzcas(strongBinder3);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32044x1c29ad96(zzcbdVar2, zzcasVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzcbd zzcbdVar3 = (zzcbd) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcbd.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcasVar3 = iInterfaceQueryLocalInterface3 instanceof zzcau ? (zzcau) iInterfaceQueryLocalInterface3 : new zzcas(strongBinder4);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32046wGPDjtfZsNJMl(zzcbdVar3, zzcasVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzcasVar2 = iInterfaceQueryLocalInterface4 instanceof zzcau ? (zzcau) iInterfaceQueryLocalInterface4 : new zzcas(strongBinder5);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32047VOXoBRSAa(string, zzcasVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzcam zzcamVar = (zzcam) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcam.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    zzcavVar = iInterfaceQueryLocalInterface5 instanceof zzcav ? (zzcav) iInterfaceQueryLocalInterface5 : new zzcav(strongBinder6);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32049ZsNJMlCi(zzcamVar, zzcavVar);
                parcel2.writeNoException();
                return true;
            case 9:
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo32045YbLdHgwG(string2);
                parcel2.writeNoException();
                return true;
        }
    }
}
