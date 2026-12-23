package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0341Vb extends AbstractC0319Sb {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ List m19206EcrQTnpuWeUzy(Path path, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "*";
        }
        return m19207zyhKqkFVOX(path, str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final List m19207zyhKqkFVOX(Path path, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(path, "<this>");
        N.m18278jtfZsNJMlC(str, "glob");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamM19040zyhKqkFVOX = AbstractC0334Ub.m19040zyhKqkFVOX(directoryStreamNewDirectoryStream);
            N.m18273ixm(directoryStreamM19040zyhKqkFVOX);
            List listM25145EcrQTnpuW = AbstractC2183aYbLdHgw.m25145EcrQTnpuW(directoryStreamM19040zyhKqkFVOX);
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(directoryStreamNewDirectoryStream, null);
            return listM25145EcrQTnpuW;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(directoryStreamNewDirectoryStream, th);
                throw th2;
            }
        }
    }
}
