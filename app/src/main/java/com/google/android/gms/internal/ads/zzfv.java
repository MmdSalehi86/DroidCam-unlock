package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.AbstractC0973nG;
import com.dev47apps.obsdroidcam.DE;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfv implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f40074EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f40075RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f40076ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f40077zyhKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r8
  0x003c: PHI (r8v13 int) = (r8v0 int), (r8v16 int) binds: [B:17:0x0032, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public zzfv(String str, byte[] bArr, int i, int i2) {
        byte b;
        boolean z = true;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals("com.android.capture.fps")) {
                    if (i2 != 23) {
                        z = false;
                    } else if (bArr.length == 4) {
                        i2 = 23;
                    } else {
                        i2 = 23;
                        z = false;
                    }
                    zzgtj.m37387zyhKqkFVOX(z);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i2 != 75) {
                        z = false;
                    } else if (bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                        i2 = 75;
                    } else {
                        i2 = 75;
                        z = false;
                    }
                    zzgtj.m37387zyhKqkFVOX(z);
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    if (i2 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i2 = 78;
                    } else {
                        i2 = 78;
                        z = false;
                    }
                    zzgtj.m37387zyhKqkFVOX(z);
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    if (i2 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i2 = 78;
                    } else {
                        i2 = 78;
                        z = false;
                    }
                    zzgtj.m37387zyhKqkFVOX(z);
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    zzgtj.m37387zyhKqkFVOX(i2 == 0);
                }
                break;
        }
        this.f40077zyhKqkFVOX = str;
        this.f40074EcrQTnpuWeUzy = bArr;
        this.f40076ixm = i;
        this.f40075RSAaYb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzfv.class == obj.getClass()) {
            zzfv zzfvVar = (zzfv) obj;
            if (this.f40077zyhKqkFVOX.equals(zzfvVar.f40077zyhKqkFVOX) && Arrays.equals(this.f40074EcrQTnpuWeUzy, zzfvVar.f40074EcrQTnpuWeUzy) && this.f40076ixm == zzfvVar.f40076ixm && this.f40075RSAaYb == zzfvVar.f40075RSAaYb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f40077zyhKqkFVOX.hashCode() + 527) * 31) + Arrays.hashCode(this.f40074EcrQTnpuWeUzy)) * 31) + this.f40076ixm) * 31) + this.f40075RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List m36339EcrQTnpuWeUzy() {
        zzgtj.m37380fZsNJMl(this.f40077zyhKqkFVOX.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte[] bArr = this.f40074EcrQTnpuWeUzy;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    public final String toString() {
        String string;
        int i = this.f40075RSAaYb;
        if (i != 0) {
            if (i == 1) {
                string = zzfl.m35697Cixm(this.f40074EcrQTnpuWeUzy);
            } else if (i == 23) {
                string = String.valueOf(Float.intBitsToFloat(zzhah.m37719RSAaYb(this.f40074EcrQTnpuWeUzy)));
            } else if (i == 67) {
                string = String.valueOf(zzhah.m37719RSAaYb(this.f40074EcrQTnpuWeUzy));
            } else if (i == 75) {
                string = String.valueOf(AbstractC0973nG.m20899zyhKqkFVOX(this.f40074EcrQTnpuWeUzy[0]));
            } else if (i != 78) {
                byte[] bArr = this.f40074EcrQTnpuWeUzy;
                String str = zzfl.f39469zyhKqkFVOX;
                string = zzgzh.m37665DjtfZs().mo37663qkFVOXoBRSAaY().m37669puWeUzyhK(bArr, 0, bArr.length);
            } else {
                string = String.valueOf(new zzet(this.f40074EcrQTnpuWeUzy).m35142fZsNJMl());
            }
        } else if (this.f40077zyhKqkFVOX.equals(SpZuYIVeht.xESNtAJ)) {
            List listM36339EcrQTnpuWeUzy = m36339EcrQTnpuWeUzy();
            StringBuilder sb = new StringBuilder();
            sb.append("track types = ");
            zzgtd.m37367EcrQTnpuWeUzy(sb, listM36339EcrQTnpuWeUzy, ",");
            string = sb.toString();
        } else {
            byte[] bArr2 = this.f40074EcrQTnpuWeUzy;
            String str2 = zzfl.f39469zyhKqkFVOX;
            string = zzgzh.m37665DjtfZs().mo37663qkFVOXoBRSAaY().m37669puWeUzyhK(bArr2, 0, bArr2.length);
        }
        String str3 = this.f40077zyhKqkFVOX;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 18 + String.valueOf(string).length());
        sb2.append("mdta: key=");
        sb2.append(str3);
        sb2.append(", value=");
        sb2.append(string);
        return sb2.toString();
    }
}
