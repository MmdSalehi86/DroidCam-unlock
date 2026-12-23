package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class zzie extends zzhq {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f43451EcrQTnpuWeUz;

    public zzie(zzht zzhtVar, int i, int i2) {
        super(m39593EcrQTnpuWeUzy(2008, 1));
        this.f43451EcrQTnpuWeUz = 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m39593EcrQTnpuWeUzy(int i, int i2) {
        if (i == 2000) {
            return i2 != 1 ? 2000 : 2001;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzie m39594zyhKqkFVOX(IOException iOException, zzht zzhtVar, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !zzgss.m37360zyhKqkFVOX(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new zzid(iOException, zzhtVar) : new zzie(iOException, zzhtVar, i2, i);
    }

    public zzie(IOException iOException, zzht zzhtVar, int i, int i2) {
        super(iOException, m39593EcrQTnpuWeUzy(i, i2));
        this.f43451EcrQTnpuWeUz = i2;
    }

    public zzie(String str, zzht zzhtVar, int i, int i2) {
        super(str, m39593EcrQTnpuWeUzy(i, i2));
        this.f43451EcrQTnpuWeUz = i2;
    }

    public zzie(String str, IOException iOException, zzht zzhtVar, int i, int i2) {
        super(str, iOException, m39593EcrQTnpuWeUzy(i, i2));
        this.f43451EcrQTnpuWeUz = i2;
    }
}
