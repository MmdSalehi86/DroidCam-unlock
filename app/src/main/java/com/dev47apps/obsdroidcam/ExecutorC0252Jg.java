package com.dev47apps.obsdroidcam;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC0252Jg implements Executor {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Executor f17120hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Jg$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Runnable f17121hKqkFVOX;

        public zyhKqkFVOX(Runnable runnable) {
            this.f17121hKqkFVOX = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f17121hKqkFVOX.run();
            } catch (Exception e) {
                N3.m18284RSAaYb("Executor", "Background execution failure.", e);
            }
        }
    }

    public ExecutorC0252Jg(Executor executor) {
        this.f17120hKqkFVOX = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f17120hKqkFVOX.execute(new zyhKqkFVOX(runnable));
    }
}
