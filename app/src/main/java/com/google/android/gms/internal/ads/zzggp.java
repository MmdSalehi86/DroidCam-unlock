package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzggp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MotionEvent f40784EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayDeque f40786zyhKqkFVOX = new ArrayDeque();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzggn f40785ixm = new zzggn();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m37001EcrQTnpuWeUzy(Map map) {
        try {
            MotionEvent motionEvent = this.f40784EcrQTnpuWeUzy;
            if (motionEvent != null) {
                map.put("nv", motionEvent);
            }
            map.put("oe", this.f40785ixm);
            ArrayDeque arrayDeque = this.f40786zyhKqkFVOX;
            map.put("ro", arrayDeque.toArray(new zzggo[arrayDeque.size()]));
            this.f40785ixm = new zzggn();
            arrayDeque.clear();
            MotionEvent motionEvent2 = this.f40784EcrQTnpuWeUzy;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                this.f40784EcrQTnpuWeUzy = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m37002zyhKqkFVOX(MotionEvent motionEvent) {
        try {
            if (motionEvent.getAction() == 1) {
                this.f40784EcrQTnpuWeUzy = MotionEvent.obtain(motionEvent);
            }
            this.f40785ixm.m37000zyhKqkFVOX(motionEvent);
            ArrayDeque arrayDeque = this.f40786zyhKqkFVOX;
            if (arrayDeque.size() >= 6) {
                arrayDeque.remove();
            }
            arrayDeque.add(new zzggo(motionEvent));
        } catch (Throwable th) {
            throw th;
        }
    }
}
