package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcch extends zzbef implements zzcci {
    public zzcch() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzcci m32133hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof zzcci ? (zzcci) iInterfaceQueryLocalInterface : new zzccg(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzccp zzccnVar = null;
        zzccp zzccnVar2 = null;
        zzccq zzccqVar = null;
        zzccl zzccjVar = null;
        switch (i) {
            case 1:
                com.google.android.gms.ads.internal.client.zzm zzmVar = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzccnVar = iInterfaceQueryLocalInterface instanceof zzccp ? (zzccp) iInterfaceQueryLocalInterface : new zzccn(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26855YbLdHgwGPDjtfZ(zzmVar, zzccnVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzccjVar = iInterfaceQueryLocalInterface2 instanceof zzccl ? (zzccl) iInterfaceQueryLocalInterface2 : new zzccj(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26866vIEcr(zzccjVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zMo26864YbLdHgwGPDjtfZsN = mo26864YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26864YbLdHgwGPDjtfZsN ? 1 : 0);
                return true;
            case 4:
                String strMo26862puWeUzyhK = mo26862puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeString(strMo26862puWeUzyhK);
                return true;
            case 5:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26856lCixm(iObjectWrapperM28857AaYbLdH);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzccqVar = iInterfaceQueryLocalInterface3 instanceof zzccq ? (zzccq) iInterfaceQueryLocalInterface3 : new zzccq(strongBinder3);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26863dHgwGPDjtfZsNJ(zzccqVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzccw zzccwVar = (zzccw) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzccw.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26853yhKqkFVOXoB(zzccwVar);
                parcel2.writeNoException();
                return true;
            case 8:
                com.google.android.gms.ads.internal.client.zzdn zzdnVarM26704hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdm.m26704hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26861QTnpuWeUzyhK(zzdnVarM26704hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleMo26867oBRSAaY = mo26867oBRSAaY();
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo26867oBRSAaY);
                return true;
            case 10:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26857xb6ca75cb(iObjectWrapperM28857AaYbLdH2, zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 11:
                zzccf zzccfVarMo26858lCixm = mo26858lCixm();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzccfVarMo26858lCixm);
                return true;
            case 12:
                com.google.android.gms.ads.internal.client.zzdx zzdxVarMo26860qkFVOXoB = mo26860qkFVOXoB();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzdxVarMo26860qkFVOXoB);
                return true;
            case 13:
                com.google.android.gms.ads.internal.client.zzdq zzdqVarM26707hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdp.m26707hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26859Cixm(zzdqVarM26707hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 14:
                com.google.android.gms.ads.internal.client.zzm zzmVar2 = (com.google.android.gms.ads.internal.client.zzm) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zzm.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzccnVar2 = iInterfaceQueryLocalInterface4 instanceof zzccp ? (zzccp) iInterfaceQueryLocalInterface4 : new zzccn(strongBinder4);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26868bLdHgwGPDjt(zzmVar2, zzccnVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zM30910zyhKqkFVOX2 = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26851GPDjtfZsNJMl(zM30910zyhKqkFVOX2);
                parcel2.writeNoException();
                return true;
            case 16:
                String strMo26865zyhKq = mo26865zyhKq();
                parcel2.writeNoException();
                parcel2.writeString(strMo26865zyhKq);
                return true;
            case 17:
                long jMo26854DjtfZs = mo26854DjtfZs();
                parcel2.writeNoException();
                parcel2.writeLong(jMo26854DjtfZs);
                return true;
            case 18:
                long j = parcel.readLong();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26852JMlCi(j);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
