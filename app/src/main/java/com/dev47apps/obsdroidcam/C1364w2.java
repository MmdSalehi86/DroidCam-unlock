package com.dev47apps.obsdroidcam;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1364w2 implements InterfaceC0364Yd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Set f20212EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile Set f20213zyhKqkFVOX = Collections.newSetFromMap(new ConcurrentHashMap());

    public C1364w2(Collection collection) {
        this.f20213zyhKqkFVOX.addAll(collection);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static C1364w2 m21701EcrQTnpuWeUzy(Collection collection) {
        return new C1364w2((Set) collection);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m21702RSAaYb() {
        try {
            Iterator it = this.f20213zyhKqkFVOX.iterator();
            while (it.hasNext()) {
                this.f20212EcrQTnpuWeUzy.add(((InterfaceC0364Yd) it.next()).get());
            }
            this.f20213zyhKqkFVOX = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f20212EcrQTnpuWeUzy == null) {
            synchronized (this) {
                try {
                    if (this.f20212EcrQTnpuWeUzy == null) {
                        this.f20212EcrQTnpuWeUzy = Collections.newSetFromMap(new ConcurrentHashMap());
                        m21702RSAaYb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f20212EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public synchronized void m21704zyhKqkFVOX(InterfaceC0364Yd interfaceC0364Yd) {
        try {
            if (this.f20212EcrQTnpuWeUzy == null) {
                this.f20213zyhKqkFVOX.add(interfaceC0364Yd);
            } else {
                this.f20212EcrQTnpuWeUzy.add(interfaceC0364Yd.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
