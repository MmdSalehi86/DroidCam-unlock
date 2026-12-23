package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgxs extends AbstractMap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public transient Collection f41911VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient Set f41912EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public transient Set f41913hKqkFVOX;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f41913hKqkFVOX;
        if (set != null) {
            return set;
        }
        Set setMo37427zyhKqkFVOX = mo37427zyhKqkFVOX();
        this.f41913hKqkFVOX = setMo37427zyhKqkFVOX;
        return setMo37427zyhKqkFVOX;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f41912EcrQTnpuWeUz;
        if (set != null) {
            return set;
        }
        Set setMo37428EcrQTnpuWeUzy = mo37428EcrQTnpuWeUzy();
        this.f41912EcrQTnpuWeUz = setMo37428EcrQTnpuWeUzy;
        return setMo37428EcrQTnpuWeUzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f41911VOXoBRSAa;
        if (collection != null) {
            return collection;
        }
        zzgxr zzgxrVar = new zzgxr(this);
        this.f41911VOXoBRSAa = zzgxrVar;
        return zzgxrVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Set mo37428EcrQTnpuWeUzy() {
        return new zzgxq(this);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract Set mo37427zyhKqkFVOX();
}
