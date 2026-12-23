package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbf {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzbf f29203zyhKqkFVOX = new zzbc();

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public final boolean equals(Object obj) {
        int iMo30946fZsNJMl;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbf)) {
            return false;
        }
        zzbf zzbfVar = (zzbf) obj;
        if (zzbfVar.mo30791zyhKqkFVOX() == mo30791zyhKqkFVOX() && zzbfVar.mo30790ixm() == mo30790ixm()) {
            zzbe zzbeVar = new zzbe();
            zzbd zzbdVar = new zzbd();
            zzbe zzbeVar2 = new zzbe();
            zzbd zzbdVar2 = new zzbd();
            for (int i = 0; i < mo30791zyhKqkFVOX(); i++) {
                if (!mo30788EcrQTnpuWeUzy(i, zzbeVar, 0L).equals(zzbfVar.mo30788EcrQTnpuWeUzy(i, zzbeVar2, 0L))) {
                    return false;
                }
            }
            for (int i2 = 0; i2 < mo30790ixm(); i2++) {
                if (!mo30789RSAaYb(i2, zzbdVar, true).equals(zzbfVar.mo30789RSAaYb(i2, zzbdVar2, true))) {
                    return false;
                }
            }
            int iMo30951YbLdHgwGPDjtfZsN = mo30951YbLdHgwGPDjtfZsN(true);
            if (iMo30951YbLdHgwGPDjtfZsN == zzbfVar.mo30951YbLdHgwGPDjtfZsN(true) && (iMo30946fZsNJMl = mo30946fZsNJMl(true)) == zzbfVar.mo30946fZsNJMl(true)) {
                while (iMo30951YbLdHgwGPDjtfZsN != iMo30946fZsNJMl) {
                    int iMo30950puWeUzyhK = mo30950puWeUzyhK(iMo30951YbLdHgwGPDjtfZsN, 0, true);
                    if (iMo30950puWeUzyhK != zzbfVar.mo30950puWeUzyhK(iMo30951YbLdHgwGPDjtfZsN, 0, true)) {
                        return false;
                    }
                    iMo30951YbLdHgwGPDjtfZsN = iMo30950puWeUzyhK;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        zzbe zzbeVar = new zzbe();
        zzbd zzbdVar = new zzbd();
        int iMo30791zyhKqkFVOX = mo30791zyhKqkFVOX() + Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
        int i2 = 0;
        while (true) {
            i = iMo30791zyhKqkFVOX * 31;
            if (i2 >= mo30791zyhKqkFVOX()) {
                break;
            }
            iMo30791zyhKqkFVOX = i + mo30788EcrQTnpuWeUzy(i2, zzbeVar, 0L).hashCode();
            i2++;
        }
        int iMo30790ixm = i + mo30790ixm();
        for (int i3 = 0; i3 < mo30790ixm(); i3++) {
            iMo30790ixm = (iMo30790ixm * 31) + mo30789RSAaYb(i3, zzbdVar, true).hashCode();
        }
        int iMo30951YbLdHgwGPDjtfZsN = mo30951YbLdHgwGPDjtfZsN(true);
        while (iMo30951YbLdHgwGPDjtfZsN != -1) {
            iMo30790ixm = (iMo30790ixm * 31) + iMo30951YbLdHgwGPDjtfZsN;
            iMo30951YbLdHgwGPDjtfZsN = mo30950puWeUzyhK(iMo30951YbLdHgwGPDjtfZsN, 0, true);
        }
        return iMo30790ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract zzbe mo30788EcrQTnpuWeUzy(int i, zzbe zzbeVar, long j);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m30945DjtfZs(int i, zzbd zzbdVar, zzbe zzbeVar, int i2, boolean z) {
        int i3 = mo30789RSAaYb(i, zzbdVar, false).f29110ixm;
        if (mo30788EcrQTnpuWeUzy(i3, zzbeVar, 0L).f29156zyhKq != i) {
            return i + 1;
        }
        int iMo30950puWeUzyhK = mo30950puWeUzyhK(i3, i2, z);
        if (iMo30950puWeUzyhK == -1) {
            return -1;
        }
        return mo30788EcrQTnpuWeUzy(iMo30950puWeUzyhK, zzbeVar, 0L).f29151qkFVOXoB;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract zzbd mo30789RSAaYb(int i, zzbd zzbdVar, boolean z);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int mo30946fZsNJMl(boolean z) {
        if (m30953qkFVOXoBRSAaY()) {
            return -1;
        }
        return mo30791zyhKqkFVOX() - 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo30947lCixm(int i, int i2, boolean z) {
        if (i == mo30951YbLdHgwGPDjtfZsN(false)) {
            return -1;
        }
        return i - 1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzbd mo30948RSAaYbLdHgwGP(Object obj, zzbd zzbdVar) {
        return mo30789RSAaYb(mo30793oBRSAaY(obj), zzbdVar, true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Pair m30949qkFVOXoB(zzbe zzbeVar, zzbd zzbdVar, int i, long j) {
        Pair pairM30952zyhKq = m30952zyhKq(zzbeVar, zzbdVar, i, j, 0L);
        pairM30952zyhKq.getClass();
        return pairM30952zyhKq;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract int mo30790ixm();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int mo30950puWeUzyhK(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == mo30946fZsNJMl(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == mo30946fZsNJMl(z) ? mo30951YbLdHgwGPDjtfZsN(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract int mo30791zyhKqkFVOX();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int mo30951YbLdHgwGPDjtfZsN(boolean z) {
        return m30953qkFVOXoBRSAaY() ? -1 : 0;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Pair m30952zyhKq(zzbe zzbeVar, zzbd zzbdVar, int i, long j, long j2) {
        zzgtj.m37384qkFVOXoB(i, mo30791zyhKqkFVOX(), "index");
        mo30788EcrQTnpuWeUzy(i, zzbeVar, j2);
        if (j == -9223372036854775807L) {
            long j3 = zzbeVar.f29155YbLdHgwGPDjtfZsN;
            j = 0;
        }
        int i2 = zzbeVar.f29151qkFVOXoB;
        mo30789RSAaYb(i2, zzbdVar, false);
        while (i2 < zzbeVar.f29156zyhKq) {
            long j4 = zzbdVar.f29114oBRSAaY;
            if (j == 0) {
                break;
            }
            int i3 = i2 + 1;
            long j5 = mo30789RSAaYb(i3, zzbdVar, false).f29114oBRSAaY;
            if (j < 0) {
                break;
            }
            i2 = i3;
        }
        mo30789RSAaYb(i2, zzbdVar, true);
        long j6 = zzbdVar.f29114oBRSAaY;
        long j7 = zzbdVar.f29109RSAaYb;
        if (j7 != -9223372036854775807L) {
            j = Math.min(j, j7 - 1);
        }
        long jMax = Math.max(0L, j);
        Object obj = zzbdVar.f29108EcrQTnpuWeUzy;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract Object mo30792jtfZsNJMlC(int i);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m30953qkFVOXoBRSAaY() {
        return mo30791zyhKqkFVOX() == 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract int mo30793oBRSAaY(Object obj);
}
