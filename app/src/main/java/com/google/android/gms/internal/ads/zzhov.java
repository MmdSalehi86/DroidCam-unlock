package com.google.android.gms.internal.ads;

import com.inmobi.ads.core.JI.hMPwF;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhov extends zzhoy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f42702EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhot f42703RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhou f42704ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f42705zyhKqkFVOX;

    public /* synthetic */ zzhov(int i, int i2, zzhou zzhouVar, zzhot zzhotVar, byte[] bArr) {
        this.f42705zyhKqkFVOX = i;
        this.f42702EcrQTnpuWeUzy = i2;
        this.f42704ixm = zzhouVar;
        this.f42703RSAaYb = zzhotVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhos m38375EcrQTnpuWeUzy() {
        return new zzhos(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhov)) {
            return false;
        }
        zzhov zzhovVar = (zzhov) obj;
        return zzhovVar.f42705zyhKqkFVOX == this.f42705zyhKqkFVOX && zzhovVar.m38380oBRSAaY() == m38380oBRSAaY() && zzhovVar.f42704ixm == this.f42704ixm && zzhovVar.f42703RSAaYb == this.f42703RSAaYb;
    }

    public final int hashCode() {
        return Objects.hash(zzhov.class, Integer.valueOf(this.f42705zyhKqkFVOX), Integer.valueOf(this.f42702EcrQTnpuWeUzy), this.f42704ixm, this.f42703RSAaYb);
    }

    public final String toString() {
        zzhot zzhotVar = this.f42703RSAaYb;
        String strValueOf = String.valueOf(this.f42704ixm);
        String strValueOf2 = String.valueOf(zzhotVar);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i = this.f42702EcrQTnpuWeUzy;
        int length3 = String.valueOf(i).length();
        int i2 = this.f42705zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 2 + length3 + 16 + String.valueOf(i2).length() + 10);
        sb.append("HMAC Parameters (variant: ");
        sb.append(strValueOf);
        sb.append(", hashType: ");
        sb.append(strValueOf2);
        sb.append(", ");
        sb.append(i);
        sb.append("-byte tags, and ");
        sb.append(i2);
        sb.append("-byte key)");
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m38376RSAaYb() {
        return this.f42702EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m38377ixm() {
        return this.f42705zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzheh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37920zyhKqkFVOX() {
        return this.f42704ixm != zzhou.f42700oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhou m38378jtfZsNJMlC() {
        return this.f42704ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzhot m38379qkFVOXoBRSAaY() {
        return this.f42703RSAaYb;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m38380oBRSAaY() {
        zzhou zzhouVar = this.f42704ixm;
        if (zzhouVar == zzhou.f42700oBRSAaY) {
            return this.f42702EcrQTnpuWeUzy;
        }
        if (zzhouVar == zzhou.f42697EcrQTnpuWeUzy || zzhouVar == zzhou.f42699ixm || zzhouVar == zzhou.f42698RSAaYb) {
            return this.f42702EcrQTnpuWeUzy + 5;
        }
        throw new IllegalStateException(hMPwF.LABjdK);
    }
}
