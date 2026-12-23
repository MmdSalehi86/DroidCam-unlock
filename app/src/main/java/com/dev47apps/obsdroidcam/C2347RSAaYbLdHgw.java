package com.dev47apps.obsdroidcam;

import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2347RSAaYbLdHgw {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Map f23129ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C2347RSAaYbLdHgw f23130zyhKqkFVOX = new C2347RSAaYbLdHgw();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final CopyOnWriteArraySet f23128EcrQTnpuWeUzy = new CopyOnWriteArraySet();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = C0333Ua.class.getPackage();
        String name = r2 == null ? null : r2.getName();
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C0333Ua.class.getName();
        N.m18281oBRSAaY(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C2418Cixm.class.getName();
        N.m18281oBRSAaY(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = Ml.class.getName();
        N.m18281oBRSAaY(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f23129ixm = V4.m19177EcrQTnpuWeU(linkedHashMap);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m25577EcrQTnpuWeUzy() {
        for (Map.Entry entry : f23129ixm.entrySet()) {
            m25579ixm((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m25578RSAaYb(String str) {
        String str2 = (String) f23129ixm.get(str);
        return str2 == null ? Rk.m18721sNJMlCixm(str, 23) : str2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m25579ixm(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (f23128EcrQTnpuWeUzy.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(C1884HgwGPDjtfZsNJM.f21786zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m25580zyhKqkFVOX(String str, int i, String str2, Throwable th) {
        int iMin;
        N.m18278jtfZsNJMlC(str, "loggerName");
        N.m18278jtfZsNJMlC(str2, "message");
        String strM25578RSAaYb = m25578RSAaYb(str);
        if (Log.isLoggable(strM25578RSAaYb, i)) {
            if (th != null) {
                str2 = str2 + '\n' + ((Object) Log.getStackTraceString(th));
            }
            String str3 = str2;
            int length = str3.length();
            int i2 = 0;
            while (i2 < length) {
                int iM18519Cixm = Pk.m18519Cixm(str3, '\n', i2, false, 4, null);
                if (iM18519Cixm == -1) {
                    iM18519Cixm = length;
                }
                while (true) {
                    iMin = Math.min(iM18519Cixm, i2 + Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE);
                    String strSubstring = str3.substring(i2, iMin);
                    N.m18281oBRSAaY(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i, strM25578RSAaYb, strSubstring);
                    if (iMin >= iM18519Cixm) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
