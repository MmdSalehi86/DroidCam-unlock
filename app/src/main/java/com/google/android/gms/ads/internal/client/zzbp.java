package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzblt;
import com.google.android.gms.internal.ads.zzbmy;
import com.google.android.gms.internal.ads.zzbmz;
import com.google.android.gms.internal.ads.zzbnb;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbne;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbnh;
import com.google.android.gms.internal.ads.zzbni;
import com.google.android.gms.internal.ads.zzbnl;
import com.google.android.gms.internal.ads.zzbnm;
import com.google.android.gms.internal.ads.zzbno;
import com.google.android.gms.internal.ads.zzbnp;
import com.google.android.gms.internal.ads.zzbsb;
import com.google.android.gms.internal.ads.zzbsj;
import com.google.android.gms.internal.ads.zzbsk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbp extends zzbef implements zzbq {
    public zzbp() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzbh zzbfVar = null;
        zzcp zzcpVar = null;
        switch (i) {
            case 1:
                zzbn zzbnVarMo26594ixm = mo26594ixm();
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbnVarMo26594ixm);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbfVar = iInterfaceQueryLocalInterface instanceof zzbh ? (zzbh) iInterfaceQueryLocalInterface : new zzbf(strongBinder);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26592bLdHgwGPDjtfZsNJM(zzbfVar);
                parcel2.writeNoException();
                return true;
            case 3:
                zzbmz zzbmzVarM31578hKqkFVOXoBRS = zzbmy.m31578hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26600vIEcr(zzbmzVarM31578hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 4:
                zzbnc zzbncVarM31582hKqkFVOXoBRS = zzbnb.m31582hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26599ixm(zzbncVarM31582hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                zzbni zzbniVarM31586hKqkFVOXoBRS = zzbnh.m31586hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbnf zzbnfVarM31584hKqkFVOXoBRS = zzbne.m31584hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26595MlCixm(string, zzbniVarM31586hKqkFVOXoBRS, zzbnfVarM31584hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 6:
                zzblt zzbltVar = (zzblt) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzblt.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26591qkFVOX(zzbltVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcpVar = iInterfaceQueryLocalInterface2 instanceof zzcp ? (zzcp) iInterfaceQueryLocalInterface2 : new zzcp(strongBinder2);
                }
                zzbeg.m30909puWeUzyhK(parcel);
                mo26603qkFVOXoBRSA(zzcpVar);
                parcel2.writeNoException();
                return true;
            case 8:
                zzbnm zzbnmVarM31589hKqkFVOXoBRS = zzbnl.m31589hKqkFVOXoBRS(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26601m(zzbnmVarM31589hKqkFVOXoBRS, zzrVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) zzbeg.m30906EcrQTnpuWeUzy(parcel, PublisherAdViewOptions.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26602PDjtfZ(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbnp zzbnpVarM31591hKqkFVOXoBRS = zzbno.m31591hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26593x1804d471(zzbnpVarM31591hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbsb zzbsbVar = (zzbsb) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzbsb.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26596dHgwGPDjtfZsNJ(zzbsbVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbsk zzbskVarM31704hKqkFVOXoBRS = zzbsj.m31704hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                mo26597uWeUzyhKqkFVOX(zzbskVarM31704hKqkFVOXoBRS);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) zzbeg.m30906EcrQTnpuWeUzy(parcel, AdManagerAdViewOptions.CREATOR);
                zzbeg.m30909puWeUzyhK(parcel);
                mo26598GPDjtfZsNJ(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
