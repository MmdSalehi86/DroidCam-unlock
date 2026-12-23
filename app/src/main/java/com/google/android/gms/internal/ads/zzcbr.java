package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcbr extends zzbef implements zzcbs {
    public zzcbr() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            zzcbw zzcbwVar = (zzcbw) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzcbw.CREATOR);
            zzbeg.m30909puWeUzyhK(parcel);
            mo32088RSAaYbLdH(zzcbwVar);
            parcel2.writeNoException();
        } else if (i != 2) {
            zzcbv zzcbtVar = null;
            zzcbq zzcbqVar = null;
            if (i == 3) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    zzcbtVar = iInterfaceQueryLocalInterface instanceof zzcbv ? (zzcbv) iInterfaceQueryLocalInterface : new zzcbt(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32098RSAaYbLdH(zzcbtVar);
                parcel2.writeNoException();
            } else if (i != 34) {
                switch (i) {
                    case 5:
                        boolean zMo32094ixm = mo32094ixm();
                        parcel2.writeNoException();
                        ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                        parcel2.writeInt(zMo32094ixm ? 1 : 0);
                        break;
                    case 6:
                        mo32087RSAaYb();
                        parcel2.writeNoException();
                        break;
                    case 7:
                        mo32101oBRSAaY();
                        parcel2.writeNoException();
                        break;
                    case 8:
                        mo32099jtfZsNJMlC();
                        parcel2.writeNoException();
                        break;
                    case 9:
                        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32095npuWeUzy(iObjectWrapperM28857AaYbLdH);
                        parcel2.writeNoException();
                        break;
                    case 10:
                        IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32103oBRSAaYb(iObjectWrapperM28857AaYbLdH2);
                        parcel2.writeNoException();
                        break;
                    case 11:
                        IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32102fZsNJMl(iObjectWrapperM28857AaYbLdH3);
                        parcel2.writeNoException();
                        break;
                    case 12:
                        String strMo32090lCixm = mo32090lCixm();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo32090lCixm);
                        break;
                    case 13:
                        String string = parcel.readString();
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32091tfZsNJ(string);
                        parcel2.writeNoException();
                        break;
                    case 14:
                        com.google.android.gms.ads.internal.client.zzby zzbyVarM26650hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzbx.m26650hKqkFVOXoBRS(parcel.readStrongBinder());
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32104EcrQTnpuWeUzyhK(zzbyVarM26650hKqkFVOXoBRS);
                        parcel2.writeNoException();
                        break;
                    case 15:
                        Bundle bundleMo32089EcrQTnpuWeU = mo32089EcrQTnpuWeU();
                        parcel2.writeNoException();
                        zzbeg.m30907RSAaYb(parcel2, bundleMo32089EcrQTnpuWeU);
                        break;
                    case 16:
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                            zzcbqVar = iInterfaceQueryLocalInterface2 instanceof zzcbq ? (zzcbq) iInterfaceQueryLocalInterface2 : new zzcbq(strongBinder2);
                        }
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32086x2c73e2ee(zzcbqVar);
                        parcel2.writeNoException();
                        break;
                    case 17:
                        parcel.readString();
                        zzbeg.m30909puWeUzyhK(parcel);
                        parcel2.writeNoException();
                        break;
                    case 18:
                        IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32097qkFVOXoBRSAaY(iObjectWrapperM28857AaYbLdH4);
                        parcel2.writeNoException();
                        break;
                    case 19:
                        String string2 = parcel.readString();
                        zzbeg.m30909puWeUzyhK(parcel);
                        mo32093HgwGPDjtf(string2);
                        parcel2.writeNoException();
                        break;
                    case 20:
                        boolean zMo32092RSAaYbLdHgwGP = mo32092RSAaYbLdHgwGP();
                        parcel2.writeNoException();
                        ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                        parcel2.writeInt(zMo32092RSAaYbLdHgwGP ? 1 : 0);
                        break;
                    case 21:
                        com.google.android.gms.ads.internal.client.zzdx zzdxVarMo32100zyhKqkFVOX = mo32100zyhKqkFVOX();
                        parcel2.writeNoException();
                        zzbeg.m30913oBRSAaY(parcel2, zzdxVarMo32100zyhKqkFVOX);
                        break;
                    default:
                        return false;
                }
            } else {
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo32096xf6a01a9e(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
            }
        } else {
            zzc();
            parcel2.writeNoException();
        }
        return true;
    }
}
