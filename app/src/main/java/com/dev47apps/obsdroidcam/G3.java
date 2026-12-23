package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class G3 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16890zyhKqkFVOX = AtomicReferenceFieldUpdater.newUpdater(G3.class, Object.class, "_cur$volatile");
    public volatile /* synthetic */ Object _cur$volatile;

    public G3(boolean z) {
        this._cur$volatile = new H3(8, z);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m17538EcrQTnpuWeUzy() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16890zyhKqkFVOX;
        while (true) {
            H3 h3 = (H3) atomicReferenceFieldUpdater.get(this);
            if (h3.m17605RSAaYb()) {
                return;
            } else {
                AbstractC1691zyhKq.m22949zyhKqkFVOX(f16890zyhKqkFVOX, this, h3, h3.m17604DjtfZs());
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m17539ixm() {
        return ((H3) f16890zyhKqkFVOX.get(this)).m17613qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m17540zyhKqkFVOX(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16890zyhKqkFVOX;
        while (true) {
            H3 h3 = (H3) atomicReferenceFieldUpdater.get(this);
            int iM17609zyhKqkFVOX = h3.m17609zyhKqkFVOX(obj);
            if (iM17609zyhKqkFVOX == 0) {
                return true;
            }
            if (iM17609zyhKqkFVOX == 1) {
                AbstractC1691zyhKq.m22949zyhKqkFVOX(f16890zyhKqkFVOX, this, h3, h3.m17604DjtfZs());
            } else if (iM17609zyhKqkFVOX == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m17541oBRSAaY() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16890zyhKqkFVOX;
        while (true) {
            H3 h3 = (H3) atomicReferenceFieldUpdater.get(this);
            Object objM17607qkFVOXoB = h3.m17607qkFVOXoB();
            if (objM17607qkFVOXoB != H3.f16962puWeUzyhK) {
                return objM17607qkFVOXoB;
            }
            AbstractC1691zyhKq.m22949zyhKqkFVOX(f16890zyhKqkFVOX, this, h3, h3.m17604DjtfZs());
        }
    }
}
