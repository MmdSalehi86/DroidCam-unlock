package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f29289EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzv[] f29290RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f29291ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f29292zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f29293oBRSAaY;

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzbg(String str, zzv... zzvVarArr) {
        int length = zzvVarArr.length;
        int i = 1;
        zzgtj.m37387zyhKqkFVOX(length > 0);
        this.f29289EcrQTnpuWeUzy = str;
        this.f29290RSAaYb = zzvVarArr;
        this.f29292zyhKqkFVOX = length;
        String str2 = zzvVarArr[0].f44838EcrQTnpuWeU;
        this.f29291ixm = TextUtils.isEmpty(str2) ? zzas.m30069jtfZsNJMlC(zzvVarArr[0].f44852RSAaYbLdHgwGP) : zzas.m30069jtfZsNJMlC(str2);
        zzv zzvVar = zzvVarArr[0];
        String strM31012ixm = m31012ixm(zzvVar.f44835RSAaYb);
        int i2 = zzvVar.f44865jtfZsNJMlC | Http2.INITIAL_MAX_FRAME_SIZE;
        while (true) {
            zzv[] zzvVarArr2 = this.f29290RSAaYb;
            if (i >= zzvVarArr2.length) {
                return;
            }
            zzv zzvVar2 = zzvVarArr2[i];
            String str3 = zzvVar2.f44835RSAaYb;
            if (!strM31012ixm.equals(m31012ixm(str3))) {
                m31011RSAaYb("languages", zzvVarArr2[0].f44835RSAaYb, str3, i);
                return;
            } else {
                if (i2 != (zzvVar2.f44865jtfZsNJMlC | Http2.INITIAL_MAX_FRAME_SIZE)) {
                    m31011RSAaYb("role flags", Integer.toBinaryString(zzvVarArr2[0].f44865jtfZsNJMlC), Integer.toBinaryString(this.f29290RSAaYb[i].f44865jtfZsNJMlC), i);
                    return;
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m31011RSAaYb(String str, String str2, String str3, int i) {
        int length = String.valueOf(str2).length();
        int length2 = String.valueOf(str3).length();
        StringBuilder sb = new StringBuilder(str.length() + 40 + length + 17 + length2 + 9 + String.valueOf(i).length() + 1);
        sb.append("Different ");
        sb.append(str);
        sb.append(" combined in one TrackGroup: '");
        sb.append(str2);
        sb.append("' (track 0) and '");
        sb.append(str3);
        sb.append("' (track ");
        sb.append(i);
        sb.append(")");
        zzeg.m34740jtfZsNJMlC("TrackGroup", "", new IllegalStateException(sb.toString()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m31012ixm(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbg.class == obj.getClass()) {
            zzbg zzbgVar = (zzbg) obj;
            if (this.f29289EcrQTnpuWeUzy.equals(zzbgVar.f29289EcrQTnpuWeUzy) && Arrays.equals(this.f29290RSAaYb, zzbgVar.f29290RSAaYb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f29293oBRSAaY;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((this.f29289EcrQTnpuWeUzy.hashCode() + 527) * 31) + Arrays.hashCode(this.f29290RSAaYb);
        this.f29293oBRSAaY = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String string = Arrays.toString(this.f29290RSAaYb);
        String str = this.f29289EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(string).length());
        sb.append(str);
        sb.append(": ");
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m31013EcrQTnpuWeUzy(zzv zzvVar) {
        int i = 0;
        while (true) {
            zzv[] zzvVarArr = this.f29290RSAaYb;
            if (i >= zzvVarArr.length) {
                return -1;
            }
            if (zzvVar == zzvVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzv m31014zyhKqkFVOX(int i) {
        return this.f29290RSAaYb[i];
    }
}
