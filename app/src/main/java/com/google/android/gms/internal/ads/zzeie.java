package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzeie implements zzbub {
    @Override // com.google.android.gms.internal.ads.zzbub
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ JSONObject mo31756EcrQTnpuWeUzy(Object obj) throws JSONException {
        zzeif zzeifVar = (zzeif) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29948oBRSAa)).booleanValue()) {
            zzcbf zzcbfVar = zzeifVar.f37366ixm;
            jSONObject2.put("ad_request_url", zzcbfVar.m32075oBRSAaY());
            jSONObject2.put("ad_request_post_body", zzcbfVar.m32065RSAaYb());
        }
        zzcbf zzcbfVar2 = zzeifVar.f37366ixm;
        jSONObject2.put("base_url", zzcbfVar2.m32069ixm());
        jSONObject2.put("signals", zzeifVar.f37365EcrQTnpuWeUzy);
        zzeil zzeilVar = zzeifVar.f37367zyhKqkFVOX;
        jSONObject3.put("body", zzeilVar.f37389ixm);
        jSONObject3.put("headers", com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27017sNJMlCixm(zzeilVar.f37387EcrQTnpuWeUzy));
        jSONObject3.put("response_code", zzeilVar.f37390zyhKqkFVOX);
        jSONObject3.put("latency", zzeilVar.f37388RSAaYb);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", zzcbfVar2.m32070puWeUzyhK());
        return jSONObject;
    }
}
