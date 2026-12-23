package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultMediaCodecAdapterFactory implements MediaCodecAdapter.Factory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f9906EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f9907ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9908zyhKqkFVOX;

    @Deprecated
    public DefaultMediaCodecAdapterFactory() {
        this.f9906EcrQTnpuWeUzy = 0;
        this.f9907ixm = true;
        this.f9908zyhKqkFVOX = null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m10372EcrQTnpuWeUzy() {
        int i = Util.f8239zyhKqkFVOX;
        if (i >= 31) {
            return true;
        }
        Context context = this.f9908zyhKqkFVOX;
        return context != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public MediaCodecAdapter mo10329zyhKqkFVOX(MediaCodecAdapter.Configuration configuration) {
        int i;
        if (Util.f8239zyhKqkFVOX < 23 || !((i = this.f9906EcrQTnpuWeUzy) == 1 || (i == 0 && m10372EcrQTnpuWeUzy()))) {
            return new SynchronousMediaCodecAdapter.Factory().mo10329zyhKqkFVOX(configuration);
        }
        int iM7652puWeUzyhK = MimeTypes.m7652puWeUzyhK(configuration.f9911ixm.f7273zyhKq);
        Log.m8168jtfZsNJMlC("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.m8425oBRSAaYb(iM7652puWeUzyhK));
        AsynchronousMediaCodecAdapter.Factory factory = new AsynchronousMediaCodecAdapter.Factory(iM7652puWeUzyhK);
        factory.m10330oBRSAaY(this.f9907ixm);
        return factory.mo10329zyhKqkFVOX(configuration);
    }

    public DefaultMediaCodecAdapterFactory(Context context) {
        this.f9908zyhKqkFVOX = context;
        this.f9906EcrQTnpuWeUzy = 0;
        this.f9907ixm = true;
    }
}
