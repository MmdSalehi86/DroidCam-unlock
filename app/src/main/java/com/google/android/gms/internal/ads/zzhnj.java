package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhnj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42619EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f42620zyhKqkFVOX;

    public /* synthetic */ zzhnj(zzhng zzhngVar, byte[] bArr) {
        this.f42620zyhKqkFVOX = new HashMap(zzhngVar.m38293ixm());
        this.f42619EcrQTnpuWeUzy = new HashMap(zzhngVar.m38292RSAaYb());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object m38295EcrQTnpuWeUzy(zzhec zzhecVar, Class cls) throws GeneralSecurityException {
        Map map = this.f42619EcrQTnpuWeUzy;
        if (!map.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
        }
        final zzhnl zzhnlVar = (zzhnl) map.get(cls);
        return zzhnlVar.mo37934ixm(zzhecVar, new zzhnk() { // from class: com.google.android.gms.internal.ads.zzhni
            @Override // com.google.android.gms.internal.ads.zzhnk
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo37928zyhKqkFVOX(zzhdz zzhdzVar) {
                return this.f42618zyhKqkFVOX.m38300oBRSAaY(zzhnlVar, zzhdzVar);
            }
        });
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Map m38296RSAaYb() {
        return this.f42619EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ Map m38297ixm() {
        return this.f42620zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object m38298zyhKqkFVOX(zzhdq zzhdqVar, Class cls) {
        return m38299jtfZsNJMlC(zzhdqVar, cls);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Object m38299jtfZsNJMlC(zzhdq zzhdqVar, Class cls) throws GeneralSecurityException {
        zzhnh zzhnhVar = new zzhnh(zzhdqVar.getClass(), cls, null);
        Map map = this.f42620zyhKqkFVOX;
        if (map.containsKey(zzhnhVar)) {
            return ((zzhnf) map.get(zzhnhVar)).mo38287zyhKqkFVOX(zzhdqVar);
        }
        String string = zzhnhVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 102);
        sb.append("No PrimitiveConstructor for ");
        sb.append(string);
        sb.append(" available, see https://developers.google.com/tink/faq/registration_errors");
        throw new GeneralSecurityException(sb.toString());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Object m38300oBRSAaY(zzhnl zzhnlVar, zzhdz zzhdzVar) {
        return m38299jtfZsNJMlC(zzhdzVar.m37898zyhKqkFVOX(), zzhnlVar.mo37933EcrQTnpuWeUzy());
    }
}
