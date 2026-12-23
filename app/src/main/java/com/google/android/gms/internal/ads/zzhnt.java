package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhnt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42631EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f42632RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f42633ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f42634zyhKqkFVOX;

    public zzhnt() {
        this.f42634zyhKqkFVOX = new HashMap();
        this.f42631EcrQTnpuWeUzy = new HashMap();
        this.f42633ixm = new HashMap();
        this.f42632RSAaYb = new HashMap();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhnt m38315EcrQTnpuWeUzy(zzhlr zzhlrVar) throws GeneralSecurityException {
        zzhnu zzhnuVar = new zzhnu(zzhlrVar.m38231ixm(), zzhlrVar.m38230EcrQTnpuWeUzy(), null);
        Map map = this.f42631EcrQTnpuWeUzy;
        if (!map.containsKey(zzhnuVar)) {
            map.put(zzhnuVar, zzhlrVar);
            return this;
        }
        zzhlr zzhlrVar2 = (zzhlr) map.get(zzhnuVar);
        if (zzhlrVar2.equals(zzhlrVar) && zzhlrVar.equals(zzhlrVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzhnuVar.toString()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhnt m38316RSAaYb(zzhmv zzhmvVar) throws GeneralSecurityException {
        zzhnu zzhnuVar = new zzhnu(zzhmvVar.m38279ixm(), zzhmvVar.m38278EcrQTnpuWeUzy(), null);
        Map map = this.f42632RSAaYb;
        if (!map.containsKey(zzhnuVar)) {
            map.put(zzhnuVar, zzhmvVar);
            return this;
        }
        zzhmv zzhmvVar2 = (zzhmv) map.get(zzhnuVar);
        if (zzhmvVar2.equals(zzhmvVar) && zzhmvVar.equals(zzhmvVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzhnuVar.toString()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhnt m38317ixm(zzhmy zzhmyVar) throws GeneralSecurityException {
        zzhnv zzhnvVar = new zzhnv(zzhmyVar.m38282EcrQTnpuWeUzy(), zzhmyVar.m38283ixm(), null);
        Map map = this.f42633ixm;
        if (!map.containsKey(zzhnvVar)) {
            map.put(zzhnvVar, zzhmyVar);
            return this;
        }
        zzhmy zzhmyVar2 = (zzhmy) map.get(zzhnvVar);
        if (zzhmyVar2.equals(zzhmyVar) && zzhmyVar.equals(zzhmyVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhnvVar.toString()));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ Map m38318puWeUzyhK() {
        return this.f42632RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhnt m38319zyhKqkFVOX(zzhlu zzhluVar) throws GeneralSecurityException {
        zzhnv zzhnvVar = new zzhnv(zzhluVar.m38234EcrQTnpuWeUzy(), zzhluVar.m38235ixm(), null);
        Map map = this.f42634zyhKqkFVOX;
        if (!map.containsKey(zzhnvVar)) {
            map.put(zzhnvVar, zzhluVar);
            return this;
        }
        zzhlu zzhluVar2 = (zzhlu) map.get(zzhnvVar);
        if (zzhluVar2.equals(zzhluVar) && zzhluVar.equals(zzhluVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhnvVar.toString()));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ Map m38320jtfZsNJMlC() {
        return this.f42631EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ Map m38321qkFVOXoBRSAaY() {
        return this.f42633ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Map m38322oBRSAaY() {
        return this.f42634zyhKqkFVOX;
    }

    public zzhnt(zzhnw zzhnwVar) {
        this.f42634zyhKqkFVOX = new HashMap(zzhnwVar.m38331qkFVOXoBRSAaY());
        this.f42631EcrQTnpuWeUzy = new HashMap(zzhnwVar.m38328puWeUzyhK());
        this.f42633ixm = new HashMap(zzhnwVar.m38326lCixm());
        this.f42632RSAaYb = new HashMap(zzhnwVar.m38325fZsNJMl());
    }
}
