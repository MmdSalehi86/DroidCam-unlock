package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzimy extends zzimq {
    static {
        zzimv.m40054zyhKqkFVOX(Collections.EMPTY_MAP);
    }

    public /* synthetic */ zzimy(Map map, zzimw zzimwVar) {
        super(map);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzimx m40057ixm(int i) {
        return new zzimx(i, null);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Map mo27186EcrQTnpuWeUzy() {
        LinkedHashMap linkedHashMapM40047ixm = zzimr.m40047ixm(m40044zyhKqkFVOX().size());
        for (Map.Entry entry : m40044zyhKqkFVOX().entrySet()) {
            linkedHashMapM40047ixm.put(entry.getKey(), ((zzind) entry.getValue()).mo27186EcrQTnpuWeUzy());
        }
        return Collections.unmodifiableMap(linkedHashMapM40047ixm);
    }
}
