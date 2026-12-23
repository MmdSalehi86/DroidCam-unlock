package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdr extends zzbee implements zzdt {
    public zzdr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // com.google.android.gms.ads.internal.client.zzdt
    /* JADX INFO: renamed from: 㟅LኜdᗐHᰄìῪg㖆w㜨áដG㷰PᗋD㣛jῌÇ㸮tℽâ㸯ÛḑfᎊÁịàᛖZ㙱è㗁Ùᜬs㩿NₑJ㤲À㖉ð㜮Mᳳéᥰúネlኔþ, reason: contains not printable characters */
    public final void mo26708LdHgwGPDjtfZsNJMl(String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper2);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
