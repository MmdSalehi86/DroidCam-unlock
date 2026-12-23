package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.DE;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaja implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f26980EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f26981RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f26982ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f26983zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f26984jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f26985oBRSAaY;

    static {
        zzt zztVar = new zzt();
        zztVar.m40864xm("application/id3");
        zztVar.m40858RSAaYbLdHgwGP();
        zzt zztVar2 = new zzt();
        zztVar2.m40864xm("application/x-scte35");
        zztVar2.m40858RSAaYbLdHgwGP();
    }

    public zzaja(String str, String str2, long j, long j2, byte[] bArr) {
        this.f26983zyhKqkFVOX = str;
        this.f26980EcrQTnpuWeUzy = str2;
        this.f26982ixm = j;
        this.f26981RSAaYb = j2;
        this.f26985oBRSAaY = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaja.class == obj.getClass()) {
            zzaja zzajaVar = (zzaja) obj;
            if (this.f26982ixm == zzajaVar.f26982ixm && this.f26981RSAaYb == zzajaVar.f26981RSAaYb && Objects.equals(this.f26983zyhKqkFVOX, zzajaVar.f26983zyhKqkFVOX) && Objects.equals(this.f26980EcrQTnpuWeUzy, zzajaVar.f26980EcrQTnpuWeUzy) && Arrays.equals(this.f26985oBRSAaY, zzajaVar.f26985oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f26984jtfZsNJMlC;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((this.f26983zyhKqkFVOX.hashCode() + 527) * 31) + this.f26980EcrQTnpuWeUzy.hashCode();
        long j = this.f26982ixm;
        int iHashCode2 = (((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) this.f26981RSAaYb)) * 31) + Arrays.hashCode(this.f26985oBRSAaY);
        this.f26984jtfZsNJMlC = iHashCode2;
        return iHashCode2;
    }

    public final String toString() {
        long j = this.f26981RSAaYb;
        int length = String.valueOf(j).length();
        long j2 = this.f26982ixm;
        int length2 = String.valueOf(j2).length();
        String str = this.f26983zyhKqkFVOX;
        int length3 = str.length() + 18 + length + 13 + length2;
        String str2 = this.f26980EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length3 + 8 + str2.length());
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(j);
        sb.append(", durationMs=");
        sb.append(j2);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
