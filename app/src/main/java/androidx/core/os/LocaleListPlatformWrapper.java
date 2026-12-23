package androidx.core.os;

import android.os.LocaleList;
import com.dev47apps.obsdroidcam.AbstractC1230t3;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class LocaleListPlatformWrapper implements LocaleListInterface {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LocaleList f5115zyhKqkFVOX;

    public LocaleListPlatformWrapper(Object obj) {
        this.f5115zyhKqkFVOX = AbstractC1230t3.m21394zyhKqkFVOX(obj);
    }

    public boolean equals(Object obj) {
        return this.f5115zyhKqkFVOX.equals(((LocaleListInterface) obj).mo4566EcrQTnpuWeUzy());
    }

    @Override // androidx.core.os.LocaleListInterface
    public Locale get(int i) {
        return this.f5115zyhKqkFVOX.get(i);
    }

    public int hashCode() {
        return this.f5115zyhKqkFVOX.hashCode();
    }

    @Override // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
        return this.f5115zyhKqkFVOX.isEmpty();
    }

    @Override // androidx.core.os.LocaleListInterface
    public int size() {
        return this.f5115zyhKqkFVOX.size();
    }

    public String toString() {
        return this.f5115zyhKqkFVOX.toString();
    }

    @Override // androidx.core.os.LocaleListInterface
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Object mo4566EcrQTnpuWeUzy() {
        return this.f5115zyhKqkFVOX;
    }

    @Override // androidx.core.os.LocaleListInterface
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo4567zyhKqkFVOX() {
        return this.f5115zyhKqkFVOX.toLanguageTags();
    }
}
