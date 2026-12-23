package androidx.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.ixm;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AudioCapabilities {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f9397EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseArray f9398zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final AudioCapabilities f9395ixm = new AudioCapabilities(TnpuWeUzyhK.m22172hKqkFVOX(AudioProfile.f9399RSAaYb));

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final TnpuWeUzyhK f9394RSAaYb = TnpuWeUzyhK.m22166LdHgwGPDjtfZsNJM(2, 5, 6);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final AbstractC1985TnpuWeUzyhK f9396oBRSAaY = new AbstractC1985TnpuWeUzyhK.zyhKqkFVOX().m24383jtfZsNJMlC(5, 6).m24383jtfZsNJMlC(17, 6).m24383jtfZsNJMlC(7, 6).m24383jtfZsNJMlC(30, 10).m24383jtfZsNJMlC(18, 6).m24383jtfZsNJMlC(6, 8).m24383jtfZsNJMlC(8, 8).m24383jtfZsNJMlC(14, 8).m24380ixm();

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static boolean m9775EcrQTnpuWeUzy(AudioManager audioManager, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            AudioDeviceInfo[] devices = audioDeviceInfoApi23 == null ? ((AudioManager) Assertions.m8066oBRSAaY(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfoApi23.f9418zyhKqkFVOX};
            AbstractC1801Cixm abstractC1801CixmM9776zyhKqkFVOX = m9776zyhKqkFVOX();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (abstractC1801CixmM9776zyhKqkFVOX.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        private static AbstractC1801Cixm m9776zyhKqkFVOX() {
            AbstractC1801Cixm.zyhKqkFVOX zyhkqkfvoxM23604lCixm = new AbstractC1801Cixm.zyhKqkFVOX().m23604lCixm(8, 7);
            int i = Util.f8239zyhKqkFVOX;
            if (i >= 31) {
                zyhkqkfvoxM23604lCixm.m23604lCixm(26, 27);
            }
            if (i >= 33) {
                zyhkqkfvoxM23604lCixm.mo22182zyhKqkFVOX(30);
            }
            return zyhkqkfvoxM23604lCixm.m23602DjtfZs();
        }
    }

    public static final class Api29 {
        private Api29() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m9777EcrQTnpuWeUzy(int i, int i2, AudioAttributes audioAttributes) {
            for (int i3 = 10; i3 > 0; i3--) {
                int iM8336OXoBRS = Util.m8336OXoBRS(i3);
                if (iM8336OXoBRS != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iM8336OXoBRS).build(), audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX)) {
                    return i3;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static TnpuWeUzyhK m9778zyhKqkFVOX(AudioAttributes audioAttributes) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            Oo it = AudioCapabilities.f9396oBRSAaY.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Util.f8239zyhKqkFVOX >= Util.m8368OXoBRSAa(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX)) {
                    zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(num);
                }
            }
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(2);
            return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        }
    }

    public static final class Api33 {
        private Api33() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static AudioDeviceInfoApi23 m9779EcrQTnpuWeUzy(AudioManager audioManager, AudioAttributes audioAttributes) {
            try {
                List audioDevicesForAttributes = ((AudioManager) Assertions.m8066oBRSAaY(audioManager)).getAudioDevicesForAttributes(audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new AudioDeviceInfoApi23((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AudioCapabilities m9780zyhKqkFVOX(AudioManager audioManager, AudioAttributes audioAttributes) {
            return new AudioCapabilities(AudioCapabilities.m9766ixm(audioManager.getDirectProfilesForAttributes(audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX)));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m9763EcrQTnpuWeUzy() {
        String str = Util.f8237ixm;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TnpuWeUzyhK m9764RSAaYb(int[] iArr, int i) {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new AudioProfile(i2, i));
        }
        return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Uri m9765fZsNJMl() {
        if (m9763EcrQTnpuWeUzy()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TnpuWeUzyhK m9766ixm(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(Q.m18597ixm(12)));
        for (int i = 0; i < list.size(); i++) {
            android.media.AudioProfile audioProfileM22063zyhKqkFVOX = ixm.m22063zyhKqkFVOX(list.get(i));
            if (audioProfileM22063zyhKqkFVOX.getEncapsulationType() != 1) {
                int format = audioProfileM22063zyhKqkFVOX.getFormat();
                if (Util.m8413bLdHgwGPDjtfZs(format) || f9396oBRSAaY.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) Assertions.m8066oBRSAaY((Set) map.get(Integer.valueOf(format)))).addAll(Q.m18597ixm(audioProfileM22063zyhKqkFVOX.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(Q.m18597ixm(audioProfileM22063zyhKqkFVOX.getChannelMasks())));
                    }
                }
            }
        }
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        for (Map.Entry entry : map.entrySet()) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new AudioProfile(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m9767puWeUzyhK(int i) {
        int i2 = Util.f8239zyhKqkFVOX;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(Util.f8229EcrQTnpuWeUzy) && i == 1) {
            i = 2;
        }
        return Util.m8336OXoBRS(i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static AudioCapabilities m9769jtfZsNJMlC(Context context, Intent intent, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        AudioManager audioManager = (AudioManager) Assertions.m8066oBRSAaY(context.getSystemService("audio"));
        if (audioDeviceInfoApi23 == null) {
            audioDeviceInfoApi23 = Util.f8239zyhKqkFVOX >= 33 ? Api33.m9779EcrQTnpuWeUzy(audioManager, audioAttributes) : null;
        }
        int i = Util.f8239zyhKqkFVOX;
        if (i >= 33 && (Util.m8346puWeUzyh(context) || Util.m8318yhKqkFVOXoB(context))) {
            return Api33.m9780zyhKqkFVOX(audioManager, audioAttributes);
        }
        if (i >= 23 && Api23.m9775EcrQTnpuWeUzy(audioManager, audioDeviceInfoApi23)) {
            return f9395ixm;
        }
        AbstractC1801Cixm.zyhKqkFVOX zyhkqkfvox = new AbstractC1801Cixm.zyhKqkFVOX();
        zyhkqkfvox.mo22182zyhKqkFVOX(2);
        if (i >= 29 && (Util.m8346puWeUzyh(context) || Util.m8318yhKqkFVOXoB(context))) {
            zyhkqkfvox.m23603fZsNJMl(Api29.m9778zyhKqkFVOX(audioAttributes));
            return new AudioCapabilities(m9764RSAaYb(Q.m18596qkFVOXoB(zyhkqkfvox.m23602DjtfZs()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || m9763EcrQTnpuWeUzy()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zyhkqkfvox.m23603fZsNJMl(f9394RSAaYb);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new AudioCapabilities(m9764RSAaYb(Q.m18596qkFVOXoB(zyhkqkfvox.m23602DjtfZs()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zyhkqkfvox.m23603fZsNJMl(Q.m18597ixm(intArrayExtra));
        }
        return new AudioCapabilities(m9764RSAaYb(Q.m18596qkFVOXoB(zyhkqkfvox.m23602DjtfZs()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static AudioCapabilities m9770qkFVOXoBRSAaY(Context context, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        return m9769jtfZsNJMlC(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, audioDeviceInfoApi23);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static AudioCapabilities m9771oBRSAaY(Context context, AudioAttributes audioAttributes, AudioDeviceInfo audioDeviceInfo) {
        return m9770qkFVOXoBRSAaY(context, audioAttributes, (Util.f8239zyhKqkFVOX < 23 || audioDeviceInfo == null) ? null : new AudioDeviceInfoApi23(audioDeviceInfo));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Util.m8378ixm(this.f9398zyhKqkFVOX, audioCapabilities.f9398zyhKqkFVOX) && this.f9397EcrQTnpuWeUzy == audioCapabilities.f9397EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return this.f9397EcrQTnpuWeUzy + (Util.m8354lCixm(this.f9398zyhKqkFVOX) * 31);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m9772DjtfZs(int i) {
        return Util.m8409OXoBRSAaYbL(this.f9398zyhKqkFVOX, i);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Pair m9773lCixm(Format format, AudioAttributes audioAttributes) {
        int iM7651ixm = MimeTypes.m7651ixm((String) Assertions.m8066oBRSAaY(format.f7273zyhKq), format.f7249fZsNJMl);
        if (!f9396oBRSAaY.containsKey(Integer.valueOf(iM7651ixm))) {
            return null;
        }
        if (iM7651ixm == 18 && !m9772DjtfZs(18)) {
            iM7651ixm = 6;
        } else if ((iM7651ixm == 8 && !m9772DjtfZs(8)) || (iM7651ixm == 30 && !m9772DjtfZs(30))) {
            iM7651ixm = 7;
        }
        if (!m9772DjtfZs(iM7651ixm)) {
            return null;
        }
        AudioProfile audioProfile = (AudioProfile) Assertions.m8066oBRSAaY((AudioProfile) this.f9398zyhKqkFVOX.get(iM7651ixm));
        int iM9782EcrQTnpuWeUzy = format.f7254RSAaY;
        if (iM9782EcrQTnpuWeUzy == -1 || iM7651ixm == 18) {
            int i = format.f7272LdHgwGPDjtfZsNJM;
            if (i == -1) {
                i = 48000;
            }
            iM9782EcrQTnpuWeUzy = audioProfile.m9782EcrQTnpuWeUzy(i, audioAttributes);
        } else if (!format.f7273zyhKq.equals("audio/vnd.dts.uhd;profile=p2") || Util.f8239zyhKqkFVOX >= 33) {
            if (!audioProfile.m9783ixm(iM9782EcrQTnpuWeUzy)) {
                return null;
            }
        } else if (iM9782EcrQTnpuWeUzy > 10) {
            return null;
        }
        int iM9767puWeUzyhK = m9767puWeUzyhK(iM9782EcrQTnpuWeUzy);
        if (iM9767puWeUzyhK == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM7651ixm), Integer.valueOf(iM9767puWeUzyhK));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m9774YbLdHgwGPDjtfZsN(Format format, AudioAttributes audioAttributes) {
        return m9773lCixm(format, audioAttributes) != null;
    }

    public AudioCapabilities(List list) {
        this.f9398zyhKqkFVOX = new SparseArray();
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfile = (AudioProfile) list.get(i);
            this.f9398zyhKqkFVOX.put(audioProfile.f9402zyhKqkFVOX, audioProfile);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.f9398zyhKqkFVOX.size(); i2++) {
            iMax = Math.max(iMax, ((AudioProfile) this.f9398zyhKqkFVOX.valueAt(i2)).f9400EcrQTnpuWeUzy);
        }
        this.f9397EcrQTnpuWeUzy = iMax;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f9397EcrQTnpuWeUzy + xcsxTCsNzokgj.HhUbpsOTTi + this.f9398zyhKqkFVOX + "]";
    }

    public static final class AudioProfile {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final AudioProfile f9399RSAaYb;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f9400EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AbstractC1801Cixm f9401ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f9402zyhKqkFVOX;

        static {
            f9399RSAaYb = Util.f8239zyhKqkFVOX >= 33 ? new AudioProfile(2, m9781zyhKqkFVOX(10)) : new AudioProfile(2, 10);
        }

        public AudioProfile(int i, Set set) {
            this.f9402zyhKqkFVOX = i;
            AbstractC1801Cixm abstractC1801CixmM23598OXoBRSAaYbL = AbstractC1801Cixm.m23598OXoBRSAaYbL(set);
            this.f9401ixm = abstractC1801CixmM23598OXoBRSAaYbL;
            Oo it = abstractC1801CixmM23598OXoBRSAaYbL.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f9400EcrQTnpuWeUzy = iMax;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AbstractC1801Cixm m9781zyhKqkFVOX(int i) {
            AbstractC1801Cixm.zyhKqkFVOX zyhkqkfvox = new AbstractC1801Cixm.zyhKqkFVOX();
            for (int i2 = 1; i2 <= i; i2++) {
                zyhkqkfvox.mo22182zyhKqkFVOX(Integer.valueOf(Util.m8336OXoBRS(i2)));
            }
            return zyhkqkfvox.m23602DjtfZs();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioProfile)) {
                return false;
            }
            AudioProfile audioProfile = (AudioProfile) obj;
            return this.f9402zyhKqkFVOX == audioProfile.f9402zyhKqkFVOX && this.f9400EcrQTnpuWeUzy == audioProfile.f9400EcrQTnpuWeUzy && Util.m8380ixm(this.f9401ixm, audioProfile.f9401ixm);
        }

        public int hashCode() {
            int i = ((this.f9402zyhKqkFVOX * 31) + this.f9400EcrQTnpuWeUzy) * 31;
            AbstractC1801Cixm abstractC1801Cixm = this.f9401ixm;
            return i + (abstractC1801Cixm == null ? 0 : abstractC1801Cixm.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f9402zyhKqkFVOX + ", maxChannelCount=" + this.f9400EcrQTnpuWeUzy + ", channelMasks=" + this.f9401ixm + "]";
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m9782EcrQTnpuWeUzy(int i, AudioAttributes audioAttributes) {
            if (this.f9401ixm != null) {
                return this.f9400EcrQTnpuWeUzy;
            }
            return Util.f8239zyhKqkFVOX >= 29 ? Api29.m9777EcrQTnpuWeUzy(this.f9402zyhKqkFVOX, i, audioAttributes) : ((Integer) Assertions.m8066oBRSAaY((Integer) AudioCapabilities.f9396oBRSAaY.getOrDefault(Integer.valueOf(this.f9402zyhKqkFVOX), 0))).intValue();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m9783ixm(int i) {
            if (this.f9401ixm == null) {
                return i <= this.f9400EcrQTnpuWeUzy;
            }
            int iM8336OXoBRS = Util.m8336OXoBRS(i);
            if (iM8336OXoBRS == 0) {
                return false;
            }
            return this.f9401ixm.contains(Integer.valueOf(iM8336OXoBRS));
        }

        public AudioProfile(int i, int i2) {
            this.f9402zyhKqkFVOX = i;
            this.f9400EcrQTnpuWeUzy = i2;
            this.f9401ixm = null;
        }
    }
}
