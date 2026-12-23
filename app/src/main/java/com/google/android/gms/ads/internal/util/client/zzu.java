package com.google.android.gms.ads.internal.util.client;

import android.content.Context;
import android.net.TrafficStats;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzfzr;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzu implements zze {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f24383EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f24384ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f24385zyhKqkFVOX;

    public zzu(Context context, String str) {
        this.f24385zyhKqkFVOX = context;
        this.f24383EcrQTnpuWeUzy = str;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zze
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzt mo26991EcrQTnpuWeUzy(String str) {
        return m27066ixm(str, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final URL m27065RSAaYb(String str) {
        URL urlM27069oBRSAaY = null;
        try {
            urlM27069oBRSAaY = new URI(str).toURL();
        } catch (IllegalArgumentException e) {
            e = e;
            m27068jtfZsNJMlC(str, e);
        } catch (MalformedURLException e2) {
            e = e2;
            m27068jtfZsNJMlC(str, e);
        } catch (URISyntaxException e3) {
            m27068jtfZsNJMlC(str, e3);
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30158jtfZsNJMlC)).booleanValue()) {
                urlM27069oBRSAaY = m27069oBRSAaY(str);
            }
        }
        if (urlM27069oBRSAaY != null) {
            return urlM27069oBRSAaY;
        }
        StringBuilder sb = new StringBuilder(str.length() + 47);
        sb.append("Falling back to direct new URL(\"");
        sb.append(str);
        sb.append("\") constructor.");
        zzo.m27057zyhKqkFVOX(sb.toString());
        return new URL(str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzt m27066ixm(String str, Map map) {
        zzt zztVar = zzt.PERMANENT_FAILURE;
        if (str != null) {
            if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30188qkFVOXoBRSAaY)).booleanValue() || !str.isEmpty()) {
                if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30029eUzyhKqk)).booleanValue() || !zzay.m26563oBRSAaY()) {
                    try {
                        try {
                            if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                                TrafficStats.setThreadStatsTag(263);
                            }
                            StringBuilder sb = new StringBuilder(str.length() + 13);
                            sb.append("Pinging URL: ");
                            sb.append(str);
                            zzo.m27057zyhKqkFVOX(sb.toString());
                            URL urlM27065RSAaYb = m27065RSAaYb(str);
                            int i = zzfzr.f40298zyhKqkFVOX;
                            HttpURLConnection httpURLConnection = (HttpURLConnection) urlM27065RSAaYb.openConnection();
                            try {
                                zzay.m26560zyhKqkFVOX();
                                String str2 = this.f24383EcrQTnpuWeUzy;
                                httpURLConnection.setConnectTimeout(60000);
                                httpURLConnection.setInstanceFollowRedirects(true);
                                httpURLConnection.setReadTimeout(60000);
                                if (str2 != null) {
                                    httpURLConnection.setRequestProperty("User-Agent", str2);
                                }
                                httpURLConnection.setUseCaches(false);
                                if (map != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                    }
                                }
                                zzl zzlVar = new zzl(null);
                                zzlVar.m27039zyhKqkFVOX(httpURLConnection, null);
                                int responseCode = httpURLConnection.getResponseCode();
                                zzlVar.m27038ixm(httpURLConnection, responseCode);
                                if (responseCode < 200 || responseCode >= 300) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 54 + str.length());
                                    sb2.append("Received non-success response code ");
                                    sb2.append(responseCode);
                                    sb2.append(" from pinging URL: ");
                                    sb2.append(str);
                                    zzo.m27058jtfZsNJMlC(sb2.toString());
                                    if (responseCode == 502) {
                                        zztVar = zzt.RETRIABLE_FAILURE;
                                    }
                                } else {
                                    if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29754HgwGPDjtfZsNJM)).booleanValue()) {
                                        this.f24384ixm = httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                                    }
                                    zztVar = zzt.SUCCESS;
                                }
                                httpURLConnection.disconnect();
                                if (!ClientLibraryUtils.m28734zyhKqkFVOX()) {
                                    return zztVar;
                                }
                            } catch (Throwable th) {
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                                TrafficStats.clearThreadStatsTag();
                            }
                            throw th2;
                        }
                    } catch (IOException e) {
                        e = e;
                        String message = e.getMessage();
                        StringBuilder sb3 = new StringBuilder(str.length() + 27 + String.valueOf(message).length());
                        sb3.append("Error while pinging URL: ");
                        sb3.append(str);
                        sb3.append(". ");
                        sb3.append(message);
                        zzo.m27058jtfZsNJMlC(sb3.toString());
                        zztVar = zzt.RETRIABLE_FAILURE;
                        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                        }
                        return zztVar;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        m27068jtfZsNJMlC(str, e);
                        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                        }
                        return zztVar;
                    } catch (RuntimeException e3) {
                        e = e3;
                        String message2 = e.getMessage();
                        StringBuilder sb4 = new StringBuilder(str.length() + 27 + String.valueOf(message2).length());
                        sb4.append("Error while pinging URL: ");
                        sb4.append(str);
                        sb4.append(". ");
                        sb4.append(message2);
                        zzo.m27058jtfZsNJMlC(sb4.toString());
                        zztVar = zzt.RETRIABLE_FAILURE;
                        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                        }
                        return zztVar;
                    } catch (MalformedURLException e4) {
                        e = e4;
                        m27068jtfZsNJMlC(str, e);
                        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                        }
                        return zztVar;
                    }
                    TrafficStats.clearThreadStatsTag();
                    return zztVar;
                }
            }
        }
        return zztVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m27067zyhKqkFVOX() {
        return this.f24384ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m27068jtfZsNJMlC(String str, Throwable th) {
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder(str.length() + 32 + String.valueOf(message).length());
        sb.append("Error while parsing ping URL: ");
        sb.append(str);
        sb.append(". ");
        sb.append(message);
        zzo.m27058jtfZsNJMlC(sb.toString());
        zzbzy.m32028ixm(this.f24385zyhKqkFVOX).mo32033EcrQTnpuWeUzy(th, "HttpUrlPinger.pingUrl", ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29597MlCixm)).intValue() / 100.0f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final URL m27069oBRSAaY(String str) {
        URL url;
        try {
            zzo.m27057zyhKqkFVOX("Attempting to parse components, encode, and reconstruct URI.");
            URL url2 = new URL(str);
            URI uri = new URI(url2.getProtocol(), url2.getUserInfo(), url2.getHost(), url2.getPort(), url2.getPath(), url2.getQuery(), url2.getRef());
            url = uri.toURL();
            try {
                String string = uri.toString();
                StringBuilder sb = new StringBuilder(str.length() + 114 + string.length());
                sb.append("Successfully constructed URL after component encoding via new URI(parts).toURL() for original: \"");
                sb.append(str);
                sb.append("\" -> encoded URI: ");
                sb.append(string);
                zzo.m27057zyhKqkFVOX(sb.toString());
                return url;
            } catch (IllegalArgumentException e) {
                e = e;
                m27068jtfZsNJMlC(str, e);
                return url;
            } catch (MalformedURLException e2) {
                e = e2;
                m27068jtfZsNJMlC(str, e);
                return url;
            } catch (URISyntaxException e3) {
                e = e3;
                m27068jtfZsNJMlC(str, e);
                return url;
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException e4) {
            e = e4;
            url = null;
        }
    }
}
