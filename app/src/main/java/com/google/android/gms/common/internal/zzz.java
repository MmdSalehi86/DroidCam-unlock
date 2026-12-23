package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzz extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
    public zzz() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo28466Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.gms.internal.common.zzc.m41461EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.zzc.m41465jtfZsNJMlC(parcel);
            mo28467GPDjtfZsNJMl(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) com.google.android.gms.internal.common.zzc.m41461EcrQTnpuWeUzy(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.zzc.m41465jtfZsNJMlC(parcel);
            mo28469YbLdHgwGPDjtfZsNJM(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) com.google.android.gms.internal.common.zzc.m41461EcrQTnpuWeUzy(parcel, zzj.CREATOR);
            com.google.android.gms.internal.common.zzc.m41465jtfZsNJMlC(parcel);
            mo28468LdHgwGPDjtfZsNJ(i5, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
