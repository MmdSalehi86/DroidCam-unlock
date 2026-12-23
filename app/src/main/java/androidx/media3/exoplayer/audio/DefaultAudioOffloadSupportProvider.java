package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultAudioOffloadSupportProvider implements DefaultAudioSink.AudioOffloadSupportProvider {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Boolean f9519EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9520zyhKqkFVOX;

    public static final class Api29 {
        private Api29() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AudioOffloadSupport m9932zyhKqkFVOX(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? AudioOffloadSupport.f9419RSAaYb : new AudioOffloadSupport.Builder().m9805oBRSAaY(true).m9804qkFVOXoBRSAaY(z).m9802RSAaYb();
        }
    }

    public static final class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AudioOffloadSupport m9933zyhKqkFVOX(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return AudioOffloadSupport.f9419RSAaYb;
            }
            return new AudioOffloadSupport.Builder().m9805oBRSAaY(true).m9803jtfZsNJMlC(Util.f8239zyhKqkFVOX > 32 && playbackOffloadSupport == 2).m9804qkFVOXoBRSAaY(z).m9802RSAaYb();
        }
    }

    public DefaultAudioOffloadSupportProvider() {
        this(null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m9930EcrQTnpuWeUzy(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f9519EcrQTnpuWeUzy;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f9519EcrQTnpuWeUzy = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f9519EcrQTnpuWeUzy = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f9519EcrQTnpuWeUzy.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioOffloadSupportProvider
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AudioOffloadSupport mo9931zyhKqkFVOX(Format format, androidx.media3.common.AudioAttributes audioAttributes) {
        Assertions.m8066oBRSAaY(format);
        Assertions.m8066oBRSAaY(audioAttributes);
        int i = Util.f8239zyhKqkFVOX;
        if (i < 29 || format.f7272LdHgwGPDjtfZsNJM == -1) {
            return AudioOffloadSupport.f9419RSAaYb;
        }
        boolean zM9930EcrQTnpuWeUzy = m9930EcrQTnpuWeUzy(this.f9520zyhKqkFVOX);
        int iM7651ixm = MimeTypes.m7651ixm((String) Assertions.m8066oBRSAaY(format.f7273zyhKq), format.f7249fZsNJMl);
        if (iM7651ixm == 0 || i < Util.m8368OXoBRSAa(iM7651ixm)) {
            return AudioOffloadSupport.f9419RSAaYb;
        }
        int iM8336OXoBRS = Util.m8336OXoBRS(format.f7254RSAaY);
        if (iM8336OXoBRS == 0) {
            return AudioOffloadSupport.f9419RSAaYb;
        }
        try {
            AudioFormat audioFormatM8386YbLdHgw = Util.m8386YbLdHgw(format.f7272LdHgwGPDjtfZsNJM, iM8336OXoBRS, iM7651ixm);
            return i >= 31 ? Api31.m9933zyhKqkFVOX(audioFormatM8386YbLdHgw, audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX, zM9930EcrQTnpuWeUzy) : Api29.m9932zyhKqkFVOX(audioFormatM8386YbLdHgw, audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX, zM9930EcrQTnpuWeUzy);
        } catch (IllegalArgumentException unused) {
            return AudioOffloadSupport.f9419RSAaYb;
        }
    }

    public DefaultAudioOffloadSupportProvider(Context context) {
        this.f9520zyhKqkFVOX = context;
    }
}
