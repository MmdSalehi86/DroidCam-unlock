package com.google.ads.mediation.inmobi;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class InMobiMemoryCache {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f23724zyhKqkFVOX = Collections.synchronizedMap(new LinkedHashMap(10, 1.5f, true));

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f23722EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f23723ixm = 1000000;

    public InMobiMemoryCache() {
        m26211oBRSAaY(Runtime.getRuntime().maxMemory() / 4);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Drawable m26207EcrQTnpuWeUzy(String str) {
        try {
            if (this.f23724zyhKqkFVOX.containsKey(str)) {
                return (Drawable) this.f23724zyhKqkFVOX.get(str);
            }
            return null;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m26208RSAaYb(String str, Drawable drawable) {
        try {
            if (this.f23724zyhKqkFVOX.containsKey(str)) {
                this.f23722EcrQTnpuWeUzy -= m26209ixm(((BitmapDrawable) this.f23724zyhKqkFVOX.get(str)).getBitmap());
            }
            this.f23724zyhKqkFVOX.put(str, drawable);
            this.f23722EcrQTnpuWeUzy += m26209ixm(((BitmapDrawable) drawable).getBitmap());
            m26210zyhKqkFVOX();
            Log.d("MemoryCache", "Drawable used from cache");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m26209ixm(Bitmap bitmap) {
        if (bitmap == null) {
            return 0L;
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m26211oBRSAaY(long j) {
        this.f23723ixm = j;
        Log.i("MemoryCache", "MemoryCache will use up to " + ((this.f23723ixm / 1024.0d) / 1024.0d) + "MB");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m26210zyhKqkFVOX() {
        Log.i("MemoryCache", "cache size=" + this.f23722EcrQTnpuWeUzy + " length=" + this.f23724zyhKqkFVOX.size());
        if (this.f23722EcrQTnpuWeUzy > this.f23723ixm) {
            Iterator it = this.f23724zyhKqkFVOX.entrySet().iterator();
            while (it.hasNext()) {
                this.f23722EcrQTnpuWeUzy -= m26209ixm(((BitmapDrawable) ((Map.Entry) it.next()).getValue()).getBitmap());
                it.remove();
                if (this.f23722EcrQTnpuWeUzy <= this.f23723ixm) {
                    break;
                }
            }
            Log.i("MemoryCache", xBrkh.LRQ + this.f23724zyhKqkFVOX.size());
        }
    }
}
