package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzas extends zzap implements zzau {
    public zzas(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.zzau
    /* JADX INFO: renamed from: ᘐCᇃµキñⅰå㢃iⰜx㣇m㔷Ë㴶ë㘚ᢝ㢰㞗Პ㡉ᒉᚃᲥḣ㰄㼀㢽㾻ᔒ㑮㶃㨆ᑘᗡვ㿤, reason: contains not printable characters */
    public final void mo43932Cixm(String str, String str2, zzaw zzawVar) {
        Parcel parcelM43928Cixm = m43928Cixm();
        parcelM43928Cixm.writeString(str);
        parcelM43928Cixm.writeString(str2);
        int i = zzar.f46926zyhKqkFVOX;
        parcelM43928Cixm.writeStrongBinder(zzawVar);
        m43927DjtfZsNJ(1, parcelM43928Cixm);
    }
}
