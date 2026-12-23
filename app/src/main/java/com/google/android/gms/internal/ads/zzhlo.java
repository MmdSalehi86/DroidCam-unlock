package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhlo {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Logger f42548ixm = Logger.getLogger(zzhlo.class.getName());

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhlo f42547RSAaYb = new zzhlo();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConcurrentMap f42550zyhKqkFVOX = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentMap f42549EcrQTnpuWeUzy = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhlo m38220zyhKqkFVOX() {
        return f42547RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m38221EcrQTnpuWeUzy(zzhdr zzhdrVar, boolean z) {
        m38225jtfZsNJMlC(zzhdrVar, 1, z);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhdr m38222RSAaYb(String str) {
        return m38226qkFVOXoBRSAaY(str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhdr m38223ixm(String str, Class cls) throws GeneralSecurityException {
        zzhdr zzhdrVarM38226qkFVOXoBRSAaY = m38226qkFVOXoBRSAaY(str);
        if (zzhdrVarM38226qkFVOXoBRSAaY.zzc().equals(cls)) {
            return zzhdrVarM38226qkFVOXoBRSAaY;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(zzhdrVarM38226qkFVOXoBRSAaY.getClass());
        String string = zzhdrVarM38226qkFVOXoBRSAaY.zzc().toString();
        StringBuilder sb = new StringBuilder(name.length() + 53 + strValueOf.length() + 23 + string.length());
        sb.append("Primitive type ");
        sb.append(name);
        sb.append(" not supported by key manager of type ");
        sb.append(strValueOf);
        sb.append(", which only supports: ");
        sb.append(string);
        throw new GeneralSecurityException(sb.toString());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized void m38224puWeUzyhK(zzhdr zzhdrVar, boolean z, boolean z2) {
        try {
            String strMo37870EcrQTnpuWeUzy = zzhdrVar.mo37870EcrQTnpuWeUzy();
            if (z2) {
                ConcurrentMap concurrentMap = this.f42549EcrQTnpuWeUzy;
                if (concurrentMap.containsKey(strMo37870EcrQTnpuWeUzy) && !((Boolean) concurrentMap.get(strMo37870EcrQTnpuWeUzy)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(strMo37870EcrQTnpuWeUzy));
                }
            }
            ConcurrentMap concurrentMap2 = this.f42550zyhKqkFVOX;
            zzhdr zzhdrVar2 = (zzhdr) concurrentMap2.get(strMo37870EcrQTnpuWeUzy);
            if (zzhdrVar2 != null && !zzhdrVar2.getClass().equals(zzhdrVar.getClass())) {
                f42548ixm.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(strMo37870EcrQTnpuWeUzy));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo37870EcrQTnpuWeUzy, zzhdrVar2.getClass().getName(), zzhdrVar.getClass().getName()));
            }
            concurrentMap2.putIfAbsent(strMo37870EcrQTnpuWeUzy, zzhdrVar);
            this.f42549EcrQTnpuWeUzy.put(strMo37870EcrQTnpuWeUzy, Boolean.valueOf(z2));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m38225jtfZsNJMlC(zzhdr zzhdrVar, int i, boolean z) {
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        m38224puWeUzyhK(zzhdrVar, false, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized zzhdr m38226qkFVOXoBRSAaY(String str) {
        ConcurrentMap concurrentMap;
        concurrentMap = this.f42550zyhKqkFVOX;
        if (!concurrentMap.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 98);
            sb.append("No key manager found for key type ");
            sb.append(str);
            sb.append(", see https://developers.google.com/tink/faq/registration_errors");
            throw new GeneralSecurityException(sb.toString());
        }
        return (zzhdr) concurrentMap.get(str);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m38227oBRSAaY(String str) {
        return ((Boolean) this.f42549EcrQTnpuWeUzy.get(str)).booleanValue();
    }
}
