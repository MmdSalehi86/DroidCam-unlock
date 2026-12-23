package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzgzg extends zzgzh {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgzc f41966RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile zzgzh f41967jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Character f41968oBRSAaY;

    public zzgzg(zzgzc zzgzcVar, Character ch) {
        this.f41966RSAaYb = zzgzcVar;
        boolean z = true;
        if (ch != null && zzgzcVar.m37655oBRSAaY('=')) {
            z = false;
        }
        zzgtj.m37390jtfZsNJMlC(z, "Padding character %s was already in alphabet", ch);
        this.f41968oBRSAaY = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgzg) {
            zzgzg zzgzgVar = (zzgzg) obj;
            if (this.f41966RSAaYb.equals(zzgzgVar.f41966RSAaYb) && Objects.equals(this.f41968oBRSAaY, zzgzgVar.f41968oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.f41968oBRSAaY;
        return Objects.hashCode(ch) ^ this.f41966RSAaYb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zzgzc zzgzcVar = this.f41966RSAaYb;
        sb.append(zzgzcVar);
        if (8 % zzgzcVar.f41957RSAaYb != 0) {
            Character ch = this.f41968oBRSAaY;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo37656EcrQTnpuWeUzy(byte[] bArr, CharSequence charSequence) throws zzgzf {
        int i;
        CharSequence charSequenceMo37664oBRSAaY = mo37664oBRSAaY(charSequence);
        int length = charSequenceMo37664oBRSAaY.length();
        zzgzc zzgzcVar = this.f41966RSAaYb;
        if (!zzgzcVar.m37650EcrQTnpuWeUzy(length)) {
            int length2 = charSequenceMo37664oBRSAaY.length();
            StringBuilder sb = new StringBuilder(String.valueOf(length2).length() + 21);
            sb.append("Invalid input length ");
            sb.append(length2);
            throw new zzgzf(sb.toString());
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequenceMo37664oBRSAaY.length()) {
            long jM37652ixm = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = zzgzcVar.f41964oBRSAaY;
                if (i4 >= i) {
                    break;
                }
                jM37652ixm <<= zzgzcVar.f41957RSAaYb;
                if (i2 + i4 < charSequenceMo37664oBRSAaY.length()) {
                    jM37652ixm |= (long) zzgzcVar.m37652ixm(charSequenceMo37664oBRSAaY.charAt(i5 + i2));
                    i5++;
                }
                i4++;
            }
            int i6 = zzgzcVar.f41962jtfZsNJMlC;
            int i7 = i5 * zzgzcVar.f41957RSAaYb;
            int i8 = (i6 - 1) * 8;
            while (i8 >= (i6 * 8) - i7) {
                bArr[i3] = (byte) ((jM37652ixm >>> i8) & 255);
                i8 -= 8;
                i3++;
            }
            i2 += i;
        }
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo37659RSAaYb(int i) {
        return (int) (((((long) this.f41966RSAaYb.f41957RSAaYb) * ((long) i)) + 7) / 8);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public zzgzh mo37657qkFVOXoB(zzgzc zzgzcVar, Character ch) {
        return new zzgzg(zzgzcVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo37660ixm(int i) {
        zzgzc zzgzcVar = this.f41966RSAaYb;
        return zzgzcVar.f41964oBRSAaY * zzgzz.m37687EcrQTnpuWeUzy(i, zzgzcVar.f41962jtfZsNJMlC, RoundingMode.CEILING);
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo37658zyhKqkFVOX(Appendable appendable, byte[] bArr, int i, int i2) {
        int i3 = 0;
        zzgtj.m37383RSAaYbLdHgwGP(0, i2, bArr.length);
        while (i3 < i2) {
            int i4 = this.f41966RSAaYb.f41962jtfZsNJMlC;
            m37661zyhKq(appendable, bArr, i3, Math.min(i4, i2 - i3));
            i3 += i4;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m37661zyhKq(Appendable appendable, byte[] bArr, int i, int i2) {
        zzgtj.m37383RSAaYbLdHgwGP(i, i + i2, bArr.length);
        zzgzc zzgzcVar = this.f41966RSAaYb;
        int i3 = zzgzcVar.f41962jtfZsNJMlC;
        int i4 = 0;
        zzgtj.m37387zyhKqkFVOX(i2 <= i3);
        long j = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            j = (j | ((long) (bArr[i + i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) << 8;
        }
        int i6 = (i2 + 1) * 8;
        int i7 = zzgzcVar.f41957RSAaYb;
        while (i4 < i2 * 8) {
            appendable.append(zzgzcVar.m37653zyhKqkFVOX(zzgzcVar.f41959ixm & ((int) (j >>> ((i6 - i7) - i4)))));
            i4 += i7;
        }
        if (this.f41968oBRSAaY != null) {
            while (i4 < i3 * 8) {
                appendable.append('=');
                i4 += i7;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgzh mo37662jtfZsNJMlC() {
        return this.f41968oBRSAaY == null ? this : mo37657qkFVOXoB(this.f41966RSAaYb, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgzh mo37663qkFVOXoBRSAaY() {
        zzgzh zzgzhVarMo37657qkFVOXoB = this.f41967jtfZsNJMlC;
        if (zzgzhVarMo37657qkFVOXoB == null) {
            zzgzc zzgzcVar = this.f41966RSAaYb;
            zzgzc zzgzcVarM37651RSAaYb = zzgzcVar.m37651RSAaYb();
            zzgzhVarMo37657qkFVOXoB = zzgzcVarM37651RSAaYb == zzgzcVar ? this : mo37657qkFVOXoB(zzgzcVarM37651RSAaYb, this.f41968oBRSAaY);
            this.f41967jtfZsNJMlC = zzgzhVarMo37657qkFVOXoB;
        }
        return zzgzhVarMo37657qkFVOXoB;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final CharSequence mo37664oBRSAaY(CharSequence charSequence) {
        charSequence.getClass();
        if (this.f41968oBRSAaY == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public zzgzg(String str, String str2, Character ch) {
        this(new zzgzc(str, str2.toCharArray()), ch);
    }
}
