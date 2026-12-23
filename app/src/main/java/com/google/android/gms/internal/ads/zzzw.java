package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class zzzw implements zzaba {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f45297EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzv[] f45298RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int[] f45299ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbg f45300zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f45301oBRSAaY;

    public zzzw(zzbg zzbgVar, int[] iArr, int i) {
        int length = iArr.length;
        zzgtj.m37382lCixm(length > 0);
        zzbgVar.getClass();
        this.f45300zyhKqkFVOX = zzbgVar;
        this.f45297EcrQTnpuWeUzy = length;
        this.f45298RSAaYb = new zzv[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f45298RSAaYb[i2] = zzbgVar.m31014zyhKqkFVOX(iArr[i2]);
        }
        Arrays.sort(this.f45298RSAaYb, new Comparator() { // from class: com.google.android.gms.internal.ads.zzzv
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return ((zzv) obj2).f44836fZsNJMl - ((zzv) obj).f44836fZsNJMl;
            }
        });
        this.f45299ixm = new int[this.f45297EcrQTnpuWeUzy];
        for (int i3 = 0; i3 < this.f45297EcrQTnpuWeUzy; i3++) {
            this.f45299ixm[i3] = zzbgVar.m31013EcrQTnpuWeUzy(this.f45298RSAaYb[i3]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzzw zzzwVar = (zzzw) obj;
            if (this.f45300zyhKqkFVOX.equals(zzzwVar.f45300zyhKqkFVOX) && Arrays.equals(this.f45299ixm, zzzwVar.f45299ixm)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f45301oBRSAaY;
        if (i != 0) {
            return i;
        }
        int iIdentityHashCode = (System.identityHashCode(this.f45300zyhKqkFVOX) * 31) + Arrays.hashCode(this.f45299ixm);
        this.f45301oBRSAaY = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final zzv zzc() {
        return this.f45298RSAaYb[0];
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzv mo28945EcrQTnpuWeUzy(int i) {
        return this.f45298RSAaYb[i];
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public final int mo28946fZsNJMlCixm(int i) {
        for (int i2 = 0; i2 < this.f45297EcrQTnpuWeUzy; i2++) {
            if (this.f45299ixm[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo28948ixm() {
        return this.f45299ixm.length;
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final int mo28949EcrQTnpuWeUz(int i) {
        return this.f45299ixm[i];
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzbg mo28950zyhKqkFVOX() {
        return this.f45300zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo28944jtfZsNJMlC() {
        return this.f45299ixm[0];
    }
}
