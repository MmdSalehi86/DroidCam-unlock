package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcuc implements zzbub {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzben f34870EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PowerManager f34871ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f34872zyhKqkFVOX;

    public zzcuc(Context context, zzben zzbenVar) {
        this.f34872zyhKqkFVOX = context;
        this.f34870EcrQTnpuWeUzy = zzbenVar;
        this.f34871ixm = (PowerManager) context.getSystemService("power");
    }

    @Override // com.google.android.gms.internal.ads.zzbub
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final JSONObject mo31756EcrQTnpuWeUzy(zzcuf zzcufVar) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        zzbep zzbepVar = zzcufVar.f34881jtfZsNJMlC;
        if (zzbepVar == null) {
            jSONObject = new JSONObject();
        } else {
            zzben zzbenVar = this.f34870EcrQTnpuWeUzy;
            if (zzbenVar.m30925ixm() == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z = zzbepVar.f29175zyhKqkFVOX;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", zzbenVar.m30923EcrQTnpuWeUzy()).put("activeViewJSON", zzbenVar.m30925ixm()).put("timestamp", zzcufVar.f34878RSAaYb).put("adFormat", zzbenVar.m30926zyhKqkFVOX()).put("hashCode", zzbenVar.m30924RSAaYb()).put("isMraid", false).put("isStopped", false).put("isPaused", zzcufVar.f34877EcrQTnpuWeUzy).put("isNative", zzbenVar.m30927oBRSAaY()).put("isScreenOn", this.f34871ixm.isInteractive()).put("appMuted", com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27076RSAaYb()).put("appVolume", com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27075EcrQTnpuWeUzy());
            Context context = this.f34872zyhKqkFVOX;
            jSONObjectPut.put("deviceVolume", com.google.android.gms.ads.internal.util.zzaa.m27074oBRSAaY(context.getApplicationContext()));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            JSONObject jSONObjectPut2 = jSONObject3.put("windowVisibility", zzbepVar.f29169EcrQTnpuWeUzy).put("isAttachedToWindow", z);
            JSONObject jSONObject4 = new JSONObject();
            Rect rect = zzbepVar.f29173ixm;
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("viewBox", jSONObject4.put("top", rect.top).put("bottom", rect.bottom).put("left", rect.left).put("right", rect.right));
            JSONObject jSONObject5 = new JSONObject();
            Rect rect2 = zzbepVar.f29170RSAaYb;
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("adBox", jSONObject5.put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
            JSONObject jSONObject6 = new JSONObject();
            Rect rect3 = zzbepVar.f29179oBRSAaY;
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("globalVisibleBox", jSONObject6.put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right)).put("globalVisibleBoxVisible", zzbepVar.f29177jtfZsNJMlC);
            JSONObject jSONObject7 = new JSONObject();
            Rect rect4 = zzbepVar.f29178qkFVOXoBRSAaY;
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("localVisibleBox", jSONObject7.put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("localVisibleBoxVisible", zzbepVar.f29174puWeUzyhK);
            JSONObject jSONObject8 = new JSONObject();
            Rect rect5 = zzbepVar.f29172lCixm;
            jSONObjectPut6.put("hitBox", jSONObject8.put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("screenDensity", displayMetrics.density);
            jSONObject3.put("isVisible", zzcufVar.f34880zyhKqkFVOX);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29566YbLdHgwGPDjtfZ)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = zzbepVar.f29176YbLdHgwGPDjtfZsN;
                if (list != null) {
                    for (Rect rect6 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(zzcufVar.f34882oBRSAaY)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
