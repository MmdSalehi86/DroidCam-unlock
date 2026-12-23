package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbok implements zzbpq {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcku zzckuVar = (zzcku) obj;
        WindowManager windowManager = (WindowManager) zzckuVar.getContext().getSystemService("window");
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        DisplayMetrics displayMetricsM27274Cixm = com.google.android.gms.ads.internal.util.zzs.m27274Cixm(windowManager);
        int i = displayMetricsM27274Cixm.widthPixels;
        int i2 = displayMetricsM27274Cixm.heightPixels;
        int[] iArr = new int[2];
        HashMap map2 = new HashMap();
        ((View) zzckuVar).getLocationInWindow(iArr);
        map2.put("xInPixels", Integer.valueOf(iArr[0]));
        map2.put("yInPixels", Integer.valueOf(iArr[1]));
        map2.put("windowWidthInPixels", Integer.valueOf(i));
        map2.put("windowHeightInPixels", Integer.valueOf(i2));
        zzckuVar.mo31706XoBRSAaYbLdH("locationReady", map2);
        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("GET LOCATION COMPILED");
    }
}
