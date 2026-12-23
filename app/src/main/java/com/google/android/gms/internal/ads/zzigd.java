package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzigd extends zzict {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzigg f43547VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzicv f43548EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzigf f43549hKqkFVOX;

    public zzigd(zzigg zziggVar) {
        Objects.requireNonNull(zziggVar);
        this.f43547VOXoBRSAa = zziggVar;
        this.f43549hKqkFVOX = new zzigf(zziggVar, null);
        this.f43548EcrQTnpuWeUz = m39750EcrQTnpuWeUzy();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43548EcrQTnpuWeUz != null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzicv m39750EcrQTnpuWeUzy() {
        zzigf zzigfVar = this.f43549hKqkFVOX;
        if (zzigfVar.hasNext()) {
            return zzigfVar.next().iterator();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzicv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte mo39320zyhKqkFVOX() {
        zzicv zzicvVar = this.f43548EcrQTnpuWeUz;
        if (zzicvVar == null) {
            throw new NoSuchElementException();
        }
        byte bMo39320zyhKqkFVOX = zzicvVar.mo39320zyhKqkFVOX();
        if (!this.f43548EcrQTnpuWeUz.hasNext()) {
            this.f43548EcrQTnpuWeUz = m39750EcrQTnpuWeUzy();
        }
        return bMo39320zyhKqkFVOX;
    }
}
