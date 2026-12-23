package androidx.media3.common;

import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;

/* JADX INFO: loaded from: classes.dex */
public final class StarRating extends Rating {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f7767RSAaYb = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f7768oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f7769EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f7770ixm;

    public boolean equals(Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f7769EcrQTnpuWeUzy == starRating.f7769EcrQTnpuWeUzy && this.f7770ixm == starRating.f7770ixm;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(Integer.valueOf(this.f7769EcrQTnpuWeUzy), Float.valueOf(this.f7770ixm));
    }
}
