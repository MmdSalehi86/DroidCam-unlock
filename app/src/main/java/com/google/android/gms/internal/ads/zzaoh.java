package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27714EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27715ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f27716zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f27709RSAaYb = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzgww f27713oBRSAaY = zzgww.m37600zyhKqkFVOX("auto", "none");

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzgww f27711jtfZsNJMlC = zzgww.m37599OXoBRSAaYbL("dot", "sesame", "circle");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final zzgww f27712qkFVOXoBRSAaY = zzgww.m37600zyhKqkFVOX("filled", "open");

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzgww f27710puWeUzyhK = zzgww.m37599OXoBRSAaYbL("after", "before", "outside");

    public zzaoh(int i, int i2, int i3) {
        this.f27716zyhKqkFVOX = i;
        this.f27714EcrQTnpuWeUzy = i2;
        this.f27715ixm = i3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaoh m29804zyhKqkFVOX(String str) {
        int i;
        if (str == null) {
            return null;
        }
        String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(str.trim());
        if (strM37360zyhKqkFVOX.isEmpty()) {
            return null;
        }
        zzgww zzgwwVarM37597AaYbLdHgwGPDjtfZ = zzgww.m37597AaYbLdHgwGPDjtfZ(TextUtils.split(strM37360zyhKqkFVOX, f27709RSAaYb));
        String str2 = (String) zzgxa.m37607EcrQTnpuWeUzy(zzgyw.m37641zyhKqkFVOX(f27710puWeUzyhK, zzgwwVarM37597AaYbLdHgwGPDjtfZ), "outside");
        int iHashCode = str2.hashCode();
        int i2 = 1;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                i = 2;
            } else {
                i = 1;
            }
        } else if (str2.equals("outside")) {
            i = -2;
        } else {
            i = 1;
        }
        zzgyv zzgyvVarM37641zyhKqkFVOX = zzgyw.m37641zyhKqkFVOX(f27713oBRSAaY, zzgwwVarM37597AaYbLdHgwGPDjtfZ);
        int i3 = 0;
        if (zzgyvVarM37641zyhKqkFVOX.isEmpty()) {
            zzgyv zzgyvVarM37641zyhKqkFVOX2 = zzgyw.m37641zyhKqkFVOX(f27712qkFVOXoBRSAaY, zzgwwVarM37597AaYbLdHgwGPDjtfZ);
            zzgyv zzgyvVarM37641zyhKqkFVOX3 = zzgyw.m37641zyhKqkFVOX(f27711jtfZsNJMlC, zzgwwVarM37597AaYbLdHgwGPDjtfZ);
            if (zzgyvVarM37641zyhKqkFVOX2.isEmpty() && zzgyvVarM37641zyhKqkFVOX3.isEmpty()) {
                i2 = -1;
            } else {
                String str3 = (String) zzgxa.m37607EcrQTnpuWeUzy(zzgyvVarM37641zyhKqkFVOX2, "filled");
                i3 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzgxa.m37607EcrQTnpuWeUzy(zzgyvVarM37641zyhKqkFVOX3, pMSxj.NcVgzlV);
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i2 = 2;
                    }
                } else if (str4.equals("sesame")) {
                    i2 = 3;
                }
            }
        } else {
            String str5 = (String) zzgyvVarM37641zyhKqkFVOX.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i2 = 0;
            } else {
                i2 = -1;
            }
        }
        return new zzaoh(i2, i3, i);
    }
}
