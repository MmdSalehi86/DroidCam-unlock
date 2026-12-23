package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC2101QTnpuWeUzy;
import com.dev47apps.obsdroidcam.fZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQ;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
final class AudioFocusManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AudioFocusListener f8693EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AudioAttributes f8694RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f8695lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PlayerControl f8696ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AudioFocusRequest f8697puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AudioManager f8698zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f8699jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f8700qkFVOXoBRSAaY = 1.0f;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f8701oBRSAaY = 0;

    public class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f8703zyhKqkFVOX;

        public AudioFocusListener(Handler handler) {
            this.f8703zyhKqkFVOX = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f8703zyhKqkFVOX.post(new Runnable() { // from class: androidx.media3.exoplayer.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.this.m8844puWeUzyhK(i);
                }
            });
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    public interface PlayerControl {
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        void mo8852sNJMlCixm(float f);

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        void mo8853AaYbLdHgwGPDjtfZ(int i);
    }

    public AudioFocusManager(Context context, Handler handler, PlayerControl playerControl) {
        this.f8698zyhKqkFVOX = (AudioManager) Assertions.m8066oBRSAaY((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f8696ixm = playerControl;
        this.f8693EcrQTnpuWeUzy = new AudioFocusListener(handler);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m8835oBRSAaY(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        switch (audioAttributes.f7144ixm) {
            case 0:
                Log.m8166puWeUzyhK("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (audioAttributes.f7145zyhKqkFVOX == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                Log.m8166puWeUzyhK("AudioFocusManager", "Unidentified audio usage: " + audioAttributes.f7144ixm);
                return 0;
            case 16:
                return 4;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m8836EcrQTnpuWeUzy() {
        int i = this.f8701oBRSAaY;
        if (i == 1 || i == 0) {
            return;
        }
        if (Util.f8239zyhKqkFVOX >= 26) {
            m8843ixm();
        } else {
            m8845zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m8837DjtfZs() {
        AudioFocusRequest.Builder builderM22541zyhKqkFVOX;
        AudioFocusRequest audioFocusRequest = this.f8697puWeUzyhK;
        if (audioFocusRequest == null || this.f8695lCixm) {
            if (audioFocusRequest == null) {
                AbstractC2101QTnpuWeUzy.m24726zyhKqkFVOX();
                builderM22541zyhKqkFVOX = vIEcrQ.m22672zyhKqkFVOX(this.f8699jtfZsNJMlC);
            } else {
                AbstractC2101QTnpuWeUzy.m24726zyhKqkFVOX();
                builderM22541zyhKqkFVOX = fZsNJMl.m22541zyhKqkFVOX(this.f8697puWeUzyhK);
            }
            this.f8697puWeUzyhK = builderM22541zyhKqkFVOX.setAudioAttributes(((AudioAttributes) Assertions.m8066oBRSAaY(this.f8694RSAaYb)).m7327zyhKqkFVOX().f7148zyhKqkFVOX).setWillPauseWhenDucked(m8850zyhKqkFVOX()).setOnAudioFocusChangeListener(this.f8693EcrQTnpuWeUzy).build();
            this.f8695lCixm = false;
        }
        return this.f8698zyhKqkFVOX.requestAudioFocus(this.f8697puWeUzyhK);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m8838fZsNJMl() {
        if (this.f8701oBRSAaY == 2) {
            return 1;
        }
        if ((Util.f8239zyhKqkFVOX >= 26 ? m8837DjtfZs() : m8846YbLdHgwGPDjtfZsN()) == 1) {
            m8847zyhKq(2);
            return 1;
        }
        m8847zyhKq(1);
        return -1;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m8839EcrQTnpuWeU(boolean z, int i) {
        if (!m8841RSAaYbLdHgwGP(i)) {
            m8836EcrQTnpuWeUzy();
            m8847zyhKq(0);
            return 1;
        }
        if (z) {
            return m8838fZsNJMl();
        }
        int i2 = this.f8701oBRSAaY;
        if (i2 != 1) {
            return i2 != 3 ? 1 : 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m8840lCixm() {
        this.f8696ixm = null;
        m8836EcrQTnpuWeUzy();
        m8847zyhKq(0);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m8841RSAaYbLdHgwGP(int i) {
        return i != 1 && this.f8699jtfZsNJMlC == 1;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m8842qkFVOXoB(AudioAttributes audioAttributes) {
        if (Util.m8380ixm(this.f8694RSAaYb, audioAttributes)) {
            return;
        }
        this.f8694RSAaYb = audioAttributes;
        int iM8835oBRSAaY = m8835oBRSAaY(audioAttributes);
        this.f8699jtfZsNJMlC = iM8835oBRSAaY;
        boolean z = true;
        if (iM8835oBRSAaY != 1 && iM8835oBRSAaY != 0) {
            z = false;
        }
        Assertions.m8057EcrQTnpuWeUzy(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m8843ixm() {
        AudioFocusRequest audioFocusRequest = this.f8697puWeUzyhK;
        if (audioFocusRequest != null) {
            this.f8698zyhKqkFVOX.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m8844puWeUzyhK(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !m8850zyhKqkFVOX()) {
                m8847zyhKq(4);
                return;
            } else {
                m8848jtfZsNJMlC(0);
                m8847zyhKq(3);
                return;
            }
        }
        if (i == -1) {
            m8848jtfZsNJMlC(-1);
            m8836EcrQTnpuWeUzy();
            m8847zyhKq(1);
        } else if (i == 1) {
            m8847zyhKq(2);
            m8848jtfZsNJMlC(1);
        } else {
            Log.m8166puWeUzyhK("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8845zyhKqkFVOX() {
        this.f8698zyhKqkFVOX.abandonAudioFocus(this.f8693EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m8846YbLdHgwGPDjtfZsN() {
        return this.f8698zyhKqkFVOX.requestAudioFocus(this.f8693EcrQTnpuWeUzy, Util.m8325EcrQTnpuW(((AudioAttributes) Assertions.m8066oBRSAaY(this.f8694RSAaYb)).f7144ixm), this.f8699jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m8847zyhKq(int i) {
        if (this.f8701oBRSAaY == i) {
            return;
        }
        this.f8701oBRSAaY = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.f8700qkFVOXoBRSAaY == f) {
            return;
        }
        this.f8700qkFVOXoBRSAaY = f;
        PlayerControl playerControl = this.f8696ixm;
        if (playerControl != null) {
            playerControl.mo8852sNJMlCixm(f);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m8848jtfZsNJMlC(int i) {
        PlayerControl playerControl = this.f8696ixm;
        if (playerControl != null) {
            playerControl.mo8853AaYbLdHgwGPDjtfZ(i);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float m8849qkFVOXoBRSAaY() {
        return this.f8700qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m8850zyhKqkFVOX() {
        AudioAttributes audioAttributes = this.f8694RSAaYb;
        return audioAttributes != null && audioAttributes.f7145zyhKqkFVOX == 1;
    }
}
