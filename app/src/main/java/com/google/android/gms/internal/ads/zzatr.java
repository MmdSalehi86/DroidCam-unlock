package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
final class zzatr implements zzatd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzasq f28383EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzasv f28384RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final BlockingQueue f28385ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f28386zyhKqkFVOX = new HashMap();

    public zzatr(zzasq zzasqVar, BlockingQueue blockingQueue, zzasv zzasvVar) {
        this.f28384RSAaYb = zzasvVar;
        this.f28383EcrQTnpuWeUzy = zzasqVar;
        this.f28385ixm = blockingQueue;
    }

    @Override // com.google.android.gms.internal.ads.zzatd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo30128EcrQTnpuWeUzy(zzate zzateVar) {
        try {
            Map map = this.f28386zyhKqkFVOX;
            String strM30140qkFVOXoB = zzateVar.m30140qkFVOXoB();
            List list = (List) map.remove(strM30140qkFVOXoB);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (zzatq.f28380EcrQTnpuWeUzy) {
                zzatq.m30165zyhKqkFVOX("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strM30140qkFVOXoB);
            }
            zzate zzateVar2 = (zzate) list.remove(0);
            map.put(strM30140qkFVOXoB, list);
            zzateVar2.m30135VOXoBRSAa(this);
            try {
                this.f28385ixm.put(zzateVar2);
            } catch (InterruptedException e) {
                zzatq.m30164ixm("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                this.f28383EcrQTnpuWeUzy.m30114zyhKqkFVOX();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized boolean m30167ixm(zzate zzateVar) {
        try {
            Map map = this.f28386zyhKqkFVOX;
            String strM30140qkFVOXoB = zzateVar.m30140qkFVOXoB();
            if (!map.containsKey(strM30140qkFVOXoB)) {
                map.put(strM30140qkFVOXoB, null);
                zzateVar.m30135VOXoBRSAa(this);
                if (zzatq.f28380EcrQTnpuWeUzy) {
                    zzatq.m30162EcrQTnpuWeUzy("new request, sending to network %s", strM30140qkFVOXoB);
                }
                return false;
            }
            List arrayList = (List) map.get(strM30140qkFVOXoB);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            zzateVar.m30149oBRSAaY("waiting-for-response");
            arrayList.add(zzateVar);
            map.put(strM30140qkFVOXoB, arrayList);
            if (zzatq.f28380EcrQTnpuWeUzy) {
                zzatq.m30162EcrQTnpuWeUzy("Request for cacheKey=%s is in flight, putting on hold.", strM30140qkFVOXoB);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzatd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30129zyhKqkFVOX(zzate zzateVar, zzatk zzatkVar) {
        List list;
        zzasn zzasnVar = zzatkVar.f28370EcrQTnpuWeUzy;
        if (zzasnVar == null || zzasnVar.m30108zyhKqkFVOX(System.currentTimeMillis())) {
            mo30128EcrQTnpuWeUzy(zzateVar);
            return;
        }
        String strM30140qkFVOXoB = zzateVar.m30140qkFVOXoB();
        synchronized (this) {
            list = (List) this.f28386zyhKqkFVOX.remove(strM30140qkFVOXoB);
        }
        if (list != null) {
            if (zzatq.f28380EcrQTnpuWeUzy) {
                zzatq.m30165zyhKqkFVOX("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strM30140qkFVOXoB);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f28384RSAaYb.m30119zyhKqkFVOX((zzate) it.next(), zzatkVar, null);
            }
        }
    }
}
