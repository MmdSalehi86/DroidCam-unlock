package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzaw f46396EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzg f46399zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f46398ixm = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f46397RSAaYb = new HashMap();

    public zzg(zzg zzgVar, zzaw zzawVar) {
        this.f46399zyhKqkFVOX = zzgVar;
        this.f46396EcrQTnpuWeUzy = zzawVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzao m42488EcrQTnpuWeUzy(zzae zzaeVar) {
        zzao zzaoVarM42297EcrQTnpuWeUzy = zzao.f46136zyhKqkFVOX;
        Iterator itM42280zyhKq = zzaeVar.m42280zyhKq();
        while (itM42280zyhKq.hasNext()) {
            zzaoVarM42297EcrQTnpuWeUzy = this.f46396EcrQTnpuWeUzy.m42297EcrQTnpuWeUzy(this, zzaeVar.m42285OXoBRSAaYbL(((Integer) itM42280zyhKq.next()).intValue()));
            if (zzaoVarM42297EcrQTnpuWeUzy instanceof zzag) {
                break;
            }
        }
        return zzaoVarM42297EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m42489RSAaYb(String str) {
        if (this.f46398ixm.containsKey(str)) {
            return true;
        }
        zzg zzgVar = this.f46399zyhKqkFVOX;
        if (zzgVar != null) {
            return zzgVar.m42489RSAaYb(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzg m42490ixm() {
        return new zzg(this, this.f46396EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzao m42491puWeUzyhK(String str) {
        Map map = this.f46398ixm;
        if (map.containsKey(str)) {
            return (zzao) map.get(str);
        }
        zzg zzgVar = this.f46399zyhKqkFVOX;
        if (zzgVar != null) {
            return zzgVar.m42491puWeUzyhK(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzao m42492zyhKqkFVOX(zzao zzaoVar) {
        return this.f46396EcrQTnpuWeUzy.m42297EcrQTnpuWeUzy(this, zzaoVar);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m42493jtfZsNJMlC(String str, zzao zzaoVar) {
        if (this.f46397RSAaYb.containsKey(str)) {
            return;
        }
        if (zzaoVar == null) {
            this.f46398ixm.remove(str);
        } else {
            this.f46398ixm.put(str, zzaoVar);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m42494qkFVOXoBRSAaY(String str, zzao zzaoVar) {
        m42493jtfZsNJMlC(str, zzaoVar);
        this.f46397RSAaYb.put(str, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m42495oBRSAaY(String str, zzao zzaoVar) {
        zzg zzgVar;
        Map map = this.f46398ixm;
        if (!map.containsKey(str) && (zzgVar = this.f46399zyhKqkFVOX) != null && zzgVar.m42489RSAaYb(str)) {
            zzgVar.m42495oBRSAaY(str, zzaoVar);
        } else {
            if (this.f46397RSAaYb.containsKey(str)) {
                return;
            }
            if (zzaoVar == null) {
                map.remove(str);
            } else {
                map.put(str, zzaoVar);
            }
        }
    }
}
