package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelx {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f37594ixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzfki f37593RSAaYb = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzfkf f37597oBRSAaY = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzv f37596jtfZsNJMlC = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f37592EcrQTnpuWeUzy = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f37595zyhKqkFVOX = Collections.synchronizedList(new ArrayList());

    public zzelx(String str) {
        this.f37594ixm = str;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static String m34934DjtfZs(zzfkf zzfkfVar) {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29947oBRSAa)).booleanValue() ? zzfkfVar.f39367oBRSAaYb : zzfkfVar.f39320sNJMlCixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34935EcrQTnpuWeUzy(zzfkf zzfkfVar) {
        m34937fZsNJMl(zzfkfVar, this.f37595zyhKqkFVOX.size());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34936RSAaYb(zzfkf zzfkfVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar) {
        m34942YbLdHgwGPDjtfZsN(zzfkfVar, j, null, true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized void m34937fZsNJMl(zzfkf zzfkfVar, int i) {
        Map map = this.f37592EcrQTnpuWeUzy;
        String strM34934DjtfZs = m34934DjtfZs(zzfkfVar);
        if (map.containsKey(strM34934DjtfZs)) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = zzfkfVar.f39353xm;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                bundle.putString(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        com.google.android.gms.ads.internal.client.zzv zzvVar = new com.google.android.gms.ads.internal.client.zzv(zzfkfVar.f39313zyhKqkFVO, 0L, null, bundle, zzfkfVar.f39292lCixm, zzfkfVar.f39318ZsNJMlCixm, zzfkfVar.f39306EcrQTnpuWeU, zzfkfVar.f39331Cixm);
        try {
            this.f37595zyhKqkFVOX.add(i, zzvVar);
        } catch (IndexOutOfBoundsException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation");
        }
        this.f37592EcrQTnpuWeUzy.put(strM34934DjtfZs, zzvVar);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m34938lCixm(zzfkf zzfkfVar) {
        Map map = this.f37592EcrQTnpuWeUzy;
        Object obj = map.get(m34934DjtfZs(zzfkfVar));
        List list = this.f37595zyhKqkFVOX;
        int iIndexOf = list.indexOf(obj);
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            iIndexOf = list.indexOf(this.f37596jtfZsNJMlC);
        }
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            return;
        }
        this.f37596jtfZsNJMlC = (com.google.android.gms.ads.internal.client.zzv) list.get(iIndexOf);
        while (true) {
            iIndexOf++;
            if (iIndexOf >= list.size()) {
                return;
            }
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) list.get(iIndexOf);
            zzvVar.f24214EcrQTnpuWeUz = 0L;
            zzvVar.f24211VOXoBRSAa = null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m34939ixm(String str, List list) {
        Map map = this.f37592EcrQTnpuWeUzy;
        if (map.containsKey(str)) {
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) map.get(str);
            List list2 = this.f37595zyhKqkFVOX;
            int iIndexOf = list2.indexOf(zzvVar);
            try {
                list2.remove(iIndexOf);
            } catch (IndexOutOfBoundsException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry");
            }
            this.f37592EcrQTnpuWeUzy.remove(str);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m34937fZsNJMl((zzfkf) it.next(), iIndexOf);
                iIndexOf++;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final List m34940puWeUzyhK() {
        return this.f37595zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34941zyhKqkFVOX(zzfki zzfkiVar) {
        this.f37593RSAaYb = zzfkiVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m34942YbLdHgwGPDjtfZsN(zzfkf zzfkfVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar, boolean z) {
        Map map = this.f37592EcrQTnpuWeUzy;
        String strM34934DjtfZs = m34934DjtfZs(zzfkfVar);
        if (map.containsKey(strM34934DjtfZs)) {
            if (this.f37597oBRSAaY == null) {
                this.f37597oBRSAaY = zzfkfVar;
            }
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) map.get(strM34934DjtfZs);
            zzvVar.f24214EcrQTnpuWeUz = j;
            zzvVar.f24211VOXoBRSAa = zzeVar;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30094YbLdHgwGPDjtfZsNJ)).booleanValue() && z) {
                this.f37596jtfZsNJMlC = zzvVar;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzdck m34943jtfZsNJMlC() {
        return new zzdck(this.f37597oBRSAaY, "", this, this.f37593RSAaYb, this.f37594ixm);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzv m34944qkFVOXoBRSAaY() {
        return this.f37596jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m34945oBRSAaY(zzfkf zzfkfVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar) {
        m34942YbLdHgwGPDjtfZsN(zzfkfVar, j, zzeVar, false);
    }
}
