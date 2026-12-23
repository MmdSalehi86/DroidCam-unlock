package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajr extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27035EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27036RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27037ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int[] f27038jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int[] f27039oBRSAaY;

    public zzajr(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f27035EcrQTnpuWeUzy = i;
        this.f27037ixm = i2;
        this.f27036RSAaYb = i3;
        this.f27039oBRSAaY = iArr;
        this.f27038jtfZsNJMlC = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajr.class == obj.getClass()) {
            zzajr zzajrVar = (zzajr) obj;
            if (this.f27035EcrQTnpuWeUzy == zzajrVar.f27035EcrQTnpuWeUzy && this.f27037ixm == zzajrVar.f27037ixm && this.f27036RSAaYb == zzajrVar.f27036RSAaYb && Arrays.equals(this.f27039oBRSAaY, zzajrVar.f27039oBRSAaY) && Arrays.equals(this.f27038jtfZsNJMlC, zzajrVar.f27038jtfZsNJMlC)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f27035EcrQTnpuWeUzy + 527) * 31) + this.f27037ixm) * 31) + this.f27036RSAaYb) * 31) + Arrays.hashCode(this.f27039oBRSAaY)) * 31) + Arrays.hashCode(this.f27038jtfZsNJMlC);
    }
}
