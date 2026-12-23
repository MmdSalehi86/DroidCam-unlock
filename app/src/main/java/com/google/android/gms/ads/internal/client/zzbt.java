package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbgl;
import com.google.android.gms.internal.ads.zzbgm;
import com.google.android.gms.internal.ads.zzbjk;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbzj;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzbzm;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzcbu;
import com.google.android.gms.internal.ads.zzcbv;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbt extends zzbef implements zzbu {
    public zzbt() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzbu m26629hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbh zzbfVar = null;
        zzcs zzcqVar = null;
        zzbk zzbiVar = null;
        zzdq zzdoVar = null;
        zzby zzbwVar = null;
        zzcp zzcpVar = null;
        zzbe zzbcVar = null;
        zzcl zzcjVar = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperMo26605EcrQTnpuWeUzy = mo26605EcrQTnpuWeUzy();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, iObjectWrapperMo26605EcrQTnpuWeUzy);
                return true;
            case 2:
                zzc();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zMo26645qkFVOXoBRSAaY = mo26645qkFVOXoBRSAaY();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26645qkFVOXoBRSAaY ? 1 : 0);
                return true;
            case 4:
                zzm zzmVar = (zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzm.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26615puWeUzyh = mo26615puWeUzyh(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26615puWeUzyh ? 1 : 0);
                return true;
            case 5:
                mo26610RSAaYb();
                parcel2.writeNoException();
                return true;
            case 6:
                mo26626oBRSAaY();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbfVar = iInterfaceQueryLocalInterface instanceof zzbh ? (zzbh) iInterfaceQueryLocalInterface : new zzbf(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26619x7a870a43(zzbfVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zzcjVar = iInterfaceQueryLocalInterface2 instanceof zzcl ? (zzcl) iInterfaceQueryLocalInterface2 : new zzcj(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26607GPDjtfZsNJ(zzcjVar);
                parcel2.writeNoException();
                return true;
            case 9:
                mo26632lCixm();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                mo26639qkFVOXoB();
                parcel2.writeNoException();
                return true;
            case 12:
                zzr zzrVarMo26623zyhKq = mo26623zyhKq();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, zzrVarMo26623zyhKq);
                return true;
            case 13:
                zzr zzrVar = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26609fZsNJMl(zzrVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbzk zzbzkVarM32017hKqkFVOXoBRS = zzbzj.m32017hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26644Cixm(zzbzkVarM32017hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 15:
                zzbzn zzbznVarM32018hKqkFVOXoBRS = zzbzm.m32018hKqkFVOXoBRS(parcel.readStrongBinder());
                String string = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26646Cixm(zzbznVarM32018hKqkFVOXoBRS, string);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String strMo26635lCixm = mo26635lCixm();
                parcel2.writeNoException();
                parcel2.writeString(strMo26635lCixm);
                return true;
            case 19:
                zzbjl zzbjlVarM31422hKqkFVOXoBRS = zzbjk.m31422hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26636Cixm(zzbjlVarM31422hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    zzbcVar = iInterfaceQueryLocalInterface3 instanceof zzbe ? (zzbe) iInterfaceQueryLocalInterface3 : new zzbc(strongBinder3);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26624YbLdHgwGPDjt(zzbcVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcpVar = iInterfaceQueryLocalInterface4 instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface4 : new zzcp(strongBinder4);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26641ixm(zzcpVar);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26622Cixm(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zMo26634XoBRSAaYbLdHgw = mo26634XoBRSAaYbLdHgw();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26634XoBRSAaYbLdHgw ? 1 : 0);
                return true;
            case 24:
                zzcbv zzcbvVarM32113hKqkFVOXoBRS = zzcbu.m32113hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26647wGPDjtfZ(zzcbvVarM32113hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 25:
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26633GPDjtfZsNJMlC(string2);
                parcel2.writeNoException();
                return true;
            case 26:
                zzea zzeaVarMo26627jtfZsNJMlC = mo26627jtfZsNJMlC();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzeaVarMo26627jtfZsNJMlC);
                return true;
            case 29:
                zzfw zzfwVar = (zzfw) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzfw.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26608kFVOXoBRSAaYbL(zzfwVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzee zzeeVar = (zzee) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzee.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26642QTnpuWeUzy(zzeeVar);
                parcel2.writeNoException();
                return true;
            case 31:
                String strMo26618DjtfZsNJMl = mo26618DjtfZsNJMl();
                parcel2.writeNoException();
                parcel2.writeString(strMo26618DjtfZsNJMl);
                return true;
            case 32:
                zzcl zzclVarMo26614VOXoBRSAa = mo26614VOXoBRSAa();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzclVarMo26614VOXoBRSAa);
                return true;
            case 33:
                zzbh zzbhVarMo26616zyhKqkFVO = mo26616zyhKqkFVO();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbhVarMo26616zyhKqkFVO);
                return true;
            case 34:
                boolean zM30910zyhKqkFVOX2 = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26613LdHgwGPDj(zM30910zyhKqkFVOX2);
                parcel2.writeNoException();
                return true;
            case 35:
                String strMo26638RSAaYbLdHgwGP = mo26638RSAaYbLdHgwGP();
                parcel2.writeNoException();
                parcel2.writeString(strMo26638RSAaYbLdHgwGP);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zzbwVar = iInterfaceQueryLocalInterface5 instanceof zzby ? (zzby) iInterfaceQueryLocalInterface5 : new zzbw(strongBinder5);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26637sNJMlCixm(zzbwVar);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleMo26631fZsNJMl = mo26631fZsNJMl();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo26631fZsNJMl);
                return true;
            case 38:
                String string3 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26640SAaYbLdHgwGPDjtfZ(string3);
                parcel2.writeNoException();
                return true;
            case 39:
                zzx zzxVar = (zzx) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzx.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26630hKqkFV(zzxVar);
                parcel2.writeNoException();
                return true;
            case 40:
                zzbgm zzbgmVarM31033hKqkFVOXoBRS = zzbgl.m31033hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26628xm(zzbgmVarM31033hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 41:
                zzdx zzdxVarMo26625zyhKqkFVOX = mo26625zyhKqkFVOX();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzdxVarMo26625zyhKqkFVOX);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    zzdoVar = iInterfaceQueryLocalInterface6 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface6 : new zzdo(strongBinder6);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26611QTnpuWeUzyhKq(zzdoVar);
                parcel2.writeNoException();
                return true;
            case 43:
                zzm zzmVar2 = (zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzm.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    zzbiVar = iInterfaceQueryLocalInterface7 instanceof zzbk ? (zzbk) iInterfaceQueryLocalInterface7 : new zzbi(strongBinder7);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26606GPDjtfZsN(zzmVar2, zzbiVar);
                parcel2.writeNoException();
                return true;
            case 44:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26621UzyhKqkFVOXo(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    zzcqVar = iInterfaceQueryLocalInterface8 instanceof zzcs ? (zzcs) iInterfaceQueryLocalInterface8 : new zzcq(strongBinder8);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26620oBRSAaYbLdH(zzcqVar);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean zMo26643LdHgwGPDjtfZsNJM = mo26643LdHgwGPDjtfZsNJM();
                parcel2.writeNoException();
                ClassLoader classLoader3 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26643LdHgwGPDjtfZsNJM ? 1 : 0);
                return true;
            case 47:
                long jMo26612xb13f1487 = mo26612xb13f1487();
                parcel2.writeNoException();
                parcel2.writeLong(jMo26612xb13f1487);
                return true;
            case 48:
                long j = parcel.readLong();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26617Cixm(j);
                parcel2.writeNoException();
                return true;
        }
    }
}
