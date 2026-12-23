package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzepf f37932EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f37934lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfsc f37935ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f37936puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Clock f37937zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzelx f37938jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f37939qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final LinkedHashMap f37933RSAaYb = new LinkedHashMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f37940oBRSAaY = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29943hKqkFVOXoBRS)).booleanValue();

    public zzepd(Clock clock, zzepf zzepfVar, zzelx zzelxVar, zzfsc zzfscVar) {
        this.f37937zyhKqkFVOX = clock;
        this.f37932EcrQTnpuWeUzy = zzepfVar;
        this.f37938jtfZsNJMlC = zzelxVar;
        this.f37935ixm = zzfscVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m35015EcrQTnpuWeUzy() {
        this.f37936puWeUzyhK = this.f37937zyhKqkFVOX.mo28735EcrQTnpuWeUzy() - this.f37934lCixm;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ zzfsc m35016DjtfZs() {
        return this.f37935ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m35017RSAaYb(zzfkf zzfkfVar) {
        try {
            this.f37936puWeUzyhK = this.f37937zyhKqkFVOX.mo28735EcrQTnpuWeUzy() - this.f37934lCixm;
            if (zzfkfVar != null) {
                this.f37938jtfZsNJMlC.m34938lCixm(zzfkfVar);
            }
            this.f37939qkFVOXoBRSAaY = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ Clock m35018fZsNJMl() {
        return this.f37937zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ boolean m35019EcrQTnpuWeU() {
        return this.f37939qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ zzelx m35021RSAaYbLdHgwGP() {
        return this.f37938jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ LinkedHashMap m35022qkFVOXoB() {
        return this.f37933RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m35023ixm(List list) {
        this.f37934lCixm = this.f37937zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfkf zzfkfVar = (zzfkf) it.next();
            String str = zzfkfVar.f39320sNJMlCixm;
            if (!TextUtils.isEmpty(str)) {
                this.f37933RSAaYb.put(zzfkfVar, new zzepc(str, zzfkfVar.f39342zyhK, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized long m35024puWeUzyhK() {
        return this.f37936puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35025zyhKqkFVOX() {
        this.f37934lCixm = this.f37937zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ zzepf m35026YbLdHgwGPDjtfZsN() {
        return this.f37932EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ boolean m35027zyhKq() {
        return this.f37940oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m35028jtfZsNJMlC(zzfkf zzfkfVar) {
        zzepc zzepcVar = (zzepc) this.f37933RSAaYb.get(zzfkfVar);
        if (zzepcVar == null || this.f37939qkFVOXoBRSAaY) {
            return;
        }
        zzepcVar.f37929ixm = 8;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized String m35029qkFVOXoBRSAaY() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f37933RSAaYb.entrySet().iterator();
            while (it.hasNext()) {
                zzepc zzepcVar = (zzepc) ((Map.Entry) it.next()).getValue();
                if (zzepcVar.f37929ixm != Integer.MAX_VALUE) {
                    arrayList.add(zzepcVar.toString());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return TextUtils.join("_", arrayList);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized boolean m35020lCixm(zzfkf zzfkfVar) {
        zzepc zzepcVar = (zzepc) this.f37933RSAaYb.get(zzfkfVar);
        if (zzepcVar == null) {
            return false;
        }
        return zzepcVar.f37929ixm == 8;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m35031oBRSAaY(zzfkq zzfkqVar, zzfkf zzfkfVar, InterfaceFutureC0647g3 interfaceFutureC0647g3, zzfry zzfryVar) {
        zzfki zzfkiVar = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy;
        long jMo28735EcrQTnpuWeUzy = this.f37937zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
        String str = zzfkfVar.f39320sNJMlCixm;
        if (str != null) {
            this.f37933RSAaYb.put(zzfkfVar, new zzepc(str, zzfkfVar.f39342zyhK, 9, 0L, null));
            zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3, new zzepb(this, jMo28735EcrQTnpuWeUzy, zzfkiVar, zzfkfVar, str, zzfryVar, zzfkqVar), zzcfr.f31540puWeUzyhK);
        }
        return interfaceFutureC0647g3;
    }
}
