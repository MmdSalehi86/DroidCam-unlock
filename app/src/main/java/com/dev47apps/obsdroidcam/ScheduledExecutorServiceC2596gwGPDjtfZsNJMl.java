package com.dev47apps.obsdroidcam;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㿍gᴤwẛáᄜGᆘPⶨDシj㛽Ç㤒t㑓â㮤ÛᯊfᵗÁᇪàṕZῡè㖧Ù㲸sⴘN㩹J㫹À㡓ðᒋMếéᦾúỷl, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ScheduledExecutorServiceC2596gwGPDjtfZsNJMl implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ScheduledExecutorService f23651EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ExecutorService f23652hKqkFVOX;

    public ScheduledExecutorServiceC2596gwGPDjtfZsNJMl(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f23652hKqkFVOX = executorService;
        this.f23651EcrQTnpuWeUz = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static /* synthetic */ void m26090fZsNJMl(Callable callable, ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        try {
            ecrQTnpuWeUzy.set(callable.call());
        } catch (Exception e) {
            ecrQTnpuWeUzy.mo25304zyhKqkFVOX(e);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static /* synthetic */ void m26093RSAaY(Runnable runnable, ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        try {
            runnable.run();
        } catch (Exception e) {
            ecrQTnpuWeUzy.mo25304zyhKqkFVOX(e);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static /* synthetic */ void m26095OXoBRSAa(Runnable runnable, ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        try {
            runnable.run();
            ecrQTnpuWeUzy.set(null);
        } catch (Exception e) {
            ecrQTnpuWeUzy.mo25304zyhKqkFVOX(e);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static /* synthetic */ void m26099YbLdHgwGPDjtfZsN(Runnable runnable, ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            ecrQTnpuWeUzy.mo25304zyhKqkFVOX(e);
            throw e;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f23652hKqkFVOX.awaitTermination(j, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        aYbLdHgwGPD.m22797zyhKqkFVOX(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f23652hKqkFVOX.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f23652hKqkFVOX.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f23652hKqkFVOX.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f23652hKqkFVOX.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f23652hKqkFVOX.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new ScheduledFutureC2208lCixm(new ScheduledFutureC2208lCixm.ixm() { // from class: com.dev47apps.obsdroidcam.ゆû㩞yቝÅὊÃ㺨Ä㮑ïጊÝ㨭hᦈô㼙KḓÏ㸚Â㗗q㴩Íᇋk㣑F
            @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.ixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final ScheduledFuture mo22157zyhKqkFVOX(ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl scheduledExecutorServiceC2596gwGPDjtfZsNJMl = this.f22327zyhKqkFVOX;
                return scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23651EcrQTnpuWeUz.schedule(new Runnable() { // from class: com.dev47apps.obsdroidcam.㢋tᡊâỌÛᢣf㢿Áḃà㙫Zョè㷵Ù㶉sᖞNၛJᰌÀᠥð㳒M㞛é㧤ú
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23652hKqkFVOX.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᚙÂᑒq㳌ÍዿkⰇFὮVᐪç㡫OᐷÕ㛤Ø㼃XⅦÞ㨤öᶴÒ㖿äἱoὟB
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl.m26095OXoBRSAa(runnable, ecrQTnpuWeUzy);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ScheduledFutureC2208lCixm(new ScheduledFutureC2208lCixm.ixm() { // from class: com.dev47apps.obsdroidcam.㚹dᾴHᔉìᲅgᜪwᚷá㔡GᰡPㆂDᘭjᣡÇ㱙tⶒâᲭÛᑯf㣧ÁᔼàᝂZᾩè㔟Ùᰍs㑈NဎJᐮÀ㺀ð
            @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.ixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final ScheduledFuture mo22157zyhKqkFVOX(ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl scheduledExecutorServiceC2596gwGPDjtfZsNJMl = this.f22815zyhKqkFVOX;
                return scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23651EcrQTnpuWeUz.scheduleAtFixedRate(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᗺu㖔Wⴎõᒙe㾽U㦟ÈᮄÉსÚὭzቆû㼫y㚻Å㷢ÃᒡÄᨵï㰚Ýᅁh㭍ô㝸KⳣÏẳÂ㥍qㇾÍᶏkဦFᚭV㶝ç㹶O㚤Õ㺡Ø㰥XᝃÞ㶔ö㓆Ò
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20957hKqkFVOX.f23652hKqkFVOX.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.㙦éᝠú㓖l㠍þᵇù㠧òᶑÿ㓄Cᐩµ㦦ñ㐏å㱸iᄽx
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl.m26099YbLdHgwGPDjtfZsN(runnable, ecrQTnpuWeUzy);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new ScheduledFutureC2208lCixm(new ScheduledFutureC2208lCixm.ixm() { // from class: com.dev47apps.obsdroidcam.ᅖý㞰RゲSㆶAᳬÑ㖷a㵴êᐞã㝐æჷYⷁÐᙶb㡺ÓᖩLὄd㠵Hᐜì㔸gᎧw㿇á㦒GᛛP
            @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.ixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final ScheduledFuture mo22157zyhKqkFVOX(ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl scheduledExecutorServiceC2596gwGPDjtfZsNJMl = this.f20533zyhKqkFVOX;
                return scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23651EcrQTnpuWeUz.scheduleWithFixedDelay(new Runnable() { // from class: com.dev47apps.obsdroidcam.ₜûᐋyốÅ㤈Ã㧝ÄẺï㐩ÝᯥhᏯô㚊K㓉ÏᶆÂᲰq㹨ÍᴜkᯝF㸑V㹚ç㦿OṙÕⷑØᑠX㐇Þ㳿öたÒᔏäⳭoᅹBᕇíሱüᕠÎፍÔ㗳ý㕡R
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23652hKqkFVOX.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ፔÉᖊÚ㝰z㓻û㥻yᱞÅᵢÃᥥÄᎽïᢵÝⴹhằôㄘKᢌÏᚈÂ㬀qመÍ㰏k
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl.m26093RSAaY(runnable, ecrQTnpuWeUzy);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f23652hKqkFVOX.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f23652hKqkFVOX.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f23652hKqkFVOX.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        return new ScheduledFutureC2208lCixm(new ScheduledFutureC2208lCixm.ixm() { // from class: com.dev47apps.obsdroidcam.㶹îᚫQṆø㵅T㟣n㛁ÌỰpᧉu㵹WⰆõⶕeᦝUᕀÈᮞÉ㡭Ú㳗zᨳû㪆y
            @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.ixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final ScheduledFuture mo22157zyhKqkFVOX(ScheduledFutureC2208lCixm.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl scheduledExecutorServiceC2596gwGPDjtfZsNJMl = this.f23459zyhKqkFVOX;
                return scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23651EcrQTnpuWeUz.schedule(new Callable() { // from class: com.dev47apps.obsdroidcam.㺾ÀᾆðᱚMၽéⴇú㳀lỸþኖù㔜òንÿ㘎C㜥µ㙇ñↈåᴅi㕞xᘈmᙪËⰠëⰻⴾᲘ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC2596gwGPDjtfZsNJMl.f23652hKqkFVOX.submit(new Runnable() { // from class: com.dev47apps.obsdroidcam.ሎdἔH㥱ìፌgⲾwKáヽGᙐPᵬDᦟjⵋÇᴙt㰫âᔥÛᑥfጜÁ㼼àⳙZᘹèᘦÙめs㓱NᓟJᦛÀ㮾ð㱃M㽰éდú
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC2596gwGPDjtfZsNJMl.m26090fZsNJMl(callable, ecrQTnpuWeUzy);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f23652hKqkFVOX.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f23652hKqkFVOX.submit(runnable);
    }
}
