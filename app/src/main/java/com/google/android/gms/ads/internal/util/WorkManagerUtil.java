package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class WorkManagerUtil extends zzbn {
    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    private static void m26989hKqkFVOXoBRS(Context context) {
        try {
            WorkManager.m15697oBRSAaY(context.getApplicationContext(), new Configuration.Builder().m15618zyhKqkFVOX());
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zze(IObjectWrapper iObjectWrapper, String str, String str2) {
        return zzg(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final void zzf(IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        m26989hKqkFVOXoBRS(context);
        try {
            WorkManager workManagerM15696RSAaYb = WorkManager.m15696RSAaYb(context);
            workManagerM15696RSAaYb.mo15700zyhKqkFVOX("offline_ping_sender_work");
            workManagerM15696RSAaYb.m15698EcrQTnpuWeUzy((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(OfflinePingSender.class).m15712oBRSAaY(new Constraints.Builder().m15637EcrQTnpuWeUzy(NetworkType.CONNECTED).m15638zyhKqkFVOX())).m15710zyhKqkFVOX("offline_ping_sender_work")).m15709EcrQTnpuWeUzy());
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to instantiate WorkManager.", e);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zzg(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) throws Throwable {
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        m26989hKqkFVOXoBRS(context);
        Constraints constraintsM15638zyhKqkFVOX = new Constraints.Builder().m15637EcrQTnpuWeUzy(NetworkType.CONNECTED).m15638zyhKqkFVOX();
        try {
            WorkManager.m15696RSAaYb(context).m15698EcrQTnpuWeUzy((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(OfflineNotificationPoster.class).m15712oBRSAaY(constraintsM15638zyhKqkFVOX)).m15711jtfZsNJMlC(new Data.Builder().m15659oBRSAaY("uri", zzaVar.f24225hKqkFVOX).m15659oBRSAaY("gws_query_id", zzaVar.f24224EcrQTnpuWeUz).m15659oBRSAaY("image_url", zzaVar.f24223VOXoBRSAa).m15658zyhKqkFVOX())).m15710zyhKqkFVOX("offline_notification_work")).m15709EcrQTnpuWeUzy());
            return true;
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to instantiate WorkManager.", e);
            return false;
        }
    }
}
