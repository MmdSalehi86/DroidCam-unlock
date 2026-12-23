package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbfs f29283EcrQTnpuWeUzy = new zzbfx();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f29284zyhKqkFVOX;

    public zzbfv(int i) {
        this.f29284zyhKqkFVOX = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m31003zyhKqkFVOX(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append(((String) arrayList.get(i)).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] strArrSplit = sb.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zzbfu zzbfuVar = new zzbfu();
        int i2 = this.f29284zyhKqkFVOX;
        PriorityQueue priorityQueue = new PriorityQueue(i2, new zzbft(this));
        for (String str : strArrSplit) {
            String[] strArrM31004EcrQTnpuWeUzy = zzbfw.m31004EcrQTnpuWeUzy(str, false);
            if (strArrM31004EcrQTnpuWeUzy.length != 0) {
                zzbfz.m31009zyhKqkFVOX(strArrM31004EcrQTnpuWeUzy, i2, 6, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzbfuVar.f29281EcrQTnpuWeUzy.write(this.f29283EcrQTnpuWeUzy.mo31002zyhKqkFVOX(((zzbfy) it.next()).f29286EcrQTnpuWeUzy));
            } catch (IOException e) {
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while writing hash to byteStream", e);
            }
        }
        return zzbfuVar.toString();
    }
}
