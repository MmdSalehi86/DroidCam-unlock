package com.google.android.gms.internal.ads;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauf extends zzats {
    public zzauf() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static List m30196EcrQTnpuWeUzy(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new zzasw((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzats
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzauc mo30168zyhKqkFVOX(zzate zzateVar, Map map) throws Throwable {
        String strM30130DjtfZs = zzateVar.m30130DjtfZs();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(zzateVar.mo27138DjtfZsNJMl());
        URL url = new URL(strM30130DjtfZs);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int iM30138lCixm = zzateVar.m30138lCixm();
        httpURLConnection.setConnectTimeout(iM30138lCixm);
        httpURLConnection.setReadTimeout(iM30138lCixm);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        url.getProtocol();
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            if (zzateVar.m30143zyhKqkFVOX() != 0) {
                httpURLConnection.setRequestMethod("POST");
                byte[] bArrMo27139ixm = zzateVar.mo27139ixm();
                if (bArrMo27139ixm != null) {
                    httpURLConnection.setDoOutput(true);
                    if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(bArrMo27139ixm);
                    dataOutputStream.close();
                }
            } else {
                httpURLConnection.setRequestMethod("GET");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            zzateVar.m30143zyhKqkFVOX();
            if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                zzauc zzaucVar = new zzauc(responseCode, m30196EcrQTnpuWeUzy(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return zzaucVar;
            }
            try {
                return new zzauc(responseCode, m30196EcrQTnpuWeUzy(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new zzaud(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public zzauf(zzaue zzaueVar, SSLSocketFactory sSLSocketFactory) {
    }
}
