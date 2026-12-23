package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgy implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f47213VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhb f47214RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f47215EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47216hKqkFVOX;

    public /* synthetic */ zzgy(zzhb zzhbVar, zzha zzhaVar) {
        Objects.requireNonNull(zzhbVar);
        this.f47214RSAaY = zzhbVar;
        this.f47216hKqkFVOX = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f47216hKqkFVOX + 1;
        zzhb zzhbVar = this.f47214RSAaY;
        if (i >= zzhbVar.f47224EcrQTnpuWeUz) {
            return !zzhbVar.f47222VOXoBRSAa.isEmpty() && m44377EcrQTnpuWeUzy().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f47215EcrQTnpuWeUz = true;
        int i = this.f47216hKqkFVOX + 1;
        this.f47216hKqkFVOX = i;
        zzhb zzhbVar = this.f47214RSAaY;
        return i < zzhbVar.f47224EcrQTnpuWeUz ? (zzgx) zzhbVar.f47227hKqkFVOX[i] : (Map.Entry) m44377EcrQTnpuWeUzy().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f47215EcrQTnpuWeUz) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f47215EcrQTnpuWeUz = false;
        zzhb zzhbVar = this.f47214RSAaY;
        zzhbVar.m44385EcrQTnpuWeU();
        int i = this.f47216hKqkFVOX;
        if (i >= zzhbVar.f47224EcrQTnpuWeUz) {
            m44377EcrQTnpuWeUzy().remove();
        } else {
            this.f47216hKqkFVOX = i - 1;
            zzhbVar.m44389zyhKq(i);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Iterator m44377EcrQTnpuWeUzy() {
        if (this.f47213VOXoBRSAa == null) {
            this.f47213VOXoBRSAa = this.f47214RSAaY.f47222VOXoBRSAa.entrySet().iterator();
        }
        return this.f47213VOXoBRSAa;
    }
}
