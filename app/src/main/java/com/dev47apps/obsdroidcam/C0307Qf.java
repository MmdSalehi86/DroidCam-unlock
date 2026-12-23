package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0307Qf extends AbstractC0753ib implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AbstractC0753ib f17618hKqkFVOX;

    public C0307Qf(AbstractC0753ib abstractC0753ib) {
        this.f17618hKqkFVOX = (AbstractC0753ib) AbstractC0342Vc.m19211fZsNJMl(abstractC0753ib);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0753ib, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f17618hKqkFVOX.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0307Qf) {
            return this.f17618hKqkFVOX.equals(((C0307Qf) obj).f17618hKqkFVOX);
        }
        return false;
    }

    public int hashCode() {
        return -this.f17618hKqkFVOX.hashCode();
    }

    public String toString() {
        return this.f17618hKqkFVOX + ".reverse()";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0753ib
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public AbstractC0753ib mo18359oBRSAaY() {
        return this.f17618hKqkFVOX;
    }
}
