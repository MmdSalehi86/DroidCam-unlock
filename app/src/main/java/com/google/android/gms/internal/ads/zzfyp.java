package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.Segment;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final File f40250EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final File f40251RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final File f40252ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbeb f40253zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public byte[] f40254oBRSAaY;

    public zzfyp(zzbeb zzbebVar, File file, File file2, File file3) {
        this.f40253zyhKqkFVOX = zzbebVar;
        this.f40250EcrQTnpuWeUzy = file;
        this.f40252ixm = file3;
        this.f40251RSAaYb = file2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final File m36562EcrQTnpuWeUzy() {
        return this.f40250EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] m36563RSAaYb() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrM39353ixm;
        FileInputStream fileInputStream2 = null;
        if (this.f40254oBRSAaY == null) {
            try {
                fileInputStream = new FileInputStream(this.f40251RSAaYb);
                try {
                    zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
                    ArrayList arrayList = new ArrayList();
                    int iMin = 256;
                    while (true) {
                        byte[] bArr = new byte[iMin];
                        int i = 0;
                        while (i < iMin) {
                            int i2 = fileInputStream.read(bArr, i, iMin - i);
                            if (i2 == -1) {
                                break;
                            }
                            i += i2;
                        }
                        zzida zzidaVarM39347LdHgwGPDjtfZsNJM = i == 0 ? null : zzida.m39347LdHgwGPDjtfZsNJM(bArr, 0, i);
                        if (zzidaVarM39347LdHgwGPDjtfZsNJM == null) {
                            break;
                        }
                        arrayList.add(zzidaVarM39347LdHgwGPDjtfZsNJM);
                        iMin = Math.min(iMin + iMin, Segment.SIZE);
                    }
                    bArrM39353ixm = zzida.m39343EcrQTnpuWeU(arrayList).m39353ixm();
                    IOUtils.m28764zyhKqkFVOX(fileInputStream);
                } catch (IOException unused) {
                    IOUtils.m28764zyhKqkFVOX(fileInputStream);
                    bArrM39353ixm = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    IOUtils.m28764zyhKqkFVOX(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.f40254oBRSAaY = bArrM39353ixm;
        }
        byte[] bArr2 = this.f40254oBRSAaY;
        if (bArr2 == null) {
            return null;
        }
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final File m36564ixm() {
        return this.f40252ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbeb m36565zyhKqkFVOX() {
        return this.f40253zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m36566oBRSAaY(long j) {
        return this.f40253zyhKqkFVOX.m30890Cixm() - (System.currentTimeMillis() / 1000) < 3600;
    }
}
