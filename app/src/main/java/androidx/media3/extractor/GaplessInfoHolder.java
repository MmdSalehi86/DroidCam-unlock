package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class GaplessInfoHolder {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f11837ixm = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f11839zyhKqkFVOX = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f11838EcrQTnpuWeUzy = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m12163EcrQTnpuWeUzy(String str) {
        Matcher matcher = f11837ixm.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) Util.m8338lCixm(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) Util.m8338lCixm(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.f11839zyhKqkFVOX = i;
            this.f11838EcrQTnpuWeUzy = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m12164ixm(Metadata metadata) {
        for (int i = 0; i < metadata.m7637jtfZsNJMlC(); i++) {
            Metadata.Entry entryM7638oBRSAaY = metadata.m7638oBRSAaY(i);
            if (entryM7638oBRSAaY instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM7638oBRSAaY;
                if ("iTunSMPB".equals(commentFrame.f12118VOXoBRSAa) && m12163EcrQTnpuWeUzy(commentFrame.f12119RSAaY)) {
                    return true;
                }
            } else if (entryM7638oBRSAaY instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM7638oBRSAaY;
                if ("com.apple.iTunes".equals(internalFrame.f12134EcrQTnpuWeUz) && "iTunSMPB".equals(internalFrame.f12132VOXoBRSAa) && m12163EcrQTnpuWeUzy(internalFrame.f12133RSAaY)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m12165zyhKqkFVOX() {
        return (this.f11839zyhKqkFVOX == -1 || this.f11838EcrQTnpuWeUzy == -1) ? false : true;
    }
}
