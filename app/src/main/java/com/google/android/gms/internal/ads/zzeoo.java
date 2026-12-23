package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzeoo {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzepd f37839fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f37840lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhcp f37841ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f37842puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzfkf f37844YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzepe f37845jtfZsNJMlC;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f37843zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f37836EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f37838RSAaYb = new ArrayList();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Set f37847oBRSAaY = new HashSet();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f37846qkFVOXoBRSAaY = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f37837DjtfZs = false;

    public zzeoo(zzfkq zzfkqVar, zzepd zzepdVar, zzhcp zzhcpVar) {
        this.f37840lCixm = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39392OXoBRSAaYbL;
        this.f37839fZsNJMl = zzepdVar;
        this.f37841ixm = zzhcpVar;
        this.f37842puWeUzyhK = zzepk.m35035zyhKqkFVOX(zzfkqVar);
        List list = zzfkqVar.f39408EcrQTnpuWeUzy.f39407zyhKqkFVOX;
        for (int i = 0; i < list.size(); i++) {
            this.f37843zyhKqkFVOX.put((zzfkf) list.get(i), Integer.valueOf(i));
        }
        this.f37836EcrQTnpuWeUzy.addAll(list);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m34996EcrQTnpuWeUzy(zzepe zzepeVar, zzfkf zzfkfVar) {
        this.f37837DjtfZs = false;
        this.f37838RSAaYb.remove(zzfkfVar);
        if (m34997RSAaYb()) {
            zzepeVar.mo33413qkFVOXoB();
            return;
        }
        Integer num = (Integer) this.f37843zyhKqkFVOX.get(zzfkfVar);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.f37846qkFVOXoBRSAaY) {
            this.f37839fZsNJMl.m35028jtfZsNJMlC(zzfkfVar);
            return;
        }
        if (this.f37845jtfZsNJMlC != null) {
            this.f37839fZsNJMl.m35028jtfZsNJMlC(this.f37844YbLdHgwGPDjtfZsN);
        }
        this.f37846qkFVOXoBRSAaY = iIntValue;
        this.f37845jtfZsNJMlC = zzepeVar;
        this.f37844YbLdHgwGPDjtfZsN = zzfkfVar;
        if (m35000puWeUzyhK()) {
            return;
        }
        m34998lCixm();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized boolean m34997RSAaYb() {
        return this.f37841ixm.isDone();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized void m34998lCixm() {
        this.f37839fZsNJMl.m35017RSAaYb(this.f37844YbLdHgwGPDjtfZsN);
        zzepe zzepeVar = this.f37845jtfZsNJMlC;
        if (zzepeVar != null) {
            this.f37841ixm.mo36787fZsNJMl(zzepeVar);
        } else {
            this.f37841ixm.mo36788YbLdHgwGPDjtfZsN(new zzeph(3, this.f37842puWeUzyhK));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m34999ixm(Throwable th, zzfkf zzfkfVar) {
        this.f37837DjtfZs = false;
        this.f37838RSAaYb.remove(zzfkfVar);
        this.f37847oBRSAaY.remove(zzfkfVar.f39344sNJMlC);
        if (m34997RSAaYb() || m35000puWeUzyhK()) {
            return;
        }
        m34998lCixm();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized boolean m35000puWeUzyhK() {
        return m35002jtfZsNJMlC(true) || m35003qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized zzfkf m35001zyhKqkFVOX() {
        try {
            if (m35004oBRSAaY()) {
                int i = 0;
                while (true) {
                    List list = this.f37836EcrQTnpuWeUzy;
                    if (i >= list.size()) {
                        break;
                    }
                    zzfkf zzfkfVar = (zzfkf) list.get(i);
                    String str = zzfkfVar.f39344sNJMlC;
                    Set set = this.f37847oBRSAaY;
                    if (!set.contains(str)) {
                        if (zzfkfVar.f39366oBRSAaYbLdHgwGPD) {
                            this.f37837DjtfZs = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            set.add(str);
                        }
                        this.f37838RSAaYb.add(zzfkfVar);
                        return (zzfkf) list.remove(i);
                    }
                    i++;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized boolean m35002jtfZsNJMlC(boolean z) {
        try {
            for (zzfkf zzfkfVar : this.f37836EcrQTnpuWeUzy) {
                Integer num = (Integer) this.f37843zyhKqkFVOX.get(zzfkfVar);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z || !this.f37847oBRSAaY.contains(zzfkfVar.f39344sNJMlC)) {
                    int i = this.f37846qkFVOXoBRSAaY;
                    if (iIntValue < i) {
                        return true;
                    }
                    if (iIntValue > i) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized boolean m35003qkFVOXoBRSAaY() {
        try {
            Iterator it = this.f37838RSAaYb.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) this.f37843zyhKqkFVOX.get((zzfkf) it.next());
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.f37846qkFVOXoBRSAaY) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized boolean m35004oBRSAaY() {
        if (this.f37837DjtfZs) {
            return false;
        }
        List list = this.f37836EcrQTnpuWeUzy;
        if (!list.isEmpty() && ((zzfkf) list.get(0)).f39366oBRSAaYbLdHgwGPD && !this.f37838RSAaYb.isEmpty()) {
            return false;
        }
        if (!m34997RSAaYb()) {
            List list2 = this.f37838RSAaYb;
            if (list2.size() < this.f37840lCixm && m35002jtfZsNJMlC(false)) {
                return true;
            }
        }
        return false;
    }
}
