package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Segment;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0584em {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ long m20248EcrQTnpuWeUzy(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Segment.SIZE;
        }
        return m20250zyhKqkFVOX(reader, writer, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String m20249ixm(Reader reader) {
        N.m18278jtfZsNJMlC(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m20248EcrQTnpuWeUzy(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final long m20250zyhKqkFVOX(Reader reader, Writer writer, int i) throws IOException {
        N.m18278jtfZsNJMlC(reader, "<this>");
        N.m18278jtfZsNJMlC(writer, "out");
        char[] cArr = new char[i];
        int i2 = reader.read(cArr);
        long j = 0;
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            j += (long) i2;
            i2 = reader.read(cArr);
        }
        return j;
    }
}
