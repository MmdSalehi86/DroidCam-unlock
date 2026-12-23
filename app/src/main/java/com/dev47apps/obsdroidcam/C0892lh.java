package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Segment;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0892lh {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int f19456RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final AtomicReference[] f19459oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0892lh f19458zyhKqkFVOX = new C0892lh();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int f19455EcrQTnpuWeUzy = 65536;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final C0758ih f19457ixm = new C0758ih(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f19456RSAaYb = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f19459oBRSAaY = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m20699EcrQTnpuWeUzy(C0758ih c0758ih) {
        N.m18278jtfZsNJMlC(c0758ih, "segment");
        if (c0758ih.f19219jtfZsNJMlC != null || c0758ih.f19220qkFVOXoBRSAaY != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c0758ih.f19216RSAaYb) {
            return;
        }
        AtomicReference atomicReferenceM20701zyhKqkFVOX = f19458zyhKqkFVOX.m20701zyhKqkFVOX();
        C0758ih c0758ih2 = f19457ixm;
        C0758ih c0758ih3 = (C0758ih) atomicReferenceM20701zyhKqkFVOX.getAndSet(c0758ih2);
        if (c0758ih3 == c0758ih2) {
            return;
        }
        int i = c0758ih3 != null ? c0758ih3.f19217ixm : 0;
        if (i >= f19455EcrQTnpuWeUzy) {
            atomicReferenceM20701zyhKqkFVOX.set(c0758ih3);
            return;
        }
        c0758ih.f19219jtfZsNJMlC = c0758ih3;
        c0758ih.f19215EcrQTnpuWeUzy = 0;
        c0758ih.f19217ixm = i + Segment.SIZE;
        atomicReferenceM20701zyhKqkFVOX.set(c0758ih);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final C0758ih m20700ixm() {
        AtomicReference atomicReferenceM20701zyhKqkFVOX = f19458zyhKqkFVOX.m20701zyhKqkFVOX();
        C0758ih c0758ih = f19457ixm;
        C0758ih c0758ih2 = (C0758ih) atomicReferenceM20701zyhKqkFVOX.getAndSet(c0758ih);
        if (c0758ih2 == c0758ih) {
            return new C0758ih();
        }
        if (c0758ih2 == null) {
            atomicReferenceM20701zyhKqkFVOX.set(null);
            return new C0758ih();
        }
        atomicReferenceM20701zyhKqkFVOX.set(c0758ih2.f19219jtfZsNJMlC);
        c0758ih2.f19219jtfZsNJMlC = null;
        c0758ih2.f19217ixm = 0;
        return c0758ih2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicReference m20701zyhKqkFVOX() {
        return f19459oBRSAaY[(int) (Thread.currentThread().getId() & (((long) f19456RSAaYb) - 1))];
    }
}
