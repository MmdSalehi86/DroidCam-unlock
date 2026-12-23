package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f29229EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f29231zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f29230ixm = new LinkedList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m30970EcrQTnpuWeUzy(zzbfg zzbfgVar) {
        synchronized (this.f29231zyhKqkFVOX) {
            try {
                Iterator it = this.f29230ixm.iterator();
                while (it.hasNext()) {
                    zzbfg zzbfgVar2 = (zzbfg) it.next();
                    if (com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().zzc()) {
                        if (!com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27237ixm() && !zzbfgVar.equals(zzbfgVar2) && zzbfgVar2.m30963ixm().equals(zzbfgVar.m30963ixm())) {
                            it.remove();
                            return true;
                        }
                    } else if (!zzbfgVar.equals(zzbfgVar2) && zzbfgVar2.m30957EcrQTnpuWeUzy().equals(zzbfgVar.m30957EcrQTnpuWeUzy())) {
                        it.remove();
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30971ixm(zzbfg zzbfgVar) {
        synchronized (this.f29231zyhKqkFVOX) {
            try {
                List list = this.f29230ixm;
                if (list.size() >= 10) {
                    int size = list.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 30);
                    sb.append("Queue is full, current size = ");
                    sb.append(size);
                    String string = sb.toString();
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
                    list.remove(0);
                }
                int i2 = this.f29229EcrQTnpuWeUzy;
                this.f29229EcrQTnpuWeUzy = i2 + 1;
                zzbfgVar.m30966YbLdHgwGPDjtfZsN(i2);
                zzbfgVar.m30964puWeUzyhK();
                list.add(zzbfgVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m30972zyhKqkFVOX(zzbfg zzbfgVar) {
        synchronized (this.f29231zyhKqkFVOX) {
            try {
                return this.f29230ixm.contains(zzbfgVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
