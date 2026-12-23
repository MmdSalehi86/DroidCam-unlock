package com.google.android.gms.ads.internal.util;

import android.util.Log;
import com.google.android.gms.internal.ads.zzbks;

/* JADX INFO: loaded from: classes2.dex */
public final class zze extends com.google.android.gms.ads.internal.util.client.zzo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final /* synthetic */ int f24516EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m27207DjtfZs(String str, Throwable th) {
        if (m27208qkFVOXoB()) {
            Log.v("Ads", str, th);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m27208qkFVOXoB() {
        return com.google.android.gms.ads.internal.util.client.zzo.m27053fZsNJMl(2) && ((Boolean) zzbks.f30571zyhKqkFVOX.m31482oBRSAaY()).booleanValue();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m27209YbLdHgwGPDjtfZsN(String str) {
        if (m27208qkFVOXoB()) {
            if (str == null || str.length() <= 4000) {
                Log.v("Ads", str);
                return;
            }
            boolean z = true;
            for (String str2 : com.google.android.gms.ads.internal.util.client.zzo.f24377zyhKqkFVOX.m37401RSAaYb(str)) {
                if (z) {
                    Log.v("Ads", str2);
                } else {
                    Log.v("Ads-cont", str2);
                }
                z = false;
            }
        }
    }
}
