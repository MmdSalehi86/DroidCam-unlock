package com.google.android.gms.internal.ads;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhnw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42639EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f42640RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f42641ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f42642zyhKqkFVOX;

    public /* synthetic */ zzhnw(zzhnt zzhntVar, byte[] bArr) {
        this.f42642zyhKqkFVOX = new HashMap(zzhntVar.m38322oBRSAaY());
        this.f42639EcrQTnpuWeUzy = new HashMap(zzhntVar.m38320jtfZsNJMlC());
        this.f42641ixm = new HashMap(zzhntVar.m38321qkFVOXoBRSAaY());
        this.f42640RSAaYb = new HashMap(zzhntVar.m38318puWeUzyhK());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m38324RSAaYb(zzhns zzhnsVar) {
        return this.f42640RSAaYb.containsKey(new zzhnu(zzhnsVar.getClass(), zzhnsVar.mo38303RSAaYb(), null));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ Map m38325fZsNJMl() {
        return this.f42640RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ Map m38326lCixm() {
        return this.f42641ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhns m38327ixm(zzhdq zzhdqVar, Class cls, zzhel zzhelVar) throws GeneralSecurityException {
        zzhnv zzhnvVar = new zzhnv(zzhdqVar.getClass(), cls, null);
        Map map = this.f42642zyhKqkFVOX;
        if (map.containsKey(zzhnvVar)) {
            return ((zzhlu) map.get(zzhnvVar)).mo38232zyhKqkFVOX(zzhdqVar, zzhelVar);
        }
        String string = zzhnvVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 32);
        sb.append("No Key serializer for ");
        sb.append(string);
        sb.append(" available");
        throw new GeneralSecurityException(sb.toString());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ Map m38328puWeUzyhK() {
        return this.f42639EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m38329zyhKqkFVOX(zzhns zzhnsVar) {
        return this.f42639EcrQTnpuWeUzy.containsKey(new zzhnu(zzhnsVar.getClass(), zzhnsVar.mo38303RSAaYb(), null));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhns m38330jtfZsNJMlC(zzheh zzhehVar, Class cls) throws GeneralSecurityException {
        zzhnv zzhnvVar = new zzhnv(zzhehVar.getClass(), cls, null);
        Map map = this.f42641ixm;
        if (map.containsKey(zzhnvVar)) {
            return ((zzhmy) map.get(zzhnvVar)).mo38280zyhKqkFVOX(zzhehVar);
        }
        String string = zzhnvVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 39);
        sb.append("No Key Format serializer for ");
        sb.append(string);
        sb.append(" available");
        throw new GeneralSecurityException(sb.toString());
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ Map m38331qkFVOXoBRSAaY() {
        return this.f42642zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzheh m38332oBRSAaY(zzhns zzhnsVar) throws GeneralSecurityException {
        zzhnu zzhnuVar = new zzhnu(zzhnsVar.getClass(), zzhnsVar.mo38303RSAaYb(), null);
        Map map = this.f42640RSAaYb;
        if (map.containsKey(zzhnuVar)) {
            return ((zzhmv) map.get(zzhnuVar)).mo38276zyhKqkFVOX(zzhnsVar);
        }
        String string = zzhnuVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 54);
        sb.append("No Parameters Parser for requested key type ");
        sb.append(string);
        sb.append(" available");
        throw new GeneralSecurityException(sb.toString());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhdq m38323EcrQTnpuWeUzy(zzhns zzhnsVar, zzhel zzhelVar) throws GeneralSecurityException {
        zzhnu zzhnuVar = new zzhnu(zzhnsVar.getClass(), zzhnsVar.mo38303RSAaYb(), null);
        Map map = this.f42639EcrQTnpuWeUzy;
        if (map.containsKey(zzhnuVar)) {
            return ((zzhlr) map.get(zzhnuVar)).mo38228zyhKqkFVOX(zzhnsVar, zzhelVar);
        }
        String string = zzhnuVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 47);
        sb.append("No Key Parser for requested key type ");
        sb.append(string);
        sb.append(WjRk.ijgzEs);
        throw new GeneralSecurityException(sb.toString());
    }
}
