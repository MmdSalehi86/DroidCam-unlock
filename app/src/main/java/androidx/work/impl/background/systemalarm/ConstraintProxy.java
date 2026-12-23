package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import com.pairip.VMRunner;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class ConstraintProxy extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15828zyhKqkFVOX = Logger.m15677jtfZsNJMlC("ConstraintProxy");

    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m15853zyhKqkFVOX(Context context, List list) {
        Iterator it = list.iterator();
        boolean zM15633jtfZsNJMlC = false;
        boolean zM15634qkFVOXoBRSAaY = false;
        boolean zM15625lCixm = false;
        boolean z = false;
        while (it.hasNext()) {
            Constraints constraints = ((WorkSpec) it.next()).f15992fZsNJMl;
            zM15633jtfZsNJMlC |= constraints.m15633jtfZsNJMlC();
            zM15634qkFVOXoBRSAaY |= constraints.m15634qkFVOXoBRSAaY();
            zM15625lCixm |= constraints.m15625lCixm();
            z |= constraints.m15620EcrQTnpuWeUzy() != NetworkType.NOT_REQUIRED;
            if (zM15633jtfZsNJMlC && zM15634qkFVOXoBRSAaY && zM15625lCixm && z) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.m15855zyhKqkFVOX(context, zM15633jtfZsNJMlC, zM15634qkFVOXoBRSAaY, zM15625lCixm, z));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        VMRunner.invoke("33e60deLcedXTMNw", new Object[]{this, context, intent});
    }
}
