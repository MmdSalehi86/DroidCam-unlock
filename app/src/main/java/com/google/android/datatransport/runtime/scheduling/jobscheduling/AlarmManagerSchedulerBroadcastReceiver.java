package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.dev47apps.obsdroidcam.AbstractC0585en;
import com.dev47apps.obsdroidcam.AbstractC0933md;
import com.dev47apps.obsdroidcam.C0853kn;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m26349zyhKqkFVOX() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        C0853kn.m20659jtfZsNJMlC(context);
        AbstractC0585en.zyhKqkFVOX zyhkqkfvoxMo20258RSAaYb = AbstractC0585en.m20251zyhKqkFVOX().mo20257EcrQTnpuWeUzy(queryParameter).mo20258RSAaYb(AbstractC0933md.m20784EcrQTnpuWeUzy(iIntValue));
        if (queryParameter2 != null) {
            zyhkqkfvoxMo20258RSAaYb.mo20259ixm(Base64.decode(queryParameter2, 0));
        }
        C0853kn.m20658ixm().m20662oBRSAaY().m20739qkFVOXoB(zyhkqkfvoxMo20258RSAaYb.mo20260zyhKqkFVOX(), i, new Runnable() { // from class: com.dev47apps.obsdroidcam.ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m26349zyhKqkFVOX();
            }
        });
    }
}
