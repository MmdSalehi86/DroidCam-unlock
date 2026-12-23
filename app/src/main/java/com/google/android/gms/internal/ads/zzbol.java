package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbol implements zzbpq {
    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        JSONObject jSONObjectZzc;
        zzcku zzckuVar = (zzcku) obj;
        zzblr zzblrVarMo32683Cixm = zzckuVar.mo32683Cixm();
        if (zzblrVarMo32683Cixm == null || (jSONObjectZzc = zzblrVarMo32683Cixm.zzc()) == null) {
            zzckuVar.mo31707zyhKqkFVOX("nativeAdViewSignalsReady", new JSONObject());
        } else {
            zzckuVar.mo31707zyhKqkFVOX("nativeAdViewSignalsReady", jSONObjectZzc);
        }
    }
}
