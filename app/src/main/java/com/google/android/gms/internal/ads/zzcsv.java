package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcsv implements zzcrt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CookieManager f34729zyhKqkFVOX;

    public zzcsv(Context context) {
        this.f34729zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27329zyhKqkFVOX(context);
    }

    @Override // com.google.android.gms.internal.ads.zzcrt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33163zyhKqkFVOX(Map map) {
        CookieManager cookieManager = this.f34729zyhKqkFVOX;
        if (cookieManager == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cookieManager.setCookie((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30137vIEcr), str);
            return;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30137vIEcr);
        String cookie = cookieManager.getCookie(str2);
        if (cookie != null) {
            List listM37404oBRSAaY = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy(';')).m37404oBRSAaY(cookie);
            for (int i = 0; i < listM37404oBRSAaY.size(); i++) {
                Iterator it = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy('=')).m37401RSAaYb((String) listM37404oBRSAaY.get(i)).iterator();
                it.getClass();
                if (!it.hasNext()) {
                    StringBuilder sb = new StringBuilder(String.valueOf(0).length() + 70);
                    sb.append("position (0) must be less than the number of elements that remained (");
                    sb.append(0);
                    sb.append(")");
                    throw new IndexOutOfBoundsException(sb.toString());
                }
                cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29796npuWeUzy))));
            }
        }
    }
}
