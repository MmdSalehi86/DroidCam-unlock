package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwx extends zzfwt {
    public zzfwx(zzfwm zzfwmVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfwmVar, hashSet, jSONObject, j);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.f40167RSAaYb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfwu, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        m36480ixm(str);
        super.onPostExecute(str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36480ixm(String str) {
        zzfvi zzfviVarM36355zyhKqkFVOX = zzfvi.m36355zyhKqkFVOX();
        if (zzfviVarM36355zyhKqkFVOX != null) {
            for (zzfuo zzfuoVar : zzfviVarM36355zyhKqkFVOX.m36361oBRSAaY()) {
                if (this.f40168ixm.contains(zzfuoVar.m36324puWeUzyhK())) {
                    zzfuoVar.m36327qkFVOXoBRSAaY().m36411lCixm(str, this.f40169oBRSAaY);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfwu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void onPostExecute(String str) {
        m36480ixm(str);
        super.onPostExecute(str);
    }
}
