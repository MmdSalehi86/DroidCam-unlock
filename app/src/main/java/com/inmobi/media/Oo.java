package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Oo implements Qo {
    public final com.inmobi.media.ads.network.common.model.Ad a;
    public final C3239y9 b;
    public final AtomicBoolean c;

    public Oo(com.inmobi.media.ads.network.common.model.Ad ad, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("m1", "tag");
        this.a = ad;
        this.b = c3239y9;
        this.c = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        if (!this.c.compareAndSet(false, true)) {
            C3239y9 c3239y9 = this.b;
            if (c3239y9 == null) {
                return "win/loss notification already triggered";
            }
            c3239y9.b("m1", "Win/Loss notification already triggered");
            return "win/loss notification already triggered";
        }
        try {
            com.inmobi.media.ads.network.common.model.Ad ad = this.a;
            List listA = ad != null ? Ti.a(ad, "win_beacon") : null;
            if (listA != null && !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    String strA = P3.a((String) it.next(), com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_MIN_TO_WIN}", String.valueOf(d)), AbstractC1393wn.m21734zyhKqkFVOX(pMSxj.bETBubCCCW, String.valueOf(d))));
                    E3 e3 = E3.a;
                    C3239y9 c3239y10 = this.b;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
                    E3.a(strA, true, c3239y10);
                }
                if (d > 0.0d) {
                    return null;
                }
                C3239y9 c3239y11 = this.b;
                if (c3239y11 == null) {
                    return "notification triggering with invalid params";
                }
                c3239y11.b("m1", "Win notification triggered with invalid minBidToWin: " + d);
                return "notification triggering with invalid params";
            }
            C3239y9 c3239y12 = this.b;
            if (c3239y12 == null) {
                return "no win/loss notification url";
            }
            c3239y12.b("m1", "Win beacon URLs not found or empty");
            return "no win/loss notification url";
        } catch (Exception e) {
            C3239y9 c3239y13 = this.b;
            if (c3239y13 == null) {
                return "win notification failed internally";
            }
            c3239y13.a("m1", "Exception in notifyWin", e);
            return "win notification failed internally";
        }
    }

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        if (this.c.compareAndSet(false, true)) {
            try {
                com.inmobi.media.ads.network.common.model.Ad ad = this.a;
                List listA = ad != null ? Ti.a(ad, "loss_beacon") : null;
                if (listA != null && !listA.isEmpty()) {
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        String strA = P3.a((String) it.next(), com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_LOSS}", String.valueOf(i)), AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_PRICE}", String.valueOf(d))));
                        E3 e3 = E3.a;
                        C3239y9 c3239y9 = this.b;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
                        E3.a(strA, true, c3239y9);
                    }
                    if (i > 0 && d > 0.0d) {
                        return null;
                    }
                    C3239y9 c3239y10 = this.b;
                    if (c3239y10 != null) {
                        c3239y10.b("m1", "Loss notification triggered with invalid params - lossReason: " + i + ", auctionPrice: " + d);
                        return "notification triggering with invalid params";
                    }
                    return "notification triggering with invalid params";
                }
                C3239y9 c3239y11 = this.b;
                if (c3239y11 != null) {
                    c3239y11.b("m1", "Loss beacon URLs not found or empty");
                    return "no win/loss notification url";
                }
                return "no win/loss notification url";
            } catch (Exception e) {
                C3239y9 c3239y12 = this.b;
                if (c3239y12 != null) {
                    c3239y12.a("m1", "Exception in notifyLoss", e);
                    return "loss notification failed internally";
                }
                return "loss notification failed internally";
            }
        }
        C3239y9 c3239y13 = this.b;
        if (c3239y13 != null) {
            c3239y13.b("m1", "Win/Loss notification already triggered");
            return "win/loss notification already triggered";
        }
        return "win/loss notification already triggered";
    }
}
