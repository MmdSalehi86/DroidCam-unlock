package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.pairip.VMRunner;

/* JADX INFO: loaded from: classes.dex */
final class StreamVolumeManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Handler f9185EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AudioManager f9186RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Listener f9187ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f9188puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9189zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f9190jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f9191qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public VolumeChangeReceiver f9192oBRSAaY;

    public interface Listener {
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
        void mo9101RSAaY(int i, boolean z);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo9102ixm(int i);
    }

    public final class VolumeChangeReceiver extends BroadcastReceiver {
        public VolumeChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VMRunner.invoke("TAR2yr3QL8pzxN0s", new Object[]{this, context, intent});
        }
    }

    public StreamVolumeManager(Context context, Handler handler, Listener listener) {
        Context applicationContext = context.getApplicationContext();
        this.f9189zyhKqkFVOX = applicationContext;
        this.f9185EcrQTnpuWeUzy = handler;
        this.f9187ixm = listener;
        AudioManager audioManager = (AudioManager) Assertions.m8060lCixm((AudioManager) applicationContext.getSystemService("audio"));
        this.f9186RSAaYb = audioManager;
        this.f9190jtfZsNJMlC = 3;
        this.f9191qkFVOXoBRSAaY = m9470jtfZsNJMlC(audioManager, 3);
        this.f9188puWeUzyhK = m9471oBRSAaY(audioManager, this.f9190jtfZsNJMlC);
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f9192oBRSAaY = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.m8164lCixm("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m9470jtfZsNJMlC(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            Log.m8164lCixm("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m9471oBRSAaY(AudioManager audioManager, int i) {
        if (Util.f8239zyhKqkFVOX >= 23) {
            return audioManager.isStreamMute(i);
        }
        return m9470jtfZsNJMlC(audioManager, i) == 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m9472RSAaYb() {
        if (Util.f8239zyhKqkFVOX >= 28) {
            return this.f9186RSAaYb.getStreamMinVolume(this.f9190jtfZsNJMlC);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m9473lCixm() {
        int iM9470jtfZsNJMlC = m9470jtfZsNJMlC(this.f9186RSAaYb, this.f9190jtfZsNJMlC);
        boolean zM9471oBRSAaY = m9471oBRSAaY(this.f9186RSAaYb, this.f9190jtfZsNJMlC);
        if (this.f9191qkFVOXoBRSAaY == iM9470jtfZsNJMlC && this.f9188puWeUzyhK == zM9471oBRSAaY) {
            return;
        }
        this.f9191qkFVOXoBRSAaY = iM9470jtfZsNJMlC;
        this.f9188puWeUzyhK = zM9471oBRSAaY;
        this.f9187ixm.mo9101RSAaY(iM9470jtfZsNJMlC, zM9471oBRSAaY);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m9474ixm() {
        return this.f9186RSAaYb.getStreamMaxVolume(this.f9190jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m9475puWeUzyhK(int i) {
        if (this.f9190jtfZsNJMlC == i) {
            return;
        }
        this.f9190jtfZsNJMlC = i;
        m9473lCixm();
        this.f9187ixm.mo9102ixm(i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m9476qkFVOXoBRSAaY() {
        VolumeChangeReceiver volumeChangeReceiver = this.f9192oBRSAaY;
        if (volumeChangeReceiver != null) {
            try {
                this.f9189zyhKqkFVOX.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.m8164lCixm("StreamVolumeManager", GTuSOo.JzYwphYMDkcqf, e);
            }
            this.f9192oBRSAaY = null;
        }
    }
}
