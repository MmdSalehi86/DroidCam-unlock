package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class zaav implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zaaw f25387hKqkFVOX;

    @Override // java.lang.Runnable
    public final void run() {
        this.f25387hKqkFVOX.f25388EcrQTnpuWeUzy.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    mo28160zyhKqkFVOX();
                }
            } catch (RuntimeException e) {
                this.f25387hKqkFVOX.f25401zyhKqkFVOX.m28214qkFVOXoB(e);
            }
        } finally {
            this.f25387hKqkFVOX.f25388EcrQTnpuWeUzy.unlock();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract void mo28160zyhKqkFVOX();
}
