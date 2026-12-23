package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝬Þᰐö㿲Ò㦱ä㳝o㨉B㓾íⵞüㅾÎẰÔモý㿓RⲜS㶅A, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2216oBRSA {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f22932RSAaYb = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Charset f22933oBRSAaY = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0364Yd f22934EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C1340vf f22935ixm = new C1340vf();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f22936zyhKqkFVOX;

    public C2216oBRSA(Context context, InterfaceC0364Yd interfaceC0364Yd) {
        this.f22936zyhKqkFVOX = context;
        this.f22934EcrQTnpuWeUzy = interfaceC0364Yd;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static JSONObject m25313EcrQTnpuWeUzy(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:17.0.1");
            return jSONObject;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m25314fZsNJMl() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m25315lCixm(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m25316DjtfZsNJMl(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static String m25317RSAaYbLdHgwGP(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f22933oBRSAaY));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static long m25318qkFVOXoB(String str) {
        Preconditions.m28476EcrQTnpuWeUzy(f22932RSAaYb.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static JSONObject m25319ixm() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:17.0.1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static byte[] m25320puWeUzyhK(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m25321zyhKqkFVOX(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m25322YbLdHgwGPDjtfZsN(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        String strM25317RSAaYbLdHgwGP = m25317RSAaYbLdHgwGP(httpURLConnection);
        if (TextUtils.isEmpty(strM25317RSAaYbLdHgwGP)) {
            return;
        }
        Log.w("Firebase-Installations", strM25317RSAaYbLdHgwGP);
        Log.w("Firebase-Installations", m25321zyhKqkFVOX(str, str2, str3));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final HttpURLConnection m25323DjtfZs(URL url, String str) throws C2294Cixm {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f22936zyhKqkFVOX.getPackageName());
            InterfaceC1607RSAaYbLdHgwGPD interfaceC1607RSAaYbLdHgwGPD = (InterfaceC1607RSAaYbLdHgwGPD) this.f22934EcrQTnpuWeUzy.get();
            if (interfaceC1607RSAaYbLdHgwGPD != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(interfaceC1607RSAaYbLdHgwGPD.mo22675zyhKqkFVOX()));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e);
                } catch (ExecutionException e2) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e2);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m25327jtfZsNJMlC());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AbstractC1001o m25324RSAaYb(String str, String str2, String str3, String str4, String str5) throws C2294Cixm {
        AbstractC1001o abstractC1001oM25326zyhKq;
        if (!this.f22935ixm.m21661EcrQTnpuWeUzy()) {
            throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
        }
        URL urlM25328qkFVOXoBRSAaY = m25328qkFVOXoBRSAaY(String.format("projects/%s/installations", str3));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM25323DjtfZs = m25323DjtfZs(urlM25328qkFVOXoBRSAaY, str);
            try {
                try {
                    httpURLConnectionM25323DjtfZs.setRequestMethod("POST");
                    httpURLConnectionM25323DjtfZs.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM25323DjtfZs.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m25330zyhKqkFVOX(httpURLConnectionM25323DjtfZs, str2, str4);
                    int responseCode = httpURLConnectionM25323DjtfZs.getResponseCode();
                    this.f22935ixm.m21663jtfZsNJMlC(responseCode);
                    if (m25315lCixm(responseCode)) {
                        abstractC1001oM25326zyhKq = m25326zyhKq(httpURLConnectionM25323DjtfZs);
                    } else {
                        m25322YbLdHgwGPDjtfZsN(httpURLConnectionM25323DjtfZs, str4, str, str3);
                        if (responseCode == 429) {
                            throw new C2294Cixm("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C2294Cixm.zyhKqkFVOX.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m25314fZsNJMl();
                            abstractC1001oM25326zyhKq = AbstractC1001o.m20913zyhKqkFVOX().mo20924oBRSAaY(AbstractC1001o.EcrQTnpuWeUzy.BAD_CONFIG).mo20922zyhKqkFVOX();
                        }
                        httpURLConnectionM25323DjtfZs.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionM25323DjtfZs.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return abstractC1001oM25326zyhKq;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionM25323DjtfZs.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Fm m25325EcrQTnpuWeU(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f22933oBRSAaY));
        Fm.zyhKqkFVOX zyhkqkfvoxM17521zyhKqkFVOX = Fm.m17521zyhKqkFVOX();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                zyhkqkfvoxM17521zyhKqkFVOX.mo17527ixm(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                zyhkqkfvoxM17521zyhKqkFVOX.mo17526RSAaYb(m25318qkFVOXoB(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return zyhkqkfvoxM17521zyhKqkFVOX.mo17525EcrQTnpuWeUzy(Fm.EcrQTnpuWeUzy.OK).mo17528zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final AbstractC1001o m25326zyhKq(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f22933oBRSAaY));
        Fm.zyhKqkFVOX zyhkqkfvoxM17521zyhKqkFVOX = Fm.m17521zyhKqkFVOX();
        AbstractC1001o.zyhKqkFVOX zyhkqkfvoxM20913zyhKqkFVOX = AbstractC1001o.m20913zyhKqkFVOX();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                zyhkqkfvoxM20913zyhKqkFVOX.mo20923jtfZsNJMlC(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                zyhkqkfvoxM20913zyhKqkFVOX.mo20921ixm(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                zyhkqkfvoxM20913zyhKqkFVOX.mo20920RSAaYb(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        zyhkqkfvoxM17521zyhKqkFVOX.mo17527ixm(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        zyhkqkfvoxM17521zyhKqkFVOX.mo17526RSAaYb(m25318qkFVOXoB(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                zyhkqkfvoxM20913zyhKqkFVOX.mo20919EcrQTnpuWeUzy(zyhkqkfvoxM17521zyhKqkFVOX.mo17528zyhKqkFVOX());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return zyhkqkfvoxM20913zyhKqkFVOX.mo20924oBRSAaY(AbstractC1001o.EcrQTnpuWeUzy.OK).mo20922zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m25327jtfZsNJMlC() {
        try {
            Context context = this.f22936zyhKqkFVOX;
            byte[] bArrM28721zyhKqkFVOX = AndroidUtilsLight.m28721zyhKqkFVOX(context, context.getPackageName());
            if (bArrM28721zyhKqkFVOX != null) {
                return Hex.m28758EcrQTnpuWeUzy(bArrM28721zyhKqkFVOX, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f22936zyhKqkFVOX.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ContentValues", "No such package: " + this.f22936zyhKqkFVOX.getPackageName(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final URL m25328qkFVOXoBRSAaY(String str) throws C2294Cixm {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new C2294Cixm(e.getMessage(), C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m25329OXoBRSAaYbL(HttpURLConnection httpURLConnection) throws IOException {
        m25316DjtfZsNJMl(httpURLConnection, m25320puWeUzyhK(m25319ixm()));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m25330zyhKqkFVOX(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        m25316DjtfZsNJMl(httpURLConnection, m25320puWeUzyhK(m25313EcrQTnpuWeUzy(str, str2)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Fm m25331oBRSAaY(String str, String str2, String str3, String str4) throws C2294Cixm {
        Fm fmM25325EcrQTnpuWeU;
        if (!this.f22935ixm.m21661EcrQTnpuWeUzy()) {
            throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
        }
        URL urlM25328qkFVOXoBRSAaY = m25328qkFVOXoBRSAaY(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM25323DjtfZs = m25323DjtfZs(urlM25328qkFVOXoBRSAaY, str);
            try {
                try {
                    httpURLConnectionM25323DjtfZs.setRequestMethod("POST");
                    httpURLConnectionM25323DjtfZs.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM25323DjtfZs.setDoOutput(true);
                    m25329OXoBRSAaYbL(httpURLConnectionM25323DjtfZs);
                    int responseCode = httpURLConnectionM25323DjtfZs.getResponseCode();
                    this.f22935ixm.m21663jtfZsNJMlC(responseCode);
                    if (m25315lCixm(responseCode)) {
                        fmM25325EcrQTnpuWeU = m25325EcrQTnpuWeU(httpURLConnectionM25323DjtfZs);
                    } else {
                        m25322YbLdHgwGPDjtfZsN(httpURLConnectionM25323DjtfZs, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            fmM25325EcrQTnpuWeU = Fm.m17521zyhKqkFVOX().mo17525EcrQTnpuWeUzy(Fm.EcrQTnpuWeUzy.AUTH_ERROR).mo17528zyhKqkFVOX();
                        } else {
                            if (responseCode == 429) {
                                throw new C2294Cixm("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C2294Cixm.zyhKqkFVOX.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                m25314fZsNJMl();
                                fmM25325EcrQTnpuWeU = Fm.m17521zyhKqkFVOX().mo17525EcrQTnpuWeUzy(Fm.EcrQTnpuWeUzy.BAD_CONFIG).mo17528zyhKqkFVOX();
                            }
                            httpURLConnectionM25323DjtfZs.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionM25323DjtfZs.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return fmM25325EcrQTnpuWeU;
                } catch (Throwable th) {
                    httpURLConnectionM25323DjtfZs.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
    }
}
