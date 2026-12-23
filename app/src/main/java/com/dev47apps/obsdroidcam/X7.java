package com.dev47apps.obsdroidcam;

import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class X7 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f18143EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String[] f18144RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f18145ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f18146zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zyhKqkFVOX f18142oBRSAaY = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Pattern f18140jtfZsNJMlC = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Pattern f18141qkFVOXoBRSAaY = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.X7$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final X7 m19335EcrQTnpuWeUzy(String str) {
            N.m18278jtfZsNJMlC(str, "<this>");
            try {
                return m19336zyhKqkFVOX(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final X7 m19336zyhKqkFVOX(String str) {
            N.m18278jtfZsNJMlC(str, "<this>");
            Matcher matcher = X7.f18140jtfZsNJMlC.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String strGroup = matcher.group(1);
            N.m18281oBRSAaY(strGroup, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            N.m18281oBRSAaY(locale, "US");
            String lowerCase = strGroup.toLowerCase(locale);
            N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            N.m18281oBRSAaY(strGroup2, "typeSubtype.group(2)");
            N.m18281oBRSAaY(locale, "US");
            String lowerCase2 = strGroup2.toLowerCase(locale);
            N.m18281oBRSAaY(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = X7.f18141qkFVOXoBRSAaY.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (Mk.m18203OXoBRSAa(strGroup4, "'", false, 2, null) && Mk.m18210hKqkFVOX(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        N.m18281oBRSAaY(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new X7(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public zyhKqkFVOX() {
        }
    }

    public /* synthetic */ X7(String str, String str2, String str3, String[] strArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(str, str2, str3, strArr);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Charset m19330RSAaYb(X7 x7, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return x7.m19333ixm(charset);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final X7 m19332jtfZsNJMlC(String str) {
        return f18142oBRSAaY.m19335EcrQTnpuWeUzy(str);
    }

    public boolean equals(Object obj) {
        return (obj instanceof X7) && N.m18265EcrQTnpuWeUzy(((X7) obj).f18146zyhKqkFVOX, this.f18146zyhKqkFVOX);
    }

    public int hashCode() {
        return this.f18146zyhKqkFVOX.hashCode();
    }

    public String toString() {
        return this.f18146zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Charset m19333ixm(Charset charset) {
        String strM19334oBRSAaY = m19334oBRSAaY("charset");
        if (strM19334oBRSAaY == null) {
            return charset;
        }
        try {
            return Charset.forName(strM19334oBRSAaY);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public X7(String str, String str2, String str3, String[] strArr) {
        this.f18146zyhKqkFVOX = str;
        this.f18143EcrQTnpuWeUzy = str2;
        this.f18145ixm = str3;
        this.f18144RSAaYb = strArr;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m19334oBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, GbCuehJmsKna.YNIibhBWqsqCv);
        int i = 0;
        int iM22018EcrQTnpuWeUzy = AbstractC1518zd.m22018EcrQTnpuWeUzy(0, this.f18144RSAaYb.length - 1, 2);
        if (iM22018EcrQTnpuWeUzy < 0) {
            return null;
        }
        while (true) {
            int i2 = i + 2;
            if (Mk.m18205EcrQTnpuWeUz(this.f18144RSAaYb[i], str, true)) {
                return this.f18144RSAaYb[i + 1];
            }
            if (i == iM22018EcrQTnpuWeUzy) {
                return null;
            }
            i = i2;
        }
    }
}
