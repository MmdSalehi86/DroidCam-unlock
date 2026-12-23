package com.dev47apps.obsdroidcam;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1780lCixm extends Oo {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f21513EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f21514hKqkFVOX = EcrQTnpuWeUzy.NOT_READY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public enum EcrQTnpuWeUzy {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f21520zyhKqkFVOX;

        static {
            int[] iArr = new int[EcrQTnpuWeUzy.values().length];
            f21520zyhKqkFVOX = iArr;
            try {
                iArr[EcrQTnpuWeUzy.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21520zyhKqkFVOX[EcrQTnpuWeUzy.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC0342Vc.m19214RSAaYbLdHgwGP(this.f21514hKqkFVOX != EcrQTnpuWeUzy.FAILED);
        int i = zyhKqkFVOX.f21520zyhKqkFVOX[this.f21514hKqkFVOX.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return m23454RSAaYb();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f21514hKqkFVOX = EcrQTnpuWeUzy.NOT_READY;
        Object objM17235zyhKqkFVOX = AbstractC0198Da.m17235zyhKqkFVOX(this.f21513EcrQTnpuWeUz);
        this.f21513EcrQTnpuWeUz = null;
        return objM17235zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo19390EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m23454RSAaYb() {
        this.f21514hKqkFVOX = EcrQTnpuWeUzy.FAILED;
        this.f21513EcrQTnpuWeUz = mo19390EcrQTnpuWeUzy();
        if (this.f21514hKqkFVOX == EcrQTnpuWeUzy.DONE) {
            return false;
        }
        this.f21514hKqkFVOX = EcrQTnpuWeUzy.READY;
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object m23455ixm() {
        this.f21514hKqkFVOX = EcrQTnpuWeUzy.DONE;
        return null;
    }
}
