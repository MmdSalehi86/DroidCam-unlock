package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.shadow.okio.Segment;
import com.google.android.gms.common.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeim implements zzfok {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f37391EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f37392ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37393zyhKqkFVOX;

    public zzeim(Context context, String str, zzcbl zzcblVar, int i, String str2) {
        this.f37393zyhKqkFVOX = context;
        this.f37391EcrQTnpuWeUzy = str;
        this.f37392ixm = str2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeil m34799EcrQTnpuWeUzy(String str, int i, Map map, byte[] bArr, String str2, long j) throws MalformedURLException, zzeed {
        HttpURLConnection httpURLConnection;
        URL url;
        InputStreamReader inputStreamReader;
        try {
            zzeil zzeilVar = new zzeil();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30029eUzyhKqk)).booleanValue() && com.google.android.gms.ads.internal.client.zzay.m26563oBRSAaY()) {
                zzeilVar.f37390zyhKqkFVOX = 410;
                return zzeilVar;
            }
            String str3 = this.f37391EcrQTnpuWeUzy;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 13);
            sb.append("SDK version: ");
            sb.append(str3);
            String string = sb.toString();
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 39);
            sb2.append("AdRequestServiceImpl: Sending request: ");
            sb2.append(str);
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb2.toString());
            URL url2 = new URL(str);
            HashMap map2 = new HashMap();
            int i3 = 0;
            while (true) {
                int i4 = zzfzr.f40298zyhKqkFVOX;
                httpURLConnection = (HttpURLConnection) url2.openConnection();
                String str4 = this.f37392ixm;
                if (str4 != null) {
                    httpURLConnection.setRequestMethod(str4);
                }
                try {
                    try {
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27322YbLdHgw(this.f37393zyhKqkFVOX, str3, false, httpURLConnection, false, i);
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        BufferedOutputStream bufferedOutputStream = null;
                        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                        try {
                            zzlVar.m27039zyhKqkFVOX(httpURLConnection, bArr);
                        } catch (Throwable th) {
                            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Network request logging failed.", th);
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "HttpRequestFunction.logAdRequest");
                        }
                        int length = bArr.length;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bArr);
                                    IOUtils.m28764zyhKqkFVOX(bufferedOutputStream2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    IOUtils.m28764zyhKqkFVOX(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                            }
                        }
                        zzlVar.m27038ixm(httpURLConnection, responseCode);
                        zzeilVar.f37390zyhKqkFVOX = responseCode;
                        zzeilVar.f37387EcrQTnpuWeUzy = map2;
                        zzeilVar.f37389ixm = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader2 = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    StringBuilder sb3 = new StringBuilder(Segment.SIZE);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i5 = inputStreamReader2.read(cArr);
                                        if (i5 == -1) {
                                            break;
                                        }
                                        sb3.append(cArr, 0, i5);
                                    }
                                    String string2 = sb3.toString();
                                    IOUtils.m28764zyhKqkFVOX(inputStreamReader2);
                                    zzlVar.m27043oBRSAaY(string2);
                                    zzeilVar.f37389ixm = string2;
                                    if (TextUtils.isEmpty(string2)) {
                                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30006eUzyhKqkFVOX)).booleanValue()) {
                                            throw new zzeed(3);
                                        }
                                    }
                                    zzeilVar.f37388RSAaYb = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - j;
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStreamReader = inputStreamReader2;
                                    IOUtils.m28764zyhKqkFVOX(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb4.append("Received error HTTP response code: ");
                                sb4.append(responseCode);
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb4.toString());
                                StringBuilder sb5 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb5.append("Received error HTTP response code: ");
                                sb5.append(responseCode);
                                throw new zzeed(1, sb5.toString());
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("No location header to follow redirect.");
                                throw new zzeed(1, "No location header to follow redirect");
                            }
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30085KqkFVOXoB)).booleanValue()) {
                                try {
                                    url = new URI(headerField).toURL();
                                } catch (URISyntaxException e) {
                                    throw new zzeed(1, e.getMessage(), e);
                                }
                            } else {
                                url = new URL(headerField);
                            }
                            int i6 = i3 + 1;
                            if (i6 > ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29792vIEcrQTnpuWeUz)).intValue()) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Too many redirects.");
                                throw new zzeed(1, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            i3 = i6;
                            url2 = url;
                        }
                    } catch (zzeed e2) {
                        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30174xm)).booleanValue()) {
                            throw e2;
                        }
                        zzeilVar.f37388RSAaYb = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - j;
                    }
                } catch (Throwable th6) {
                    httpURLConnection.disconnect();
                    throw th6;
                }
            }
            httpURLConnection.disconnect();
            return zzeilVar;
        } catch (IOException e3) {
            String strValueOf = String.valueOf(e3.getMessage());
            int i7 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            String strConcat = "Error while connecting to ad server: ".concat(strValueOf);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
            throw new zzeed(1, strConcat, e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzeil mo33448RSAaYb(zzeik zzeikVar) {
        return m34799EcrQTnpuWeUzy(zzeikVar.f37385zyhKqkFVOX, zzeikVar.f37382EcrQTnpuWeUzy, zzeikVar.f37384ixm, zzeikVar.f37383RSAaYb, zzeikVar.f37386oBRSAaY, com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy());
    }
}
