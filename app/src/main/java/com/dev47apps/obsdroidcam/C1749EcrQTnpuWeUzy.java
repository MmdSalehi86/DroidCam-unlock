package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1749EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f21397EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f21398zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (!(obj instanceof C1749EcrQTnpuWeUzy)) {
            return false;
        }
        C1749EcrQTnpuWeUzy c1749EcrQTnpuWeUzy = (C1749EcrQTnpuWeUzy) obj;
        return N.m18265EcrQTnpuWeUzy(c1749EcrQTnpuWeUzy.f21398zyhKqkFVOX, this.f21398zyhKqkFVOX) && N.m18265EcrQTnpuWeUzy(c1749EcrQTnpuWeUzy.f21397EcrQTnpuWeUzy, this.f21397EcrQTnpuWeUzy);
    }

    public int hashCode() {
        return ((899 + this.f21398zyhKqkFVOX.hashCode()) * 31) + this.f21397EcrQTnpuWeUzy.hashCode();
    }

    public String toString() {
        return this.f21398zyhKqkFVOX + " authParams=" + this.f21397EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m23334EcrQTnpuWeUzy() {
        return (String) this.f21397EcrQTnpuWeUzy.get("realm");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m23335ixm() {
        return this.f21398zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Charset m23336zyhKqkFVOX() {
        String str = (String) this.f21397EcrQTnpuWeUzy.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                N.m18281oBRSAaY(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        N.m18281oBRSAaY(charset, "ISO_8859_1");
        return charset;
    }

    public C1749EcrQTnpuWeUzy(String str, Map map) {
        String lowerCase;
        N.m18278jtfZsNJMlC(str, "scheme");
        N.m18278jtfZsNJMlC(map, "authParams");
        this.f21398zyhKqkFVOX = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 == null) {
                lowerCase = null;
            } else {
                Locale locale = Locale.US;
                N.m18281oBRSAaY(locale, dlDaqGe.YcwsaDqFYFhO);
                lowerCase = str2.toLowerCase(locale);
                N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            linkedHashMap.put(lowerCase, str3);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        N.m18281oBRSAaY(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f21397EcrQTnpuWeUzy = mapUnmodifiableMap;
    }
}
