package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzffe implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f38987zyhKqkFVOX;

    public zzffe(Map map) {
        this.f38987zyhKqkFVOX = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        try {
            ((JSONObject) obj).put("video_decoders", com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27017sNJMlCixm(this.f38987zyhKqkFVOX));
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Could not encode video decoder properties: ".concat(String.valueOf(e.getMessage())));
        }
    }
}
