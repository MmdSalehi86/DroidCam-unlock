package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbf extends zzhbh {
    public zzhbf(zzgwi zzgwiVar, boolean z) {
        super(zzgwiVar, z);
        m37776YbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzhbh
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo37782zyhKq(List list) {
        ArrayList arrayListM37614EcrQTnpuWeUzy = zzgxm.m37614EcrQTnpuWeUzy(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzhbg zzhbgVar = (zzhbg) it.next();
            arrayListM37614EcrQTnpuWeUzy.add(zzhbgVar != null ? zzhbgVar.f42064zyhKqkFVOX : null);
        }
        return Collections.unmodifiableList(arrayListM37614EcrQTnpuWeUzy);
    }
}
