package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfek implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f38957zyhKqkFVOX;

    public zzfek(List list) {
        this.f38957zyhKqkFVOX = list;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        try {
            ((JSONObject) obj).put("eid", TextUtils.join(",", this.f38957zyhKqkFVOX));
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed putting experiment ids.");
        }
    }
}
