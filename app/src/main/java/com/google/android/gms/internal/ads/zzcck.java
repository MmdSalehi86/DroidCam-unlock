package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcck extends zzbef implements zzccl {
    public zzcck() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzccf zzccdVar;
        switch (i) {
            case 1:
                mo32137ixm();
                break;
            case 2:
                mo32134RSAaYb();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzccdVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    zzccdVar = iInterfaceQueryLocalInterface instanceof zzccf ? (zzccf) iInterfaceQueryLocalInterface : new zzccd(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo32136YbLdHgwGPDjtfZs(zzccdVar);
                break;
            case 4:
                int i3 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo32138YbLdHgw(i3);
                break;
            case 5:
                com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzbeg.m30906EcrQTnpuWeUzy(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo32140EcrQTnpuWeUzyh(zzeVar);
                break;
            case 6:
                mo32139puWeUzyhK();
                break;
            case 7:
                mo32135fZsNJMl();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
