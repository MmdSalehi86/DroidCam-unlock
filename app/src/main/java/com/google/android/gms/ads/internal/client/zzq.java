package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzq f24189zyhKqkFVOX = new zzq();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzm m26886zyhKqkFVOX(Context context, zzeh zzehVar) {
        String strM26998zyhKqkFVO;
        String strM26777zyhKqkFVOX = zzehVar.m26777zyhKqkFVOX();
        Set setM26775ixm = zzehVar.m26775ixm();
        List listUnmodifiableList = !setM26775ixm.isEmpty() ? Collections.unmodifiableList(new ArrayList(setM26775ixm)) : null;
        boolean zM26781qkFVOXoBRSAaY = zzehVar.m26781qkFVOXoBRSAaY(context);
        Bundle bundleM26769RSAaYb = zzehVar.m26769RSAaYb(AdMobAdapter.class);
        String strM26783oBRSAaY = zzehVar.m26783oBRSAaY();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzay.m26560zyhKqkFVOX();
            strM26998zyhKqkFVO = com.google.android.gms.ads.internal.util.client.zzf.m26998zyhKqkFVO(Thread.currentThread().getStackTrace(), packageName);
        } else {
            strM26998zyhKqkFVO = null;
        }
        boolean zM26768DjtfZs = zzehVar.m26768DjtfZs();
        RequestConfiguration requestConfigurationM26820fZsNJMl = zzeu.m26817jtfZsNJMlC().m26820fZsNJMl();
        return new zzm(8, -1L, bundleM26769RSAaYb, -1, listUnmodifiableList, zM26781qkFVOXoBRSAaY, Math.max(zzehVar.m26772lCixm(), requestConfigurationM26820fZsNJMl.m26428ixm()), false, strM26783oBRSAaY, null, null, strM26777zyhKqkFVOX, zzehVar.m26776puWeUzyhK(), zzehVar.m26770fZsNJMl(), Collections.unmodifiableList(new ArrayList(zzehVar.m26778YbLdHgwGPDjtfZsN())), zzehVar.m26780jtfZsNJMlC(), strM26998zyhKqkFVO, zM26768DjtfZs, null, requestConfigurationM26820fZsNJMl.m26427RSAaYb(), (String) Collections.max(Arrays.asList(null, requestConfigurationM26820fZsNJMl.m26429zyhKqkFVOX()), new Comparator() { // from class: com.google.android.gms.ads.internal.client.zzp
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                List list = RequestConfiguration.f23889jtfZsNJMlC;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            }
        }), zzehVar.m26767EcrQTnpuWeUzy(), zzehVar.m26779zyhKq(), zzehVar.m26774qkFVOXoB(), requestConfigurationM26820fZsNJMl.m26426EcrQTnpuWeUzy().m26432RSAaYb(), zzehVar.m26771EcrQTnpuWeU(), zzehVar.m26782zyhKqkFVOX());
    }
}
