package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbmi;
import com.google.android.gms.internal.ads.zzbmn;
import com.google.android.gms.internal.ads.zzbqp;
import com.google.android.gms.internal.ads.zzbqq;
import com.google.android.gms.internal.ads.zzbqt;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzbzb;
import com.google.android.gms.internal.ads.zzcbs;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzcem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcn extends zzbef implements zzco {
    public zzcn() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzbef
    /* JADX INFO: renamed from: ᄖöጔÒᵣäዸoᆒBኊí㹇üᜁÎᓸÔㅃý㾨RᤆSᆹA㣍Ñ㑽a㖲êΎã㯐æゴY㛵ÐጙbዾÓᣞLㅣd㢵H㹸ìᴻgⷄw */
    public final boolean mo26574oBRSAaYbLdHgw(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                String string = parcel.readString();
                zzbvc zzbvcVarM31774hKqkFVOXoBRS = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26522EcrQTn = mo26522EcrQTn(iObjectWrapperM28857AaYbLdH, zzrVar, string, zzbvcVarM31774hKqkFVOXoBRS, i3);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26522EcrQTn);
                return true;
            case 2:
                IObjectWrapper iObjectWrapperM28857AaYbLdH2 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                String string2 = parcel.readString();
                zzbvc zzbvcVarM31774hKqkFVOXoBRS2 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26521 = mo26521(iObjectWrapperM28857AaYbLdH2, zzrVar2, string2, zzbvcVarM31774hKqkFVOXoBRS2, i4);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26521);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperM28857AaYbLdH3 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                String string3 = parcel.readString();
                zzbvc zzbvcVarM31774hKqkFVOXoBRS3 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbq zzbqVarMo26520zyh = mo26520zyh(iObjectWrapperM28857AaYbLdH3, string3, zzbvcVarM31774hKqkFVOXoBRS3, i5);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbqVarMo26520zyh);
                return true;
            case 4:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 5:
                IObjectWrapper iObjectWrapperM28857AaYbLdH4 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH5 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzbmi zzbmiVarMo26524sNJMlCi = mo26524sNJMlCi(iObjectWrapperM28857AaYbLdH4, iObjectWrapperM28857AaYbLdH5);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmiVarMo26524sNJMlCi);
                return true;
            case 6:
                IObjectWrapper iObjectWrapperM28857AaYbLdH6 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS4 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcbs zzcbsVarMo26518fZsNJMlCix = mo26518fZsNJMlCix(iObjectWrapperM28857AaYbLdH6, zzbvcVarM31774hKqkFVOXoBRS4, i6);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcbsVarMo26518fZsNJMlCix);
                return true;
            case 7:
                IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, null);
                return true;
            case 8:
                IObjectWrapper iObjectWrapperM28857AaYbLdH7 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzbzb zzbzbVarMo26527x9b5a29ab = mo26527x9b5a29ab(iObjectWrapperM28857AaYbLdH7);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbzbVarMo26527x9b5a29ab);
                return true;
            case 9:
                IObjectWrapper iObjectWrapperM28857AaYbLdH8 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcy zzcyVarMo26515AaYbLdH = mo26515AaYbLdH(iObjectWrapperM28857AaYbLdH8, i7);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcyVarMo26515AaYbLdH);
                return true;
            case 10:
                IObjectWrapper iObjectWrapperM28857AaYbLdH9 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                String string4 = parcel.readString();
                int i8 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26525hKqkFVOXoB = mo26525hKqkFVOXoB(iObjectWrapperM28857AaYbLdH9, zzrVar3, string4, i8);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26525hKqkFVOXoB);
                return true;
            case 11:
                IObjectWrapper iObjectWrapperM28857AaYbLdH10 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH11 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperM28857AaYbLdH12 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzbmn zzbmnVarMo26519PDjtfZsNJMlCix = mo26519PDjtfZsNJMlCix(iObjectWrapperM28857AaYbLdH10, iObjectWrapperM28857AaYbLdH11, iObjectWrapperM28857AaYbLdH12);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbmnVarMo26519PDjtfZsNJMlCix);
                return true;
            case 12:
                IObjectWrapper iObjectWrapperM28857AaYbLdH13 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                String string5 = parcel.readString();
                zzbvc zzbvcVarM31774hKqkFVOXoBRS5 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i9 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcci zzcciVarMo26514oBRSAa = mo26514oBRSAa(iObjectWrapperM28857AaYbLdH13, string5, zzbvcVarM31774hKqkFVOXoBRS5, i9);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcciVarMo26514oBRSAa);
                return true;
            case 13:
                IObjectWrapper iObjectWrapperM28857AaYbLdH14 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) zzbeg.m30906EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                String string6 = parcel.readString();
                zzbvc zzbvcVarM31774hKqkFVOXoBRS6 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbu zzbuVarMo26523hKqkFVOXoB = mo26523hKqkFVOXoB(iObjectWrapperM28857AaYbLdH14, zzrVar4, string6, zzbvcVarM31774hKqkFVOXoBRS6, i10);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbuVarMo26523hKqkFVOXoB);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperM28857AaYbLdH15 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS7 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzcem zzcemVarMo26516EcrQTnpuWeU = mo26516EcrQTnpuWeU(iObjectWrapperM28857AaYbLdH15, zzbvcVarM31774hKqkFVOXoBRS7, i11);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzcemVarMo26516EcrQTnpuWeU);
                return true;
            case 15:
                IObjectWrapper iObjectWrapperM28857AaYbLdH16 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS8 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzbyu zzbyuVarMo26528ixm = mo26528ixm(iObjectWrapperM28857AaYbLdH16, zzbvcVarM31774hKqkFVOXoBRS8, i12);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbyuVarMo26528ixm);
                return true;
            case 16:
                IObjectWrapper iObjectWrapperM28857AaYbLdH17 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS9 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzbqq zzbqqVarM31676hKqkFVOXoBRS = zzbqp.m31676hKqkFVOXoBRS(parcel.readStrongBinder());
                zzbeg.m30909puWeUzyhK(parcel);
                zzbqt zzbqtVarMo26513yhK = mo26513yhK(iObjectWrapperM28857AaYbLdH17, zzbvcVarM31774hKqkFVOXoBRS9, i13, zzbqqVarM31676hKqkFVOXoBRS);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzbqtVarMo26513yhK);
                return true;
            case 17:
                IObjectWrapper iObjectWrapperM28857AaYbLdH18 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS10 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzdt zzdtVarMo26517NJMlC = mo26517NJMlC(iObjectWrapperM28857AaYbLdH18, zzbvcVarM31774hKqkFVOXoBRS10, i14);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzdtVarMo26517NJMlC);
                return true;
            case 18:
                IObjectWrapper iObjectWrapperM28857AaYbLdH19 = IObjectWrapper.Stub.m28857AaYbLdH(parcel.readStrongBinder());
                zzbvc zzbvcVarM31774hKqkFVOXoBRS11 = zzbvb.m31774hKqkFVOXoBRS(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                zzbeg.m30909puWeUzyhK(parcel);
                zzch zzchVarMo26526 = mo26526(iObjectWrapperM28857AaYbLdH19, zzbvcVarM31774hKqkFVOXoBRS11, i15);
                parcel2.writeNoException();
                zzbeg.m30913oBRSAaY(parcel2, zzchVarMo26526);
                return true;
            default:
                return false;
        }
    }
}
