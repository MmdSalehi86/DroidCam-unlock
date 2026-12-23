package androidx.media3.exoplayer.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.pairip.VMRunner;

/* JADX INFO: loaded from: classes.dex */
public final class RequirementsWatcher {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Listener f10191EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Handler f10192RSAaYb = Util.m8396LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Requirements f10193ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f10194zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f10195jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public NetworkCallback f10196qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DeviceStatusChangeReceiver f10197oBRSAaY;

    public class DeviceStatusChangeReceiver extends BroadcastReceiver {
        public DeviceStatusChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VMRunner.invoke("vVghRVFe61AGSRs1", new Object[]{this, context, intent});
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m10730zyhKqkFVOX(RequirementsWatcher requirementsWatcher, int i);
    }

    public final class NetworkCallback extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f10199EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f10201zyhKqkFVOX;

        public NetworkCallback() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m10731EcrQTnpuWeUzy(NetworkCallback networkCallback) {
            if (RequirementsWatcher.this.f10196qkFVOXoBRSAaY != null) {
                RequirementsWatcher.this.m10729oBRSAaY();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m10732zyhKqkFVOX(NetworkCallback networkCallback) {
            if (RequirementsWatcher.this.f10196qkFVOXoBRSAaY != null) {
                RequirementsWatcher.this.m10728qkFVOXoBRSAaY();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            m10734ixm();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (z) {
                return;
            }
            m10733RSAaYb();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f10201zyhKqkFVOX && this.f10199EcrQTnpuWeUzy == zHasCapability) {
                if (zHasCapability) {
                    m10733RSAaYb();
                }
            } else {
                this.f10201zyhKqkFVOX = true;
                this.f10199EcrQTnpuWeUzy = zHasCapability;
                m10734ixm();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m10734ixm();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m10733RSAaYb() {
            RequirementsWatcher.this.f10192RSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    RequirementsWatcher.NetworkCallback.m10732zyhKqkFVOX(this.f10202hKqkFVOX);
                }
            });
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m10734ixm() {
            RequirementsWatcher.this.f10192RSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // java.lang.Runnable
                public final void run() {
                    RequirementsWatcher.NetworkCallback.m10731EcrQTnpuWeUzy(this.f10203hKqkFVOX);
                }
            });
        }
    }

    public RequirementsWatcher(Context context, Listener listener, Requirements requirements) {
        this.f10194zyhKqkFVOX = context.getApplicationContext();
        this.f10191EcrQTnpuWeUzy = listener;
        this.f10193ixm = requirements;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m10723fZsNJMl() {
        this.f10194zyhKqkFVOX.unregisterReceiver((BroadcastReceiver) Assertions.m8066oBRSAaY(this.f10197oBRSAaY));
        this.f10197oBRSAaY = null;
        if (Util.f8239zyhKqkFVOX < 24 || this.f10196qkFVOXoBRSAaY == null) {
            return;
        }
        m10726YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m10725puWeUzyhK() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.m8066oBRSAaY((ConnectivityManager) this.f10194zyhKqkFVOX.getSystemService("connectivity"));
        NetworkCallback networkCallback = new NetworkCallback();
        this.f10196qkFVOXoBRSAaY = networkCallback;
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m10726YbLdHgwGPDjtfZsN() {
        ((ConnectivityManager) Assertions.m8066oBRSAaY((ConnectivityManager) this.f10194zyhKqkFVOX.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) Assertions.m8066oBRSAaY(this.f10196qkFVOXoBRSAaY));
        this.f10196qkFVOXoBRSAaY = null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Requirements m10727jtfZsNJMlC() {
        return this.f10193ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m10728qkFVOXoBRSAaY() {
        if ((this.f10195jtfZsNJMlC & 3) == 0) {
            return;
        }
        m10729oBRSAaY();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m10729oBRSAaY() {
        int iM10709ixm = this.f10193ixm.m10709ixm(this.f10194zyhKqkFVOX);
        if (this.f10195jtfZsNJMlC != iM10709ixm) {
            this.f10195jtfZsNJMlC = iM10709ixm;
            this.f10191EcrQTnpuWeUzy.m10730zyhKqkFVOX(this, iM10709ixm);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m10724lCixm() {
        this.f10195jtfZsNJMlC = this.f10193ixm.m10709ixm(this.f10194zyhKqkFVOX);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f10193ixm.m10712YbLdHgwGPDjtfZsN()) {
            if (Util.f8239zyhKqkFVOX >= 24) {
                m10725puWeUzyhK();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f10193ixm.m10714jtfZsNJMlC()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction(QoFXof.OMaLBn);
        }
        if (this.f10193ixm.m10707lCixm()) {
            if (Util.f8239zyhKqkFVOX >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f10193ixm.m10708qkFVOXoB()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        DeviceStatusChangeReceiver deviceStatusChangeReceiver = new DeviceStatusChangeReceiver();
        this.f10197oBRSAaY = deviceStatusChangeReceiver;
        this.f10194zyhKqkFVOX.registerReceiver(deviceStatusChangeReceiver, intentFilter, null, this.f10192RSAaYb);
        return this.f10195jtfZsNJMlC;
    }
}
