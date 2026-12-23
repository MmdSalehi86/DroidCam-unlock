package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwx extends zzgws {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgwx m37604EcrQTnpuWeUzy(Object obj, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        if (obj == null) {
            Iterator it = listAsList.iterator();
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            boolean z = true;
            while (it.hasNext()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(it.next());
                z = false;
            }
            sb.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb.toString()));
        }
        Iterator it2 = listAsList.iterator();
        if (it2.hasNext()) {
            zzgwh zzgwhVarM37596LdHgwGPDjtfZsNJM = (zzgwh) m37583zyhKqkFVOX().get(obj);
            if (zzgwhVarM37596LdHgwGPDjtfZsNJM == null) {
                zzgwhVarM37596LdHgwGPDjtfZsNJM = zzgww.m37596LdHgwGPDjtfZsNJM(listAsList instanceof Set ? Math.max(4, ((Set) listAsList).size()) : 4);
                m37583zyhKqkFVOX().put(obj, zzgwhVarM37596LdHgwGPDjtfZsNJM);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                zzgvi.m37467zyhKqkFVOX(obj, next);
                zzgwhVarM37596LdHgwGPDjtfZsNJM.mo37536zyhKqkFVOX(next);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwz m37605ixm() {
        Map map = this.f41882zyhKqkFVOX;
        if (map == null) {
            return zzgwa.f41856lCixm;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return zzgwa.f41856lCixm;
        }
        zzgwo zzgwoVar = new zzgwo(setEntrySet.size());
        int size = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            zzgww zzgwwVarM37592sNJMlCixm = zzgww.m37592sNJMlCixm(((zzgwv) entry.getValue()).m37584lCixm());
            if (!zzgwwVarM37592sNJMlCixm.isEmpty()) {
                zzgwoVar.m37570zyhKqkFVOX(key, zzgwwVarM37592sNJMlCixm);
                size += zzgwwVarM37592sNJMlCixm.size();
            }
        }
        return new zzgwz(zzgwoVar.m37569ixm(), size, null);
    }
}
