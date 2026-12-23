package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1497z0 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f20387zyhKqkFVOX;

    public C1497z0(String str) {
        this.f20387zyhKqkFVOX = (String) AbstractC0342Vc.m19211fZsNJMl(str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static C1497z0 m21980jtfZsNJMlC(char c) {
        return new C1497z0(String.valueOf(c));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static C1497z0 m21981qkFVOXoBRSAaY(String str) {
        return new C1497z0(str);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final StringBuilder m21982EcrQTnpuWeUzy(StringBuilder sb, Iterable iterable) {
        return m21984ixm(sb, iterable.iterator());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m21983RSAaYb(Iterable iterable) {
        return m21987oBRSAaY(iterable.iterator());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final StringBuilder m21984ixm(StringBuilder sb, Iterator it) {
        try {
            m21986zyhKqkFVOX(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public CharSequence m21985puWeUzyhK(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Appendable m21986zyhKqkFVOX(Appendable appendable, Iterator it) throws IOException {
        AbstractC0342Vc.m19211fZsNJMl(appendable);
        if (it.hasNext()) {
            appendable.append(m21985puWeUzyhK(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f20387zyhKqkFVOX);
                appendable.append(m21985puWeUzyhK(it.next()));
            }
        }
        return appendable;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m21987oBRSAaY(Iterator it) {
        return m21984ixm(new StringBuilder(), it).toString();
    }
}
