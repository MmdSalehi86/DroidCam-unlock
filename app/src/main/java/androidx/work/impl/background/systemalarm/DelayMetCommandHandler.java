package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DelayMetCommandHandler implements WorkConstraintsCallback, ExecutionListener, WorkTimer.TimeLimitExceededListener {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final String f15839EcrQTnpuWeU = Logger.m15677jtfZsNJMlC("DelayMetCommandHandler");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public PowerManager.WakeLock f15840lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f15841VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final SystemAlarmDispatcher f15842RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f15845EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final WorkConstraintsTracker f15846LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15848hKqkFVOX;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f15844ZsNJMlCixm = false;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f15843zyhKqkFVO = 0;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Object f15847jtfZsNJMlC = new Object();

    public DelayMetCommandHandler(Context context, int i, String str, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.f15848hKqkFVOX = context;
        this.f15845EcrQTnpuWeUz = i;
        this.f15842RSAaY = systemAlarmDispatcher;
        this.f15841VOXoBRSAa = str;
        this.f15846LdHgwGPDjtfZsNJM = new WorkConstraintsTracker(context, systemAlarmDispatcher.m15870jtfZsNJMlC(), this);
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15830EcrQTnpuWeUzy(List list) {
        m15859qkFVOXoBRSAaY();
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        m15857ixm();
        if (z) {
            Intent intentM15844oBRSAaY = CommandHandler.m15844oBRSAaY(this.f15848hKqkFVOX, this.f15841VOXoBRSAa);
            SystemAlarmDispatcher systemAlarmDispatcher = this.f15842RSAaY;
            systemAlarmDispatcher.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, intentM15844oBRSAaY, this.f15845EcrQTnpuWeUz));
        }
        if (this.f15844ZsNJMlCixm) {
            Intent intentM15842zyhKqkFVOX = CommandHandler.m15842zyhKqkFVOX(this.f15848hKqkFVOX);
            SystemAlarmDispatcher systemAlarmDispatcher2 = this.f15842RSAaY;
            systemAlarmDispatcher2.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher2, intentM15842zyhKqkFVOX, this.f15845EcrQTnpuWeUz));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m15857ixm() {
        synchronized (this.f15847jtfZsNJMlC) {
            try {
                this.f15846LdHgwGPDjtfZsNJM.m15897oBRSAaY();
                this.f15842RSAaY.m15867puWeUzyhK().m16086ixm(this.f15841VOXoBRSAa);
                PowerManager.WakeLock wakeLock = this.f15840lCixm;
                if (wakeLock != null && wakeLock.isHeld()) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("Releasing wakelock %s for WorkSpec %s", this.f15840lCixm, this.f15841VOXoBRSAa), new Throwable[0]);
                    this.f15840lCixm.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.utils.WorkTimer.TimeLimitExceededListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo15858zyhKqkFVOX(String str) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        m15859qkFVOXoBRSAaY();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo15833jtfZsNJMlC(List list) {
        if (list.contains(this.f15841VOXoBRSAa)) {
            synchronized (this.f15847jtfZsNJMlC) {
                try {
                    if (this.f15843zyhKqkFVO == 0) {
                        this.f15843zyhKqkFVO = 1;
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("onAllConstraintsMet for %s", this.f15841VOXoBRSAa), new Throwable[0]);
                        if (this.f15842RSAaY.m15872oBRSAaY().m15732fZsNJMl(this.f15841VOXoBRSAa)) {
                            this.f15842RSAaY.m15867puWeUzyhK().m16085EcrQTnpuWeUzy(this.f15841VOXoBRSAa, 600000L, this);
                        } else {
                            m15857ixm();
                        }
                    } else {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("Already started work for %s", this.f15841VOXoBRSAa), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15859qkFVOXoBRSAaY() {
        synchronized (this.f15847jtfZsNJMlC) {
            try {
                if (this.f15843zyhKqkFVO < 2) {
                    this.f15843zyhKqkFVO = 2;
                    Logger loggerM15676ixm = Logger.m15676ixm();
                    String str = f15839EcrQTnpuWeU;
                    loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Stopping work for WorkSpec %s", this.f15841VOXoBRSAa), new Throwable[0]);
                    Intent intentM15843jtfZsNJMlC = CommandHandler.m15843jtfZsNJMlC(this.f15848hKqkFVOX, this.f15841VOXoBRSAa);
                    SystemAlarmDispatcher systemAlarmDispatcher = this.f15842RSAaY;
                    systemAlarmDispatcher.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, intentM15843jtfZsNJMlC, this.f15845EcrQTnpuWeUz));
                    if (this.f15842RSAaY.m15872oBRSAaY().m15742qkFVOXoBRSAaY(this.f15841VOXoBRSAa)) {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("WorkSpec %s needs to be rescheduled", this.f15841VOXoBRSAa), new Throwable[0]);
                        Intent intentM15844oBRSAaY = CommandHandler.m15844oBRSAaY(this.f15848hKqkFVOX, this.f15841VOXoBRSAa);
                        SystemAlarmDispatcher systemAlarmDispatcher2 = this.f15842RSAaY;
                        systemAlarmDispatcher2.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher2, intentM15844oBRSAaY, this.f15845EcrQTnpuWeUz));
                    } else {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f15841VOXoBRSAa), new Throwable[0]);
                    }
                } else {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15839EcrQTnpuWeU, String.format("Already stopped work for %s", this.f15841VOXoBRSAa), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m15860oBRSAaY() {
        this.f15840lCixm = WakeLocks.m16082EcrQTnpuWeUzy(this.f15848hKqkFVOX, String.format("%s (%s)", this.f15841VOXoBRSAa, Integer.valueOf(this.f15845EcrQTnpuWeUz)));
        Logger loggerM15676ixm = Logger.m15676ixm();
        String str = f15839EcrQTnpuWeU;
        loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f15840lCixm, this.f15841VOXoBRSAa), new Throwable[0]);
        this.f15840lCixm.acquire();
        WorkSpec workSpecMo16007zyhKqkFVOX = this.f15842RSAaY.m15871qkFVOXoBRSAaY().m15798RSAaYbLdHgwGP().mo15767zyhKqkFVO().mo16007zyhKqkFVOX(this.f15841VOXoBRSAa);
        if (workSpecMo16007zyhKqkFVOX == null) {
            m15859qkFVOXoBRSAaY();
            return;
        }
        boolean zM15977EcrQTnpuWeUzy = workSpecMo16007zyhKqkFVOX.m15977EcrQTnpuWeUzy();
        this.f15844ZsNJMlCixm = zM15977EcrQTnpuWeUzy;
        if (zM15977EcrQTnpuWeUzy) {
            this.f15846LdHgwGPDjtfZsNJM.m15894RSAaYb(Collections.singletonList(workSpecMo16007zyhKqkFVOX));
        } else {
            Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("No constraints for %s", this.f15841VOXoBRSAa), new Throwable[0]);
            mo15833jtfZsNJMlC(Collections.singletonList(this.f15841VOXoBRSAa));
        }
    }
}
