package com.dev47apps.obsdroidcam;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1202sc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final InterfaceC0213Eh[] f19996zyhKqkFVOX = new InterfaceC0213Eh[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC0213Eh[] m21362EcrQTnpuWeUzy(List list) {
        if (list == null || list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new InterfaceC0213Eh[0]);
            N.m18267RSAaYb(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            InterfaceC0213Eh[] interfaceC0213EhArr = (InterfaceC0213Eh[]) array;
            if (interfaceC0213EhArr != null) {
                return interfaceC0213EhArr;
            }
        }
        return f19996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Void m21363RSAaYb(F1 f1) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        throw new C0301Ph("Serializer for class '" + f1.mo17399RSAaYb() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final F1 m21364ixm(T1 t1) {
        N.m18278jtfZsNJMlC(t1, "<this>");
        H1 h1Mo18893qkFVOXoBRSAaY = t1.mo18893qkFVOXoBRSAaY();
        if (h1Mo18893qkFVOXoBRSAaY instanceof F1) {
            return (F1) h1Mo18893qkFVOXoBRSAaY;
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + h1Mo18893qkFVOXoBRSAaY).toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Set m21365zyhKqkFVOX(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        if (interfaceC0213Eh instanceof InterfaceC1831YbLdHgwGPDjtf) {
            return ((InterfaceC1831YbLdHgwGPDjtf) interfaceC0213Eh).mo17463EcrQTnpuWeUzy();
        }
        HashSet hashSet = new HashSet(interfaceC0213Eh.mo17157jtfZsNJMlC());
        int iMo17157jtfZsNJMlC = interfaceC0213Eh.mo17157jtfZsNJMlC();
        for (int i = 0; i < iMo17157jtfZsNJMlC; i++) {
            hashSet.add(interfaceC0213Eh.mo17158qkFVOXoBRSAaY(i));
        }
        return hashSet;
    }
}
