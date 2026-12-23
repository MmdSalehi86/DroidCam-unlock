package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbde {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f29119EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f29121ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbbs f29122zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Class[] f29124oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile Method f29120RSAaYb = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final CountDownLatch f29123jtfZsNJMlC = new CountDownLatch(1);

    public zzbde(zzbbs zzbbsVar, String str, String str2, Class... clsArr) {
        this.f29122zyhKqkFVOX = zzbbsVar;
        this.f29119EcrQTnpuWeUzy = str;
        this.f29121ixm = str2;
        this.f29124oBRSAaY = clsArr;
        zzbbsVar.m30740RSAaYb().submit(new zzbdd(this));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m30817EcrQTnpuWeUzy() {
        try {
            zzbbs zzbbsVar = this.f29122zyhKqkFVOX;
            Class<?> clsLoadClass = zzbbsVar.m30758oBRSAaY().loadClass(m30818ixm(zzbbsVar.m30755qkFVOXoBRSAaY(), this.f29119EcrQTnpuWeUzy));
            if (clsLoadClass != null) {
                this.f29120RSAaYb = clsLoadClass.getMethod(m30818ixm(zzbbsVar.m30755qkFVOXoBRSAaY(), this.f29121ixm), this.f29124oBRSAaY);
            }
        } catch (zzbaw | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused) {
        } finally {
            this.f29123jtfZsNJMlC.countDown();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m30818ixm(byte[] bArr, String str) {
        return new String(this.f29122zyhKqkFVOX.m30753jtfZsNJMlC().m30695EcrQTnpuWeUzy(bArr, str), "UTF-8");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Method m30819zyhKqkFVOX() {
        if (this.f29120RSAaYb != null) {
            return this.f29120RSAaYb;
        }
        try {
            if (this.f29123jtfZsNJMlC.await(2L, TimeUnit.SECONDS)) {
                return this.f29120RSAaYb;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
