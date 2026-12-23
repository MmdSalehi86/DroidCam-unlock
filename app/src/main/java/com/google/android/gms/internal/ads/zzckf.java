package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzckf extends zzhh implements zzii {

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final Pattern f31945xm = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public InputStream f31946DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public HttpURLConnection f31947fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f31948EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public zzht f31949lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final long f31950lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f31951DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f31952RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f31953qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final long f31954ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzih f31955puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Queue f31956YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f31957zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f31958jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f31959qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f31960OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f31961zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f31962oBRSAaY;

    public zzckf(String str, zzin zzinVar, int i, int i2, long j, long j2) {
        super(true);
        zzdg.m33661zyhKqkFVOX(str);
        this.f31959qkFVOXoBRSAaY = str;
        this.f31955puWeUzyhK = new zzih();
        this.f31962oBRSAaY = i;
        this.f31958jtfZsNJMlC = i2;
        this.f31956YbLdHgwGPDjtfZsN = new ArrayDeque();
        this.f31954ixm = j;
        this.f31950lCixm = j2;
        if (zzinVar != null) {
            mo32545EcrQTnpuWeUzy(zzinVar);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    private final void m32658lCixm() {
        while (true) {
            Queue queue = this.f31956YbLdHgwGPDjtfZsN;
            if (queue.isEmpty()) {
                this.f31947fZsNJMl = null;
                return;
            }
            try {
                ((HttpURLConnection) queue.remove()).disconnect();
            } catch (Exception e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f31947fZsNJMl;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final HttpURLConnection m32659fZsNJMl(long j, long j2, int i) throws zzie {
        IOException iOException;
        String string = this.f31949lCixm.f42773zyhKqkFVOX.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.f31962oBRSAaY);
            httpURLConnection.setReadTimeout(this.f31958jtfZsNJMlC);
            for (Map.Entry entry : this.f31955puWeUzyhK.m39851zyhKqkFVOX().entrySet()) {
                try {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                } catch (IOException e) {
                    iOException = e;
                    String strValueOf = String.valueOf(string);
                    throw new zzie("Unable to connect to ".concat(strValueOf), iOException, this.f31949lCixm, 2000, i);
                }
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 7 + String.valueOf(j2).length());
            sb.append("bytes=");
            sb.append(j);
            sb.append("-");
            sb.append(j2);
            httpURLConnection.setRequestProperty("Range", sb.toString());
            httpURLConnection.setRequestProperty("User-Agent", this.f31959qkFVOXoBRSAaY);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.f31956YbLdHgwGPDjtfZsN.add(httpURLConnection);
            String string2 = this.f31949lCixm.f42773zyhKqkFVOX.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.f31957zyhKq = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    m32658lCixm();
                    throw new zzcke(this.f31957zyhKq, headerFields, this.f31949lCixm, i);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.f31946DjtfZs != null) {
                        inputStream = new SequenceInputStream(this.f31946DjtfZs, inputStream);
                    }
                    this.f31946DjtfZs = inputStream;
                    return httpURLConnection;
                } catch (IOException e2) {
                    m32658lCixm();
                    throw new zzie(e2, this.f31949lCixm, 2000, i);
                }
            } catch (IOException e3) {
                m32658lCixm();
                String strValueOf2 = String.valueOf(string2);
                throw new zzie("Unable to connect to ".concat(strValueOf2), e3, this.f31949lCixm, 2000, i);
            }
        } catch (IOException e4) {
            iOException = e4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhh, com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Map mo32547puWeUzyhK() {
        HttpURLConnection httpURLConnection = this.f31947fZsNJMl;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzie {
        this.f31949lCixm = zzhtVar;
        this.f31948EcrQTnpuWeU = 0L;
        long j = zzhtVar.f42776oBRSAaY;
        long j2 = zzhtVar.f42774jtfZsNJMlC;
        long jMin = j2 == -1 ? this.f31954ixm : Math.min(this.f31954ixm, j2);
        this.f31961zyhKqkFVOX = j;
        HttpURLConnection httpURLConnectionM32659fZsNJMl = m32659fZsNJMl(j, (jMin + j) - 1, 1);
        this.f31947fZsNJMl = httpURLConnectionM32659fZsNJMl;
        String headerField = httpURLConnectionM32659fZsNJMl.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = f31945xm.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j3 = Long.parseLong(matcher.group(2));
                    long j4 = Long.parseLong(matcher.group(3));
                    long j5 = zzhtVar.f42774jtfZsNJMlC;
                    if (j5 != -1) {
                        this.f31952RSAaYbLdHgwGP = j5;
                        this.f31960OXoBRSAaYbL = Math.max(j3, (this.f31961zyhKqkFVOX + j5) - 1);
                    } else {
                        this.f31952RSAaYbLdHgwGP = j4 - this.f31961zyhKqkFVOX;
                        this.f31960OXoBRSAaYbL = j4 - 1;
                    }
                    this.f31951DjtfZsNJMl = j3;
                    this.f31953qkFVOXoB = true;
                    m38024RSAaYb(zzhtVar);
                    return this.f31952RSAaYbLdHgwGP;
                } catch (NumberFormatException unused) {
                    StringBuilder sb = new StringBuilder(String.valueOf(headerField).length() + 27);
                    sb.append("Unexpected Content-Range [");
                    sb.append(headerField);
                    sb.append("]");
                    String string = sb.toString();
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(string);
                }
            }
        }
        throw new zzckd(headerField, zzhtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        try {
            InputStream inputStream = this.f31946DjtfZs;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new zzie(e, this.f31949lCixm, 2000, 3);
                }
            }
            this.f31946DjtfZs = null;
            m32658lCixm();
            if (this.f31953qkFVOXoB) {
                this.f31953qkFVOXoB = false;
                m38026jtfZsNJMlC();
            }
        } catch (Throwable th) {
            this.f31946DjtfZs = null;
            m32658lCixm();
            if (this.f31953qkFVOXoB) {
                this.f31953qkFVOXoB = false;
                m38026jtfZsNJMlC();
            }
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
            long j = this.f31952RSAaYbLdHgwGP;
            long j2 = this.f31948EcrQTnpuWeU;
            if (j - j2 == 0) {
                return -1;
            }
            long j3 = this.f31961zyhKqkFVOX + j2;
            long j4 = i2;
            long j5 = this.f31950lCixm;
            long j6 = j3 + j4 + j5;
            long j7 = this.f31951DjtfZsNJMl;
            long j8 = j7 + 1;
            if (j6 > j8) {
                long j9 = this.f31960OXoBRSAaYbL;
                if (j7 < j9) {
                    long jMin = Math.min(j9, Math.max(((this.f31954ixm + j8) - j5) - 1, (j8 + j4) - 1));
                    m32659fZsNJMl(j8, jMin, 2);
                    this.f31951DjtfZsNJMl = jMin;
                    j7 = jMin;
                }
            }
            int i3 = this.f31946DjtfZs.read(bArr, i, (int) Math.min(j4, ((j7 + 1) - this.f31961zyhKqkFVOX) - this.f31948EcrQTnpuWeU));
            if (i3 == -1) {
                throw new EOFException();
            }
            this.f31948EcrQTnpuWeU += (long) i3;
            m38027oBRSAaY(i3);
            return i3;
        } catch (IOException e) {
            throw new zzie(e, this.f31949lCixm, 2000, 2);
        }
    }
}
