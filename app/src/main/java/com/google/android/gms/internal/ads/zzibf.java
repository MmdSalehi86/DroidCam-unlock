package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzibf extends zzibg implements Iterable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayList f43243hKqkFVOX = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzibf) && ((zzibf) obj).f43243hKqkFVOX.equals(this.f43243hKqkFVOX);
        }
        return true;
    }

    public final int hashCode() {
        return this.f43243hKqkFVOX.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f43243hKqkFVOX.iterator();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m39194DjtfZs(zzibg zzibgVar) {
        this.f43243hKqkFVOX.add(zzibgVar);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m39195qkFVOXoB() {
        return this.f43243hKqkFVOX.size();
    }

    @Override // com.google.android.gms.internal.ads.zzibg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String mo39196ixm() {
        ArrayList arrayList = this.f43243hKqkFVOX;
        int size = arrayList.size();
        if (size == 1) {
            return ((zzibg) arrayList.get(0)).mo39196ixm();
        }
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 37);
        sb.append("Array must have size 1, but has size ");
        sb.append(size);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzibg m39197zyhKq(int i) {
        return (zzibg) this.f43243hKqkFVOX.get(i);
    }
}
