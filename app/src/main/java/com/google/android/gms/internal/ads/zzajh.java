package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajh extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27013EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f27014RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f27015ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzajo[] f27016jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String[] f27017oBRSAaY;

    public zzajh(String str, boolean z, boolean z2, String[] strArr, zzajo[] zzajoVarArr) {
        super("CTOC");
        this.f27013EcrQTnpuWeUzy = str;
        this.f27015ixm = z;
        this.f27014RSAaYb = z2;
        this.f27017oBRSAaY = strArr;
        this.f27016jtfZsNJMlC = zzajoVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajh.class == obj.getClass()) {
            zzajh zzajhVar = (zzajh) obj;
            if (this.f27015ixm == zzajhVar.f27015ixm && this.f27014RSAaYb == zzajhVar.f27014RSAaYb && Objects.equals(this.f27013EcrQTnpuWeUzy, zzajhVar.f27013EcrQTnpuWeUzy) && Arrays.equals(this.f27017oBRSAaY, zzajhVar.f27017oBRSAaY) && Arrays.equals(this.f27016jtfZsNJMlC, zzajhVar.f27016jtfZsNJMlC)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f27015ixm ? 1 : 0) + 527) * 31) + (this.f27014RSAaYb ? 1 : 0)) * 31) + this.f27013EcrQTnpuWeUzy.hashCode();
    }
}
