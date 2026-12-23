package androidx.fragment.app;

import android.view.View;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.transition.FragmentTransitionSupport;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class FragmentTransition {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final FragmentTransitionImpl f6693zyhKqkFVOX = new FragmentTransitionCompat21();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final FragmentTransitionImpl f6692EcrQTnpuWeUzy = m6928ixm();

    private FragmentTransition() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m6926EcrQTnpuWeUzy(ArrayMap arrayMap, String str) {
        int size = arrayMap.getSize();
        for (int i = 0; i < size; i++) {
            if (str.equals(arrayMap.m2204fZsNJMl(i))) {
                return (String) arrayMap.m2209jtfZsNJMlC(i);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m6927RSAaYb(ArrayMap arrayMap, ArrayMap arrayMap2) {
        for (int size = arrayMap.getSize() - 1; size >= 0; size--) {
            if (!arrayMap2.containsKey((String) arrayMap.m2204fZsNJMl(size))) {
                arrayMap.m2207puWeUzyhK(size);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static FragmentTransitionImpl m6928ixm() {
        try {
            return (FragmentTransitionImpl) FragmentTransitionSupport.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m6929zyhKqkFVOX(Fragment fragment, Fragment fragment2, boolean z, ArrayMap arrayMap, boolean z2) {
        SharedElementCallback sharedElementCallbackM6567AaYbLdHgwGPDjtfZ = z ? fragment2.m6567AaYbLdHgwGPDjtfZ() : fragment.m6567AaYbLdHgwGPDjtfZ();
        if (sharedElementCallbackM6567AaYbLdHgwGPDjtfZ != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayMap == null ? 0 : arrayMap.getSize();
            for (int i = 0; i < size; i++) {
                arrayList2.add((String) arrayMap.m2209jtfZsNJMlC(i));
                arrayList.add((View) arrayMap.m2204fZsNJMl(i));
            }
            if (z2) {
                sharedElementCallbackM6567AaYbLdHgwGPDjtfZ.m4008qkFVOXoBRSAaY(arrayList2, arrayList, null);
            } else {
                sharedElementCallbackM6567AaYbLdHgwGPDjtfZ.m4007jtfZsNJMlC(arrayList2, arrayList, null);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m6930oBRSAaY(ArrayList arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
