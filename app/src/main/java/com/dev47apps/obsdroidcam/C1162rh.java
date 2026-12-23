package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1162rh extends AbstractC0802jh {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray f19951oBRSAaY;

    public C1162rh(long j, C1162rh c1162rh, int i) {
        super(j, c1162rh, i);
        this.f19951oBRSAaY = new AtomicReferenceArray(AbstractC1117qh.f19876jtfZsNJMlC);
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f19289ixm + ", hashCode=" + hashCode() + ']';
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0802jh
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo20584DjtfZsNJMl(int i, Throwable th, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        m21313xm().set(i, AbstractC1117qh.f19877oBRSAaY);
        m20585ixm();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray m21313xm() {
        return this.f19951oBRSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0802jh
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public int mo20587OXoBRSAaYbL() {
        return AbstractC1117qh.f19876jtfZsNJMlC;
    }
}
