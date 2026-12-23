package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbxa extends zzbef implements zzbxb {
    public zzbxa() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbxb m31952hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return iInterfaceQueryLocalInterface instanceof zzbxb ? (zzbxb) iInterfaceQueryLocalInterface : new zzbwz(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.internal.ads.zzbxa, com.google.android.gms.internal.ads.zzbxb] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.internal.ads.zzbwy] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.google.android.gms.internal.ads.zzbwv] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.google.android.gms.internal.ads.zzbwy] */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.google.android.gms.internal.ads.zzbwp] */
    /* JADX WARN: Type inference failed for: r5v24, types: [com.google.android.gms.internal.ads.zzbwv] */
    /* JADX WARN: Type inference failed for: r5v28, types: [com.google.android.gms.internal.ads.zzbwm] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbwp] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.android.gms.internal.ads.zzbws] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.android.gms.internal.ads.zzbxe] */
    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface zzbwkVar = null;
        if (i == 1) {
            IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, creator);
            Bundle bundle2 = (Bundle) zzbeg.m30906EcrQTnpuWeUzy(parcel, creator);
            com.google.android.gms.ads.internal.client.zzr zzrVar = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(NucPvexsjct.pvgDyhWpdeQe);
                zzbwkVar = iInterfaceQueryLocalInterface instanceof zzbxe ? (zzbxe) iInterfaceQueryLocalInterface : new zzbxc(strongBinder);
            }
            zzbeg.m30909puWeUzyhK(parcel);
            mo31941oBRSAa(iObjectWrapperM28857AaYbLdH, string, bundle, bundle2, zzrVar, zzbwkVar);
            parcel2.writeNoException();
        } else if (i == 2) {
            zzbxq zzbxqVarMo31936RSAaYb = mo31936RSAaYb();
            parcel2.writeNoException();
            zzbeg.m30907RSAaYb(parcel2, zzbxqVarMo31936RSAaYb);
        } else if (i == 3) {
            zzbxq zzbxqVarMo31946oBRSAaY = mo31946oBRSAaY();
            parcel2.writeNoException();
            zzbeg.m30907RSAaYb(parcel2, zzbxqVarMo31946oBRSAaY);
        } else if (i == 5) {
            com.google.android.gms.ads.internal.client.zzea zzeaVarMo31945jtfZsNJMlC = mo31945jtfZsNJMlC();
            parcel2.writeNoException();
            zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo31945jtfZsNJMlC);
        } else if (i == 10) {
            IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
            zzbeg.m30909puWeUzyhK(parcel);
            parcel2.writeNoException();
        } else if (i != 11) {
            switch (i) {
                case 13:
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface2 instanceof zzbwp ? (zzbwp) iInterfaceQueryLocalInterface2 : new zzbwn(strongBinder2);
                    }
                    ?? r5 = zzbwkVar;
                    zzbvi zzbviVarM31835hKqkFVOXoBRS = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar2 = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31944ixm(string2, string3, zzmVar, iObjectWrapperM28857AaYbLdH2, r5, zzbviVarM31835hKqkFVOXoBRS, zzrVar2);
                    parcel2.writeNoException();
                    break;
                case 14:
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null) {
                        IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface3 instanceof zzbws ? (zzbws) iInterfaceQueryLocalInterface3 : new zzbwq(strongBinder3);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS2 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31937Cixm(string4, string5, zzmVar2, iObjectWrapperM28857AaYbLdH3, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS2);
                    parcel2.writeNoException();
                    break;
                case 15:
                    IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    boolean zMo31949fZsNJMl = mo31949fZsNJMl(iObjectWrapperM28857AaYbLdH4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo31949fZsNJMl ? 1 : 0);
                    break;
                case 16:
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar3 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null) {
                        IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface4 instanceof zzbwy ? (zzbwy) iInterfaceQueryLocalInterface4 : new zzbww(strongBinder4);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS3 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31935hKqkFVOX(string6, string7, zzmVar3, iObjectWrapperM28857AaYbLdH5, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS3);
                    parcel2.writeNoException();
                    break;
                case 17:
                    IObjectWrapper iObjectWrapperM28857AaYbLdH6 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    boolean zMo31939oBRSAaYbLdHg = mo31939oBRSAaYbLdHg(iObjectWrapperM28857AaYbLdH6);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo31939oBRSAaYbLdHg ? 1 : 0);
                    break;
                case 18:
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar4 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH7 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null) {
                        IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface5 instanceof zzbwv ? (zzbwv) iInterfaceQueryLocalInterface5 : new zzbwt(strongBinder5);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS4 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31940x1954e33a(string8, string9, zzmVar4, iObjectWrapperM28857AaYbLdH7, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS4);
                    parcel2.writeNoException();
                    break;
                case 19:
                    String string10 = parcel.readString();
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31938kFVOXoB(string10);
                    parcel2.writeNoException();
                    break;
                case 20:
                    String string11 = parcel.readString();
                    String string12 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar5 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH8 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null) {
                        IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface6 instanceof zzbwy ? (zzbwy) iInterfaceQueryLocalInterface6 : new zzbww(strongBinder6);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS5 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31948BRSAaYb(string11, string12, zzmVar5, iObjectWrapperM28857AaYbLdH8, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS5);
                    parcel2.writeNoException();
                    break;
                case 21:
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar6 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH9 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder7 = parcel.readStrongBinder();
                    if (strongBinder7 != null) {
                        IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface7 instanceof zzbwp ? (zzbwp) iInterfaceQueryLocalInterface7 : new zzbwn(strongBinder7);
                    }
                    ?? r6 = zzbwkVar;
                    zzbvi zzbviVarM31835hKqkFVOXoBRS6 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    com.google.android.gms.ads.internal.client.zzr zzrVar3 = (com.google.android.gms.ads.internal.client.zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzr.CREATOR);
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31947oBR(string13, string14, zzmVar6, iObjectWrapperM28857AaYbLdH9, r6, zzbviVarM31835hKqkFVOXoBRS6, zzrVar3);
                    parcel2.writeNoException();
                    break;
                case 22:
                    String string15 = parcel.readString();
                    String string16 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar7 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH10 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder8 = parcel.readStrongBinder();
                    if (strongBinder8 != null) {
                        IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface8 instanceof zzbwv ? (zzbwv) iInterfaceQueryLocalInterface8 : new zzbwt(strongBinder8);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS7 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzblt zzbltVar = (zzblt) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzblt.CREATOR);
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31942oBRSA(string15, string16, zzmVar7, iObjectWrapperM28857AaYbLdH10, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS7, zzbltVar);
                    parcel2.writeNoException();
                    break;
                case 23:
                    String string17 = parcel.readString();
                    String string18 = parcel.readString();
                    com.google.android.gms.ads.internal.client.zzm zzmVar8 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                    IObjectWrapper iObjectWrapperM28857AaYbLdH11 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    IBinder strongBinder9 = parcel.readStrongBinder();
                    if (strongBinder9 != null) {
                        IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                        zzbwkVar = iInterfaceQueryLocalInterface9 instanceof zzbwm ? (zzbwm) iInterfaceQueryLocalInterface9 : new zzbwk(strongBinder9);
                    }
                    zzbvi zzbviVarM31835hKqkFVOXoBRS8 = zzbvh.m31835hKqkFVOXoBRS(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    mo31950LdHgwGPDjtfZsNJ(string17, string18, zzmVar8, iObjectWrapperM28857AaYbLdH11, zzbwkVar, zzbviVarM31835hKqkFVOXoBRS8);
                    parcel2.writeNoException();
                    break;
                case 24:
                    IObjectWrapper iObjectWrapperM28857AaYbLdH12 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                    zzbeg.m30909puWeUzyhK(parcel);
                    boolean zMo31943sNJMlC = mo31943sNJMlC(iObjectWrapperM28857AaYbLdH12);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo31943sNJMlC ? 1 : 0);
                    break;
                default:
                    return false;
            }
        } else {
            parcel.createStringArray();
            zzbeg.m30909puWeUzyhK(parcel);
            parcel2.writeNoException();
        }
        return true;
    }
}
