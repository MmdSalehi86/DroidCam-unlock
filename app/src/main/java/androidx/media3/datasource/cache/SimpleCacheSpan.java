package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class SimpleCacheSpan extends CacheSpan {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Pattern f8632zyhKqkFVO = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Pattern f8631lCixm = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final Pattern f8633ZsNJMlCixm = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public SimpleCacheSpan(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static SimpleCacheSpan m8767DjtfZs(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, -9223372036854775807L, null);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static SimpleCacheSpan m8768fZsNJMl(File file, long j, long j2, CachedContentIndex cachedContentIndex) {
        String strM8698lCixm;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m8772zyhKqkFVOX(file, cachedContentIndex);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f8633ZsNJMlCixm.matcher(name);
        if (!matcher.matches() || (strM8698lCixm = cachedContentIndex.m8698lCixm(Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher.group(1))))) == null) {
            return null;
        }
        if (j == -1) {
            j = file2.length();
        }
        long j3 = j;
        if (j3 == 0) {
            return null;
        }
        return new SimpleCacheSpan(strM8698lCixm, Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(2))), j3, j2 == -9223372036854775807L ? Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(3))) : j2, file2);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static File m8769EcrQTnpuWeU(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + ".v3.exo");
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static SimpleCacheSpan m8770qkFVOXoB(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, -9223372036854775807L, null);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static SimpleCacheSpan m8771YbLdHgwGPDjtfZsN(File file, long j, CachedContentIndex cachedContentIndex) {
        return m8768fZsNJMl(file, j, -9223372036854775807L, cachedContentIndex);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static File m8772zyhKqkFVOX(File file, CachedContentIndex cachedContentIndex) {
        String strM8417bLdHgwGPDjt;
        String name = file.getName();
        Matcher matcher = f8631lCixm.matcher(name);
        if (matcher.matches()) {
            strM8417bLdHgwGPDjt = Util.m8417bLdHgwGPDjt((String) Assertions.m8066oBRSAaY(matcher.group(1)));
        } else {
            matcher = f8632zyhKqkFVO.matcher(name);
            strM8417bLdHgwGPDjt = matcher.matches() ? (String) Assertions.m8066oBRSAaY(matcher.group(1)) : null;
        }
        if (strM8417bLdHgwGPDjt == null) {
            return null;
        }
        File fileM8769EcrQTnpuWeU = m8769EcrQTnpuWeU((File) Assertions.m8060lCixm(file.getParentFile()), cachedContentIndex.m8706oBRSAaY(strM8417bLdHgwGPDjt), Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(2))), Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(3))));
        if (file.renameTo(fileM8769EcrQTnpuWeU)) {
            return fileM8769EcrQTnpuWeU;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SimpleCacheSpan m8773lCixm(File file, long j) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8568RSAaY);
        return new SimpleCacheSpan(this.f8572hKqkFVOX, this.f8569EcrQTnpuWeUz, this.f8567VOXoBRSAa, j, file);
    }
}
