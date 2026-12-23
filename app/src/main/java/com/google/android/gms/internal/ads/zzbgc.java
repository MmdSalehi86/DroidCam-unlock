package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f29297EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f29298ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbfs f29299zyhKqkFVOX;

    public zzbgc(int i, int i2, int i3) {
        this.f29297EcrQTnpuWeUzy = i;
        i2 = (i2 > 64 || i2 < 0) ? 64 : i2;
        if (i3 <= 0) {
            this.f29298ixm = 1;
        } else {
            this.f29298ixm = i3;
        }
        this.f29299zyhKqkFVOX = new zzbga(i2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m31015zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
        Collections.sort(arrayList2, new zzbgb(this));
        HashSet hashSet = new HashSet();
        loop0: for (int i = 0; i < arrayList2.size(); i++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((zzbfr) arrayList2.get(i)).m31000oBRSAaY()), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (String str : strArrSplit) {
                    if (str.contains("'")) {
                        StringBuilder sb = new StringBuilder(str);
                        int i2 = 1;
                        boolean z = false;
                        while (true) {
                            int i3 = i2 + 2;
                            if (i3 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i2) == '\'') {
                                if (sb.charAt(i2 - 1) != ' ') {
                                    int i4 = i2 + 1;
                                    if ((sb.charAt(i4) == 's' || sb.charAt(i4) == 'S') && (i3 == sb.length() || sb.charAt(i3) == ' ')) {
                                        sb.insert(i2, ' ');
                                        i2 = i3;
                                    } else {
                                        sb.setCharAt(i2, ' ');
                                    }
                                } else {
                                    sb.setCharAt(i2, ' ');
                                }
                                z = true;
                            }
                            i2++;
                        }
                        String string = z ? sb.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    }
                    String[] strArrM31004EcrQTnpuWeUzy = zzbfw.m31004EcrQTnpuWeUzy(str, true);
                    int length = strArrM31004EcrQTnpuWeUzy.length;
                    int i5 = this.f29298ixm;
                    if (length >= i5) {
                        for (int i6 = 0; i6 < strArrM31004EcrQTnpuWeUzy.length; i6++) {
                            String strConcat = "";
                            for (int i7 = 0; i7 < i5; i7++) {
                                int i8 = i6 + i7;
                                if (i8 >= strArrM31004EcrQTnpuWeUzy.length) {
                                    break;
                                }
                                if (i7 > 0) {
                                    strConcat = strConcat.concat(" ");
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrM31004EcrQTnpuWeUzy[i8]));
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= this.f29297EcrQTnpuWeUzy) {
                                break loop0;
                            }
                        }
                        if (hashSet.size() >= this.f29297EcrQTnpuWeUzy) {
                            break loop0;
                        }
                    }
                }
            }
        }
        zzbfu zzbfuVar = new zzbfu();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                zzbfuVar.f29281EcrQTnpuWeUzy.write(this.f29299zyhKqkFVOX.mo31002zyhKqkFVOX((String) it.next()));
            } catch (IOException e) {
                int i9 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while writing hash to byteStream", e);
            }
        }
        return zzbfuVar.toString();
    }
}
