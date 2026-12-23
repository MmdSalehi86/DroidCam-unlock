package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaul implements zzaum {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Logger f28420EcrQTnpuWeUzy = Logger.getLogger(zzaul.class.getName());

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ThreadLocal f28421zyhKqkFVOX = new zzauk(this);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract zzaup mo30199EcrQTnpuWeUzy(String str, byte[] bArr, String str2);

    @Override // com.google.android.gms.internal.ads.zzaum
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaup mo30200zyhKqkFVOX(zzimg zzimgVar, zzauq zzauqVar) throws EOFException {
        int iMo32551Cixm;
        long jMo32550EcrQTnpuWeUzy;
        long jZzc = zzimgVar.zzc();
        ThreadLocal threadLocal = this.f28421zyhKqkFVOX;
        ((ByteBuffer) threadLocal.get()).rewind().limit(8);
        do {
            iMo32551Cixm = zzimgVar.mo32551Cixm((ByteBuffer) threadLocal.get());
            if (iMo32551Cixm == 8) {
                ((ByteBuffer) threadLocal.get()).rewind();
                long jM30204zyhKqkFVOX = zzauo.m30204zyhKqkFVOX((ByteBuffer) threadLocal.get());
                byte[] bArr = null;
                if (jM30204zyhKqkFVOX < 8 && jM30204zyhKqkFVOX > 1) {
                    Logger logger = f28420EcrQTnpuWeUzy;
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(jM30204zyhKqkFVOX);
                    sb.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr2 = new byte[4];
                ((ByteBuffer) threadLocal.get()).get(bArr2);
                try {
                    String str = new String(bArr2, "ISO-8859-1");
                    if (jM30204zyhKqkFVOX == 1) {
                        ThreadLocal threadLocal2 = this.f28421zyhKqkFVOX;
                        ((ByteBuffer) threadLocal2.get()).limit(16);
                        zzimgVar.mo32551Cixm((ByteBuffer) threadLocal2.get());
                        ((ByteBuffer) threadLocal2.get()).position(8);
                        jMo32550EcrQTnpuWeUzy = zzauo.m30202RSAaYb((ByteBuffer) threadLocal2.get()) - 16;
                    } else {
                        jMo32550EcrQTnpuWeUzy = jM30204zyhKqkFVOX == 0 ? zzimgVar.mo32550EcrQTnpuWeUzy() - zzimgVar.zzc() : jM30204zyhKqkFVOX - 8;
                    }
                    if ("uuid".equals(str)) {
                        ThreadLocal threadLocal3 = this.f28421zyhKqkFVOX;
                        ((ByteBuffer) threadLocal3.get()).limit(((ByteBuffer) threadLocal3.get()).limit() + 16);
                        zzimgVar.mo32551Cixm((ByteBuffer) threadLocal3.get());
                        bArr = new byte[16];
                        for (int iPosition = ((ByteBuffer) threadLocal3.get()).position() - 16; iPosition < ((ByteBuffer) threadLocal3.get()).position(); iPosition++) {
                            bArr[iPosition - (((ByteBuffer) threadLocal3.get()).position() - 16)] = ((ByteBuffer) threadLocal3.get()).get(iPosition);
                        }
                        jMo32550EcrQTnpuWeUzy -= 16;
                    }
                    long j = jMo32550EcrQTnpuWeUzy;
                    zzaup zzaupVarMo30199EcrQTnpuWeUzy = mo30199EcrQTnpuWeUzy(str, bArr, zzauqVar instanceof zzaup ? ((zzaup) zzauqVar).mo30208zyhKqkFVOX() : "");
                    ThreadLocal threadLocal4 = this.f28421zyhKqkFVOX;
                    ((ByteBuffer) threadLocal4.get()).rewind();
                    zzaupVarMo30199EcrQTnpuWeUzy.mo30207ixm(zzimgVar, (ByteBuffer) threadLocal4.get(), j, this);
                    return zzaupVarMo30199EcrQTnpuWeUzy;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }
        } while (iMo32551Cixm >= 0);
        zzimgVar.mo32552puWeUzyhK(jZzc);
        throw new EOFException();
    }
}
