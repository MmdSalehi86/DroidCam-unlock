package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.pairip.VMRunner;

/* JADX INFO: loaded from: classes.dex */
final class AudioBecomingNoisyManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AudioBecomingNoisyReceiver f8687EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f8688ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f8689zyhKqkFVOX;

    public final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Handler f8691EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final EventListener f8692hKqkFVOX;

        public AudioBecomingNoisyReceiver(Handler handler, EventListener eventListener) {
            this.f8691EcrQTnpuWeUz = handler;
            this.f8692hKqkFVOX = eventListener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VMRunner.invoke("I37rNE2Hg4f0Zik3", new Object[]{this, context, intent});
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f8688ixm) {
                this.f8692hKqkFVOX.mo8833xm();
            }
        }
    }

    public interface EventListener {
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        void mo8833xm();
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, EventListener eventListener) {
        this.f8689zyhKqkFVOX = context.getApplicationContext();
        this.f8687EcrQTnpuWeUzy = new AudioBecomingNoisyReceiver(handler, eventListener);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m8832EcrQTnpuWeUzy(boolean z) {
        if (z && !this.f8688ixm) {
            this.f8689zyhKqkFVOX.registerReceiver(this.f8687EcrQTnpuWeUzy, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f8688ixm = true;
        } else {
            if (z || !this.f8688ixm) {
                return;
            }
            this.f8689zyhKqkFVOX.unregisterReceiver(this.f8687EcrQTnpuWeUzy);
            this.f8688ixm = false;
        }
    }
}
