package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes2.dex */
public final class zal {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public GoogleApiAvailabilityLight f25817EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseIntArray f25818zyhKqkFVOX;

    public zal() {
        this(GoogleApiAvailability.m27830zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m28609EcrQTnpuWeUzy(Context context, Api.Client client) {
        Preconditions.m28484qkFVOXoB(context);
        Preconditions.m28484qkFVOXoB(client);
        int iMo27832fZsNJMl = 0;
        if (!client.mo27892DjtfZs()) {
            return 0;
        }
        int iMo27903zyhKq = client.mo27903zyhKq();
        int iM28611zyhKqkFVOX = m28611zyhKqkFVOX(context, iMo27903zyhKq);
        if (iM28611zyhKqkFVOX != -1) {
            return iM28611zyhKqkFVOX;
        }
        int i = 0;
        while (true) {
            if (i >= this.f25818zyhKqkFVOX.size()) {
                iMo27832fZsNJMl = -1;
                break;
            }
            int iKeyAt = this.f25818zyhKqkFVOX.keyAt(i);
            if (iKeyAt > iMo27903zyhKq && this.f25818zyhKqkFVOX.get(iKeyAt) == 0) {
                break;
            }
            i++;
        }
        if (iMo27832fZsNJMl == -1) {
            iMo27832fZsNJMl = this.f25817EcrQTnpuWeUzy.mo27832fZsNJMl(context, iMo27903zyhKq);
        }
        this.f25818zyhKqkFVOX.put(iMo27903zyhKq, iMo27832fZsNJMl);
        return iMo27832fZsNJMl;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m28610ixm() {
        this.f25818zyhKqkFVOX.clear();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m28611zyhKqkFVOX(Context context, int i) {
        return this.f25818zyhKqkFVOX.get(i, -1);
    }

    public zal(GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        this.f25818zyhKqkFVOX = new SparseIntArray();
        Preconditions.m28484qkFVOXoB(googleApiAvailabilityLight);
        this.f25817EcrQTnpuWeUzy = googleApiAvailabilityLight;
    }
}
