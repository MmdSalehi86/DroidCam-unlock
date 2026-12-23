package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdz extends zzbef implements zzea {
    public zzdz() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static zzea m26722hKqkFVOXoBRS(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof zzea ? (zzea) iInterfaceQueryLocalInterface : new zzdy(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzed zzebVar;
        switch (i) {
            case 1:
                mo26727ixm();
                parcel2.writeNoException();
                return true;
            case 2:
                mo26726RSAaYb();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcel);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26732oBRSAaYbLdHgwGPD(zM30910zyhKqkFVOX);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zMo26730jtfZsNJMlC = mo26730jtfZsNJMlC();
                parcel2.writeNoException();
                ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26730jtfZsNJMlC ? 1 : 0);
                return true;
            case 5:
                int iMo26728YbLdHgwGPDjtfZsN = mo26728YbLdHgwGPDjtfZsN();
                parcel2.writeNoException();
                parcel2.writeInt(iMo26728YbLdHgwGPDjtfZsN);
                return true;
            case 6:
                float fMo26720puWeUzyhK = mo26720puWeUzyhK();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo26720puWeUzyhK);
                return true;
            case 7:
                float fMo26717fZsNJMl = mo26717fZsNJMl();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo26717fZsNJMl);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzebVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    zzebVar = iInterfaceQueryLocalInterface instanceof zzed ? (zzed) iInterfaceQueryLocalInterface : new zzeb(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26721WeUzyhKqkFVOX(zzebVar);
                parcel2.writeNoException();
                return true;
            case 9:
                float fMo26719qkFVOXoB = mo26719qkFVOXoB();
                parcel2.writeNoException();
                parcel2.writeFloat(fMo26719qkFVOXoB);
                return true;
            case 10:
                boolean zMo26729zyhKq = mo26729zyhKq();
                parcel2.writeNoException();
                ClassLoader classLoader2 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26729zyhKq ? 1 : 0);
                return true;
            case 11:
                zzed zzedVarMo26718EcrQTnpuWeU = mo26718EcrQTnpuWeU();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzedVarMo26718EcrQTnpuWeU);
                return true;
            case 12:
                boolean zMo26731OXoBRSAaYbL = mo26731OXoBRSAaYbL();
                parcel2.writeNoException();
                ClassLoader classLoader3 = zzbeg.f29162zyhKqkFVOX;
                parcel2.writeInt(zMo26731OXoBRSAaYbL ? 1 : 0);
                return true;
            case 13:
                mo26725DjtfZs();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
