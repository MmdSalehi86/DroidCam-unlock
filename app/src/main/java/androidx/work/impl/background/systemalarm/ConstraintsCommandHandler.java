package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ConstraintsCommandHandler {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f15834oBRSAaY = Logger.m15677jtfZsNJMlC("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f15835EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final WorkConstraintsTracker f15836RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SystemAlarmDispatcher f15837ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f15838zyhKqkFVOX;

    public ConstraintsCommandHandler(Context context, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.f15838zyhKqkFVOX = context;
        this.f15835EcrQTnpuWeUzy = i;
        this.f15837ixm = systemAlarmDispatcher;
        this.f15836RSAaYb = new WorkConstraintsTracker(context, systemAlarmDispatcher.m15870jtfZsNJMlC(), null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m15856zyhKqkFVOX() {
        List<WorkSpec> listMo15988lCixm = this.f15837ixm.m15871qkFVOXoBRSAaY().m15798RSAaYbLdHgwGP().mo15767zyhKqkFVO().mo15988lCixm();
        ConstraintProxy.m15853zyhKqkFVOX(this.f15838zyhKqkFVOX, listMo15988lCixm);
        this.f15836RSAaYb.m15894RSAaYb(listMo15988lCixm);
        ArrayList arrayList = new ArrayList(listMo15988lCixm.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (WorkSpec workSpec : listMo15988lCixm) {
            String str = workSpec.f15999zyhKqkFVOX;
            if (jCurrentTimeMillis >= workSpec.m15980zyhKqkFVOX() && (!workSpec.m15977EcrQTnpuWeUzy() || this.f15836RSAaYb.m15895ixm(str))) {
                arrayList.add(workSpec);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = ((WorkSpec) obj).f15999zyhKqkFVOX;
            Intent intentM15839EcrQTnpuWeUzy = CommandHandler.m15839EcrQTnpuWeUzy(this.f15838zyhKqkFVOX, str2);
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15834oBRSAaY, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            SystemAlarmDispatcher systemAlarmDispatcher = this.f15837ixm;
            systemAlarmDispatcher.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, intentM15839EcrQTnpuWeUzy, this.f15835EcrQTnpuWeUzy));
        }
        this.f15836RSAaYb.m15897oBRSAaY();
    }
}
