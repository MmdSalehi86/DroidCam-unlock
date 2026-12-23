package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbus implements zzbqg {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcfw f30947zyhKqkFVOX;

    public zzbus(zzbuu zzbuuVar, zzcfw zzcfwVar) {
        Objects.requireNonNull(zzbuuVar);
        this.f30947zyhKqkFVOX = zzcfwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqg
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo31668sNJMlCixm(JSONObject jSONObject) {
        try {
            this.f30947zyhKqkFVOX.m32324EcrQTnpuWeUzy(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            this.f30947zyhKqkFVOX.m32325ixm(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqg
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo31669xm(String str) {
        try {
            if (str == null) {
                this.f30947zyhKqkFVOX.m32325ixm(new zzbtx());
            } else {
                this.f30947zyhKqkFVOX.m32325ixm(new zzbtx(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
