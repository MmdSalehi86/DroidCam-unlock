package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzia extends zzhh implements zzii {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public HttpURLConnection f43185DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzih f43186fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f43187EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzih f43188lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f43189RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public InputStream f43190qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f43191puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzht f43192YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f43193zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f43194jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f43195qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f43196zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f43197oBRSAaY;

    public /* synthetic */ zzia(String str, int i, int i2, boolean z, boolean z2, zzih zzihVar, zzgtk zzgtkVar, boolean z3, byte[] bArr) {
        super(true);
        this.f43191puWeUzyhK = str;
        this.f43194jtfZsNJMlC = i;
        this.f43195qkFVOXoBRSAaY = i2;
        this.f43197oBRSAaY = z;
        this.f43188lCixm = zzihVar;
        this.f43186fZsNJMl = new zzih();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f43185DjtfZs;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        zzht zzhtVar = this.f43192YbLdHgwGPDjtfZsN;
        if (zzhtVar != null) {
            return zzhtVar.f42773zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m39155DjtfZs() {
        HttpURLConnection httpURLConnection = this.f43185DjtfZs;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                zzeg.m34740jtfZsNJMlC("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhh, com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Map mo32547puWeUzyhK() {
        HttpURLConnection httpURLConnection = this.f43185DjtfZs;
        return httpURLConnection == null ? zzgwp.m37575zyhKqkFVOX() : new zzhz(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzie {
        zzia zziaVar;
        long j;
        int i;
        HttpURLConnection httpURLConnectionM39156fZsNJMl;
        byte[] bArrM37673zyhKqkFVOX;
        long j2;
        zzia zziaVar2 = this;
        zziaVar2.f43192YbLdHgwGPDjtfZsN = zzhtVar;
        long j3 = 0;
        zziaVar2.f43196zyhKqkFVOX = 0L;
        zziaVar2.f43187EcrQTnpuWeU = 0L;
        m38025ixm(zzhtVar);
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            URL url = new URL(zzhtVar.f42773zyhKqkFVOX.toString());
            long j4 = zzhtVar.f42776oBRSAaY;
            long j5 = zzhtVar.f42774jtfZsNJMlC;
            boolean zM38717zyhKqkFVOX = zzhtVar.m38717zyhKqkFVOX(1);
            int i2 = 0;
            try {
                if (zziaVar2.f43197oBRSAaY) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i2 + 1;
                        if (i2 > 20) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 20);
                            sb.append("Too many redirects: ");
                            sb.append(i4);
                            throw new zzie(new NoRouteToHostException(sb.toString()), zzhtVar, 2001, 1);
                        }
                        j = j3;
                        i = i3;
                        zziaVar2 = this;
                        HttpURLConnection httpURLConnectionM39156fZsNJMl2 = zziaVar2.m39156fZsNJMl(url, 1, null, j4, j5, zM38717zyhKqkFVOX, false, zzhtVar.f42771RSAaYb);
                        URL url2 = url;
                        long j6 = j5;
                        zziaVar = zziaVar2;
                        try {
                            int responseCode = httpURLConnectionM39156fZsNJMl2.getResponseCode();
                            String headerField = httpURLConnectionM39156fZsNJMl2.getHeaderField("Location");
                            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                                httpURLConnectionM39156fZsNJMl = httpURLConnectionM39156fZsNJMl2;
                                break;
                            }
                            httpURLConnectionM39156fZsNJMl2.disconnect();
                            URL urlM39157YbLdHgwGPDjtfZsN = zziaVar.m39157YbLdHgwGPDjtfZsN(url2, headerField, zzhtVar);
                            j5 = j6;
                            url = urlM39157YbLdHgwGPDjtfZsN;
                            i3 = i;
                            i2 = i4;
                            j3 = j;
                        } catch (IOException e) {
                            e = e;
                        }
                        zziaVar.m39155DjtfZs();
                        throw zzie.m39594zyhKqkFVOX(e, zzhtVar, 1);
                    }
                }
                httpURLConnectionM39156fZsNJMl = zziaVar2.m39156fZsNJMl(url, 1, null, j4, j5, zM38717zyhKqkFVOX, true, zzhtVar.f42771RSAaYb);
                zziaVar = this;
                j = 0;
                i = 0;
                zziaVar.f43185DjtfZs = httpURLConnectionM39156fZsNJMl;
                zziaVar.f43189RSAaYbLdHgwGP = httpURLConnectionM39156fZsNJMl.getResponseCode();
                String responseMessage = httpURLConnectionM39156fZsNJMl.getResponseMessage();
                int i5 = zziaVar.f43189RSAaYbLdHgwGP;
                if (i5 < 200 || i5 > 299) {
                    Map<String, List<String>> headerFields = httpURLConnectionM39156fZsNJMl.getHeaderFields();
                    if (zziaVar.f43189RSAaYbLdHgwGP == 416) {
                        if (zzhtVar.f42776oBRSAaY == zzij.m39951zyhKqkFVOX(httpURLConnectionM39156fZsNJMl.getHeaderField("Content-Range"))) {
                            zziaVar.f43193zyhKq = true;
                            m38024RSAaYb(zzhtVar);
                            long j7 = zzhtVar.f42774jtfZsNJMlC;
                            return j7 != -1 ? j7 : j;
                        }
                    }
                    InputStream errorStream = httpURLConnectionM39156fZsNJMl.getErrorStream();
                    try {
                        bArrM37673zyhKqkFVOX = errorStream != null ? zzgzm.m37673zyhKqkFVOX(errorStream) : zzfl.f39464EcrQTnpuWeUzy;
                    } catch (IOException unused) {
                        bArrM37673zyhKqkFVOX = zzfl.f39464EcrQTnpuWeUzy;
                    }
                    zziaVar.m39155DjtfZs();
                    throw new zzig(zziaVar.f43189RSAaYbLdHgwGP, responseMessage, zziaVar.f43189RSAaYbLdHgwGP == 416 ? new zzhq(2008) : null, headerFields, zzhtVar, bArrM37673zyhKqkFVOX);
                }
                httpURLConnectionM39156fZsNJMl.getContentType();
                if (zziaVar.f43189RSAaYbLdHgwGP == 200) {
                    j2 = zzhtVar.f42776oBRSAaY;
                    if (j2 == j) {
                        j2 = j;
                    }
                } else {
                    j2 = j;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionM39156fZsNJMl.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase) {
                    zziaVar.f43187EcrQTnpuWeU = zzhtVar.f42774jtfZsNJMlC;
                } else {
                    long j8 = zzhtVar.f42774jtfZsNJMlC;
                    if (j8 != -1) {
                        zziaVar.f43187EcrQTnpuWeU = j8;
                    } else {
                        long jM39950EcrQTnpuWeUzy = zzij.m39950EcrQTnpuWeUzy(httpURLConnectionM39156fZsNJMl.getHeaderField("Content-Length"), httpURLConnectionM39156fZsNJMl.getHeaderField("Content-Range"));
                        zziaVar.f43187EcrQTnpuWeU = jM39950EcrQTnpuWeUzy != -1 ? jM39950EcrQTnpuWeUzy - j2 : -1L;
                    }
                }
                try {
                    zziaVar.f43190qkFVOXoB = httpURLConnectionM39156fZsNJMl.getInputStream();
                    if (zEqualsIgnoreCase) {
                        zziaVar.f43190qkFVOXoB = new GZIPInputStream(zziaVar.f43190qkFVOXoB);
                    }
                    zziaVar.f43193zyhKq = true;
                    m38024RSAaYb(zzhtVar);
                    if (j2 != j) {
                        try {
                            byte[] bArr = new byte[Buffer.SEGMENTING_THRESHOLD];
                            while (j2 > j) {
                                int iMin = (int) Math.min(j2, 4096L);
                                InputStream inputStream = zziaVar.f43190qkFVOXoB;
                                String str = zzfl.f39469zyhKqkFVOX;
                                int i6 = inputStream.read(bArr, i, iMin);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new zzie(new InterruptedIOException(), zzhtVar, 2000, 1);
                                }
                                if (i6 == -1) {
                                    throw new zzie(zzhtVar, 2008, 1);
                                }
                                j2 -= (long) i6;
                                zziaVar.m38027oBRSAaY(i6);
                            }
                        } catch (IOException e2) {
                            zziaVar.m39155DjtfZs();
                            if (e2 instanceof zzie) {
                                throw ((zzie) e2);
                            }
                            throw new zzie(e2, zzhtVar, 2000, 1);
                        }
                    }
                    return zziaVar.f43187EcrQTnpuWeU;
                } catch (IOException e3) {
                    zziaVar.m39155DjtfZs();
                    throw new zzie(e3, zzhtVar, 2000, 1);
                }
            } catch (IOException e4) {
                e = e4;
                zziaVar = this;
            }
        } catch (IOException e5) {
            e = e5;
            zziaVar = zziaVar2;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final URL m39157YbLdHgwGPDjtfZsN(URL url, String str, zzht zzhtVar) throws zzie {
        if (str == null) {
            throw new zzie("Null location redirect", zzhtVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new zzie("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), zzhtVar, 2001, 1);
            }
            if (this.f43197oBRSAaY || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb = new StringBuilder(String.valueOf(protocol2).length() + 40 + protocol.length() + 1);
            sb.append("Disallowed cross-protocol redirect (");
            sb.append(protocol2);
            sb.append(" to ");
            sb.append(protocol);
            sb.append(")");
            throw new zzie(sb.toString(), zzhtVar, 2001, 1);
        } catch (MalformedURLException e) {
            throw new zzie(e, zzhtVar, 2001, 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        try {
            InputStream inputStream = this.f43190qkFVOXoB;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    zzht zzhtVar = this.f43192YbLdHgwGPDjtfZsN;
                    String str = zzfl.f39469zyhKqkFVOX;
                    throw new zzie(e, zzhtVar, 2000, 3);
                }
            }
            this.f43190qkFVOXoB = null;
            m39155DjtfZs();
            if (this.f43193zyhKq) {
                this.f43193zyhKq = false;
                m38026jtfZsNJMlC();
            }
            this.f43185DjtfZs = null;
            this.f43192YbLdHgwGPDjtfZsN = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.f43190qkFVOXoB = null;
            m39155DjtfZs();
            if (this.f43193zyhKq) {
                this.f43193zyhKq = false;
                m38026jtfZsNJMlC();
            }
            this.f43185DjtfZs = null;
            this.f43192YbLdHgwGPDjtfZsN = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzie {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.f43187EcrQTnpuWeU;
            if (j != -1) {
                long j2 = j - this.f43196zyhKqkFVOX;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.f43190qkFVOXoB;
            String str = zzfl.f39469zyhKqkFVOX;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                return -1;
            }
            this.f43196zyhKqkFVOX += (long) i3;
            m38027oBRSAaY(i3);
            return i3;
        } catch (IOException e) {
            zzht zzhtVar = this.f43192YbLdHgwGPDjtfZsN;
            String str2 = zzfl.f39469zyhKqkFVOX;
            throw zzie.m39594zyhKqkFVOX(e, zzhtVar, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final HttpURLConnection m39156fZsNJMl(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        StringBuilder sb;
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f43194jtfZsNJMlC);
        httpURLConnection.setReadTimeout(this.f43195qkFVOXoBRSAaY);
        HashMap map2 = new HashMap();
        map2.putAll(this.f43188lCixm.m39851zyhKqkFVOX());
        map2.putAll(this.f43186fZsNJMl.m39851zyhKqkFVOX());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j == 0) {
            if (j2 == -1) {
                string = null;
            } else {
                j = 0;
                sb = new StringBuilder();
                sb.append("bytes=");
                sb.append(j);
                sb.append("-");
                if (j2 != -1) {
                    sb.append((j + j2) - 1);
                }
                string = sb.toString();
            }
        } else {
            sb = new StringBuilder();
            sb.append("bytes=");
            sb.append(j);
            sb.append("-");
            if (j2 != -1) {
                sb.append((j + j2) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str = this.f43191puWeUzyhK;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true != z ? "identity" : xcsxTCsNzokgj.AeggSikEbjLD);
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(false);
        int i2 = zzht.f42769puWeUzyhK;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }
}
