package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaoq implements zzanl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f27780EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27781RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27782ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27783zyhKqkFVOX = new zzet();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float f27784jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f27785qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f27786oBRSAaY;

    public zzaoq(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f27782ixm = 0;
            this.f27781RSAaYb = -1;
            this.f27786oBRSAaY = "sans-serif";
            this.f27780EcrQTnpuWeUzy = false;
            this.f27784jtfZsNJMlC = 0.85f;
            this.f27785qkFVOXoBRSAaY = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f27782ixm = bArr[24];
        this.f27781RSAaYb = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.f27786oBRSAaY = true == "Serif".equals(zzfl.m35684XoBRSAaYbLdHgw(bArr, 43, bArr.length + (-43))) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.f27785qkFVOXoBRSAaY = i;
        boolean z = (bArr[0] & 32) != 0;
        this.f27780EcrQTnpuWeUzy = z;
        if (z) {
            this.f27784jtfZsNJMlC = Math.max(0.0f, Math.min(((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / i, 0.95f));
        } else {
            this.f27784jtfZsNJMlC = 0.85f;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m29865EcrQTnpuWeUzy(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = i & 1;
            int i8 = i & 2;
            boolean z = true;
            if (i7 != 0) {
                if (i8 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                    z = false;
                }
            } else if (i8 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            } else {
                z = false;
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (i7 != 0 || z) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m29866ixm(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        String strM35172YbLdHgwGPDjtfZsN;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        zzet zzetVar = this.f27783zyhKqkFVOX;
        zzetVar.m35149VOXoBRSAa(bArr, i + i2);
        zzetVar.m35156ZsNJMlCixm(i);
        int i8 = 1;
        int i9 = 0;
        int i10 = 2;
        zzgtj.m37387zyhKqkFVOX(zzetVar.m35173LdHgwGPDjtfZsNJM() >= 2);
        int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
        if (iM35161YbLdHgwGPDjtfZsN == 0) {
            strM35172YbLdHgwGPDjtfZsN = "";
        } else {
            int iM35140lCixm = zzetVar.m35140lCixm();
            Charset charsetM35178OXoBRSAaYbL = zzetVar.m35178OXoBRSAaYbL();
            int iM35140lCixm2 = zzetVar.m35140lCixm() - iM35140lCixm;
            if (charsetM35178OXoBRSAaYbL == null) {
                charsetM35178OXoBRSAaYbL = StandardCharsets.UTF_8;
            }
            strM35172YbLdHgwGPDjtfZsN = zzetVar.m35172YbLdHgwGPDjtfZsN(iM35161YbLdHgwGPDjtfZsN - iM35140lCixm2, charsetM35178OXoBRSAaYbL);
        }
        if (strM35172YbLdHgwGPDjtfZsN.isEmpty()) {
            zzdtVar.mo29002RSAaYb(new zzand(zzgwm.m37552EcrQTnpuWeU(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM35172YbLdHgwGPDjtfZsN);
        int i11 = this.f27782ixm;
        m29865EcrQTnpuWeUzy(spannableStringBuilder, i11, 0, 0, spannableStringBuilder.length(), 16711680);
        int i12 = i11;
        int i13 = this.f27781RSAaYb;
        m29866ixm(spannableStringBuilder, i13, -1, 0, spannableStringBuilder.length(), 16711680);
        int i14 = i13;
        String str = this.f27786oBRSAaY;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fMax = this.f27784jtfZsNJMlC;
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() >= 8) {
            int iM35140lCixm3 = zzetVar.m35140lCixm();
            int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
            int iM35138EcrQTnpuWeUzy2 = zzetVar.m35138EcrQTnpuWeUzy();
            if (iM35138EcrQTnpuWeUzy2 == 1937013100) {
                zzgtj.m37387zyhKqkFVOX(zzetVar.m35173LdHgwGPDjtfZsNJM() >= i10 ? i8 : i9);
                int iM35161YbLdHgwGPDjtfZsN2 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                int i15 = i9;
                while (i15 < iM35161YbLdHgwGPDjtfZsN2) {
                    zzgtj.m37387zyhKqkFVOX(zzetVar.m35173LdHgwGPDjtfZsNJM() >= 12 ? i8 : i9);
                    int iM35161YbLdHgwGPDjtfZsN3 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    int iM35161YbLdHgwGPDjtfZsN4 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    zzetVar.m35152XoBRSAaYbLdHgw(i10);
                    int i16 = iM35161YbLdHgwGPDjtfZsN2;
                    int iM35147zyhKq = zzetVar.m35147zyhKq();
                    zzetVar.m35152XoBRSAaYbLdHgw(i8);
                    int iM35138EcrQTnpuWeUzy3 = zzetVar.m35138EcrQTnpuWeUzy();
                    int i17 = i10;
                    if (iM35161YbLdHgwGPDjtfZsN4 > spannableStringBuilder.length()) {
                        int length2 = spannableStringBuilder.length();
                        StringBuilder sb = new StringBuilder(String.valueOf(iM35161YbLdHgwGPDjtfZsN4).length() + 44 + String.valueOf(length2).length() + 2);
                        sb.append("Truncating styl end (");
                        sb.append(iM35161YbLdHgwGPDjtfZsN4);
                        sb.append(") to cueText.length() (");
                        sb.append(length2);
                        sb.append(").");
                        zzeg.m34738ixm("Tx3gParser", sb.toString());
                        iM35161YbLdHgwGPDjtfZsN4 = spannableStringBuilder.length();
                    }
                    if (iM35161YbLdHgwGPDjtfZsN3 >= iM35161YbLdHgwGPDjtfZsN4) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM35161YbLdHgwGPDjtfZsN3).length() + 36 + String.valueOf(iM35161YbLdHgwGPDjtfZsN4).length() + 2);
                        sb2.append("Ignoring styl with start (");
                        sb2.append(iM35161YbLdHgwGPDjtfZsN3);
                        sb2.append(") >= end (");
                        sb2.append(iM35161YbLdHgwGPDjtfZsN4);
                        sb2.append(").");
                        zzeg.m34738ixm("Tx3gParser", sb2.toString());
                        i6 = i12;
                        i7 = i14;
                    } else {
                        int i18 = i12;
                        m29865EcrQTnpuWeUzy(spannableStringBuilder, iM35147zyhKq, i18, iM35161YbLdHgwGPDjtfZsN3, iM35161YbLdHgwGPDjtfZsN4, 0);
                        i6 = i18;
                        i7 = i14;
                        m29866ixm(spannableStringBuilder, iM35138EcrQTnpuWeUzy3, i7, iM35161YbLdHgwGPDjtfZsN3, iM35161YbLdHgwGPDjtfZsN4, 0);
                    }
                    i10 = i17;
                    iM35161YbLdHgwGPDjtfZsN2 = i16;
                    i12 = i6;
                    i14 = i7;
                    i8 = 1;
                    i15++;
                    i9 = 0;
                }
                i3 = i12;
                i4 = i14;
                i5 = i10;
            } else {
                i3 = i12;
                int i19 = i10;
                i4 = i14;
                if (iM35138EcrQTnpuWeUzy2 == 1952608120 && this.f27780EcrQTnpuWeUzy) {
                    i5 = i19;
                    zzgtj.m37387zyhKqkFVOX(zzetVar.m35173LdHgwGPDjtfZsNJM() >= i5);
                    float fM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    int i20 = this.f27785qkFVOXoBRSAaY;
                    String str2 = zzfl.f39469zyhKqkFVOX;
                    fMax = Math.max(0.0f, Math.min(fM35161YbLdHgwGPDjtfZsN / i20, 0.95f));
                } else {
                    i5 = i19;
                }
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm3 + iM35138EcrQTnpuWeUzy);
            i12 = i3;
            i10 = i5;
            i14 = i4;
            i8 = 1;
            i9 = 0;
        }
        zzcw zzcwVar = new zzcw();
        zzcwVar.m33338zyhKqkFVOX(spannableStringBuilder);
        zzcwVar.m33341jtfZsNJMlC(fMax, 0);
        zzcwVar.m33342qkFVOXoBRSAaY(0);
        zzdtVar.mo29002RSAaYb(new zzand(zzgwm.m37563zyhKqkFVOX(zzcwVar.m33343OXoBRSAaYbL()), -9223372036854775807L, -9223372036854775807L));
    }
}
