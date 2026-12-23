package com.google.android.gms.internal.location;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzah extends zzb implements zzai {
    public zzah() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean mo42156Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            mo42157YbLdHgwGPDjtf((zzaa) zzc.m42248EcrQTnpuWeUzy(parcel, zzaa.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            zzc();
        }
        return true;
    }
}
