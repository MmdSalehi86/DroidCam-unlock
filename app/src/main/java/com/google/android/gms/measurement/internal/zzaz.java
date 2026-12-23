package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaz {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzaz f47726jtfZsNJMlC = new zzaz((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f47727EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f47728RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Boolean f47729ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f47730zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final EnumMap f47731oBRSAaY;

    public zzaz(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        this.f47731oBRSAaY = enumMap;
        enumMap.put(zzjj.AD_USER_DATA, zzjk.m45189puWeUzyhK(bool));
        this.f47730zyhKqkFVOX = i;
        this.f47727EcrQTnpuWeUzy = m44800DjtfZs();
        this.f47729ixm = bool2;
        this.f47728RSAaYb = str;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Boolean m44795lCixm(Bundle bundle) {
        zzjh zzjhVarM45192qkFVOXoBRSAaY;
        if (bundle == null || (zzjhVarM45192qkFVOXoBRSAaY = zzjk.m45192qkFVOXoBRSAaY(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = zzjhVarM45192qkFVOXoBRSAaY.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static zzaz m44796puWeUzyhK(Bundle bundle, int i) {
        if (bundle == null) {
            return new zzaz((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(zzjj.class);
        for (zzjj zzjjVar : zzji.DMA.m45182RSAaYb()) {
            enumMap.put(zzjjVar, zzjk.m45192qkFVOXoBRSAaY(bundle.getString(zzjjVar.f48362hKqkFVOX)));
        }
        return new zzaz(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaz m44797zyhKqkFVOX(zzjh zzjhVar, int i) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        enumMap.put(zzjj.AD_USER_DATA, zzjhVar);
        return new zzaz(enumMap, -10, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzaz m44798qkFVOXoBRSAaY(String str) {
        if (str == null || str.length() <= 0) {
            return f47726jtfZsNJMlC;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzjj.class);
        zzjj[] zzjjVarArrM45182RSAaYb = zzji.DMA.m45182RSAaYb();
        int length = zzjjVarArrM45182RSAaYb.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(zzjjVarArrM45182RSAaYb[i3], zzjk.m45185fZsNJMl(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new zzaz(enumMap, i, (Boolean) null, (String) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaz)) {
            return false;
        }
        zzaz zzazVar = (zzaz) obj;
        if (this.f47727EcrQTnpuWeUzy.equalsIgnoreCase(zzazVar.f47727EcrQTnpuWeUzy) && Objects.equals(this.f47729ixm, zzazVar.f47729ixm)) {
            return Objects.equals(this.f47728RSAaYb, zzazVar.f47728RSAaYb);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.f47729ixm;
        if (bool == null) {
            i = 3;
        } else {
            i = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f47728RSAaYb;
        return this.f47727EcrQTnpuWeUzy.hashCode() + (i * 29) + ((str == null ? 17 : str.hashCode()) * Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zzjk.m45184RSAaYb(this.f47730zyhKqkFVOX));
        for (zzjj zzjjVar : zzji.DMA.m45182RSAaYb()) {
            sb.append(",");
            sb.append(zzjjVar.f48362hKqkFVOX);
            sb.append("=");
            zzjh zzjhVar = (zzjh) this.f47731oBRSAaY.get(zzjjVar);
            if (zzjhVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = zzjhVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f47729ixm;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f47728RSAaYb;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m44799EcrQTnpuWeUzy() {
        return this.f47730zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m44800DjtfZs() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f47730zyhKqkFVOX);
        for (zzjj zzjjVar : zzji.DMA.m45182RSAaYb()) {
            sb.append(":");
            sb.append(zzjk.m45188qkFVOXoB((zzjh) this.f47731oBRSAaY.get(zzjjVar)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m44801RSAaYb() {
        Iterator it = this.f47731oBRSAaY.values().iterator();
        while (it.hasNext()) {
            if (((zzjh) it.next()) != zzjh.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Boolean m44802fZsNJMl() {
        return this.f47729ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzjh m44803ixm() {
        zzjh zzjhVar = (zzjh) this.f47731oBRSAaY.get(zzjj.AD_USER_DATA);
        return zzjhVar == null ? zzjh.UNINITIALIZED : zzjhVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String m44804YbLdHgwGPDjtfZsN() {
        return this.f47728RSAaYb;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Bundle m44805jtfZsNJMlC() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f47731oBRSAaY.entrySet()) {
            String strM45186lCixm = zzjk.m45186lCixm((zzjh) entry.getValue());
            if (strM45186lCixm != null) {
                bundle.putString(((zzjj) entry.getKey()).f48362hKqkFVOX, strM45186lCixm);
            }
        }
        Boolean bool = this.f47729ixm;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f47728RSAaYb;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m44806oBRSAaY() {
        return this.f47727EcrQTnpuWeUzy;
    }

    public zzaz(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzjj.class);
        this.f47731oBRSAaY = enumMap2;
        enumMap2.putAll(enumMap);
        this.f47730zyhKqkFVOX = i;
        this.f47727EcrQTnpuWeUzy = m44800DjtfZs();
        this.f47729ixm = bool;
        this.f47728RSAaYb = str;
    }
}
