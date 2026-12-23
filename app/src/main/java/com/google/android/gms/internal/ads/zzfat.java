package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfat implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f38705zyhKqkFVOX;

    public zzfat(Map map) {
        this.f38705zyhKqkFVOX = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        Map map = this.f38705zyhKqkFVOX;
        if (map.isEmpty()) {
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30196puWeUzy)).booleanValue()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : map.entrySet()) {
                ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
                if (!arrayDeque.isEmpty()) {
                    zzear zzearVar = (zzear) entry.getKey();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", zzearVar.mo34493zyhKqkFVOX());
                        jSONObject.put("event_type", zzearVar.mo34492EcrQTnpuWeUzy());
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it = arrayDeque.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put((Long) it.next());
                        }
                        jSONObject.put("timestamps", jSONArray2);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Failed putting the on-device storage record.", e);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                bundle.putString("on_device_storage_records", jSONArray.toString());
                return;
            }
            return;
        }
        Map map2 = this.f38705zyhKqkFVOX;
        zzhde zzhdeVarM37854zyhK = zzhdh.m37854zyhK();
        for (Map.Entry entry2 : map2.entrySet()) {
            ArrayDeque arrayDeque2 = (ArrayDeque) entry2.getValue();
            if (!arrayDeque2.isEmpty()) {
                zzear zzearVar2 = (zzear) entry2.getKey();
                int iM37839zyhKqkFVOX = zzhdb.m37839zyhKqkFVOX(zzearVar2.mo34492EcrQTnpuWeUzy());
                if (iM37839zyhKqkFVOX != 0) {
                    zzhdc zzhdcVarM37843SAaYbLdH = zzhdd.m37843SAaYbLdH();
                    zzhdcVarM37843SAaYbLdH.m37841Cixm(zzearVar2.mo34493zyhKqkFVOX());
                    zzhdcVarM37843SAaYbLdH.m37840XoBRSAaYbLdHgw(iM37839zyhKqkFVOX);
                    zzhdd zzhddVar = (zzhdd) zzhdcVarM37843SAaYbLdH.m39587LdHgwGPDjtfZsNJM();
                    zzhdf zzhdfVarM37850SAaYbLdH = zzhdg.m37850SAaYbLdH();
                    zzhdfVarM37850SAaYbLdH.m37848Cixm(zzhddVar);
                    zzhdfVarM37850SAaYbLdH.m37847XoBRSAaYbLdHgw(arrayDeque2);
                    zzhdeVarM37854zyhK.m37846Cixm(zzhdfVarM37850SAaYbLdH);
                }
            }
        }
        zzhdh zzhdhVar = (zzhdh) zzhdeVarM37854zyhK.m39587LdHgwGPDjtfZsNJM();
        if (zzhdhVar.m37856SAaYbLdH() > 0) {
            bundle.putString("ods", Base64.encodeToString(zzhdhVar.m39282fZsNJMl(), 11));
        }
    }
}
