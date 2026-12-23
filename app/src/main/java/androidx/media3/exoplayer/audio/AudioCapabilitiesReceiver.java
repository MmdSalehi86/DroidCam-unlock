package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.pairip.VMRunner;

/* JADX INFO: loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Listener f9403EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AudioDeviceCallbackV23 f9404RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f9405fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AudioAttributes f9406lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Handler f9407ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AudioDeviceInfoApi23 f9408puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9409zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ExternalSurroundSoundSettingObserver f9410jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AudioCapabilities f9411qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final BroadcastReceiver f9412oBRSAaY;

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m9794EcrQTnpuWeUzy(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) Assertions.m8066oBRSAaY((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m9795zyhKqkFVOX(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) Assertions.m8066oBRSAaY((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    public final class AudioDeviceCallbackV23 extends AudioDeviceCallback {
        public AudioDeviceCallbackV23() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m9792jtfZsNJMlC(AudioCapabilities.m9770qkFVOXoBRSAaY(audioCapabilitiesReceiver.f9409zyhKqkFVOX, AudioCapabilitiesReceiver.this.f9406lCixm, AudioCapabilitiesReceiver.this.f9408puWeUzyhK));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (Util.m8365DjtfZsNJMl(audioDeviceInfoArr, AudioCapabilitiesReceiver.this.f9408puWeUzyhK)) {
                AudioCapabilitiesReceiver.this.f9408puWeUzyhK = null;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m9792jtfZsNJMlC(AudioCapabilities.m9770qkFVOXoBRSAaY(audioCapabilitiesReceiver.f9409zyhKqkFVOX, AudioCapabilitiesReceiver.this.f9406lCixm, AudioCapabilitiesReceiver.this.f9408puWeUzyhK));
        }
    }

    public final class ExternalSurroundSoundSettingObserver extends ContentObserver {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Uri f9414EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ContentResolver f9416zyhKqkFVOX;

        public ExternalSurroundSoundSettingObserver(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f9416zyhKqkFVOX = contentResolver;
            this.f9414EcrQTnpuWeUzy = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m9792jtfZsNJMlC(AudioCapabilities.m9770qkFVOXoBRSAaY(audioCapabilitiesReceiver.f9409zyhKqkFVOX, AudioCapabilitiesReceiver.this.f9406lCixm, AudioCapabilitiesReceiver.this.f9408puWeUzyhK));
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m9796EcrQTnpuWeUzy() {
            this.f9416zyhKqkFVOX.unregisterContentObserver(this);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m9797zyhKqkFVOX() {
            this.f9416zyhKqkFVOX.registerContentObserver(this.f9414EcrQTnpuWeUzy, false, this);
        }
    }

    public final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        public HdmiAudioPlugBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VMRunner.invoke("QQeccemXVbGerJgD", new Object[]{this, context, intent});
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo9798zyhKqkFVOX(AudioCapabilities audioCapabilities);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioCapabilitiesReceiver(Context context, Listener listener, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        Context applicationContext = context.getApplicationContext();
        this.f9409zyhKqkFVOX = applicationContext;
        this.f9403EcrQTnpuWeUzy = (Listener) Assertions.m8066oBRSAaY(listener);
        this.f9406lCixm = audioAttributes;
        this.f9408puWeUzyhK = audioDeviceInfoApi23;
        Handler handlerM8396LdHgwGPDjtfZsNJM = Util.m8396LdHgwGPDjtfZsNJM();
        this.f9407ixm = handlerM8396LdHgwGPDjtfZsNJM;
        int i = Util.f8239zyhKqkFVOX;
        Object[] objArr = 0;
        this.f9404RSAaYb = i >= 23 ? new AudioDeviceCallbackV23() : null;
        this.f9412oBRSAaY = i >= 21 ? new HdmiAudioPlugBroadcastReceiver() : null;
        Uri uriM9765fZsNJMl = AudioCapabilities.m9765fZsNJMl();
        this.f9410jtfZsNJMlC = uriM9765fZsNJMl != null ? new ExternalSurroundSoundSettingObserver(handlerM8396LdHgwGPDjtfZsNJM, applicationContext.getContentResolver(), uriM9765fZsNJMl) : null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m9789fZsNJMl() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f9405fZsNJMl) {
            this.f9411qkFVOXoBRSAaY = null;
            if (Util.f8239zyhKqkFVOX >= 23 && (audioDeviceCallbackV23 = this.f9404RSAaYb) != null) {
                Api23.m9794EcrQTnpuWeUzy(this.f9409zyhKqkFVOX, audioDeviceCallbackV23);
            }
            BroadcastReceiver broadcastReceiver = this.f9412oBRSAaY;
            if (broadcastReceiver != null) {
                this.f9409zyhKqkFVOX.unregisterReceiver(broadcastReceiver);
            }
            ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f9410jtfZsNJMlC;
            if (externalSurroundSoundSettingObserver != null) {
                externalSurroundSoundSettingObserver.m9796EcrQTnpuWeUzy();
            }
            this.f9405fZsNJMl = false;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m9790lCixm(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = this.f9408puWeUzyhK;
        if (Util.m8380ixm(audioDeviceInfo, audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.f9418zyhKqkFVOX)) {
            return;
        }
        AudioDeviceInfoApi23 audioDeviceInfoApi24 = audioDeviceInfo != null ? new AudioDeviceInfoApi23(audioDeviceInfo) : null;
        this.f9408puWeUzyhK = audioDeviceInfoApi24;
        m9792jtfZsNJMlC(AudioCapabilities.m9770qkFVOXoBRSAaY(this.f9409zyhKqkFVOX, this.f9406lCixm, audioDeviceInfoApi24));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m9791puWeUzyhK(AudioAttributes audioAttributes) {
        this.f9406lCixm = audioAttributes;
        m9792jtfZsNJMlC(AudioCapabilities.m9770qkFVOXoBRSAaY(this.f9409zyhKqkFVOX, audioAttributes, this.f9408puWeUzyhK));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m9792jtfZsNJMlC(AudioCapabilities audioCapabilities) {
        if (!this.f9405fZsNJMl || audioCapabilities.equals(this.f9411qkFVOXoBRSAaY)) {
            return;
        }
        this.f9411qkFVOXoBRSAaY = audioCapabilities;
        this.f9403EcrQTnpuWeUzy.mo9798zyhKqkFVOX(audioCapabilities);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AudioCapabilities m9793qkFVOXoBRSAaY() {
        AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.f9405fZsNJMl) {
            return (AudioCapabilities) Assertions.m8066oBRSAaY(this.f9411qkFVOXoBRSAaY);
        }
        this.f9405fZsNJMl = true;
        ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = this.f9410jtfZsNJMlC;
        if (externalSurroundSoundSettingObserver != null) {
            externalSurroundSoundSettingObserver.m9797zyhKqkFVOX();
        }
        if (Util.f8239zyhKqkFVOX >= 23 && (audioDeviceCallbackV23 = this.f9404RSAaYb) != null) {
            Api23.m9795zyhKqkFVOX(this.f9409zyhKqkFVOX, audioDeviceCallbackV23, this.f9407ixm);
        }
        AudioCapabilities audioCapabilitiesM9769jtfZsNJMlC = AudioCapabilities.m9769jtfZsNJMlC(this.f9409zyhKqkFVOX, this.f9412oBRSAaY != null ? this.f9409zyhKqkFVOX.registerReceiver(this.f9412oBRSAaY, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f9407ixm) : null, this.f9406lCixm, this.f9408puWeUzyhK);
        this.f9411qkFVOXoBRSAaY = audioCapabilitiesM9769jtfZsNJMlC;
        return audioCapabilitiesM9769jtfZsNJMlC;
    }
}
