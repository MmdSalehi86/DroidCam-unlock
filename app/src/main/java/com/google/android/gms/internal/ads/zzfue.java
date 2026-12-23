package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfue extends zzgwe {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final LinkedList f40000hKqkFVOX = new LinkedList();

    @Override // com.google.android.gms.internal.ads.zzgwb, java.util.Collection, java.util.Queue
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzftm zzftmVar = (zzftm) obj;
        if (zzftmVar.m36247jtfZsNJMlC() != 3) {
            this.f40000hKqkFVOX.add(zzftmVar);
            return true;
        }
        LinkedList linkedList = this.f40000hKqkFVOX;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            zzftm zzftmVar2 = (zzftm) listIterator.next();
            if (zzftmVar2.m36247jtfZsNJMlC() == 3) {
                double dM36248oBRSAaY = zzftmVar2.m36248oBRSAaY();
                double dM36248oBRSAaY2 = zzftmVar.m36248oBRSAaY();
                if (dM36248oBRSAaY < dM36248oBRSAaY2 || (dM36248oBRSAaY == dM36248oBRSAaY2 && zzftmVar2.m36245ixm() > zzftmVar.m36245ixm())) {
                    listIterator.set(zzftmVar);
                    zzftmVar = zzftmVar2;
                }
            }
        }
        linkedList.add(zzftmVar);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgwb, com.google.android.gms.internal.ads.zzgwd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Object mo36299RSAaYb() {
        return this.f40000hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgwe
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Queue mo36300OXoBRSAaYbL() {
        return this.f40000hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgwe, com.google.android.gms.internal.ads.zzgwb
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ Collection mo36301zyhKqkFVOX() {
        return this.f40000hKqkFVOX;
    }
}
