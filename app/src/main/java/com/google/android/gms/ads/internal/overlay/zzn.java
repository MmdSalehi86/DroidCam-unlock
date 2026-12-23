package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzdky;
import com.google.android.gms.internal.ads.zzdzl;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m26949zyhKqkFVOX(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z, zzdzl zzdzlVar) {
        if (adOverlayInfoParcel.f24243Cixm == 4 && adOverlayInfoParcel.f24233VOXoBRSAa == null) {
            com.google.android.gms.ads.internal.client.zza zzaVar = adOverlayInfoParcel.f24244EcrQTnpuWeUz;
            if (zzaVar != null) {
                zzaVar.mo26339zyhKq();
            }
            zzdky zzdkyVar = adOverlayInfoParcel.f24241YbLdHgwGPDjtfZsN;
            if (zzdkyVar != null) {
                zzdkyVar.mo32737lCixm();
            }
            Activity activityMo32494puWeUzyhK = adOverlayInfoParcel.f24234RSAaY.mo32494puWeUzyhK();
            zzc zzcVar = adOverlayInfoParcel.f24251hKqkFVOX;
            Context context2 = (zzcVar == null || !zzcVar.f24262EcrQTnpuWeU || activityMo32494puWeUzyhK == null) ? context : activityMo32494puWeUzyhK;
            com.google.android.gms.ads.internal.zzt.m27419oBRSAaY();
            zza.m26904EcrQTnpuWeUzy(context2, zzcVar, adOverlayInfoParcel.f24238ZsNJMlCixm, zzcVar != null ? zzcVar.f24266ZsNJMlCixm : null, zzdzlVar, adOverlayInfoParcel.f24229xb13f1487);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.f24237eUzyhK.f24337RSAaY);
        intent.putExtra("shouldCallOnOverlayOpened", z);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29891RSAaYbLdHgwGPDjt)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27314jtfZsNJMlC(context, intent, zzdzlVar, adOverlayInfoParcel.f24229xb13f1487);
        } else {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27315hKqkFVOX(context, intent);
        }
    }
}
