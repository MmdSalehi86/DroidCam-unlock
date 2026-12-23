package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class zzgcj {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String f40434puWeUzyhK = new UUID(0, 0).toString();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f40435EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f40436RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f40437ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f40438zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgci f40439jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgch f40440qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f40441oBRSAaY;

    public zzgcj(Context context, String str, String str2, String str3) {
        this.f40439jtfZsNJMlC = zzgci.m36760zyhKqkFVOX(context);
        this.f40440qkFVOXoBRSAaY = zzgch.m36755zyhKqkFVOX(context);
        this.f40438zyhKqkFVOX = str;
        this.f40435EcrQTnpuWeUzy = str.concat("_3p");
        this.f40437ixm = str2;
        this.f40436RSAaYb = str2.concat("_3p");
        this.f40441oBRSAaY = str3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgcg m36767EcrQTnpuWeUzy(String str, String str2) throws IOException {
        if (str == null) {
            return m36772jtfZsNJMlC(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.f40439jtfZsNJMlC.m36761EcrQTnpuWeUzy("paid_3p_hash_key", string);
        return m36772jtfZsNJMlC(m36770puWeUzyhK(str, str2, string), true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m36768RSAaYb(boolean z) {
        return this.f40439jtfZsNJMlC.m36762RSAaYb(z ? this.f40436RSAaYb : this.f40437ixm, -1L);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36769ixm(boolean z) throws IOException {
        String str = z ? this.f40436RSAaYb : this.f40437ixm;
        zzgci zzgciVar = this.f40439jtfZsNJMlC;
        zzgciVar.m36764jtfZsNJMlC(str);
        zzgciVar.m36764jtfZsNJMlC(z ? this.f40435EcrQTnpuWeUzy : this.f40438zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String m36770puWeUzyhK(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + str3.length());
            sb.append(str);
            sb.append(str2);
            sb.append(str3);
            return UUID.nameUUIDFromBytes(sb.toString().getBytes(StandardCharsets.UTF_8)).toString();
        }
        String str4 = this.f40441oBRSAaY;
        String str5 = str2 == null ? "null" : "not null";
        int length = str5.length();
        String str6 = str3 == null ? "null" : "not null";
        StringBuilder sb2 = new StringBuilder(length + 120 + str6.length());
        sb2.append(str4);
        sb2.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        sb2.append(str5);
        sb2.append(", hashKey is ");
        sb2.append(str6);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgcg m36771zyhKqkFVOX(String str, String str2, long j, boolean z) throws IOException {
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(f40434puWeUzyhK)) {
                    String strM36774oBRSAaY = m36774oBRSAaY(true);
                    String strM36763ixm = this.f40439jtfZsNJMlC.m36763ixm("paid_3p_hash_key", null);
                    if (strM36774oBRSAaY != null && strM36763ixm != null && !strM36774oBRSAaY.equals(m36770puWeUzyhK(str, str2, strM36763ixm))) {
                        return m36767EcrQTnpuWeUzy(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new zzgcg();
        }
        boolean z2 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.f40441oBRSAaY.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        long jM36768RSAaYb = m36768RSAaYb(z2);
        if (jM36768RSAaYb != -1) {
            if (jCurrentTimeMillis < jM36768RSAaYb) {
                this.f40439jtfZsNJMlC.m36761EcrQTnpuWeUzy(z2 ? this.f40436RSAaYb : this.f40437ixm, Long.valueOf(jCurrentTimeMillis));
            } else if (jCurrentTimeMillis >= jM36768RSAaYb + j) {
                return m36767EcrQTnpuWeUzy(str, str2);
            }
        }
        String strM36774oBRSAaY2 = m36774oBRSAaY(z2);
        return (strM36774oBRSAaY2 != null || z) ? new zzgcg(strM36774oBRSAaY2, m36768RSAaYb(z2)) : m36767EcrQTnpuWeUzy(str, str2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgcg m36772jtfZsNJMlC(String str, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.f40441oBRSAaY.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        zzgci zzgciVar = this.f40439jtfZsNJMlC;
        zzgciVar.m36761EcrQTnpuWeUzy(z ? this.f40436RSAaYb : this.f40437ixm, Long.valueOf(jCurrentTimeMillis));
        zzgciVar.m36761EcrQTnpuWeUzy(z ? this.f40435EcrQTnpuWeUzy : this.f40438zyhKqkFVOX, str);
        return new zzgcg(str, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m36773qkFVOXoBRSAaY(boolean z) {
        return this.f40439jtfZsNJMlC.m36765qkFVOXoBRSAaY(this.f40438zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m36774oBRSAaY(boolean z) {
        return this.f40439jtfZsNJMlC.m36763ixm(z ? this.f40435EcrQTnpuWeUzy : this.f40438zyhKqkFVOX, null);
    }
}
