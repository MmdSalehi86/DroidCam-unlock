package com.dev47apps.obsdroidcam;

import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛍR㯇SᴮAᶾÑᇱa㔹êᛧãᒷæ㬦Y㢖ÐᖲbᣥÓấLⵃd, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public interface RSAaYbLd {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zyhKqkFVOX f21187zyhKqkFVOX = zyhKqkFVOX.f21188zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final RSAaYbLd f21186EcrQTnpuWeUzy = new zyhKqkFVOX.C0064zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛍR㯇SᴮAᶾÑᇱa㔹êᛧãᒷæ㬦Y㢖ÐᖲbᣥÓấLⵃd$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ zyhKqkFVOX f21188zyhKqkFVOX = new zyhKqkFVOX();

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛍR㯇SᴮAᶾÑᇱa㔹êᛧãᒷæ㬦Y㢖ÐᖲbᣥÓấLⵃd$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static final class C0064zyhKqkFVOX implements RSAaYbLd {
            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public InterfaceC1524zj appendingSink(File file) {
                N.m18278jtfZsNJMlC(file, "file");
                try {
                    return AbstractC0340Va.m19201zyhKqkFVOX(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return AbstractC0340Va.m19201zyhKqkFVOX(file);
                }
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public void deleteContents(File file) throws IOException {
                N.m18278jtfZsNJMlC(file, "directory");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException(N.m18266DjtfZs("not a readable directory: ", file));
                }
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file2 = fileArrListFiles[i];
                    i++;
                    if (file2.isDirectory()) {
                        N.m18281oBRSAaY(file2, "file");
                        deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException(N.m18266DjtfZs("failed to delete ", file2));
                    }
                }
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public boolean exists(File file) {
                N.m18278jtfZsNJMlC(file, "file");
                return file.exists();
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public void rename(File file, File file2) throws IOException {
                N.m18278jtfZsNJMlC(file, "from");
                N.m18278jtfZsNJMlC(file2, "to");
                delete(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public InterfaceC1524zj sink(File file) {
                N.m18278jtfZsNJMlC(file, "file");
                try {
                    return AbstractC0347Wa.m19274qkFVOXoBRSAaY(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return AbstractC0347Wa.m19274qkFVOXoBRSAaY(file, false, 1, null);
                }
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public long size(File file) {
                N.m18278jtfZsNJMlC(file, "file");
                return file.length();
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public Rj source(File file) {
                N.m18278jtfZsNJMlC(file, "file");
                return AbstractC0340Va.m19197fZsNJMl(file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }

            @Override // com.dev47apps.obsdroidcam.RSAaYbLd
            public void delete(File file) throws IOException {
                N.m18278jtfZsNJMlC(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(N.m18266DjtfZs(MQgzfL.lvUaHGG, file));
                }
            }
        }
    }

    InterfaceC1524zj appendingSink(File file);

    void delete(File file);

    void deleteContents(File file);

    boolean exists(File file);

    void rename(File file, File file2);

    InterfaceC1524zj sink(File file);

    long size(File file);

    Rj source(File file);
}
