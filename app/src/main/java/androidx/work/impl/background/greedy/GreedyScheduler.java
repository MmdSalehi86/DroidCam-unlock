package androidx.work.impl.background.greedy;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.ProcessUtils;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class GreedyScheduler implements Scheduler, WorkConstraintsCallback, ExecutionListener {

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final String f15814ZsNJMlCixm = Logger.m15677jtfZsNJMlC("GreedyScheduler");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Boolean f15815lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WorkConstraintsTracker f15816VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Set f15817RSAaY = new HashSet();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Object f15818zyhKqkFVO = new Object();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final WorkManagerImpl f15819EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public DelayedWorkTracker f15820LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f15821jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15822hKqkFVOX;

    public GreedyScheduler(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkManagerImpl workManagerImpl) {
        this.f15822hKqkFVOX = context;
        this.f15819EcrQTnpuWeUz = workManagerImpl;
        this.f15816VOXoBRSAa = new WorkConstraintsTracker(context, taskExecutor, this);
        this.f15820LdHgwGPDjtfZsNJM = new DelayedWorkTracker(this, configuration.m15614YbLdHgwGPDjtfZsN());
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo15830EcrQTnpuWeUzy(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f15819EcrQTnpuWeUz.m15803AaYbLdHgwGPDjtfZ(str);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        m15831lCixm(str);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15831lCixm(String str) {
        synchronized (this.f15818zyhKqkFVO) {
            try {
                for (WorkSpec workSpec : this.f15817RSAaY) {
                    if (workSpec.f15999zyhKqkFVOX.equals(str)) {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f15817RSAaY.remove(workSpec);
                        this.f15816VOXoBRSAa.m15894RSAaYb(this.f15817RSAaY);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo15743ixm() {
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15832puWeUzyhK() {
        if (this.f15821jtfZsNJMlC) {
            return;
        }
        this.f15819EcrQTnpuWeUz.m15799qkFVOXoB().m15736ixm(this);
        this.f15821jtfZsNJMlC = true;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15744zyhKqkFVOX(WorkSpec... workSpecArr) {
        if (this.f15815lCixm == null) {
            m15834qkFVOXoBRSAaY();
        }
        if (!this.f15815lCixm.booleanValue()) {
            Logger.m15676ixm().mo15680RSAaYb(f15814ZsNJMlCixm, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        m15832puWeUzyhK();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkSpec workSpec : workSpecArr) {
            long jM15980zyhKqkFVOX = workSpec.m15980zyhKqkFVOX();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (workSpec.f15989EcrQTnpuWeUzy == WorkInfo.State.ENQUEUED) {
                if (jCurrentTimeMillis < jM15980zyhKqkFVOX) {
                    DelayedWorkTracker delayedWorkTracker = this.f15820LdHgwGPDjtfZsNJM;
                    if (delayedWorkTracker != null) {
                        delayedWorkTracker.m15829zyhKqkFVOX(workSpec);
                    }
                } else if (workSpec.m15977EcrQTnpuWeUzy()) {
                    int i = Build.VERSION.SDK_INT;
                    if (workSpec.f15992fZsNJMl.m15629puWeUzyhK()) {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Ignoring WorkSpec %s, Requires device idle.", workSpec), new Throwable[0]);
                    } else if (i < 24 || !workSpec.f15992fZsNJMl.m15636oBRSAaY()) {
                        hashSet.add(workSpec);
                        hashSet2.add(workSpec.f15999zyhKqkFVOX);
                    } else {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", workSpec), new Throwable[0]);
                    }
                } else {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Starting work for %s", workSpec.f15999zyhKqkFVOX), new Throwable[0]);
                    this.f15819EcrQTnpuWeUz.m15795lCixm(workSpec.f15999zyhKqkFVOX);
                }
            }
        }
        synchronized (this.f15818zyhKqkFVO) {
            try {
                if (!hashSet.isEmpty()) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f15817RSAaY.addAll(hashSet);
                    this.f15816VOXoBRSAa.m15894RSAaYb(this.f15817RSAaY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo15833jtfZsNJMlC(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f15819EcrQTnpuWeUz.m15795lCixm(str);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15834qkFVOXoBRSAaY() {
        this.f15815lCixm = Boolean.valueOf(ProcessUtils.m16070EcrQTnpuWeUzy(this.f15822hKqkFVOX, this.f15819EcrQTnpuWeUz.m15794lCixm()));
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo15745oBRSAaY(String str) {
        if (this.f15815lCixm == null) {
            m15834qkFVOXoBRSAaY();
        }
        if (!this.f15815lCixm.booleanValue()) {
            Logger.m15676ixm().mo15680RSAaYb(f15814ZsNJMlCixm, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        m15832puWeUzyhK();
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15814ZsNJMlCixm, String.format("Cancelling work ID %s", str), new Throwable[0]);
        DelayedWorkTracker delayedWorkTracker = this.f15820LdHgwGPDjtfZsNJM;
        if (delayedWorkTracker != null) {
            delayedWorkTracker.m15828EcrQTnpuWeUzy(str);
        }
        this.f15819EcrQTnpuWeUz.m15803AaYbLdHgwGPDjtfZ(str);
    }
}
