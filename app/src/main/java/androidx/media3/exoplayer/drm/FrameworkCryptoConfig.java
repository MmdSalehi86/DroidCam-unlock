package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class FrameworkCryptoConfig implements CryptoConfig {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean f9807RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f9808EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f9809ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final UUID f9810zyhKqkFVOX;

    public FrameworkCryptoConfig(UUID uuid, byte[] bArr, boolean z) {
        this.f9810zyhKqkFVOX = uuid;
        this.f9808EcrQTnpuWeUzy = bArr;
        this.f9809ixm = z;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    static {
        boolean z;
        if ("Amazon".equals(Util.f8237ixm)) {
            String str = Util.f8231RSAaYb;
            if ("AFTM".equals(str) || xcsxTCsNzokgj.KWSsTcoFFHwO.equals(str)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        f9807RSAaYb = z;
    }
}
