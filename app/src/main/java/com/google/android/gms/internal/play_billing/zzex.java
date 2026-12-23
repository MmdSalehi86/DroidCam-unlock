package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class zzex {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzex f47081RSAaYb = new zzex(true);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f47082EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f47083ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhb f47084zyhKqkFVOX = new zzgw();

    private zzex() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m44193EcrQTnpuWeUzy(zzhq zzhqVar, Object obj) {
        int iMo44102qkFVOXoBRSAaY;
        int iM44135EcrQTnpuWeUz;
        zzhq zzhqVar2 = zzhq.f47249VOXoBRSAa;
        zzhr zzhrVar = zzhr.INT;
        switch (zzhqVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = zzen.f47068EcrQTnpuWeUzy;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = zzen.f47068EcrQTnpuWeUzy;
                return 4;
            case 2:
                return zzen.m44136zyhKqkFVOX(((Long) obj).longValue());
            case 3:
                return zzen.m44136zyhKqkFVOX(((Long) obj).longValue());
            case 4:
                return zzen.m44136zyhKqkFVOX(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = zzen.f47068EcrQTnpuWeUzy;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = zzen.f47068EcrQTnpuWeUzy;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = zzen.f47068EcrQTnpuWeUzy;
                return 1;
            case 8:
                if (!(obj instanceof zzeg)) {
                    return zzen.m44138hKqkFVOX((String) obj);
                }
                Logger logger6 = zzen.f47068EcrQTnpuWeUzy;
                iMo44102qkFVOXoBRSAaY = ((zzeg) obj).mo44102qkFVOXoBRSAaY();
                iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY);
                break;
                break;
            case 9:
                return ((zzgj) obj).mo44239lCixm();
            case 10:
                if (!(obj instanceof zzft)) {
                    return zzen.m44137AaYbLdHgwGPDjtfZ((zzgj) obj);
                }
                iMo44102qkFVOXoBRSAaY = ((zzft) obj).m44265zyhKqkFVOX();
                iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY);
                break;
                break;
            case 11:
                if (!(obj instanceof zzeg)) {
                    Logger logger7 = zzen.f47068EcrQTnpuWeUzy;
                    iMo44102qkFVOXoBRSAaY = ((byte[]) obj).length;
                    iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY);
                } else {
                    Logger logger8 = zzen.f47068EcrQTnpuWeUzy;
                    iMo44102qkFVOXoBRSAaY = ((zzeg) obj).mo44102qkFVOXoBRSAaY();
                    iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY);
                }
                break;
            case 12:
                return zzen.m44135EcrQTnpuWeUz(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzfi ? zzen.m44136zyhKqkFVOX(((zzfi) obj).mo44257zyhKqkFVOX()) : zzen.m44136zyhKqkFVOX(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = zzen.f47068EcrQTnpuWeUzy;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = zzen.f47068EcrQTnpuWeUzy;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzen.m44135EcrQTnpuWeUz((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzen.m44136zyhKqkFVOX((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM44135EcrQTnpuWeUz + iMo44102qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final int m44194DjtfZs(Map.Entry entry) {
        int i;
        int iM44135EcrQTnpuWeUz;
        int iM44135EcrQTnpuWeUz2;
        zzew zzewVar = (zzew) entry.getKey();
        Object value = entry.getValue();
        if (zzewVar.zzc() != zzhr.MESSAGE || zzewVar.mo44190ixm() || zzewVar.mo44192qkFVOXoBRSAaY()) {
            return m44197ixm(zzewVar, value);
        }
        if (value instanceof zzft) {
            int iMo44191zyhKqkFVOX = ((zzew) entry.getKey()).mo44191zyhKqkFVOX();
            int iM44135EcrQTnpuWeUz3 = zzen.m44135EcrQTnpuWeUz(8);
            i = iM44135EcrQTnpuWeUz3 + iM44135EcrQTnpuWeUz3;
            iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(16) + zzen.m44135EcrQTnpuWeUz(iMo44191zyhKqkFVOX);
            int iM44135EcrQTnpuWeUz4 = zzen.m44135EcrQTnpuWeUz(24);
            int iM44265zyhKqkFVOX = ((zzft) value).m44265zyhKqkFVOX();
            iM44135EcrQTnpuWeUz2 = iM44135EcrQTnpuWeUz4 + zzen.m44135EcrQTnpuWeUz(iM44265zyhKqkFVOX) + iM44265zyhKqkFVOX;
        } else {
            int iMo44191zyhKqkFVOX2 = ((zzew) entry.getKey()).mo44191zyhKqkFVOX();
            int iM44135EcrQTnpuWeUz5 = zzen.m44135EcrQTnpuWeUz(8);
            i = iM44135EcrQTnpuWeUz5 + iM44135EcrQTnpuWeUz5;
            iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(16) + zzen.m44135EcrQTnpuWeUz(iMo44191zyhKqkFVOX2);
            iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(24) + zzen.m44137AaYbLdHgwGPDjtfZ((zzgj) value);
        }
        return i + iM44135EcrQTnpuWeUz + iM44135EcrQTnpuWeUz2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m44195fZsNJMl(Map.Entry entry) {
        zzew zzewVar = (zzew) entry.getKey();
        if (zzewVar.zzc() != zzhr.MESSAGE) {
            return true;
        }
        if (!zzewVar.mo44190ixm()) {
            return m44199YbLdHgwGPDjtfZsN(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m44199YbLdHgwGPDjtfZsN(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final void m44196qkFVOXoB(zzew zzewVar, Object obj) {
        boolean z;
        zzewVar.mo44189EcrQTnpuWeUzy();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        obj.getClass();
        zzhq zzhqVar = zzhq.f47249VOXoBRSAa;
        zzhr zzhrVar = zzhr.INT;
        switch (r0.m44456RSAaYb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzeg) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzfi)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzgj) || (obj instanceof zzft)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.mo44191zyhKqkFVOX()), zzewVar.mo44189EcrQTnpuWeUzy().m44456RSAaYb(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m44197ixm(zzew zzewVar, Object obj) {
        zzhq zzhqVarMo44189EcrQTnpuWeUzy = zzewVar.mo44189EcrQTnpuWeUzy();
        int iMo44191zyhKqkFVOX = zzewVar.mo44191zyhKqkFVOX();
        if (!zzewVar.mo44190ixm()) {
            return m44198zyhKqkFVOX(zzhqVarMo44189EcrQTnpuWeUzy, iMo44191zyhKqkFVOX, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzewVar.mo44192qkFVOXoBRSAaY()) {
            int iM44198zyhKqkFVOX = 0;
            while (i < size) {
                iM44198zyhKqkFVOX += m44198zyhKqkFVOX(zzhqVarMo44189EcrQTnpuWeUzy, iMo44191zyhKqkFVOX, list.get(i));
                i++;
            }
            return iM44198zyhKqkFVOX;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM44193EcrQTnpuWeUzy = 0;
        while (i < size) {
            iM44193EcrQTnpuWeUzy += m44193EcrQTnpuWeUzy(zzhqVarMo44189EcrQTnpuWeUzy, list.get(i));
            i++;
        }
        return zzen.m44135EcrQTnpuWeUz(iMo44191zyhKqkFVOX << 3) + iM44193EcrQTnpuWeUzy + zzen.m44135EcrQTnpuWeUz(iM44193EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m44198zyhKqkFVOX(zzhq zzhqVar, int i, Object obj) {
        int iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(i << 3);
        if (zzhqVar == zzhq.f47251XoBRSAaYbLdHgw) {
            iM44135EcrQTnpuWeUz += iM44135EcrQTnpuWeUz;
        }
        return iM44135EcrQTnpuWeUz + m44193EcrQTnpuWeUzy(zzhqVar, obj);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m44199YbLdHgwGPDjtfZsN(Object obj) {
        if (obj instanceof zzgk) {
            return ((zzgk) obj).mo44223qkFVOXoB();
        }
        if (obj instanceof zzft) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzex m44200oBRSAaY() {
        return f47081RSAaYb;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzex zzexVar = new zzex();
        zzhb zzhbVar = this.f47084zyhKqkFVOX;
        int iM44388ixm = zzhbVar.m44388ixm();
        for (int i = 0; i < iM44388ixm; i++) {
            Map.Entry entryM44391qkFVOXoBRSAaY = zzhbVar.m44391qkFVOXoBRSAaY(i);
            zzexVar.m44203puWeUzyhK((zzew) ((zzgx) entryM44391qkFVOXoBRSAaY).m44376RSAaYb(), entryM44391qkFVOXoBRSAaY.getValue());
        }
        for (Map.Entry entry : zzhbVar.m44383RSAaYb()) {
            zzexVar.m44203puWeUzyhK((zzew) entry.getKey(), entry.getValue());
        }
        zzexVar.f47083ixm = this.f47083ixm;
        return zzexVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzex) {
            return this.f47084zyhKqkFVOX.equals(((zzex) obj).f47084zyhKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47084zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m44201RSAaYb() {
        zzhb zzhbVar = this.f47084zyhKqkFVOX;
        int iM44388ixm = zzhbVar.m44388ixm();
        int iM44194DjtfZs = 0;
        for (int i = 0; i < iM44388ixm; i++) {
            iM44194DjtfZs += m44194DjtfZs(zzhbVar.m44391qkFVOXoBRSAaY(i));
        }
        Iterator it = zzhbVar.m44383RSAaYb().iterator();
        while (it.hasNext()) {
            iM44194DjtfZs += m44194DjtfZs((Map.Entry) it.next());
        }
        return iM44194DjtfZs;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m44202lCixm() {
        zzhb zzhbVar = this.f47084zyhKqkFVOX;
        int iM44388ixm = zzhbVar.m44388ixm();
        for (int i = 0; i < iM44388ixm; i++) {
            if (!m44195fZsNJMl(zzhbVar.m44391qkFVOXoBRSAaY(i))) {
                return false;
            }
        }
        Iterator it = zzhbVar.m44383RSAaYb().iterator();
        while (it.hasNext()) {
            if (!m44195fZsNJMl((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m44203puWeUzyhK(zzew zzewVar, Object obj) {
        if (!zzewVar.mo44190ixm()) {
            m44196qkFVOXoB(zzewVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                m44196qkFVOXoB(zzewVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzft) {
            this.f47083ixm = true;
        }
        this.f47084zyhKqkFVOX.put(zzewVar, obj);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Iterator m44204jtfZsNJMlC() {
        zzhb zzhbVar = this.f47084zyhKqkFVOX;
        if (zzhbVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f47083ixm ? new zzfr(zzhbVar.entrySet().iterator()) : zzhbVar.entrySet().iterator();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44205qkFVOXoBRSAaY() {
        if (this.f47082EcrQTnpuWeUzy) {
            return;
        }
        zzhb zzhbVar = this.f47084zyhKqkFVOX;
        int iM44388ixm = zzhbVar.m44388ixm();
        for (int i = 0; i < iM44388ixm; i++) {
            Object value = zzhbVar.m44391qkFVOXoBRSAaY(i).getValue();
            if (value instanceof zzfg) {
                ((zzfg) value).m44240RSAaY();
            }
        }
        Iterator it = zzhbVar.m44383RSAaYb().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzfg) {
                ((zzfg) value2).m44240RSAaY();
            }
        }
        zzhbVar.mo44374zyhKqkFVOX();
        this.f47082EcrQTnpuWeUzy = true;
    }

    public zzex(boolean z) {
        m44205qkFVOXoBRSAaY();
        m44205qkFVOXoBRSAaY();
    }
}
