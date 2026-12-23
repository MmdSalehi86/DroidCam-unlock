package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwy extends zzfwt {
    public zzfwy(zzfwm zzfwmVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfwmVar, hashSet, jSONObject, j);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        zzfwm zzfwmVar = this.f40170EcrQTnpuWeUzy;
        JSONObject jSONObject = this.f40167RSAaYb;
        if (zzfwe.m36431qkFVOXoBRSAaY(jSONObject, zzfwmVar.m36458RSAaYb())) {
            return null;
        }
        zzfwmVar.m36461oBRSAaY(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfwu, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        onPostExecute((String) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfwu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void onPostExecute(String str) {
        zzfvi zzfviVarM36355zyhKqkFVOX;
        if (!TextUtils.isEmpty(str) && (zzfviVarM36355zyhKqkFVOX = zzfvi.m36355zyhKqkFVOX()) != null) {
            for (zzfuo zzfuoVar : zzfviVarM36355zyhKqkFVOX.m36361oBRSAaY()) {
                if (this.f40168ixm.contains(zzfuoVar.m36324puWeUzyhK())) {
                    zzfuoVar.m36327qkFVOXoBRSAaY().m36415puWeUzyhK(str, this.f40169oBRSAaY);
                }
            }
        }
        super.onPostExecute(str);
    }
}
