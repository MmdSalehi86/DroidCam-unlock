package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbgj;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzcci;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcg extends zzbef implements zzch {
    public zzcg() {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzcb zzbzVar = null;
        zzce zzccVar = null;
        switch (i) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzfp.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    zzbzVar = iInterfaceQueryLocalInterface instanceof zzcb ? (zzcb) iInterfaceQueryLocalInterface : new zzbz(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26658RSAaYbLdHg(arrayListCreateTypedArrayList, zzbzVar);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26665ixm = mo26665ixm(string);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26665ixm ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcci zzcciVarMo26659x30d4d93a = mo26659x30d4d93a(string2);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcciVarMo26659x30d4d93a);
                return true;
            case 4:
                String string3 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26672Cixm = mo26672Cixm(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26672Cixm ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbgj zzbgjVarMo26667YbLdHgwG = mo26667YbLdHgwG(string4);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbgjVarMo26667YbLdHgwG);
                return true;
            case 6:
                String string5 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26666qkFVOXoBRSAaY = mo26666qkFVOXoBRSAaY(string5);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26666qkFVOXoBRSAaY ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26669MlCixm = mo26669MlCixm(string6);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26669MlCixm);
                return true;
            case 8:
                zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                String string7 = parcel.readString();
                zzfp zzfpVar = (zzfp) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzfp.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
                    zzccVar = iInterfaceQueryLocalInterface2 instanceof zzce ? (zzce) iInterfaceQueryLocalInterface2 : new zzcc(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26660kFVOXoBRSAa = mo26660kFVOXoBRSAa(string7, zzfpVar, zzccVar);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26660kFVOXoBRSAa ? 1 : 0);
                return true;
            case 10:
                int i3 = parcel.readInt();
                String string8 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26670vIEcrQ = mo26670vIEcrQ(i3, string8);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26670vIEcrQ ? 1 : 0);
                return true;
            case 11:
                String string9 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26662kFVOXoB = mo26662kFVOXoB(string9);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26662kFVOXoB);
                return true;
            case 12:
                String string10 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbgj zzbgjVarMo26671oBRSAaYb = mo26671oBRSAaYb(string10);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbgjVarMo26671oBRSAaYb);
                return true;
            case 13:
                String string11 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcci zzcciVarMo26664HgwGPDjtf = mo26664HgwGPDjtf(string11);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcciVarMo26664HgwGPDjtf);
                return true;
            case 14:
                int i4 = parcel.readInt();
                String string12 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                zzfp zzfpVarMo26673hKqkFVOX = mo26673hKqkFVOX(i4, string12);
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, zzfpVarMo26673hKqkFVOX);
                return true;
            case 15:
                int i5 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                Bundle bundleMo26668zyhK = mo26668zyhK(i5);
                parcel2.writeNoException();
                zzbeg.m30907RSAaYb(parcel2, bundleMo26668zyhK);
                return true;
            case 16:
                int i6 = parcel.readInt();
                String string13 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                int iMo26663sNJMlC = mo26663sNJMlC(i6, string13);
                parcel2.writeNoException();
                parcel2.writeInt(iMo26663sNJMlC);
                return true;
            case 17:
                int i7 = parcel.readInt();
                String string14 = parcel.readString();
                zzbeg.m30909puWeUzyhK(parcel);
                boolean zMo26661bLdHgwGPDj = mo26661bLdHgwGPDj(i7, string14);
                parcel2.writeNoException();
                parcel2.writeInt(zMo26661bLdHgwGPDj ? 1 : 0);
                return true;
            case 18:
                int i8 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                mo26657bLdHgwGPDjtfZs(i8);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
