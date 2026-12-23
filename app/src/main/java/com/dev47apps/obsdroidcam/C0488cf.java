package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0488cf implements Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zyhKqkFVOX f18536EcrQTnpuWeUz = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Pattern f18537hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.cf$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public C0488cf(Pattern pattern) {
        N.m18278jtfZsNJMlC(pattern, "nativePattern");
        this.f18537hKqkFVOX = pattern;
    }

    public String toString() {
        String string = this.f18537hKqkFVOX.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m19754EcrQTnpuWeUzy(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "input");
        return this.f18537hKqkFVOX.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List m19755RSAaYb(CharSequence charSequence, int i) {
        N.m18278jtfZsNJMlC(charSequence, "input");
        Pk.m18500LdHgwGPDj(i);
        Matcher matcher = this.f18537hKqkFVOX.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return AbstractC1959MlCi.m24248RSAaYb(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? AbstractC0218Fe.m17452RSAaYb(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m19756ixm(CharSequence charSequence, String str) {
        N.m18278jtfZsNJMlC(charSequence, "input");
        N.m18278jtfZsNJMlC(str, "replacement");
        String strReplaceAll = this.f18537hKqkFVOX.matcher(charSequence).replaceAll(str);
        N.m18281oBRSAaY(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m19757zyhKqkFVOX(CharSequence charSequence) {
        N.m18278jtfZsNJMlC(charSequence, "input");
        return this.f18537hKqkFVOX.matcher(charSequence).find();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0488cf(String str) {
        N.m18278jtfZsNJMlC(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        N.m18281oBRSAaY(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
