package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataOutputStream f26986EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ByteArrayOutputStream f26987zyhKqkFVOX;

    public zzajb() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f26987zyhKqkFVOX = byteArrayOutputStream;
        this.f26986EcrQTnpuWeUzy = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m29512EcrQTnpuWeUzy(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] m29513zyhKqkFVOX(zzaja zzajaVar) {
        ByteArrayOutputStream byteArrayOutputStream = this.f26987zyhKqkFVOX;
        byteArrayOutputStream.reset();
        try {
            DataOutputStream dataOutputStream = this.f26986EcrQTnpuWeUzy;
            m29512EcrQTnpuWeUzy(dataOutputStream, zzajaVar.f26983zyhKqkFVOX);
            m29512EcrQTnpuWeUzy(dataOutputStream, zzajaVar.f26980EcrQTnpuWeUzy);
            dataOutputStream.writeLong(zzajaVar.f26982ixm);
            dataOutputStream.writeLong(zzajaVar.f26981RSAaYb);
            dataOutputStream.write(zzajaVar.f26985oBRSAaY);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
