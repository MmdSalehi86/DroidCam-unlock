package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfz extends com.google.android.gms.internal.measurement.zzbm implements zzga {
    public zzfz() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbm
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo42316Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        zzgg zzgeVar = null;
        zzgd zzgbVar = null;
        switch (i) {
            case 1:
                zzbg zzbgVar = (zzbg) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzbg.CREATOR);
                zzr zzrVar = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44851bLdHgwGPDjtfZsNJ(zzbgVar, zzrVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzpk zzpkVar = (zzpk) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzpk.CREATOR);
                zzr zzrVar2 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44858zyhKqkFVOXoB(zzpkVar, zzrVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                zzr zzrVar3 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44860x9615f975(zzrVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbg zzbgVar2 = (zzbg) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzbg.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44870YbLdHgwGPDjtf(zzbgVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzr zzrVar4 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44859bLdHgwGPDjtf(zzrVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzr zzrVar5 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                boolean zM42320zyhKqkFVOX = com.google.android.gms.internal.measurement.zzbn.m42320zyhKqkFVOX(parcel);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44856AaYbLdHgwGPDjtfZs = mo44856AaYbLdHgwGPDjtfZs(zzrVar5, zM42320zyhKqkFVOX);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44856AaYbLdHgwGPDjtfZs);
                return true;
            case 9:
                zzbg zzbgVar3 = (zzbg) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzbg.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                byte[] bArrMo44848aYbLdHgwGPDjt = mo44848aYbLdHgwGPDjt(zzbgVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo44848aYbLdHgwGPDjt);
                return true;
            case 10:
                long j = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44843oBRSAaYb(j, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzr zzrVar6 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                String strMo44849x8c2bc7ca = mo44849x8c2bc7ca(zzrVar6);
                parcel2.writeNoException();
                parcel2.writeString(strMo44849x8c2bc7ca);
                return true;
            case 12:
                zzah zzahVar = (zzah) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzah.CREATOR);
                zzr zzrVar7 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44847npuWeUzy(zzahVar, zzrVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzah zzahVar2 = (zzah) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzah.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44872EcrQTnpuWeUzy(zzahVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM42320zyhKqkFVOX2 = com.google.android.gms.internal.measurement.zzbn.m42320zyhKqkFVOX(parcel);
                zzr zzrVar8 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44841vIEcrQTnpu = mo44841vIEcrQTnpu(string7, string8, zM42320zyhKqkFVOX2, zzrVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44841vIEcrQTnpu);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zM42320zyhKqkFVOX3 = com.google.android.gms.internal.measurement.zzbn.m42320zyhKqkFVOX(parcel);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44852xb182ba07 = mo44852xb182ba07(string9, string10, string11, zM42320zyhKqkFVOX3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44852xb182ba07);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzr zzrVar9 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44861hKqkFVOX = mo44861hKqkFVOX(string12, string13, zzrVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44861hKqkFVOX);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44842YbLdHgwGPDjt = mo44842YbLdHgwGPDjt(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44842YbLdHgwGPDjt);
                return true;
            case 18:
                zzr zzrVar10 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44862Cixm(zzrVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                zzr zzrVar11 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44853sNJMlCixm(bundle, zzrVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzr zzrVar12 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44845puWeUz(zzrVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzr zzrVar13 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                zzao zzaoVarMo44855sNJMlCixm = mo44855sNJMlCixm(zzrVar13);
                parcel2.writeNoException();
                if (zzaoVarMo44855sNJMlCixm == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    zzaoVarMo44855sNJMlCixm.writeToParcel(parcel2, 1);
                }
                return true;
            case 24:
                zzr zzrVar14 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                List listMo44871HgwGPDjtfZsNJMl = mo44871HgwGPDjtfZsNJMl(zzrVar14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo44871HgwGPDjtfZsNJMl);
                return true;
            case 25:
                zzr zzrVar15 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44846ZsNJMlCixm(zzrVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                zzr zzrVar16 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44850ixm(zzrVar16);
                parcel2.writeNoException();
                return true;
            case 27:
                zzr zzrVar17 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44857AaYbLdHg(zzrVar17);
                parcel2.writeNoException();
                return true;
            case 29:
                zzr zzrVar18 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                zzon zzonVar = (zzon) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzon.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    zzgeVar = iInterfaceQueryLocalInterface instanceof zzgg ? (zzgg) iInterfaceQueryLocalInterface : new zzge(strongBinder);
                }
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44863zyhKqkFVOXo(zzrVar18, zzonVar, zzgeVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzr zzrVar19 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                zzaf zzafVar = (zzaf) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzaf.CREATOR);
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44844wGPDjtfZ(zzrVar19, zzafVar);
                parcel2.writeNoException();
                return true;
            case 31:
                zzr zzrVar20 = (zzr) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, zzr.CREATOR);
                Bundle bundle3 = (Bundle) com.google.android.gms.internal.measurement.zzbn.m42317EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    zzgbVar = iInterfaceQueryLocalInterface2 instanceof zzgd ? (zzgd) iInterfaceQueryLocalInterface2 : new zzgb(strongBinder2);
                }
                com.google.android.gms.internal.measurement.zzbn.m42321jtfZsNJMlC(parcel);
                mo44854qkFVOX(zzrVar20, bundle3, zzgbVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
