package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class zzigf implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzicx f43550EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayDeque f43551hKqkFVOX;

    public /* synthetic */ zzigf(zzida zzidaVar, byte[] bArr) {
        if (!(zzidaVar instanceof zzigg)) {
            this.f43551hKqkFVOX = null;
            this.f43550EcrQTnpuWeUz = (zzicx) zzidaVar;
            return;
        }
        zzigg zziggVar = (zzigg) zzidaVar;
        ArrayDeque arrayDeque = new ArrayDeque(zziggVar.mo39335sNJMlCixm());
        this.f43551hKqkFVOX = arrayDeque;
        arrayDeque.push(zziggVar);
        this.f43550EcrQTnpuWeUz = m39755ixm(zziggVar.m39760VOXoBRSAaYb());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43550EcrQTnpuWeUz != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzicx next() {
        zzicx zzicxVarM39755ixm;
        zzicx zzicxVar = this.f43550EcrQTnpuWeUz;
        if (zzicxVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f43551hKqkFVOX;
            zzicxVarM39755ixm = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzicxVarM39755ixm = m39755ixm(((zzigg) arrayDeque.pop()).m39759XoBRSAaYbLdHgw());
        } while (zzicxVarM39755ixm.m39351VOXoBRSAa());
        this.f43550EcrQTnpuWeUz = zzicxVarM39755ixm;
        return zzicxVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzicx m39755ixm(zzida zzidaVar) {
        while (zzidaVar instanceof zzigg) {
            zzigg zziggVar = (zzigg) zzidaVar;
            this.f43551hKqkFVOX.push(zziggVar);
            zzidaVar = zziggVar.m39760VOXoBRSAaYb();
        }
        return (zzicx) zzidaVar;
    }
}
