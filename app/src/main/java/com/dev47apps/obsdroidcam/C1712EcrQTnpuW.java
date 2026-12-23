package com.dev47apps.obsdroidcam;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ឈªᣟºጠEᵙcヶr㨫î㧈Q㞅ø㦸T㮳nထÌ㵏pⶲuᾃW, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1712EcrQTnpuW implements Uk, InterfaceC0398ae {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f21317ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f21318zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Queue f21316EcrQTnpuWeUzy = new ArrayDeque();

    public C1712EcrQTnpuW(Executor executor) {
        this.f21317ixm = executor;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized Set m23177RSAaYb(AbstractC2483xm abstractC2483xm) {
        throw null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m23178ixm() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f21316EcrQTnpuWeUzy;
                if (queue != null) {
                    this.f21316EcrQTnpuWeUzy = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
                m23179oBRSAaY(null);
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.Uk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public synchronized void mo19081zyhKqkFVOX(Class cls, Executor executor, InterfaceC2029RSAaYbLdHgwGP interfaceC2029RSAaYbLdHgwGP) {
        try {
            AbstractC0349Wc.m19276EcrQTnpuWeUzy(cls);
            AbstractC0349Wc.m19276EcrQTnpuWeUzy(interfaceC2029RSAaYbLdHgwGP);
            AbstractC0349Wc.m19276EcrQTnpuWeUzy(executor);
            if (!this.f21318zyhKqkFVOX.containsKey(cls)) {
                this.f21318zyhKqkFVOX.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f21318zyhKqkFVOX.get(cls)).put(interfaceC2029RSAaYbLdHgwGP, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m23179oBRSAaY(final AbstractC2483xm abstractC2483xm) {
        AbstractC0349Wc.m19276EcrQTnpuWeUzy(abstractC2483xm);
        synchronized (this) {
            try {
                Queue queue = this.f21316EcrQTnpuWeUzy;
                if (queue != null) {
                    queue.add(abstractC2483xm);
                    return;
                }
                for (final Map.Entry entry : m23177RSAaYb(abstractC2483xm)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, abstractC2483xm) { // from class: com.dev47apps.obsdroidcam.㿍ÈᴤÉẛÚᄜzᆘûⶨyシÅ㛽Ã㤒Ä㑓ï㮤Ýᯊhᵗô

                        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
                        public final /* synthetic */ Map.Entry f23653hKqkFVOX;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC2029RSAaYbLdHgwGP) this.f23653hKqkFVOX.getKey()).mo20463zyhKqkFVOX(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
