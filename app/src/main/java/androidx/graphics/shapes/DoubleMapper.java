package androidx.graphics.shapes;

import androidx.collection.MutableFloatList;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.N;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B3\u0012*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0012"}, d2 = {"Landroidx/graphics/shapes/DoubleMapper;", "", "", "Lcom/dev47apps/obsdroidcam/Ib;", "", "mappings", "<init>", "([Lcom/dev47apps/obsdroidcam/Ib;)V", "x", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(F)F", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Landroidx/collection/MutableFloatList;", "Landroidx/collection/MutableFloatList;", "sourceValues", "targetValues", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "Companion", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DoubleMapper {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final DoubleMapper f6793RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final MutableFloatList targetValues;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public final MutableFloatList sourceValues;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        f6793RSAaYb = new DoubleMapper(c0239IbM21734zyhKqkFVOX, AbstractC1393wn.m21734zyhKqkFVOX(fValueOf2, fValueOf2));
    }

    public DoubleMapper(C0239Ib... c0239IbArr) {
        N.m18278jtfZsNJMlC(c0239IbArr, "mappings");
        this.sourceValues = new MutableFloatList(c0239IbArr.length);
        this.targetValues = new MutableFloatList(c0239IbArr.length);
        int length = c0239IbArr.length;
        for (int i = 0; i < length; i++) {
            this.sourceValues.m2043oBRSAaY(((Number) c0239IbArr[i].m17686ixm()).floatValue());
            this.targetValues.m2043oBRSAaY(((Number) c0239IbArr[i].m17685RSAaYb()).floatValue());
        }
        FloatMappingKt.m7036ixm(this.sourceValues);
        FloatMappingKt.m7036ixm(this.targetValues);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float m7030EcrQTnpuWeUzy(float x) {
        return FloatMappingKt.m7037zyhKqkFVOX(this.targetValues, this.sourceValues, x);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float m7031zyhKqkFVOX(float x) {
        return FloatMappingKt.m7037zyhKqkFVOX(this.sourceValues, this.targetValues, x);
    }
}
