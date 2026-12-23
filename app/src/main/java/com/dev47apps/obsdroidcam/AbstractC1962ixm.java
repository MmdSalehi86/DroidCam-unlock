package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1962ixm implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f22064EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f22065hKqkFVOX = EcrQTnpuWeUzy.NOT_READY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public enum EcrQTnpuWeUzy {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f22071zyhKqkFVOX;

        static {
            int[] iArr = new int[EcrQTnpuWeUzy.values().length];
            f22071zyhKqkFVOX = iArr;
            try {
                iArr[EcrQTnpuWeUzy.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22071zyhKqkFVOX[EcrQTnpuWeUzy.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC0342Vc.m19214RSAaYbLdHgwGP(this.f22065hKqkFVOX != EcrQTnpuWeUzy.FAILED);
        int i = zyhKqkFVOX.f22071zyhKqkFVOX[this.f22065hKqkFVOX.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return m24253RSAaYb();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f22065hKqkFVOX = EcrQTnpuWeUzy.NOT_READY;
        Object objM17449zyhKqkFVOX = AbstractC0214Fa.m17449zyhKqkFVOX(this.f22064EcrQTnpuWeUz);
        this.f22064EcrQTnpuWeUz = null;
        return objM17449zyhKqkFVOX;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo19075EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m24253RSAaYb() {
        this.f22065hKqkFVOX = EcrQTnpuWeUzy.FAILED;
        this.f22064EcrQTnpuWeUz = mo19075EcrQTnpuWeUzy();
        if (this.f22065hKqkFVOX == EcrQTnpuWeUzy.DONE) {
            return false;
        }
        this.f22065hKqkFVOX = EcrQTnpuWeUzy.READY;
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object m24254ixm() {
        this.f22065hKqkFVOX = EcrQTnpuWeUzy.DONE;
        return null;
    }
}
