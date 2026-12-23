package androidx.core.util;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class LogWriter extends Writer {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public StringBuilder f5274EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f5275hKqkFVOX;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m4730zyhKqkFVOX();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m4730zyhKqkFVOX();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m4730zyhKqkFVOX();
            } else {
                this.f5274EcrQTnpuWeUz.append(c);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m4730zyhKqkFVOX() {
        if (this.f5274EcrQTnpuWeUz.length() > 0) {
            Log.d(this.f5275hKqkFVOX, this.f5274EcrQTnpuWeUz.toString());
            StringBuilder sb = this.f5274EcrQTnpuWeUz;
            sb.delete(0, sb.length());
        }
    }
}
