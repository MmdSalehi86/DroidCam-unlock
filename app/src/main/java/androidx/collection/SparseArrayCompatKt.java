package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.dev47apps.obsdroidcam.N;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"E", "Landroidx/collection/SparseArrayCompat;", "", "key", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroidx/collection/SparseArrayCompat;I)Ljava/lang/Object;", "defaultValue", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object;", "Lcom/dev47apps/obsdroidcam/Ho;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "(Landroidx/collection/SparseArrayCompat;)V", "", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SparseArrayCompatKt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object f2397zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object m2223RSAaYb(SparseArrayCompat sparseArrayCompat, int i, Object obj) {
        Object obj2;
        N.m18278jtfZsNJMlC(sparseArrayCompat, "<this>");
        int iM2230zyhKqkFVOX = ContainerHelpersKt.m2230zyhKqkFVOX(sparseArrayCompat.f2395EcrQTnpuWeUz, sparseArrayCompat.f2394RSAaY, i);
        return (iM2230zyhKqkFVOX < 0 || (obj2 = sparseArrayCompat.f2393VOXoBRSAa[iM2230zyhKqkFVOX]) == f2397zyhKqkFVOX) ? obj : obj2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object m2224ixm(SparseArrayCompat sparseArrayCompat, int i) {
        Object obj;
        N.m18278jtfZsNJMlC(sparseArrayCompat, "<this>");
        int iM2230zyhKqkFVOX = ContainerHelpersKt.m2230zyhKqkFVOX(sparseArrayCompat.f2395EcrQTnpuWeUz, sparseArrayCompat.f2394RSAaY, i);
        if (iM2230zyhKqkFVOX < 0 || (obj = sparseArrayCompat.f2393VOXoBRSAa[iM2230zyhKqkFVOX]) == f2397zyhKqkFVOX) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final void m2226oBRSAaY(SparseArrayCompat sparseArrayCompat) {
        int i = sparseArrayCompat.f2394RSAaY;
        int[] iArr = sparseArrayCompat.f2395EcrQTnpuWeUz;
        Object[] objArr = sparseArrayCompat.f2393VOXoBRSAa;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f2397zyhKqkFVOX) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        sparseArrayCompat.f2396hKqkFVOX = false;
        sparseArrayCompat.f2394RSAaY = i2;
    }
}
