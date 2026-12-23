package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.Logger;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStateTracker extends ConstraintTracker<NetworkState> {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String f15909fZsNJMl = Logger.m15677jtfZsNJMlC("NetworkStateTracker");

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public NetworkStateBroadcastReceiver f15910lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public NetworkStateCallback f15911puWeUzyhK;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ConnectivityManager f15912qkFVOXoBRSAaY;

    public class NetworkStateBroadcastReceiver extends BroadcastReceiver {
        public NetworkStateBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            Logger.m15676ixm().mo15682zyhKqkFVOX(NetworkStateTracker.f15909fZsNJMl, "Network broadcast received", new Throwable[0]);
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.m15921RSAaYb(networkStateTracker.m15927qkFVOXoBRSAaY());
        }
    }

    public class NetworkStateCallback extends ConnectivityManager.NetworkCallback {
        public NetworkStateCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(NetworkStateTracker.f15909fZsNJMl, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.m15921RSAaYb(networkStateTracker.m15927qkFVOXoBRSAaY());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(NetworkStateTracker.f15909fZsNJMl, "Network connection lost", new Throwable[0]);
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.m15921RSAaYb(networkStateTracker.m15927qkFVOXoBRSAaY());
        }
    }

    public NetworkStateTracker(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        this.f15912qkFVOXoBRSAaY = (ConnectivityManager) this.f15902EcrQTnpuWeUzy.getSystemService("connectivity");
        if (m15924fZsNJMl()) {
            this.f15911puWeUzyhK = new NetworkStateCallback();
        } else {
            this.f15910lCixm = new NetworkStateBroadcastReceiver();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m15924fZsNJMl() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m15925lCixm() {
        try {
            NetworkCapabilities networkCapabilities = this.f15912qkFVOXoBRSAaY.getNetworkCapabilities(this.f15912qkFVOXoBRSAaY.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15909fZsNJMl, "Unable to validate active network", e);
            return false;
        }
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public NetworkState mo15912EcrQTnpuWeUzy() {
        return m15927qkFVOXoBRSAaY();
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo15918jtfZsNJMlC() {
        if (!m15924fZsNJMl()) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15909fZsNJMl, "Unregistering broadcast receiver", new Throwable[0]);
            this.f15902EcrQTnpuWeUzy.unregisterReceiver(this.f15910lCixm);
            return;
        }
        try {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15909fZsNJMl, "Unregistering network callback", new Throwable[0]);
            this.f15912qkFVOXoBRSAaY.unregisterNetworkCallback(this.f15911puWeUzyhK);
        } catch (IllegalArgumentException | SecurityException e) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15909fZsNJMl, "Received exception while unregistering network callback", e);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public NetworkState m15927qkFVOXoBRSAaY() {
        NetworkInfo activeNetworkInfo = this.f15912qkFVOXoBRSAaY.getActiveNetworkInfo();
        boolean z = false;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM15925lCixm = m15925lCixm();
        boolean zM4522zyhKqkFVOX = ConnectivityManagerCompat.m4522zyhKqkFVOX(this.f15912qkFVOXoBRSAaY);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z = true;
        }
        return new NetworkState(z2, zM15925lCixm, zM4522zyhKqkFVOX, z);
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo15919oBRSAaY() {
        if (!m15924fZsNJMl()) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15909fZsNJMl, "Registering broadcast receiver", new Throwable[0]);
            this.f15902EcrQTnpuWeUzy.registerReceiver(this.f15910lCixm, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15909fZsNJMl, "Registering network callback", new Throwable[0]);
            this.f15912qkFVOXoBRSAaY.registerDefaultNetworkCallback(this.f15911puWeUzyhK);
        } catch (IllegalArgumentException | SecurityException e) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15909fZsNJMl, "Received exception while registering network callback", e);
        }
    }
}
