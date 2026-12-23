package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㷜ºኾEᰘcᇔrởîቪQᆶøᬥT㪞nㆍÌያpჯu㔎Wᔤõᥤe㬑UᮋÈ㼍É㯱ÚᚿzḠû, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2495EcrQTnpuWeUz extends AbstractC0753ib implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparator f23465hKqkFVOX;

    public C2495EcrQTnpuWeUz(Comparator comparator) {
        this.f23465hKqkFVOX = (Comparator) AbstractC0342Vc.m19211fZsNJMl(comparator);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0753ib, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f23465hKqkFVOX.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2495EcrQTnpuWeUz) {
            return this.f23465hKqkFVOX.equals(((C2495EcrQTnpuWeUz) obj).f23465hKqkFVOX);
        }
        return false;
    }

    public int hashCode() {
        return this.f23465hKqkFVOX.hashCode();
    }

    public String toString() {
        return this.f23465hKqkFVOX.toString();
    }
}
