package androidx.media3.common.audio;

import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class AudioMixingUtil {
    private AudioMixingUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static float m7941EcrQTnpuWeUzy(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            return z ? byteBuffer.getShort() : m7944zyhKqkFVOX(byteBuffer.getFloat());
        }
        return z ? m7943ixm(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ByteBuffer m7942RSAaYb(ByteBuffer byteBuffer, AudioProcessor.AudioFormat audioFormat, ByteBuffer byteBuffer2, AudioProcessor.AudioFormat audioFormat2, ChannelMixingMatrix channelMixingMatrix, int i, boolean z, boolean z2) {
        boolean z3 = audioFormat.f7979ixm == 2;
        boolean z4 = audioFormat2.f7979ixm == 2;
        int iM7976RSAaYb = channelMixingMatrix.m7976RSAaYb();
        int iM7979jtfZsNJMlC = channelMixingMatrix.m7979jtfZsNJMlC();
        float[] fArr = new float[iM7976RSAaYb];
        float[] fArr2 = new float[iM7979jtfZsNJMlC];
        for (int i2 = 0; i2 < i; i2++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i3 = 0; i3 < iM7979jtfZsNJMlC; i3++) {
                    fArr2[i3] = m7941EcrQTnpuWeUzy(byteBuffer2, z4, z4);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i4 = 0; i4 < iM7976RSAaYb; i4++) {
                fArr[i4] = m7941EcrQTnpuWeUzy(byteBuffer, z3, z4);
            }
            for (int i5 = 0; i5 < iM7979jtfZsNJMlC; i5++) {
                for (int i6 = 0; i6 < iM7976RSAaYb; i6++) {
                    fArr2[i5] = fArr2[i5] + (fArr[i6] * channelMixingMatrix.m7980oBRSAaY(i6, i5));
                }
                if (z4) {
                    byteBuffer2.putShort((short) Util.m8371RSAaYbLdHgwGP(fArr2[i5], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z2 ? Util.m8371RSAaYbLdHgwGP(fArr2[i5], -1.0f, 1.0f) : fArr2[i5]);
                }
                fArr2[i5] = 0.0f;
            }
        }
        return byteBuffer2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static float m7943ixm(short s) {
        return s / (s < 0 ? 32768 : 32767);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static float m7944zyhKqkFVOX(float f) {
        return Util.m8371RSAaYbLdHgwGP(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
    }
}
