package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdoj implements zzbpq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f35829zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzdon zzdonVar = (zzdon) this.f35829zyhKqkFVOX.get();
        if (zzdonVar != null && "_ac".equals((String) map.get("eventName"))) {
            zzdonVar.m33905AaYbLdHgwGPDjtfZ().mo26339zyhKq();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30056eUzyhKqkFVOX)).booleanValue()) {
                zzdonVar.m33913hKqkFVOX().mo32737lCixm();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                zzdonVar.m33913hKqkFVOX().mo32788ixm();
            }
        }
    }
}
