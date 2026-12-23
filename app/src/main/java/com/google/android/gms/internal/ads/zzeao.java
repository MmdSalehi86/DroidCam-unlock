package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeao {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f36875zyhKqkFVOX = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized Map m34494EcrQTnpuWeUzy() {
        HashMap map;
        map = new HashMap();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29677lCixm)).booleanValue()) {
            m34495ixm();
            for (Map.Entry entry : this.f36875zyhKqkFVOX.entrySet()) {
                map.put((zzear) entry.getKey(), new ArrayDeque((Collection) entry.getValue()));
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34495ixm() {
        long jLongValue;
        long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        Iterator it = this.f36875zyhKqkFVOX.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzear zzearVar = (zzear) entry.getKey();
            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
            int iMo34492EcrQTnpuWeUzy = zzearVar.mo34492EcrQTnpuWeUzy();
            if (iMo34492EcrQTnpuWeUzy == 0) {
                jLongValue = 0;
            } else if (iMo34492EcrQTnpuWeUzy == 1) {
                jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29686HgwGPDjt)).longValue();
            } else if (iMo34492EcrQTnpuWeUzy == 2) {
                jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30003vIEcrQTnpuWeUzy)).longValue();
            } else if (iMo34492EcrQTnpuWeUzy != 3) {
                jLongValue = 0;
            } else {
                jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30092Cixm)).longValue();
            }
            if (jLongValue == 0) {
                it.remove();
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                Iterator it2 = arrayDeque.iterator();
                while (it2.hasNext() && jMo28736zyhKqkFVOX - ((Long) it2.next()).longValue() > jLongValue) {
                    it2.remove();
                }
                if (arrayDeque.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m34496zyhKqkFVOX(long j, int i, long j2) {
        int iIntValue;
        ArrayDeque arrayDeque;
        Long l;
        try {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29677lCixm)).booleanValue()) {
                if (i == 2) {
                    zzeam zzeamVar = new zzeam();
                    zzeamVar.mo34491zyhKqkFVOX(j);
                    zzeamVar.mo34489EcrQTnpuWeUzy(1);
                    zzear zzearVarMo34490ixm = zzeamVar.mo34490ixm();
                    Map map = this.f36875zyhKqkFVOX;
                    ArrayDeque arrayDeque2 = (ArrayDeque) map.get(zzearVarMo34490ixm);
                    if (arrayDeque2 != null && !arrayDeque2.isEmpty()) {
                        arrayDeque2.removeFirst();
                        if (arrayDeque2.isEmpty()) {
                            map.remove(zzearVarMo34490ixm);
                        }
                    }
                    i = 2;
                }
                zzeam zzeamVar2 = new zzeam();
                zzeamVar2.mo34491zyhKqkFVOX(j);
                zzeamVar2.mo34489EcrQTnpuWeUzy(i);
                zzear zzearVarMo34490ixm2 = zzeamVar2.mo34490ixm();
                int iMo34492EcrQTnpuWeUzy = zzearVarMo34490ixm2.mo34492EcrQTnpuWeUzy();
                if (iMo34492EcrQTnpuWeUzy == 0) {
                    iIntValue = 0;
                } else if (iMo34492EcrQTnpuWeUzy == 1) {
                    iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29640hKqkFVOXoBR)).intValue();
                } else if (iMo34492EcrQTnpuWeUzy == 2) {
                    iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29557hKqkFVOXoB)).intValue();
                } else if (iMo34492EcrQTnpuWeUzy != 3) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30213fZsNJMlCix)).intValue();
                }
                if (iIntValue > 0) {
                    Map map2 = this.f36875zyhKqkFVOX;
                    ArrayDeque arrayDeque3 = (ArrayDeque) map2.get(zzearVarMo34490ixm2);
                    if (arrayDeque3 == null) {
                        arrayDeque3 = new ArrayDeque();
                        map2.put(zzearVarMo34490ixm2, arrayDeque3);
                    }
                    arrayDeque3.addLast(Long.valueOf(j2));
                    while (arrayDeque3.size() > iIntValue) {
                        arrayDeque3.removeFirst();
                    }
                    m34495ixm();
                    int iIntValue2 = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30271x6f32ff2)).intValue();
                    if (iIntValue2 <= 0) {
                        map2.clear();
                        return;
                    }
                    while (true) {
                        Iterator it = map2.values().iterator();
                        int size = 0;
                        while (it.hasNext()) {
                            size += ((ArrayDeque) it.next()).size();
                        }
                        if (size <= iIntValue2) {
                            break;
                        }
                        if (!map2.isEmpty()) {
                            Long l2 = Long.MAX_VALUE;
                            Map.Entry entry = null;
                            for (Map.Entry entry2 : map2.entrySet()) {
                                ArrayDeque arrayDeque4 = (ArrayDeque) entry2.getValue();
                                if (!arrayDeque4.isEmpty() && (l = (Long) arrayDeque4.peekFirst()) != null && l.longValue() < l2.longValue()) {
                                    entry = entry2;
                                    l2 = l;
                                }
                            }
                            if (entry != null && (arrayDeque = (ArrayDeque) entry.getValue()) != null && !arrayDeque.isEmpty()) {
                                arrayDeque.removeFirst();
                                if (arrayDeque.isEmpty()) {
                                    map2.remove(entry.getKey());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
