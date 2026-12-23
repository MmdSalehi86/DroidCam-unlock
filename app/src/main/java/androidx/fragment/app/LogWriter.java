package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
final class LogWriter extends Writer {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public StringBuilder f6733EcrQTnpuWeUz = new StringBuilder(128);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f6734hKqkFVOX;

    public LogWriter(String str) {
        this.f6734hKqkFVOX = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m6966zyhKqkFVOX();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m6966zyhKqkFVOX();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m6966zyhKqkFVOX();
            } else {
                this.f6733EcrQTnpuWeUz.append(c);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m6966zyhKqkFVOX() {
        if (this.f6733EcrQTnpuWeUz.length() > 0) {
            Log.d(this.f6734hKqkFVOX, this.f6733EcrQTnpuWeUz.toString());
            StringBuilder sb = this.f6733EcrQTnpuWeUz;
            sb.delete(0, sb.length());
        }
    }
}
