package androidx.media3.common;

import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;

/* JADX INFO: loaded from: classes.dex */
public final class HeartRating extends Rating {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f7338RSAaYb = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f7339oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f7340EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f7341ixm = false;

    public boolean equals(Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f7341ixm == heartRating.f7341ixm && this.f7340EcrQTnpuWeUzy == heartRating.f7340EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(Boolean.valueOf(this.f7340EcrQTnpuWeUzy), Boolean.valueOf(this.f7341ixm));
    }
}
