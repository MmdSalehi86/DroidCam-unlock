package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.p002lifecycle.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.utils.WakeLocks;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.CommandsCompletedListener {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f15868RSAaY = Logger.m15677jtfZsNJMlC("SystemAlarmService");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f15869VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public SystemAlarmDispatcher f15870EcrQTnpuWeUz;

    @Override // androidx.p002lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m15875qkFVOXoBRSAaY();
        this.f15869VOXoBRSAa = false;
    }

    @Override // androidx.p002lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f15869VOXoBRSAa = true;
        this.f15870EcrQTnpuWeUz.m15863fZsNJMl();
    }

    @Override // androidx.p002lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f15869VOXoBRSAa) {
            Logger.m15676ixm().mo15680RSAaYb(f15868RSAaY, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f15870EcrQTnpuWeUz.m15863fZsNJMl();
            m15875qkFVOXoBRSAaY();
            this.f15869VOXoBRSAa = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f15870EcrQTnpuWeUz.m15868zyhKqkFVOX(intent, i2);
        return 3;
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.CommandsCompletedListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15873EcrQTnpuWeUzy() {
        this.f15869VOXoBRSAa = true;
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15868RSAaY, "All commands completed in dispatcher", new Throwable[0]);
        WakeLocks.m16083zyhKqkFVOX();
        stopSelf();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15875qkFVOXoBRSAaY() {
        SystemAlarmDispatcher systemAlarmDispatcher = new SystemAlarmDispatcher(this);
        this.f15870EcrQTnpuWeUz = systemAlarmDispatcher;
        systemAlarmDispatcher.m15865qkFVOXoB(this);
    }
}
