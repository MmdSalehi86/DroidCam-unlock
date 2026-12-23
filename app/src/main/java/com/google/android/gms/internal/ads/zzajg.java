package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajg extends zzajo implements zzaiv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27007EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27008RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27009ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f27010jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzajo[] f27011qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f27012oBRSAaY;

    public zzajg(String str, int i, int i2, long j, long j2, zzajo[] zzajoVarArr) {
        super("CHAP");
        zzgtj.m37387zyhKqkFVOX(i <= i2);
        this.f27007EcrQTnpuWeUzy = str;
        this.f27009ixm = i;
        this.f27008RSAaYb = i2;
        this.f27012oBRSAaY = j;
        this.f27010jtfZsNJMlC = j2;
        this.f27011qkFVOXoBRSAaY = zzajoVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajg.class == obj.getClass()) {
            zzajg zzajgVar = (zzajg) obj;
            if (this.f27009ixm == zzajgVar.f27009ixm && this.f27008RSAaYb == zzajgVar.f27008RSAaYb && this.f27012oBRSAaY == zzajgVar.f27012oBRSAaY && this.f27010jtfZsNJMlC == zzajgVar.f27010jtfZsNJMlC && Objects.equals(this.f27007EcrQTnpuWeUzy, zzajgVar.f27007EcrQTnpuWeUzy) && Arrays.equals(this.f27011qkFVOXoBRSAaY, zzajgVar.f27011qkFVOXoBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f27009ixm + 527;
        String str = this.f27007EcrQTnpuWeUzy;
        long j = this.f27010jtfZsNJMlC;
        return (((((((i * 31) + this.f27008RSAaYb) * 31) + ((int) this.f27012oBRSAaY)) * 31) + ((int) j)) * 31) + str.hashCode();
    }
}
