package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgyw {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Set m37638EcrQTnpuWeUzy(Set set, zzgtk zzgtkVar) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (!(sortedSet instanceof zzgys)) {
                return new zzgyt(sortedSet, zzgtkVar);
            }
            zzgys zzgysVar = (zzgys) sortedSet;
            return new zzgyt((SortedSet) zzgysVar.f41822hKqkFVOX, zzgtn.m37393EcrQTnpuWeUzy(zzgysVar.f41821EcrQTnpuWeUz, zzgtkVar));
        }
        if (!(set instanceof zzgys)) {
            set.getClass();
            return new zzgys(set, zzgtkVar);
        }
        zzgys zzgysVar2 = (zzgys) set;
        return new zzgys((Set) zzgysVar2.f41822hKqkFVOX, zzgtn.m37393EcrQTnpuWeUzy(zzgysVar2.f41821EcrQTnpuWeUz, zzgtkVar));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m37639RSAaYb(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m37640ixm(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgyv m37641zyhKqkFVOX(Set set, Set set2) {
        zzgtj.m37388YbLdHgwGPDjtfZsN(set, "set1");
        zzgtj.m37388YbLdHgwGPDjtfZsN(set2, "set2");
        return new zzgyr(set, set2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m37642jtfZsNJMlC(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof zzgyd) {
            collection = ((zzgyd) collection).m37624zyhKqkFVOX();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return m37643oBRSAaY(set, collection.iterator());
        }
        Iterator it = set.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m37643oBRSAaY(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
