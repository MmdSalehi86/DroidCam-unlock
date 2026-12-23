package androidx.graphics.shapes;

import androidx.collection.FloatList;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC1271u;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.N;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "progress", "progressFrom", "progressTo", "", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(FFF)Z", "Landroidx/collection/FloatList;", "xValues", "yValues", "x", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroidx/collection/FloatList;Landroidx/collection/FloatList;F)F", "p", "Lcom/dev47apps/obsdroidcam/Ho;", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroidx/collection/FloatList;)V", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FloatMappingKt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m7035EcrQTnpuWeUzy(float f, float f2, float f3) {
        if (f3 >= f2) {
            return f2 <= f && f <= f3;
        }
        return f >= f2 || f <= f3;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m7036ixm(FloatList floatList) {
        int i;
        N.m18278jtfZsNJMlC(floatList, "p");
        Boolean boolValueOf = Boolean.TRUE;
        float[] fArr = floatList.com.applovin.sdk.AppLovinEventTypes.USER_VIEWED_CONTENT java.lang.String;
        int i2 = floatList._size;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= i2) {
                break;
            }
            float f = fArr[i3];
            if (!boolValueOf.booleanValue() || 0.0f > f || f > 1.0f) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            i3++;
        }
        if (!boolValueOf.booleanValue()) {
            throw new IllegalArgumentException(("FloatMapping - Progress outside of range: " + FloatList.m1930RSAaYb(floatList, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable iterableM17457YbLdHgwGPDjtfZsN = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(1, floatList.get_size());
        if ((iterableM17457YbLdHgwGPDjtfZsN instanceof Collection) && ((Collection) iterableM17457YbLdHgwGPDjtfZsN).isEmpty()) {
            i = 0;
        } else {
            Iterator it = iterableM17457YbLdHgwGPDjtfZsN.iterator();
            i = 0;
            while (it.hasNext()) {
                int iNextInt = ((AbstractC1271u) it).nextInt();
                if (floatList.m1933zyhKqkFVOX(iNextInt) < floatList.m1933zyhKqkFVOX(iNextInt - 1) && (i = i + 1) < 0) {
                    AbstractC2104HgwGPDjtfZsNJMl.m24812OXoBRSAaYbL();
                }
            }
        }
        if (i <= 1) {
            return;
        }
        throw new IllegalArgumentException(("FloatMapping - Progress wraps more than once: " + FloatList.m1930RSAaYb(floatList, null, null, null, 0, null, 31, null)).toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final float m7037zyhKqkFVOX(FloatList floatList, FloatList floatList2, float f) {
        N.m18278jtfZsNJMlC(floatList, "xValues");
        N.m18278jtfZsNJMlC(floatList2, "yValues");
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f).toString());
        }
        Iterator it = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(0, floatList._size).iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC1271u) it).nextInt();
            int i = iNextInt + 1;
            if (m7035EcrQTnpuWeUzy(f, floatList.m1933zyhKqkFVOX(iNextInt), floatList.m1933zyhKqkFVOX(i % floatList.get_size()))) {
                int i2 = i % floatList.get_size();
                float fM7043zyhKqkFVOX = Utils.m7043zyhKqkFVOX(floatList.m1933zyhKqkFVOX(i2) - floatList.m1933zyhKqkFVOX(iNextInt), 1.0f);
                return Utils.m7043zyhKqkFVOX(floatList2.m1933zyhKqkFVOX(iNextInt) + (Utils.m7043zyhKqkFVOX(floatList2.m1933zyhKqkFVOX(i2) - floatList2.m1933zyhKqkFVOX(iNextInt), 1.0f) * (fM7043zyhKqkFVOX < 0.001f ? 0.5f : Utils.m7043zyhKqkFVOX(f - floatList.m1933zyhKqkFVOX(iNextInt), 1.0f) / fM7043zyhKqkFVOX)), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
