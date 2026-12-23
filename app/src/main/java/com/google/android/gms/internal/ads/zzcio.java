package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcio implements zzbpq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f31769zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m32556EcrQTnpuWeUzy(Context context, Map map, String str, int i) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                i = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(str.length() + 34 + str2.length());
                sb.append("Could not parse ");
                sb.append(str);
                sb.append(" in a video GMSG: ");
                sb.append(str2);
                String string = sb.toString();
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            }
        }
        if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(length + 30 + String.valueOf(str2).length() + 6 + String.valueOf(i).length() + 1);
            sb2.append("Parse pixels for ");
            sb2.append(str);
            sb2.append(", got string ");
            sb2.append(str2);
            sb2.append(", int ");
            sb2.append(i);
            sb2.append(".");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
        }
        return i;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m32557ixm(zzchb zzchbVar, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                zzchbVar.m32403Cixm(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                String str6 = String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2);
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(str6);
                return;
            }
        }
        if (str2 != null) {
            zzchbVar.m32394XoBRSAaYbLdHgw(Integer.parseInt(str2));
        }
        if (str3 != null) {
            zzchbVar.m32397eUzyhK(Integer.parseInt(str3));
        }
        if (str4 != null) {
            zzchbVar.m32389RSAaYb(Integer.parseInt(str4));
        }
        if (str5 != null) {
            zzchbVar.m32412oBRSAaY(Integer.parseInt(str5));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        int iMin;
        int iMin2;
        Integer numValueOf;
        int i;
        zzchn zzchnVar = (zzchn) obj;
        String str = (String) map.get("action");
        if (str == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Action missing from video GMSG.");
            return;
        }
        Integer numValueOf2 = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer numM32418zyhKqkFVOX = zzchnVar.mo32501DjtfZsNJ() != null ? zzchnVar.mo32501DjtfZsNJ().m32418zyhKqkFVOX() : null;
        int i3 = 0;
        if (numValueOf2 != null && numM32418zyhKqkFVOX != null && !numValueOf2.equals(numM32418zyhKqkFVOX) && !str.equals("load")) {
            String str2 = String.format(Locale.US, "Event intended for player %s, but sent to player %d - event ignored", numValueOf2, numM32418zyhKqkFVOX);
            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(str2);
            return;
        }
        if (com.google.android.gms.ads.internal.util.client.zzo.m27053fZsNJMl(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb.append("Video GMSG: ");
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
        }
        if (str.equals("background")) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                zzchnVar.setBackgroundColor(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str4 = (String) map.get("color");
            if (TextUtils.isEmpty(str4)) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                zzchnVar.mo32502bLdHgwGPDjtfZs(Color.parseColor(str4));
                return;
            } catch (IllegalArgumentException unused2) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if (str.equals("decoderProps")) {
            String str5 = (String) map.get("mimeTypes");
            if (str5 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                zzchnVar.mo31706XoBRSAaYbLdH("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            String[] strArrSplit = str5.split(",");
            int length = strArrSplit.length;
            while (i3 < length) {
                String str6 = strArrSplit[i3];
                map3.put(str6, com.google.android.gms.ads.internal.util.zzch.m27197zyhKqkFVOX(str6.trim()));
                i3++;
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            zzchnVar.mo31706XoBRSAaYbLdH("onVideoEvent", map4);
            return;
        }
        zzchc zzchcVarMo32501DjtfZsNJ = zzchnVar.mo32501DjtfZsNJ();
        if (zzchcVarMo32501DjtfZsNJ == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = str.equals("new");
        boolean zEquals2 = str.equals("position");
        if (zEquals || zEquals2) {
            Context context = zzchnVar.getContext();
            int iM32556EcrQTnpuWeUzy = m32556EcrQTnpuWeUzy(context, map, "x", 0);
            int iM32556EcrQTnpuWeUzy2 = m32556EcrQTnpuWeUzy(context, map, "y", 0);
            int iM32556EcrQTnpuWeUzy3 = m32556EcrQTnpuWeUzy(context, map, "w", -1);
            zzbih zzbihVar = zzbiq.f29987SAaYbLdHgwGPDjtfZ;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
                iMin = iM32556EcrQTnpuWeUzy3 == -1 ? zzchnVar.mo32486EcrQTnpuWeU() : Math.min(iM32556EcrQTnpuWeUzy3, zzchnVar.mo32486EcrQTnpuWeU());
            } else {
                if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
                    int iMo32486EcrQTnpuWeU = zzchnVar.mo32486EcrQTnpuWeU();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM32556EcrQTnpuWeUzy3).length() + 72 + String.valueOf(iMo32486EcrQTnpuWeU).length() + 4 + String.valueOf(iM32556EcrQTnpuWeUzy).length() + 1);
                    sb2.append("Calculate width with original width ");
                    sb2.append(iM32556EcrQTnpuWeUzy3);
                    sb2.append(", videoHost.getVideoBoundingWidth() ");
                    sb2.append(iMo32486EcrQTnpuWeU);
                    sb2.append(", x ");
                    sb2.append(iM32556EcrQTnpuWeUzy);
                    sb2.append(".");
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
                }
                iMin = Math.min(iM32556EcrQTnpuWeUzy3, zzchnVar.mo32486EcrQTnpuWeU() - iM32556EcrQTnpuWeUzy);
            }
            int iM32556EcrQTnpuWeUzy4 = m32556EcrQTnpuWeUzy(context, map, "h", -1);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
                iMin2 = iM32556EcrQTnpuWeUzy4 == -1 ? zzchnVar.mo32483lCixm() : Math.min(iM32556EcrQTnpuWeUzy4, zzchnVar.mo32483lCixm());
            } else {
                if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
                    int iMo32483lCixm = zzchnVar.mo32483lCixm();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM32556EcrQTnpuWeUzy4).length() + 75 + String.valueOf(iMo32483lCixm).length() + 4 + String.valueOf(iM32556EcrQTnpuWeUzy2).length() + 1);
                    sb3.append("Calculate height with original height ");
                    sb3.append(iM32556EcrQTnpuWeUzy4);
                    sb3.append(", videoHost.getVideoBoundingHeight() ");
                    sb3.append(iMo32483lCixm);
                    sb3.append(", y ");
                    sb3.append(iM32556EcrQTnpuWeUzy2);
                    sb3.append(".");
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb3.toString());
                }
                iMin2 = Math.min(iM32556EcrQTnpuWeUzy4, zzchnVar.mo32483lCixm() - iM32556EcrQTnpuWeUzy2);
            }
            int i5 = iMin2;
            try {
                i3 = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
            }
            int i6 = i3;
            boolean z = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || zzchcVarMo32501DjtfZsNJ.m32416RSAaYb() != null) {
                zzchcVarMo32501DjtfZsNJ.m32415EcrQTnpuWeUzy(iM32556EcrQTnpuWeUzy, iM32556EcrQTnpuWeUzy2, iMin, i5);
                return;
            }
            zzchcVarMo32501DjtfZsNJ.m32417ixm(iM32556EcrQTnpuWeUzy, iM32556EcrQTnpuWeUzy2, iMin, i5, i6, z, new zzchm((String) map.get("flags")));
            zzchb zzchbVarM32416RSAaYb = zzchcVarMo32501DjtfZsNJ.m32416RSAaYb();
            if (zzchbVarM32416RSAaYb != null) {
                m32557ixm(zzchbVarM32416RSAaYb, map);
                return;
            }
            return;
        }
        zzcma zzcmaVarMo32498jtfZsNJMlC = zzchnVar.mo32498jtfZsNJMlC();
        if (zzcmaVarMo32498jtfZsNJMlC != null) {
            if (str.equals("timeupdate")) {
                String str7 = (String) map.get("currentTime");
                if (str7 == null) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    zzcmaVarMo32498jtfZsNJMlC.m32824RSAaY(Float.parseFloat(str7));
                    return;
                } catch (NumberFormatException unused4) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str7));
                    return;
                }
            }
            if (str.equals("skip")) {
                zzcmaVarMo32498jtfZsNJMlC.m32823lCixm();
                return;
            }
        }
        zzchb zzchbVarM32416RSAaYb2 = zzchcVarMo32501DjtfZsNJ.m32416RSAaYb();
        if (zzchbVarM32416RSAaYb2 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", xcsxTCsNzokgj.VPamSQRvKaLJsc);
            zzchnVar.mo31706XoBRSAaYbLdH("onVideoEvent", map5);
            return;
        }
        if (str.equals("click")) {
            Context context2 = zzchnVar.getContext();
            int iM32556EcrQTnpuWeUzy5 = m32556EcrQTnpuWeUzy(context2, map, "x", 0);
            float fM32556EcrQTnpuWeUzy = m32556EcrQTnpuWeUzy(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iM32556EcrQTnpuWeUzy5, fM32556EcrQTnpuWeUzy, 0);
            zzchbVarM32416RSAaYb2.m32402qkFVOXoB(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if (str.equals("currentTime")) {
            String str8 = (String) map.get("time");
            if (str8 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzchbVarM32416RSAaYb2.m32395zyhKqkFVO((int) (Float.parseFloat(str8) * 1000.0f));
                return;
            } catch (NumberFormatException unused5) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse time parameter from currentTime video GMSG: ".concat(str8));
                return;
            }
        }
        if (str.equals("hide")) {
            zzchbVarM32416RSAaYb2.setVisibility(4);
            return;
        }
        if (str.equals("remove")) {
            zzchbVarM32416RSAaYb2.setVisibility(8);
            return;
        }
        if (str.equals("load")) {
            zzchbVarM32416RSAaYb2.m32393RSAaY(numValueOf2);
            return;
        }
        if (str.equals("loadControl")) {
            m32557ixm(zzchbVarM32416RSAaYb2, map);
            return;
        }
        if (str.equals("muted")) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                zzchbVarM32416RSAaYb2.m32388lCixm();
                return;
            } else {
                zzchbVarM32416RSAaYb2.m32398ZsNJMlCixm();
                return;
            }
        }
        if (str.equals("pause")) {
            zzchbVarM32416RSAaYb2.m32406LdHgwGPDjtfZsNJM();
            return;
        }
        if (str.equals("play")) {
            zzchbVarM32416RSAaYb2.m32413jtfZsNJMlC();
            return;
        }
        if (str.equals("show")) {
            zzchbVarM32416RSAaYb2.setVisibility(0);
            return;
        }
        if (!str.equals("src")) {
            if (str.equals("touchMove")) {
                Context context3 = zzchnVar.getContext();
                zzchbVarM32416RSAaYb2.m32392VOXoBRSAa(m32556EcrQTnpuWeUzy(context3, map, "dx", 0), m32556EcrQTnpuWeUzy(context3, map, "dy", 0));
                if (this.f31769zyhKqkFVOX) {
                    return;
                }
                zzchnVar.mo32485lCixm();
                this.f31769zyhKqkFVOX = true;
                return;
            }
            if (!str.equals("volume")) {
                if (str.equals("watermark")) {
                    zzchbVarM32416RSAaYb2.m32407zyhKq();
                    return;
                } else {
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unknown video action: ".concat(str));
                    return;
                }
            }
            String str9 = (String) map.get("volume");
            if (str9 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Level parameter missing from volume video GMSG.");
                return;
            }
            try {
                zzchbVarM32416RSAaYb2.m32391EcrQTnpuWeU(Float.parseFloat(str9));
                return;
            } catch (NumberFormatException unused6) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse volume parameter from volume video GMSG: ".concat(str9));
                return;
            }
        }
        String str10 = (String) map.get("src");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29555QTnpuWeUzyhKqkF)).booleanValue() && TextUtils.isEmpty(str10)) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Src parameter missing from src video GMSG.");
            return;
        }
        if (map.containsKey("periodicReportIntervalMs")) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                i = 1;
            } catch (NumberFormatException unused7) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                i = 1;
                numValueOf = null;
            }
        } else {
            i = 1;
            numValueOf = null;
        }
        String[] strArr = new String[i];
        strArr[0] = str10;
        String str11 = (String) map.get("demuxed");
        if (str11 != null) {
            try {
                JSONArray jSONArray = new JSONArray(str11);
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    String string2 = jSONArray.getString(i7);
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29555QTnpuWeUzyhKqkF)).booleanValue() || !TextUtils.isEmpty(string2)) {
                        arrayList.add(string2);
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29555QTnpuWeUzyhKqkF)).booleanValue() && arrayList.isEmpty()) {
                    StringBuilder sb4 = new StringBuilder(str11.length() + 41);
                    sb4.append("All demuxed URLs are empty for playback: ");
                    sb4.append(str11);
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb4.toString());
                    return;
                }
                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (JSONException unused8) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Malformed demuxed URL list for playback: ".concat(str11));
                strArr = new String[]{str10};
            }
        }
        if (numValueOf != null) {
            zzchnVar.mo32482lCixm(numValueOf.intValue());
        }
        zzchbVarM32416RSAaYb2.m32405EcrQTnpuWeUz(str10, strArr);
    }
}
