package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.dev47apps.obsdroidcam.N;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"E", "Landroidx/collection/ArraySet;", "", "hash", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Landroidx/collection/ArraySet;I)I", "", "key", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroidx/collection/ArraySet;Ljava/lang/Object;I)I", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Landroidx/collection/ArraySet;)I", "size", "Lcom/dev47apps/obsdroidcam/Ho;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroidx/collection/ArraySet;I)V", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ArraySetKt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int m1905EcrQTnpuWeUzy(ArraySet arraySet, int i) {
        N.m18278jtfZsNJMlC(arraySet, "<this>");
        try {
            return ContainerHelpersKt.m2230zyhKqkFVOX(arraySet.getHashes(), arraySet.get_size(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m1906RSAaYb(ArraySet arraySet) {
        N.m18278jtfZsNJMlC(arraySet, "<this>");
        return m1907ixm(arraySet, null, 0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m1907ixm(ArraySet arraySet, Object obj, int i) {
        N.m18278jtfZsNJMlC(arraySet, "<this>");
        int i2 = arraySet.get_size();
        if (i2 == 0) {
            return -1;
        }
        int iM1905EcrQTnpuWeUzy = m1905EcrQTnpuWeUzy(arraySet, i);
        if (iM1905EcrQTnpuWeUzy < 0 || N.m18265EcrQTnpuWeUzy(obj, arraySet.getArray()[iM1905EcrQTnpuWeUzy])) {
            return iM1905EcrQTnpuWeUzy;
        }
        int i3 = iM1905EcrQTnpuWeUzy + 1;
        while (i3 < i2 && arraySet.getHashes()[i3] == i) {
            if (N.m18265EcrQTnpuWeUzy(obj, arraySet.getArray()[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM1905EcrQTnpuWeUzy - 1; i4 >= 0 && arraySet.getHashes()[i4] == i; i4--) {
            if (N.m18265EcrQTnpuWeUzy(obj, arraySet.getArray()[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m1908zyhKqkFVOX(ArraySet arraySet, int i) {
        N.m18278jtfZsNJMlC(arraySet, "<this>");
        arraySet.m1895EcrQTnpuWeU(new int[i]);
        arraySet.m1896RSAaYbLdHgwGP(new Object[i]);
    }
}
