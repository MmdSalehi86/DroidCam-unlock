package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.MobileAds;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.inmobi.compliance.InMobiPrivacyCompliance;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class InMobiExtrasBuilder {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InMobiExtras m26196zyhKqkFVOX(Context context, Bundle bundle, String str) {
        HashMap map = new HashMap();
        if (bundle != null && bundle.keySet() != null) {
            for (String str2 : bundle.keySet()) {
                if (!str2.contains("IABUSPrivacy_String")) {
                    map.put(str2, bundle.getString(str2));
                }
            }
        }
        String string = context.getSharedPreferences(bSkeQy.flfback, 0).getString("IABUSPrivacy_String", null);
        if (string != null) {
            InMobiPrivacyCompliance.setUSPrivacyString(string);
        }
        map.put("tp", str);
        map.put("tp-ver", MobileAds.m26420EcrQTnpuWeUzy().toString());
        if (MobileAds.m26422zyhKqkFVOX().m26428ixm() == 1) {
            map.put("coppa", "1");
        } else {
            map.put("coppa", "0");
        }
        return new InMobiExtras(map, "");
    }
}
