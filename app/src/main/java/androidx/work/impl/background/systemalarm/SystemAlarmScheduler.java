package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.model.WorkSpec;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmScheduler implements Scheduler {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final String f15866EcrQTnpuWeUz = Logger.m15677jtfZsNJMlC("SystemAlarmScheduler");

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15867hKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m15874EcrQTnpuWeUzy(WorkSpec workSpec) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15866EcrQTnpuWeUz, String.format("Scheduling work with workSpecId %s", workSpec.f15999zyhKqkFVOX), new Throwable[0]);
        this.f15867hKqkFVOX.startService(CommandHandler.m15844oBRSAaY(this.f15867hKqkFVOX, workSpec.f15999zyhKqkFVOX));
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo15743ixm() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15744zyhKqkFVOX(WorkSpec... workSpecArr) {
        for (WorkSpec workSpec : workSpecArr) {
            m15874EcrQTnpuWeUzy(workSpec);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo15745oBRSAaY(String str) {
        this.f15867hKqkFVOX.startService(CommandHandler.m15843jtfZsNJMlC(this.f15867hKqkFVOX, str));
    }
}
