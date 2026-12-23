package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbve extends zzbef implements zzbvf {
    public zzbve() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbvi zzbvgVar;
        zzbvi zzbvgVar2;
        zzbvi zzbvgVar3;
        zzbvi zzbvgVar4;
        zzbvi zzbvgVar5;
        zzbvi zzbvgVar6;
        zzbvi zzbvgVar7;
        zzbvi zzbvgVar8;
        String str = KLiisXuGtUW.hVKjQkekly;
        zzbvi zzbvgVar9 = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbvgVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(str);
                    zzbvgVar = iInterfaceQueryLocalInterface instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface : new zzbvg(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31809MlCixm(iObjectWrapperM28857AaYbLdH, zzrVar, zzmVar, string, zzbvgVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IObjectWrapper iObjectWrapperMo31780RSAaYb = mo31780RSAaYb();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo31780RSAaYb);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzbvgVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(str);
                    zzbvgVar2 = iInterfaceQueryLocalInterface2 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface2 : new zzbvg(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31806gwGPDjtf(iObjectWrapperM28857AaYbLdH2, zzmVar2, string2, zzbvgVar2);
                parcel2.writeNoException();
                return true;
            case 4:
                mo31797jtfZsNJMlC();
                parcel2.writeNoException();
                return true;
            case 5:
                mo31796YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                return true;
            case 6:
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    zzbvgVar3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface(str);
                    zzbvgVar3 = iInterfaceQueryLocalInterface3 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface3 : new zzbvg(strongBinder3);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31781YbLdHgwGPDjt(iObjectWrapperM28857AaYbLdH3, zzrVar2, zzmVar3, string3, string4, zzbvgVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    zzbvgVar4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface(str);
                    zzbvgVar4 = iInterfaceQueryLocalInterface4 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface4 : new zzbvg(strongBinder4);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31805qkFVOXoBRS(iObjectWrapperM28857AaYbLdH4, zzmVar4, string5, string6, zzbvgVar4);
                parcel2.writeNoException();
                return true;
            case 8:
                mo31783lCixm();
                parcel2.writeNoException();
                return true;
            case 9:
                mo31791qkFVOXoB();
                parcel2.writeNoException();
                return true;
            case 10:
                IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string7 = parcel.readString();
                zzcca zzccaVarM32124hKqkFVOXoBRS = zzcbz.m32124hKqkFVOXoBRS(parcel.readStrongBinder());
                String string8 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31795aYbLdHgw(iObjectWrapperM28857AaYbLdH5, zzmVar5, string7, zzccaVarM32124hKqkFVOXoBRS, string8);
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string9 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31802bLdHgwGPDj(zzmVar6, string9);
                parcel2.writeNoException();
                return true;
            case 12:
                mo31799OXoBRSAaYbL();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zMo31777DjtfZs = mo31777DjtfZs();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo31777DjtfZs ? 1 : 0);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperM28857AaYbLdH6 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    zzbvgVar5 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface(str);
                    zzbvgVar5 = iInterfaceQueryLocalInterface5 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface5 : new zzbvg(strongBinder5);
                }
                zzblt zzbltVar = (zzblt) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzblt.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31788xad4fce11(iObjectWrapperM28857AaYbLdH6, zzmVar7, string10, string11, zzbvgVar5, zzbltVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 16:
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 17:
                Bundle bundleMo31808RSAaYbLdHgwGP = mo31808RSAaYbLdHgwGP();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31808RSAaYbLdHgwGP);
                return true;
            case 18:
                Bundle bundleMo31811zyhKqkFVOX = mo31811zyhKqkFVOX();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31811zyhKqkFVOX);
                return true;
            case 19:
                Bundle bundleMo31807DjtfZsNJMl = mo31807DjtfZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo31807DjtfZsNJMl);
                return true;
            case 20:
                com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31810fZsNJMlCixm(zzmVar8, string12, string13);
                parcel2.writeNoException();
                return true;
            case 21:
                IObjectWrapper iObjectWrapperM28857AaYbLdH7 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31800Cixm(iObjectWrapperM28857AaYbLdH7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(0);
                return true;
            case 23:
                IObjectWrapper iObjectWrapperM28857AaYbLdH8 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzcca zzccaVarM32124hKqkFVOXoBRS2 = zzcbz.m32124hKqkFVOXoBRS(parcel.readStrongBinder());
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                zzbeg.m30909puWeUzyhK(parcel);
                mo31798RSAaYbLdHgw(iObjectWrapperM28857AaYbLdH8, zzccaVarM32124hKqkFVOXoBRS2, arrayListCreateStringArrayList2);
                parcel2.writeNoException();
                return true;
            case 24:
                zzbmv zzbmvVarMo31812hKqkFVOX = mo31812hKqkFVOX();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmvVarMo31812hKqkFVOX);
                return true;
            case 25:
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31785NJMlCixm(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 26:
                com.google.android.gms.ads.internal.client.zzea zzeaVarMo31784XoBRSAaYbLdHgw = mo31784XoBRSAaYbLdHgw();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31784XoBRSAaYbLdHgw);
                return true;
            case 27:
                zzbvr zzbvrVarMo31786eUzyhK = mo31786eUzyhK();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbvrVarMo31786eUzyhK);
                return true;
            case 28:
                IObjectWrapper iObjectWrapperM28857AaYbLdH9 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar9 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string14 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    zzbvgVar6 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface(str);
                    zzbvgVar6 = iInterfaceQueryLocalInterface6 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface6 : new zzbvg(strongBinder6);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31776xa5e45888(iObjectWrapperM28857AaYbLdH9, zzmVar9, string14, zzbvgVar6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                IObjectWrapper iObjectWrapperM28857AaYbLdH10 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31793ixm(iObjectWrapperM28857AaYbLdH10);
                parcel2.writeNoException();
                return true;
            case 31:
                IObjectWrapper iObjectWrapperM28857AaYbLdH11 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbrt zzbrtVarM31693hKqkFVOXoBRS = zzbrs.m31693hKqkFVOXoBRS(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbrz.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo31787yhKqkFVOX(iObjectWrapperM28857AaYbLdH11, zzbrtVarM31693hKqkFVOXoBRS, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                IObjectWrapper iObjectWrapperM28857AaYbLdH12 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar10 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string15 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 == null) {
                    zzbvgVar7 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface(str);
                    zzbvgVar7 = iInterfaceQueryLocalInterface7 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface7 : new zzbvg(strongBinder7);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31794ZsNJMlC(iObjectWrapperM28857AaYbLdH12, zzmVar10, string15, zzbvgVar7);
                parcel2.writeNoException();
                return true;
            case 33:
                zzbxq zzbxqVarMo31789OXoBRSAa = mo31789OXoBRSAa();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, zzbxqVarMo31789OXoBRSAa);
                return true;
            case 34:
                zzbxq zzbxqVarMo31792sNJMlCixm = mo31792sNJMlCixm();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, zzbxqVarMo31792sNJMlCixm);
                return true;
            case 35:
                IObjectWrapper iObjectWrapperM28857AaYbLdH13 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                com.google.android.gms.ads.internal.client.zzm zzmVar11 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    zzbvgVar8 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface(str);
                    zzbvgVar8 = iInterfaceQueryLocalInterface8 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface8 : new zzbvg(strongBinder8);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31778NJMlCixm(iObjectWrapperM28857AaYbLdH13, zzrVar3, zzmVar11, string16, string17, zzbvgVar8);
                parcel2.writeNoException();
                return true;
            case 36:
                zzbvl zzbvlVarMo31801VOXoBRSAaYb = mo31801VOXoBRSAaYb();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbvlVarMo31801VOXoBRSAaYb);
                return true;
            case 37:
                IObjectWrapper iObjectWrapperM28857AaYbLdH14 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31790HgwGPDjtfZsNJM(iObjectWrapperM28857AaYbLdH14);
                parcel2.writeNoException();
                return true;
            case 38:
                IObjectWrapper iObjectWrapperM28857AaYbLdH15 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                com.google.android.gms.ads.internal.client.zzm zzmVar12 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                String string18 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface(str);
                    zzbvgVar9 = iInterfaceQueryLocalInterface9 instanceof zzbvi ? (zzbvi) iInterfaceQueryLocalInterface9 : new zzbvg(strongBinder9);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo31782x24939dd0(iObjectWrapperM28857AaYbLdH15, zzmVar12, string18, zzbvgVar9);
                parcel2.writeNoException();
                return true;
            case 39:
                IObjectWrapper iObjectWrapperM28857AaYbLdH16 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo31803TnpuWeUzy(iObjectWrapperM28857AaYbLdH16);
                parcel2.writeNoException();
                return true;
        }
    }
}
