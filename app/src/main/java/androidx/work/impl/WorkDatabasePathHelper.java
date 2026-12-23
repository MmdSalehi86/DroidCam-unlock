package androidx.work.impl;

import android.content.Context;
import androidx.work.Logger;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class WorkDatabasePathHelper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15748zyhKqkFVOX = Logger.m15677jtfZsNJMlC("WrkDbPathHelper");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String[] f15747EcrQTnpuWeUzy = {"-journal", "-shm", "-wal"};

    private WorkDatabasePathHelper() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static File m15772EcrQTnpuWeUzy(Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m15773RSAaYb() {
        return "androidx.work.workdb";
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static File m15774ixm(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static File m15775zyhKqkFVOX(Context context) {
        return m15774ixm(context, "androidx.work.workdb");
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Map m15776jtfZsNJMlC(Context context) {
        HashMap map = new HashMap();
        File fileM15772EcrQTnpuWeUzy = m15772EcrQTnpuWeUzy(context);
        File fileM15775zyhKqkFVOX = m15775zyhKqkFVOX(context);
        map.put(fileM15772EcrQTnpuWeUzy, fileM15775zyhKqkFVOX);
        for (String str : f15747EcrQTnpuWeUzy) {
            map.put(new File(fileM15772EcrQTnpuWeUzy.getPath() + str), new File(fileM15775zyhKqkFVOX.getPath() + str));
        }
        return map;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m15777oBRSAaY(Context context) {
        String str;
        if (m15772EcrQTnpuWeUzy(context).exists()) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15748zyhKqkFVOX, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map mapM15776jtfZsNJMlC = m15776jtfZsNJMlC(context);
            for (File file : mapM15776jtfZsNJMlC.keySet()) {
                File file2 = (File) mapM15776jtfZsNJMlC.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        Logger.m15676ixm().mo15681puWeUzyhK(f15748zyhKqkFVOX, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    if (file.renameTo(file2)) {
                        str = String.format(IYMZFCeqcg.TlIctfdYwVrxcI, file, file2);
                    } else {
                        str = String.format(SnuEYR.zALzDWeIcwwMC, file, file2);
                    }
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15748zyhKqkFVOX, str, new Throwable[0]);
                }
            }
        }
    }
}
