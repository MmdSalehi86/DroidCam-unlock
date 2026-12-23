package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfen implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Bundle f38960zyhKqkFVOX;

    public zzfen(Bundle bundle) {
        this.f38960zyhKqkFVOX = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Bundle bundle = this.f38960zyhKqkFVOX;
        if (bundle != null) {
            try {
                com.google.android.gms.ads.internal.util.zzbp.m27153puWeUzyhK(com.google.android.gms.ads.internal.util.zzbp.m27153puWeUzyhK(jSONObject, "device"), "play_store").put("parental_controls", com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27024hKqkFVOX(bundle));
            } catch (JSONException unused) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed putting parental controls bundle.");
            }
        }
    }
}
