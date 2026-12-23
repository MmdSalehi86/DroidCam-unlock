package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbof implements zzbpq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbog f30707zyhKqkFVOX;

    public zzbof(zzbog zzbogVar) {
        this.f30707zyhKqkFVOX = zzbogVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        if (this.f30707zyhKqkFVOX == null) {
            return;
        }
        String str = (String) map.get("name");
        if (str == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Ad metadata with no name parameter.");
            str = "";
        }
        Bundle bundleM27146DjtfZs = null;
        if (map.containsKey("info")) {
            try {
                bundleM27146DjtfZs = com.google.android.gms.ads.internal.util.zzbp.m27146DjtfZs(new JSONObject((String) map.get("info")));
            } catch (JSONException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to convert ad metadata to JSON.", e);
            }
        }
        if (bundleM27146DjtfZs != null) {
            this.f30707zyhKqkFVOX.mo31637qkFVOXoB(str, bundleM27146DjtfZs);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(FVRkcAUBdBL.jsiHQtdldEvrp);
        }
    }
}
