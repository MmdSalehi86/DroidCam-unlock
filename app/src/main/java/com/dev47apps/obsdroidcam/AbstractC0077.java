package com.dev47apps.obsdroidcam;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ℌë㸰㻺ぴᾌⰭᭋ㵩ⱎↇᴚ㲦ᨉᄡⲉゔ㡂㾫㷧ⵘᅏṿⴉ㙀㞸ፉ㛹㤮ᶛሂᡑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0077 extends AbstractC2486DjtfZs {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ℌë㸰㻺ぴᾌⰭᭋ㵩ⱎↇᴚ㲦ᨉᄡⲉゔ㡂㾫㷧ⵘᅏṿⴉ㙀㞸ፉ㛹㤮ᶛሂᡑ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceC2125YbLdHgwGPDjt f21978EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Future f21979hKqkFVOX;

        public zyhKqkFVOX(Future future, InterfaceC2125YbLdHgwGPDjt interfaceC2125YbLdHgwGPDjt) {
            this.f21979hKqkFVOX = future;
            this.f21978EcrQTnpuWeUz = interfaceC2125YbLdHgwGPDjt;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM17985zyhKqkFVOX;
            Object obj = this.f21979hKqkFVOX;
            if ((obj instanceof K) && (thM17985zyhKqkFVOX = L.m17985zyhKqkFVOX((K) obj)) != null) {
                this.f21978EcrQTnpuWeUz.mo10904zyhKqkFVOX(thM17985zyhKqkFVOX);
                return;
            }
            try {
                this.f21978EcrQTnpuWeUz.onSuccess(AbstractC0077.m24175EcrQTnpuWeUzy(this.f21979hKqkFVOX));
            } catch (ExecutionException e) {
                this.f21978EcrQTnpuWeUz.mo10904zyhKqkFVOX(e.getCause());
            } catch (Throwable th) {
                this.f21978EcrQTnpuWeUz.mo10904zyhKqkFVOX(th);
            }
        }

        public String toString() {
            return C8.m17165EcrQTnpuWeUzy(this).m17169ixm(this.f21978EcrQTnpuWeUz).toString();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Object m24175EcrQTnpuWeUzy(Future future) {
        AbstractC0342Vc.m19223zyhKqkFVOX(future.isDone(), "Future was expected to be done: %s", future);
        return Go.m17596zyhKqkFVOX(future);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m24176zyhKqkFVOX(InterfaceFutureC0647g3 interfaceFutureC0647g3, InterfaceC2125YbLdHgwGPDjt interfaceC2125YbLdHgwGPDjt, Executor executor) {
        AbstractC0342Vc.m19211fZsNJMl(interfaceC2125YbLdHgwGPDjt);
        interfaceFutureC0647g3.mo2251qkFVOXoB(new zyhKqkFVOX(interfaceFutureC0647g3, interfaceC2125YbLdHgwGPDjt), executor);
    }
}
