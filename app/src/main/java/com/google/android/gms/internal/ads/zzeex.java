package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeex implements zzimu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f37178zyhKqkFVOX;

    public zzeex(zzind zzindVar) {
        this.f37178zyhKqkFVOX = zzindVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzeex m34694zyhKqkFVOX(zzind zzindVar) {
        return new zzeex(zzindVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        String strValueOf;
        com.google.android.gms.ads.internal.client.zzc zzcVar;
        zzfky zzfkyVarM33588zyhKqkFVOX = ((zzdci) this.f37178zyhKqkFVOX).m33588zyhKqkFVOX();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29929GPDjtfZsNJMl)).booleanValue()) {
            String str = zzfkyVarM33588zyhKqkFVOX.f39441RSAaYb.f24168ixm;
            if (TextUtils.isEmpty(str)) {
                zzcVar = zzfkyVarM33588zyhKqkFVOX.f39441RSAaYb.f24162sNJMlCixm;
                if (zzcVar != null) {
                    strValueOf = new JSONObject(zzcVar.f24031hKqkFVOX).getString("request_id");
                    if (TextUtils.isEmpty(strValueOf)) {
                        strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt() & Integer.MAX_VALUE);
                    }
                } else {
                    strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt() & Integer.MAX_VALUE);
                }
            } else {
                try {
                    strValueOf = new JSONObject(str).getString("request_id");
                    if (TextUtils.isEmpty(strValueOf)) {
                        zzcVar = zzfkyVarM33588zyhKqkFVOX.f39441RSAaYb.f24162sNJMlCixm;
                        if (zzcVar != null) {
                            try {
                                strValueOf = new JSONObject(zzcVar.f24031hKqkFVOX).getString("request_id");
                                if (TextUtils.isEmpty(strValueOf)) {
                                    strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt() & Integer.MAX_VALUE);
                                }
                            } catch (JSONException unused) {
                            }
                        } else {
                            strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt() & Integer.MAX_VALUE);
                        }
                    }
                } catch (JSONException unused2) {
                }
            }
        } else {
            strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK().nextInt() & Integer.MAX_VALUE);
        }
        zzinc.m40063EcrQTnpuWeUzy(strValueOf);
        return strValueOf;
    }
}
