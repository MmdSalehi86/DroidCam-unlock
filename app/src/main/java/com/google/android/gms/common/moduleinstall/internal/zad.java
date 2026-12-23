package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final boolean mo28058DjtfZsNJ(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            Status status = (Status) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, ModuleAvailabilityResponse.CREATOR);
            com.google.android.gms.internal.base.zac.m41422EcrQTnpuWeUzy(parcel);
            mo28671vIEcrQ(status, moduleAvailabilityResponse);
        } else if (i == 2) {
            Status status2 = (Status) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, ModuleInstallResponse.CREATOR);
            com.google.android.gms.internal.base.zac.m41422EcrQTnpuWeUzy(parcel);
            mo28670RSAaYbLdHgwGPD(status2, moduleInstallResponse);
        } else if (i == 3) {
            Status status3 = (Status) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, ModuleInstallIntentResponse.CREATOR);
            com.google.android.gms.internal.base.zac.m41422EcrQTnpuWeUzy(parcel);
            mo28673xfc7664fc(status3, moduleInstallIntentResponse);
        } else {
            if (i != 4) {
                return false;
            }
            Status status4 = (Status) com.google.android.gms.internal.base.zac.m41425zyhKqkFVOX(parcel, Status.CREATOR);
            com.google.android.gms.internal.base.zac.m41422EcrQTnpuWeUzy(parcel);
            mo28672Cixm(status4);
        }
        return true;
    }
}
