package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbga extends zzbfs {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f29294RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MessageDigest f29295ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f29296oBRSAaY;

    public zzbga(int i) {
        int i2 = i >> 3;
        this.f29294RSAaYb = (i & 7) > 0 ? i2 + 1 : i2;
        this.f29296oBRSAaY = i;
    }

    @Override // com.google.android.gms.internal.ads.zzbfs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo31002zyhKqkFVOX(String str) {
        synchronized (this.f29280zyhKqkFVOX) {
            try {
                MessageDigest messageDigestM31001EcrQTnpuWeUzy = m31001EcrQTnpuWeUzy();
                this.f29295ixm = messageDigestM31001EcrQTnpuWeUzy;
                if (messageDigestM31001EcrQTnpuWeUzy == null) {
                    return new byte[0];
                }
                messageDigestM31001EcrQTnpuWeUzy.reset();
                this.f29295ixm.update(str.getBytes(StandardCharsets.UTF_8));
                byte[] bArrDigest = this.f29295ixm.digest();
                int length = bArrDigest.length;
                int i = this.f29294RSAaYb;
                if (length > i) {
                    length = i;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                int i2 = this.f29296oBRSAaY & 7;
                if (i2 > 0) {
                    long j = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        if (i3 > 0) {
                            j <<= 8;
                        }
                        j += (long) (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    }
                    long j2 = j >>> (8 - i2);
                    while (true) {
                        i--;
                        if (i < 0) {
                            break;
                        }
                        bArr[i] = (byte) (255 & j2);
                        j2 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
