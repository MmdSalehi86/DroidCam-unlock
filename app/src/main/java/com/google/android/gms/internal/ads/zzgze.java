package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgze extends zzgzg {
    public zzgze(zzgzc zzgzcVar, Character ch) {
        super(zzgzcVar, ch);
        zzgtj.m37387zyhKqkFVOX(zzgzcVar.m37654jtfZsNJMlC().length == 64);
    }

    @Override // com.google.android.gms.internal.ads.zzgzg, com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo37656EcrQTnpuWeUzy(byte[] bArr, CharSequence charSequence) throws zzgzf {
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
        int i = 0;
        int i2 = 0;
        while (i < charSequenceMo37664oBRSAaY.length()) {
            int i3 = i2 + 1;
            int iM37652ixm = (zzgzcVar.m37652ixm(charSequenceMo37664oBRSAaY.charAt(i + 1)) << 12) | (zzgzcVar.m37652ixm(charSequenceMo37664oBRSAaY.charAt(i)) << 18);
            bArr[i2] = (byte) (iM37652ixm >>> 16);
            int i4 = i + 2;
            if (i4 < charSequenceMo37664oBRSAaY.length()) {
                int i5 = i + 3;
                int iM37652ixm2 = iM37652ixm | (zzgzcVar.m37652ixm(charSequenceMo37664oBRSAaY.charAt(i4)) << 6);
                int i6 = i2 + 2;
                bArr[i3] = (byte) ((iM37652ixm2 >>> 8) & 255);
                if (i5 < charSequenceMo37664oBRSAaY.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iM37652ixm2 | zzgzcVar.m37652ixm(charSequenceMo37664oBRSAaY.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i = i4;
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final zzgzh mo37657qkFVOXoB(zzgzc zzgzcVar, Character ch) {
        return new zzgze(zzgzcVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgzg, com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37658zyhKqkFVOX(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzgtj.m37383RSAaYbLdHgwGP(0, i2, bArr.length);
        for (int i4 = i2; i4 >= 3; i4 -= 3) {
            int i5 = bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i6 = bArr[i3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i7 = bArr[i3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            zzgzc zzgzcVar = this.f41966RSAaYb;
            int i8 = (i6 << 8) | (i5 << 16) | i7;
            appendable.append(zzgzcVar.m37653zyhKqkFVOX(i8 >>> 18));
            appendable.append(zzgzcVar.m37653zyhKqkFVOX((i8 >>> 12) & 63));
            appendable.append(zzgzcVar.m37653zyhKqkFVOX((i8 >>> 6) & 63));
            appendable.append(zzgzcVar.m37653zyhKqkFVOX(i8 & 63));
            i3 += 3;
        }
        if (i3 < i2) {
            m37661zyhKq(appendable, bArr, i3, i2 - i3);
        }
    }

    public zzgze(String str, String str2, Character ch) {
        this(new zzgzc(str, str2.toCharArray()), ch);
    }
}
