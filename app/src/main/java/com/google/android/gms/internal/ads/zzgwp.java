package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgwp<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public transient zzgwi f41872VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient zzgww f41873EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public transient zzgww f41874hKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzgwp m37573EcrQTnpuWeUzy(Object obj, Object obj2) {
        zzgvi.m37467zyhKqkFVOX("dialog_not_shown_reason", obj2);
        return zzgym.m37633YbLdHgwGPDjtfZsN(1, new Object[]{"dialog_not_shown_reason", obj2}, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzgwp m37574ixm(Map map) {
        if ((map instanceof zzgwp) && !(map instanceof SortedMap)) {
            zzgwp zzgwpVar = (zzgwp) map;
            zzgwpVar.mo37577fZsNJMl();
            return zzgwpVar;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        zzgwo zzgwoVar = new zzgwo(AbstractC0361Ya.m19411zyhKqkFVOX(setEntrySet) ? setEntrySet.size() : 4);
        zzgwoVar.m37567EcrQTnpuWeUzy(setEntrySet);
        return zzgwoVar.m37569ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgwp m37575zyhKqkFVOX() {
        return zzgym.f41930zyhKqkFVO;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return zzgxt.m37617EcrQTnpuWeUzy(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzgyw.m37640ixm(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzgvi.m37466EcrQTnpuWeUzy(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzgww entrySet() {
        zzgww zzgwwVar = this.f41874hKqkFVOX;
        if (zzgwwVar != null) {
            return zzgwwVar;
        }
        zzgww zzgwwVarMo37582oBRSAaY = mo37582oBRSAaY();
        this.f41874hKqkFVOX = zzgwwVarMo37582oBRSAaY;
        return zzgwwVarMo37582oBRSAaY;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public abstract boolean mo37577fZsNJMl();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract zzgwi mo37578lCixm();

    @Override // java.util.Map
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzgwi values() {
        zzgwi zzgwiVar = this.f41872VOXoBRSAa;
        if (zzgwiVar != null) {
            return zzgwiVar;
        }
        zzgwi zzgwiVarMo37578lCixm = mo37578lCixm();
        this.f41872VOXoBRSAa = zzgwiVarMo37578lCixm;
        return zzgwiVarMo37578lCixm;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzgww keySet() {
        zzgww zzgwwVar = this.f41873EcrQTnpuWeUz;
        if (zzgwwVar != null) {
            return zzgwwVar;
        }
        zzgww zzgwwVarMo37581qkFVOXoBRSAaY = mo37581qkFVOXoBRSAaY();
        this.f41873EcrQTnpuWeUz = zzgwwVarMo37581qkFVOXoBRSAaY;
        return zzgwwVarMo37581qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract zzgww mo37581qkFVOXoBRSAaY();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract zzgww mo37582oBRSAaY();
}
