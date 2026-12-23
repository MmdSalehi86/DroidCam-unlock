package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaj extends zzb implements zzak {
    public zzaj() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final boolean mo42156Cixm(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            mo42159YbLdHgwGPDjtfZsNJ(parcel.readInt(), parcel.createStringArray());
        } else if (i == 2) {
            mo42160hKqkFVOXo(parcel.readInt(), parcel.createStringArray());
        } else {
            if (i != 3) {
                return false;
            }
            mo42158zyhKqkFVOXoB(parcel.readInt(), (PendingIntent) zzc.m42248EcrQTnpuWeUzy(parcel, PendingIntent.CREATOR));
        }
        return true;
    }
}
