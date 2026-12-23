package com.dev47apps.obsdroidcam;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B8 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.B8$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends zyhKqkFVOX implements ScheduledExecutorService, InterfaceExecutorServiceC0825k3, AutoCloseable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final ScheduledExecutorService f16523EcrQTnpuWeUz;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.B8$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name and collision with other inner class name */
        public static final class RunnableC0034EcrQTnpuWeUzy extends OXoBRSAaYbL.lCixm implements Runnable {

            /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
            public final Runnable f16524lCixm;

            public RunnableC0034EcrQTnpuWeUzy(Runnable runnable) {
                this.f16524lCixm = (Runnable) AbstractC0342Vc.m19211fZsNJMl(runnable);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f16524lCixm.run();
                } catch (Throwable th) {
                    m25652EcrQTnpuWeUz(th);
                    throw th;
                }
            }

            @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL
            /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
            public String mo16993xm() {
                return "task=[" + this.f16524lCixm + "]";
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.B8$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX extends AbstractC1557PDjtfZsNJMl.zyhKqkFVOX implements InterfaceScheduledFutureC0692h3 {

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final ScheduledFuture f16525EcrQTnpuWeUz;

            public zyhKqkFVOX(InterfaceFutureC0647g3 interfaceFutureC0647g3, ScheduledFuture scheduledFuture) {
                super(interfaceFutureC0647g3);
                this.f16525EcrQTnpuWeUz = scheduledFuture;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractFutureC2243RSAaY, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean zCancel = super.cancel(z);
                if (zCancel) {
                    this.f16525EcrQTnpuWeUz.cancel(z);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f16525EcrQTnpuWeUz.getDelay(timeUnit);
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f16525EcrQTnpuWeUz.compareTo(delayed);
            }
        }

        public EcrQTnpuWeUzy(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f16523EcrQTnpuWeUz = (ScheduledExecutorService) AbstractC0342Vc.m19211fZsNJMl(scheduledExecutorService);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1835ZsNJMlCixm, java.lang.AutoCloseable
        public /* synthetic */ void close() {
            aYbLdHgwGPD.m22797zyhKqkFVOX(this);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC0692h3 schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            RunnableFutureC1258tn runnableFutureC1258tnM21543RSAaY = RunnableFutureC1258tn.m21543RSAaY(runnable, null);
            return new zyhKqkFVOX(runnableFutureC1258tnM21543RSAaY, this.f16523EcrQTnpuWeUz.schedule(runnableFutureC1258tnM21543RSAaY, j, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC0692h3 scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0034EcrQTnpuWeUzy runnableC0034EcrQTnpuWeUzy = new RunnableC0034EcrQTnpuWeUzy(runnable);
            return new zyhKqkFVOX(runnableC0034EcrQTnpuWeUzy, this.f16523EcrQTnpuWeUz.scheduleWithFixedDelay(runnableC0034EcrQTnpuWeUzy, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC0692h3 scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0034EcrQTnpuWeUzy runnableC0034EcrQTnpuWeUzy = new RunnableC0034EcrQTnpuWeUzy(runnable);
            return new zyhKqkFVOX(runnableC0034EcrQTnpuWeUzy, this.f16523EcrQTnpuWeUz.scheduleAtFixedRate(runnableC0034EcrQTnpuWeUzy, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC0692h3 schedule(Callable callable, long j, TimeUnit timeUnit) {
            RunnableFutureC1258tn runnableFutureC1258tnM21544LdHgwGPDjtfZsNJM = RunnableFutureC1258tn.m21544LdHgwGPDjtfZsNJM(callable);
            return new zyhKqkFVOX(runnableFutureC1258tnM21544LdHgwGPDjtfZsNJM, this.f16523EcrQTnpuWeUz.schedule(runnableFutureC1258tnM21544LdHgwGPDjtfZsNJM, j, timeUnit));
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.B8$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractC1835ZsNJMlCixm {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final ExecutorService f16526hKqkFVOX;

        public zyhKqkFVOX(ExecutorService executorService) {
            this.f16526hKqkFVOX = (ExecutorService) AbstractC0342Vc.m19211fZsNJMl(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            return this.f16526hKqkFVOX.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f16526hKqkFVOX.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f16526hKqkFVOX.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f16526hKqkFVOX.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f16526hKqkFVOX.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f16526hKqkFVOX.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f16526hKqkFVOX + "]";
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceExecutorServiceC0825k3 m16987EcrQTnpuWeUzy(ExecutorService executorService) {
        if (executorService instanceof InterfaceExecutorServiceC0825k3) {
            return (InterfaceExecutorServiceC0825k3) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new EcrQTnpuWeUzy((ScheduledExecutorService) executorService) : new zyhKqkFVOX(executorService);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Executor m16988zyhKqkFVOX() {
        return EnumC1893yhKqkFVOX.INSTANCE;
    }
}
