package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjb implements zzbpq {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Integer m32580EcrQTnpuWeUzy(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = (String) map.get(str);
            StringBuilder sb = new StringBuilder(str.length() + 39 + String.valueOf(str2).length());
            sb.append("Precache invalid numeric parameter '");
            sb.append(str);
            sb.append("': ");
            sb.append(str2);
            String string = sb.toString();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcja zzcjdVar;
        int i;
        zzchn zzchnVar = (zzchn) obj;
        if (com.google.android.gms.ads.internal.util.client.zzo.m27053fZsNJMl(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcit<zzcis> zzcitVarM27392EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27392EcrQTnpuWeUzy();
        if (map.containsKey("abort")) {
            if (zzcitVarM27392EcrQTnpuWeUzy.m32561ixm(zzchnVar)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numM32580EcrQTnpuWeUzy = m32580EcrQTnpuWeUzy(map, "periodicReportIntervalMs");
        Integer numM32580EcrQTnpuWeUzy2 = m32580EcrQTnpuWeUzy(map, "exoPlayerRenderingIntervalMs");
        Integer numM32580EcrQTnpuWeUzy3 = m32580EcrQTnpuWeUzy(map, "exoPlayerIdleIntervalMs");
        zzchm zzchmVar = new zzchm((String) map.get("flags"));
        boolean z = zzchmVar.f31682YbLdHgwGPDjtfZsN;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            zzcis zzcisVarM32560RSAaYb = null;
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    i = 0;
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            strArr2[i2] = jSONArray.getString(i2);
                        } catch (JSONException unused) {
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Malformed demuxed URL list for precache: ".concat(str2));
                            strArr = null;
                        }
                    }
                    strArr = strArr2;
                } catch (JSONException unused2) {
                    i = 0;
                }
            } else {
                i = 0;
            }
            if (strArr == null) {
                strArr = new String[1];
                strArr[i] = str;
            }
            if (z) {
                for (zzcis zzcisVar : zzcitVarM27392EcrQTnpuWeUzy) {
                    if (zzcisVar.f31773ixm == zzchnVar && str.equals(zzcisVar.m32558RSAaYb())) {
                        zzcisVarM32560RSAaYb = zzcisVar;
                        break;
                    }
                }
            } else {
                zzcisVarM32560RSAaYb = zzcitVarM27392EcrQTnpuWeUzy.m32560RSAaYb(zzchnVar);
            }
            if (zzcisVarM32560RSAaYb != null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precache task is already running.");
                return;
            }
            if (zzchnVar.mo32484fZsNJMl() == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precache requires a dependency provider.");
                return;
            }
            Integer numM32580EcrQTnpuWeUzy4 = m32580EcrQTnpuWeUzy(map, "player");
            if (numM32580EcrQTnpuWeUzy4 == null) {
                numM32580EcrQTnpuWeUzy4 = Integer.valueOf(i);
            }
            if (numM32580EcrQTnpuWeUzy != null) {
                zzchnVar.mo32482lCixm(numM32580EcrQTnpuWeUzy.intValue());
            }
            if (numM32580EcrQTnpuWeUzy2 != null) {
                zzchnVar.mo32492Cixm(numM32580EcrQTnpuWeUzy2.intValue());
            }
            if (numM32580EcrQTnpuWeUzy3 != null) {
                zzchnVar.mo32496LdHgwGPDjtfZsNJM(numM32580EcrQTnpuWeUzy3.intValue());
            }
            int iIntValue = numM32580EcrQTnpuWeUzy4.intValue();
            zzcik zzcikVar = zzchnVar.mo32484fZsNJMl().f24582EcrQTnpuWeUzy;
            if (iIntValue > 0) {
                int i3 = zzchmVar.f31685qkFVOXoBRSAaY;
                int iM32428EcrQTnpuWeU = zzche.m32428EcrQTnpuWeU();
                if (iM32428EcrQTnpuWeU < i3) {
                    zzcjdVar = new zzcjj(zzchnVar, zzchmVar);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30197OXoBRSAaYbL)).booleanValue()) {
                        iM32428EcrQTnpuWeU = zzcjg.m32586AaYbLdHgwGPDjtfZ();
                    }
                    zzcjdVar = iM32428EcrQTnpuWeU < zzchmVar.f31673EcrQTnpuWeUzy ? new zzcjg(zzchnVar, zzchmVar) : new zzcje(zzchnVar);
                }
            } else {
                zzcjdVar = new zzcjd(zzchnVar);
            }
            new zzcis(zzchnVar, zzcjdVar, str, strArr).mo27124EcrQTnpuWeUzy();
        } else {
            zzcis zzcisVarM32560RSAaYb2 = zzcitVarM27392EcrQTnpuWeUzy.m32560RSAaYb(zzchnVar);
            if (zzcisVarM32560RSAaYb2 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precache must specify a source.");
                return;
            }
            zzcjdVar = zzcisVarM32560RSAaYb2.f31772RSAaYb;
        }
        Integer numM32580EcrQTnpuWeUzy5 = m32580EcrQTnpuWeUzy(map, "minBufferMs");
        if (numM32580EcrQTnpuWeUzy5 != null) {
            zzcjdVar.mo32575zyhKq(numM32580EcrQTnpuWeUzy5.intValue());
        }
        Integer numM32580EcrQTnpuWeUzy6 = m32580EcrQTnpuWeUzy(map, "maxBufferMs");
        if (numM32580EcrQTnpuWeUzy6 != null) {
            zzcjdVar.mo32571qkFVOXoB(numM32580EcrQTnpuWeUzy6.intValue());
        }
        Integer numM32580EcrQTnpuWeUzy7 = m32580EcrQTnpuWeUzy(map, "bufferForPlaybackMs");
        if (numM32580EcrQTnpuWeUzy7 != null) {
            zzcjdVar.mo32570RSAaYbLdHgwGP(numM32580EcrQTnpuWeUzy7.intValue());
        }
        Integer numM32580EcrQTnpuWeUzy8 = m32580EcrQTnpuWeUzy(map, "bufferForPlaybackAfterRebufferMs");
        if (numM32580EcrQTnpuWeUzy8 != null) {
            zzcjdVar.mo32566EcrQTnpuWeU(numM32580EcrQTnpuWeUzy8.intValue());
        }
    }
}
