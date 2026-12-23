package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.shadow.okio.internal.Buffer;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzcjl extends zzhh implements zzii {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final Pattern f31852lCixm = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final AtomicReference f31853xm = new AtomicReference();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public InputStream f31854DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzht f31855fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f31856EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzih f31857lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f31858DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f31859RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f31860qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Set f31861ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f31862puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public HttpURLConnection f31863YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f31864zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f31865jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f31866qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f31867OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f31868zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SSLSocketFactory f31869oBRSAaY;

    public zzcjl(String str, zzin zzinVar, int i, int i2, int i3) {
        super(true);
        this.f31869oBRSAaY = new zzcjk(this);
        this.f31861ixm = new HashSet();
        zzdg.m33661zyhKqkFVOX(str);
        this.f31862puWeUzyhK = str;
        this.f31857lCixm = new zzih();
        this.f31865jtfZsNJMlC = i;
        this.f31866qkFVOXoBRSAaY = i2;
        this.f31858DjtfZsNJMl = i3;
        if (zzinVar != null) {
            mo32545EcrQTnpuWeUzy(zzinVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f31863YbLdHgwGPDjtfZsN;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m32597DjtfZs() {
        HttpURLConnection httpURLConnection = this.f31863YbLdHgwGPDjtfZsN;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unexpected error while disconnecting", e);
            }
            this.f31863YbLdHgwGPDjtfZsN = null;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m32598fZsNJMl(Socket socket) {
        this.f31861ixm.add(socket);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m32599OXoBRS(int i) {
        this.f31858DjtfZsNJMl = i;
        for (Socket socket : this.f31861ixm) {
            if (!socket.isClosed()) {
                try {
                    socket.setReceiveBufferSize(this.f31858DjtfZsNJMl);
                } catch (SocketException e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to update receive buffer size.", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhh, com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Map mo32547puWeUzyhK() {
        HttpURLConnection httpURLConnection = this.f31863YbLdHgwGPDjtfZsN;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ int m32600YbLdHgwGPDjtfZsN() {
        return this.f31858DjtfZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        try {
            InputStream inputStream = this.f31854DjtfZs;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new zzie(e, this.f31855fZsNJMl, 2000, 3);
                }
            }
            this.f31854DjtfZs = null;
            m32597DjtfZs();
            if (this.f31860qkFVOXoB) {
                this.f31860qkFVOXoB = false;
                m38026jtfZsNJMlC();
            }
            this.f31861ixm.clear();
        } catch (Throwable th) {
            this.f31854DjtfZs = null;
            m32597DjtfZs();
            if (this.f31860qkFVOXoB) {
                this.f31860qkFVOXoB = false;
                m38026jtfZsNJMlC();
            }
            this.f31861ixm.clear();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzie {
        try {
            if (this.f31868zyhKqkFVOX != this.f31859RSAaYbLdHgwGP) {
                AtomicReference atomicReference = f31853xm;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[Buffer.SEGMENTING_THRESHOLD];
                }
                while (true) {
                    long j = this.f31868zyhKqkFVOX;
                    long j2 = this.f31859RSAaYbLdHgwGP;
                    if (j == j2) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int i3 = this.f31854DjtfZs.read(bArr2, 0, (int) Math.min(j2 - j, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i3 == -1) {
                        throw new EOFException();
                    }
                    this.f31868zyhKqkFVOX += (long) i3;
                    m38027oBRSAaY(i3);
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.f31856EcrQTnpuWeU;
            if (j3 != -1) {
                long j4 = j3 - this.f31867OXoBRSAaYbL;
                if (j4 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j4);
            }
            int i4 = this.f31854DjtfZs.read(bArr, i, i2);
            if (i4 == -1) {
                if (this.f31856EcrQTnpuWeU == -1) {
                    return -1;
                }
                throw new EOFException();
            }
            this.f31867OXoBRSAaYbL += (long) i4;
            m38027oBRSAaY(i4);
            return i4;
        } catch (IOException e) {
            throw new zzie(e, this.f31855fZsNJMl, 2000, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00df A[Catch: IOException -> 0x0044, TryCatch #3 {IOException -> 0x0044, blocks: (B:3:0x000e, B:4:0x0025, B:6:0x002d, B:8:0x003b, B:11:0x0047, B:12:0x005f, B:14:0x0065, B:21:0x0092, B:23:0x00b2, B:24:0x00d1, B:25:0x00d6, B:27:0x00df, B:28:0x00e6, B:41:0x010f, B:94:0x0283, B:96:0x0290, B:98:0x02a1, B:101:0x02aa, B:102:0x02b7, B:104:0x02c1, B:105:0x02c8, B:106:0x02c9, B:107:0x02e6), top: B:116:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Code duplicated, block: B:96:0x0290 A[Catch: IOException -> 0x0044, TryCatch #3 {IOException -> 0x0044, blocks: (B:3:0x000e, B:4:0x0025, B:6:0x002d, B:8:0x003b, B:11:0x0047, B:12:0x005f, B:14:0x0065, B:21:0x0092, B:23:0x00b2, B:24:0x00d1, B:25:0x00d6, B:27:0x00df, B:28:0x00e6, B:41:0x010f, B:94:0x0283, B:96:0x0290, B:98:0x02a1, B:101:0x02aa, B:102:0x02b7, B:104:0x02c1, B:105:0x02c8, B:106:0x02c9, B:107:0x02e6), top: B:116:0x000e }] */
    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzie {
        long j;
        int responseCode;
        String headerField;
        String protocol;
        long j2;
        long jMax;
        this.f31855fZsNJMl = zzhtVar;
        long j3 = 0;
        this.f31867OXoBRSAaYbL = 0L;
        this.f31868zyhKqkFVOX = 0L;
        try {
            URL url = new URL(zzhtVar.f42773zyhKqkFVOX.toString());
            long j4 = zzhtVar.f42776oBRSAaY;
            long j5 = zzhtVar.f42774jtfZsNJMlC;
            boolean zM38717zyhKqkFVOX = zzhtVar.m38717zyhKqkFVOX(1);
            int i = 0;
            while (true) {
                int i2 = i + 1;
                long j6 = j3;
                if (i > 20) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 20);
                    sb.append("Too many redirects: ");
                    sb.append(i2);
                    throw new NoRouteToHostException(sb.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f31869oBRSAaY);
                }
                httpURLConnection.setConnectTimeout(this.f31865jtfZsNJMlC);
                httpURLConnection.setReadTimeout(this.f31866qkFVOXoBRSAaY);
                for (Map.Entry entry : this.f31857lCixm.m39851zyhKqkFVOX().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    j4 = j4;
                }
                long j7 = j4;
                if (j7 == j6) {
                    if (j5 != -1) {
                        j = j6;
                    }
                    httpURLConnection.setRequestProperty("User-Agent", this.f31862puWeUzyhK);
                    if (!zM38717zyhKqkFVOX) {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    }
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        this.f31863YbLdHgwGPDjtfZsN = httpURLConnection;
                        try {
                            int responseCode2 = httpURLConnection.getResponseCode();
                            this.f31864zyhKq = responseCode2;
                            if (responseCode2 < 200 || responseCode2 > 299) {
                                Map<String, List<String>> headerFields = this.f31863YbLdHgwGPDjtfZsN.getHeaderFields();
                                m32597DjtfZs();
                                zzig zzigVar = new zzig(this.f31864zyhKq, null, null, headerFields, zzhtVar, zzfl.f39464EcrQTnpuWeUzy);
                                if (this.f31864zyhKq != 416) {
                                    throw zzigVar;
                                }
                                zzigVar.initCause(new zzhq(2008));
                                throw zzigVar;
                            }
                            if (responseCode2 == 200) {
                                j2 = zzhtVar.f42776oBRSAaY;
                                if (j2 == j6) {
                                    j2 = j6;
                                }
                            } else {
                                j2 = j6;
                            }
                            this.f31859RSAaYbLdHgwGP = j2;
                            if (zzhtVar.m38717zyhKqkFVOX(1)) {
                                this.f31856EcrQTnpuWeU = zzhtVar.f42774jtfZsNJMlC;
                            } else {
                                long j8 = zzhtVar.f42774jtfZsNJMlC;
                                if (j8 != -1) {
                                    this.f31856EcrQTnpuWeU = j8;
                                } else {
                                    HttpURLConnection httpURLConnection2 = this.f31863YbLdHgwGPDjtfZsN;
                                    String headerField2 = httpURLConnection2.getHeaderField("Content-Length");
                                    if (TextUtils.isEmpty(headerField2)) {
                                        jMax = -1;
                                    } else {
                                        try {
                                            jMax = Long.parseLong(headerField2);
                                        } catch (NumberFormatException unused) {
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(headerField2).length() + 28);
                                            sb2.append("Unexpected Content-Length [");
                                            sb2.append(headerField2);
                                            sb2.append("]");
                                            String string = sb2.toString();
                                            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(string);
                                            jMax = -1;
                                        }
                                    }
                                    String headerField3 = httpURLConnection2.getHeaderField("Content-Range");
                                    if (!TextUtils.isEmpty(headerField3)) {
                                        Matcher matcher = f31852lCixm.matcher(headerField3);
                                        if (matcher.find()) {
                                            try {
                                                long j9 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                                if (jMax < j6) {
                                                    jMax = j9;
                                                } else if (jMax != j9) {
                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 25 + String.valueOf(headerField3).length() + 1);
                                                    sb3.append("Inconsistent headers [");
                                                    sb3.append(headerField2);
                                                    sb3.append("] [");
                                                    sb3.append(headerField3);
                                                    sb3.append("]");
                                                    String string2 = sb3.toString();
                                                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string2);
                                                    jMax = Math.max(jMax, j9);
                                                }
                                            } catch (NumberFormatException unused2) {
                                                StringBuilder sb4 = new StringBuilder(String.valueOf(headerField3).length() + 27);
                                                sb4.append(dlDaqGe.CFozT);
                                                sb4.append(headerField3);
                                                sb4.append("]");
                                                String string3 = sb4.toString();
                                                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(string3);
                                            }
                                        }
                                    }
                                    this.f31856EcrQTnpuWeU = jMax != -1 ? jMax - this.f31859RSAaYbLdHgwGP : -1L;
                                }
                            }
                            try {
                                this.f31854DjtfZs = this.f31863YbLdHgwGPDjtfZsN.getInputStream();
                                this.f31860qkFVOXoB = true;
                                m38024RSAaYb(zzhtVar);
                                return this.f31856EcrQTnpuWeU;
                            } catch (IOException e) {
                                m32597DjtfZs();
                                throw new zzie(e, zzhtVar, 2000, 1);
                            }
                        } catch (IOException e2) {
                            m32597DjtfZs();
                            throw new zzie("Unable to connect to ".concat(String.valueOf(zzhtVar.f42773zyhKqkFVOX.toString())), e2, zzhtVar, 2000, 1);
                        }
                    }
                    headerField = httpURLConnection.getHeaderField("Location");
                    httpURLConnection.disconnect();
                    if (headerField != null) {
                        throw new ProtocolException("Null location redirect");
                    }
                    URL url2 = new URL(url, headerField);
                    protocol = url2.getProtocol();
                    if (!"https".equals(protocol) && !"http".equals(protocol)) {
                        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                    }
                    url = url2;
                    i = i2;
                    j3 = j6;
                    j4 = j7;
                } else {
                    j = j7;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 7);
                sb5.append("bytes=");
                sb5.append(j);
                sb5.append("-");
                String string4 = sb5.toString();
                if (j5 != -1) {
                    long j10 = (j + j5) - 1;
                    StringBuilder sb6 = new StringBuilder(string4.length() + String.valueOf(j10).length());
                    sb6.append(string4);
                    sb6.append(j10);
                    string4 = sb6.toString();
                }
                httpURLConnection.setRequestProperty("Range", string4);
                httpURLConnection.setRequestProperty("User-Agent", this.f31862puWeUzyhK);
                if (!zM38717zyhKqkFVOX) {
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                }
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 300) {
                }
                headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField != null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url3 = new URL(url, headerField);
                protocol = url3.getProtocol();
                if (!"https".equals(protocol)) {
                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                }
                url = url3;
                i = i2;
                j3 = j6;
                j4 = j7;
            }
        } catch (IOException e3) {
            throw new zzie("Unable to connect to ".concat(String.valueOf(zzhtVar.f42773zyhKqkFVOX.toString())), e3, zzhtVar, 2000, 1);
        }
    }
}
