package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbfu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ByteArrayOutputStream f29282zyhKqkFVOX = new ByteArrayOutputStream(Buffer.SEGMENTING_THRESHOLD);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Base64OutputStream f29281EcrQTnpuWeUzy = new Base64OutputStream(this.f29282zyhKqkFVOX, 10);

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        try {
            this.f29281EcrQTnpuWeUzy.close();
        } catch (IOException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("HashManager: Unable to convert to Base64.", e);
        }
        try {
            try {
                this.f29282zyhKqkFVOX.close();
                string = this.f29282zyhKqkFVOX.toString();
            } catch (IOException e2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("HashManager: Unable to convert to Base64.", e2);
                string = "";
            }
            return string;
        } finally {
            this.f29282zyhKqkFVOX = null;
            this.f29281EcrQTnpuWeUzy = null;
        }
    }
}
