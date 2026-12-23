package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.utils.PackageManagerHelper;
import androidx.work.impl.utils.WorkForegroundRunnable;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.WorkProgressUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class WorkerWrapper implements Runnable {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final String f15773zyhKq = Logger.m15677jtfZsNJMlC("WorkerWrapper");

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public String f15776OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ForegroundProcessor f15777EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public List f15778VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public WorkerParameters.RuntimeExtras f15779RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public WorkSpecDao f15780XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public TaskExecutor f15781zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public DependencyDao f15782eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Configuration f15783ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public WorkTagDao f15784OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public volatile boolean f15785sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public WorkDatabase f15786Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f15787EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public List f15788YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public WorkSpec f15789LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ListenableWorker f15791jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f15792hKqkFVOX;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ListenableWorker.Result f15774lCixm = ListenableWorker.Result.m15673zyhKqkFVOX();

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public SettableFuture f15775xb13f1487 = SettableFuture.m16113lCixm();

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f15790VOXoBRSAaYb = null;

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ListenableWorker f15799EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public TaskExecutor f15800RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public WorkerParameters.RuntimeExtras f15801lCixm = new WorkerParameters.RuntimeExtras();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ForegroundProcessor f15802ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public List f15803puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Context f15804zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public WorkDatabase f15805jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String f15806qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Configuration f15807oBRSAaY;

        public Builder(Context context, Configuration configuration, TaskExecutor taskExecutor, ForegroundProcessor foregroundProcessor, WorkDatabase workDatabase, String str) {
            this.f15804zyhKqkFVOX = context.getApplicationContext();
            this.f15800RSAaYb = taskExecutor;
            this.f15802ixm = foregroundProcessor;
            this.f15807oBRSAaY = configuration;
            this.f15805jtfZsNJMlC = workDatabase;
            this.f15806qkFVOXoBRSAaY = str;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m15825EcrQTnpuWeUzy(WorkerParameters.RuntimeExtras runtimeExtras) {
            if (runtimeExtras != null) {
                this.f15801lCixm = runtimeExtras;
            }
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m15826ixm(List list) {
            this.f15803puWeUzyhK = list;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WorkerWrapper m15827zyhKqkFVOX() {
            return new WorkerWrapper(this);
        }
    }

    public WorkerWrapper(Builder builder) {
        this.f15792hKqkFVOX = builder.f15804zyhKqkFVOX;
        this.f15781zyhKqkFVO = builder.f15800RSAaYb;
        this.f15777EcrQTnpuWeU = builder.f15802ixm;
        this.f15787EcrQTnpuWeUz = builder.f15806qkFVOXoBRSAaY;
        this.f15778VOXoBRSAa = builder.f15803puWeUzyhK;
        this.f15779RSAaY = builder.f15801lCixm;
        this.f15791jtfZsNJMlC = builder.f15799EcrQTnpuWeUzy;
        this.f15783ZsNJMlCixm = builder.f15807oBRSAaY;
        WorkDatabase workDatabase = builder.f15805jtfZsNJMlC;
        this.f15786Cixm = workDatabase;
        this.f15780XoBRSAaYbLdHgw = workDatabase.mo15767zyhKqkFVO();
        this.f15782eUzyhK = this.f15786Cixm.mo15770xm();
        this.f15784OXoBRSAa = this.f15786Cixm.mo15764lCixm();
    }

    @Override // java.lang.Runnable
    public void run() {
        List listMo16021EcrQTnpuWeUzy = this.f15784OXoBRSAa.mo16021EcrQTnpuWeUzy(this.f15787EcrQTnpuWeUz);
        this.f15788YbLdHgw = listMo16021EcrQTnpuWeUzy;
        this.f15776OXoBRS = m15819zyhKqkFVOX(listMo16021EcrQTnpuWeUzy);
        m15820YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m15810EcrQTnpuWeUzy() {
        return this.f15775xb13f1487;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m15811DjtfZs() {
        this.f15786Cixm.m14814ixm();
        try {
            m15824oBRSAaY(this.f15787EcrQTnpuWeUz);
            this.f15780XoBRSAaYbLdHgw.mo15986fZsNJMl(this.f15787EcrQTnpuWeUz, ((ListenableWorker.Result.Failure) this.f15774lCixm).m15674oBRSAaY());
            this.f15786Cixm.m14813ixm();
        } finally {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            m15814lCixm(false);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m15812RSAaYb() {
        boolean zIsDone;
        this.f15785sNJMlCixm = true;
        m15821zyhKq();
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f15790VOXoBRSAaYb;
        if (interfaceFutureC0647g3 != null) {
            zIsDone = interfaceFutureC0647g3.isDone();
            this.f15790VOXoBRSAaYb.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f15791jtfZsNJMlC;
        if (listenableWorker == null || zIsDone) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("WorkSpec %s is already done. Not interrupting.", this.f15789LdHgwGPDjtfZsNJM), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m15813fZsNJMl() {
        WorkInfo.State stateMo15987EcrQTnpuWeU = this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(this.f15787EcrQTnpuWeUz);
        if (stateMo15987EcrQTnpuWeU == WorkInfo.State.RUNNING) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f15787EcrQTnpuWeUz), new Throwable[0]);
            m15814lCixm(true);
        } else {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("Status for %s is %s; not doing any work", this.f15787EcrQTnpuWeUz, stateMo15987EcrQTnpuWeU), new Throwable[0]);
            m15814lCixm(false);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15814lCixm(boolean z) {
        ListenableWorker listenableWorker;
        this.f15786Cixm.m14814ixm();
        try {
            if (!this.f15786Cixm.mo15767zyhKqkFVO().mo15994qkFVOXoB()) {
                PackageManagerHelper.m16063zyhKqkFVOX(this.f15792hKqkFVOX, RescheduleReceiver.class, false);
            }
            if (z) {
                this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, this.f15787EcrQTnpuWeUz);
                this.f15780XoBRSAaYbLdHgw.mo15985RSAaYb(this.f15787EcrQTnpuWeUz, -1L);
            }
            if (this.f15789LdHgwGPDjtfZsNJM != null && (listenableWorker = this.f15791jtfZsNJMlC) != null && listenableWorker.isRunInForeground()) {
                this.f15777EcrQTnpuWeU.mo15730EcrQTnpuWeUzy(this.f15787EcrQTnpuWeUz);
            }
            this.f15786Cixm.m14813ixm();
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            this.f15775xb13f1487.mo16104zyhKqkFVOX(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m15815RSAaYbLdHgwGP() {
        boolean z;
        this.f15786Cixm.m14814ixm();
        try {
            if (this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(this.f15787EcrQTnpuWeUz) == WorkInfo.State.ENQUEUED) {
                this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.RUNNING, this.f15787EcrQTnpuWeUz);
                this.f15780XoBRSAaYbLdHgw.mo16004xm(this.f15787EcrQTnpuWeUz);
                z = true;
            } else {
                z = false;
            }
            this.f15786Cixm.m14813ixm();
            return z;
        } finally {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m15816qkFVOXoB() {
        this.f15786Cixm.m14814ixm();
        try {
            this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.SUCCEEDED, this.f15787EcrQTnpuWeUz);
            this.f15780XoBRSAaYbLdHgw.mo15986fZsNJMl(this.f15787EcrQTnpuWeUz, ((ListenableWorker.Result.Success) this.f15774lCixm).m15675oBRSAaY());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f15782eUzyhK.mo15948EcrQTnpuWeUzy(this.f15787EcrQTnpuWeUz)) {
                if (this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(str) == WorkInfo.State.BLOCKED && this.f15782eUzyhK.mo15950ixm(str)) {
                    Logger.m15676ixm().mo15680RSAaYb(f15773zyhKq, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, str);
                    this.f15780XoBRSAaYbLdHgw.mo15991sNJMlCixm(str, jCurrentTimeMillis);
                }
            }
            this.f15786Cixm.m14813ixm();
        } finally {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            m15814lCixm(false);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m15817ixm(ListenableWorker.Result result) {
        if (result instanceof ListenableWorker.Result.Success) {
            Logger.m15676ixm().mo15680RSAaYb(f15773zyhKq, String.format("Worker result SUCCESS for %s", this.f15776OXoBRS), new Throwable[0]);
            if (this.f15789LdHgwGPDjtfZsNJM.m15978RSAaYb()) {
                m15818puWeUzyhK();
                return;
            } else {
                m15816qkFVOXoB();
                return;
            }
        }
        if (result instanceof ListenableWorker.Result.Retry) {
            Logger.m15676ixm().mo15680RSAaYb(f15773zyhKq, String.format("Worker result RETRY for %s", this.f15776OXoBRS), new Throwable[0]);
            m15823qkFVOXoBRSAaY();
            return;
        }
        Logger.m15676ixm().mo15680RSAaYb(f15773zyhKq, String.format("Worker result FAILURE for %s", this.f15776OXoBRS), new Throwable[0]);
        if (this.f15789LdHgwGPDjtfZsNJM.m15978RSAaYb()) {
            m15818puWeUzyhK();
        } else {
            m15811DjtfZs();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15818puWeUzyhK() {
        this.f15786Cixm.m14814ixm();
        try {
            this.f15780XoBRSAaYbLdHgw.mo15991sNJMlCixm(this.f15787EcrQTnpuWeUz, System.currentTimeMillis());
            this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, this.f15787EcrQTnpuWeUz);
            this.f15780XoBRSAaYbLdHgw.mo16006OXoBRSAaYbL(this.f15787EcrQTnpuWeUz);
            this.f15780XoBRSAaYbLdHgw.mo15985RSAaYb(this.f15787EcrQTnpuWeUz, -1L);
            this.f15786Cixm.m14813ixm();
        } finally {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            m15814lCixm(false);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m15819zyhKqkFVOX(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f15787EcrQTnpuWeUz);
        sb.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m15820YbLdHgwGPDjtfZsN() {
        Data dataMo15600EcrQTnpuWeUzy;
        if (m15821zyhKq()) {
            return;
        }
        this.f15786Cixm.m14814ixm();
        try {
            WorkSpec workSpecMo16007zyhKqkFVOX = this.f15780XoBRSAaYbLdHgw.mo16007zyhKqkFVOX(this.f15787EcrQTnpuWeUz);
            this.f15789LdHgwGPDjtfZsNJM = workSpecMo16007zyhKqkFVOX;
            if (workSpecMo16007zyhKqkFVOX == null) {
                Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15773zyhKq, String.format("Didn't find WorkSpec for id %s", this.f15787EcrQTnpuWeUz), new Throwable[0]);
                m15814lCixm(false);
                this.f15786Cixm.m14813ixm();
                this.f15786Cixm.m14820qkFVOXoBRSAaY();
                return;
            }
            if (workSpecMo16007zyhKqkFVOX.f15989EcrQTnpuWeUzy != WorkInfo.State.ENQUEUED) {
                m15813fZsNJMl();
                this.f15786Cixm.m14813ixm();
                Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                this.f15786Cixm.m14820qkFVOXoBRSAaY();
                return;
            }
            if (workSpecMo16007zyhKqkFVOX.m15978RSAaYb() || this.f15789LdHgwGPDjtfZsNJM.m15979ixm()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                WorkSpec workSpec = this.f15789LdHgwGPDjtfZsNJM;
                if (workSpec.f16001zyhKq != 0 && jCurrentTimeMillis < workSpec.m15980zyhKqkFVOX()) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("Delaying execution for %s because it is being executed before schedule.", this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                    m15814lCixm(true);
                    this.f15786Cixm.m14813ixm();
                    this.f15786Cixm.m14820qkFVOXoBRSAaY();
                    return;
                }
            }
            this.f15786Cixm.m14813ixm();
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            if (this.f15789LdHgwGPDjtfZsNJM.m15978RSAaYb()) {
                dataMo15600EcrQTnpuWeUzy = this.f15789LdHgwGPDjtfZsNJM.f16006oBRSAaY;
            } else {
                InputMerger inputMergerM15668EcrQTnpuWeUzy = this.f15783ZsNJMlCixm.m15615jtfZsNJMlC().m15668EcrQTnpuWeUzy(this.f15789LdHgwGPDjtfZsNJM.f15991RSAaYb);
                if (inputMergerM15668EcrQTnpuWeUzy == null) {
                    Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15773zyhKq, String.format("Could not create Input Merger %s", this.f15789LdHgwGPDjtfZsNJM.f15991RSAaYb), new Throwable[0]);
                    m15811DjtfZs();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f15789LdHgwGPDjtfZsNJM.f16006oBRSAaY);
                    arrayList.addAll(this.f15780XoBRSAaYbLdHgw.mo15990lCixm(this.f15787EcrQTnpuWeUz));
                    dataMo15600EcrQTnpuWeUzy = inputMergerM15668EcrQTnpuWeUzy.mo15600EcrQTnpuWeUzy(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f15787EcrQTnpuWeUz), dataMo15600EcrQTnpuWeUzy, this.f15788YbLdHgw, this.f15779RSAaY, this.f15789LdHgwGPDjtfZsNJM.f16000YbLdHgwGPDjtfZsN, this.f15783ZsNJMlCixm.m15617oBRSAaY(), this.f15781zyhKqkFVO, this.f15783ZsNJMlCixm.m15610qkFVOXoB(), new WorkProgressUpdater(this.f15786Cixm, this.f15781zyhKqkFVO), new WorkForegroundUpdater(this.f15786Cixm, this.f15777EcrQTnpuWeU, this.f15781zyhKqkFVO));
            if (this.f15791jtfZsNJMlC == null) {
                this.f15791jtfZsNJMlC = this.f15783ZsNJMlCixm.m15610qkFVOXoB().m15714EcrQTnpuWeUzy(this.f15792hKqkFVOX, this.f15789LdHgwGPDjtfZsNJM.f15997ixm, workerParameters);
            }
            ListenableWorker listenableWorker = this.f15791jtfZsNJMlC;
            if (listenableWorker == null) {
                Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15773zyhKq, String.format("Could not create Worker %s", this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                m15811DjtfZs();
                return;
            }
            if (listenableWorker.isUsed()) {
                Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15773zyhKq, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                m15811DjtfZs();
                return;
            }
            this.f15791jtfZsNJMlC.setUsed();
            if (!m15815RSAaYbLdHgwGP()) {
                m15813fZsNJMl();
                return;
            }
            if (m15821zyhKq()) {
                return;
            }
            final SettableFuture settableFutureM16113lCixm = SettableFuture.m16113lCixm();
            WorkForegroundRunnable workForegroundRunnable = new WorkForegroundRunnable(this.f15792hKqkFVOX, this.f15789LdHgwGPDjtfZsNJM, this.f15791jtfZsNJMlC, workerParameters.m15715EcrQTnpuWeUzy(), this.f15781zyhKqkFVO);
            this.f15781zyhKqkFVO.mo16116zyhKqkFVOX().execute(workForegroundRunnable);
            final InterfaceFutureC0647g3 interfaceFutureC0647g3M16084zyhKqkFVOX = workForegroundRunnable.m16084zyhKqkFVOX();
            interfaceFutureC0647g3M16084zyhKqkFVOX.mo2251qkFVOXoB(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        interfaceFutureC0647g3M16084zyhKqkFVOX.get();
                        Logger.m15676ixm().mo15682zyhKqkFVOX(WorkerWrapper.f15773zyhKq, String.format("Starting work for %s", WorkerWrapper.this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                        WorkerWrapper workerWrapper = WorkerWrapper.this;
                        workerWrapper.f15790VOXoBRSAaYb = workerWrapper.f15791jtfZsNJMlC.startWork();
                        settableFutureM16113lCixm.mo16100DjtfZsNJMl(WorkerWrapper.this.f15790VOXoBRSAaYb);
                    } catch (Throwable th) {
                        settableFutureM16113lCixm.mo16103OXoBRSAaYbL(th);
                    }
                }
            }, this.f15781zyhKqkFVO.mo16116zyhKqkFVOX());
            final String str = this.f15776OXoBRS;
            settableFutureM16113lCixm.mo2251qkFVOXoB(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            ListenableWorker.Result result = (ListenableWorker.Result) settableFutureM16113lCixm.get();
                            if (result == null) {
                                Logger.m15676ixm().mo15679EcrQTnpuWeUzy(WorkerWrapper.f15773zyhKq, String.format("%s returned a null result. Treating it as a failure.", WorkerWrapper.this.f15789LdHgwGPDjtfZsNJM.f15997ixm), new Throwable[0]);
                            } else {
                                Logger.m15676ixm().mo15682zyhKqkFVOX(WorkerWrapper.f15773zyhKq, String.format("%s returned a %s result.", WorkerWrapper.this.f15789LdHgwGPDjtfZsNJM.f15997ixm, result), new Throwable[0]);
                                WorkerWrapper.this.f15774lCixm = result;
                            }
                            WorkerWrapper.this.m15822jtfZsNJMlC();
                        } catch (InterruptedException e) {
                            e = e;
                            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(WorkerWrapper.f15773zyhKq, String.format("%s failed because it threw an exception/error", str), e);
                            WorkerWrapper.this.m15822jtfZsNJMlC();
                        } catch (CancellationException e2) {
                            Logger.m15676ixm().mo15680RSAaYb(WorkerWrapper.f15773zyhKq, String.format("%s was cancelled", str), e2);
                            WorkerWrapper.this.m15822jtfZsNJMlC();
                        } catch (ExecutionException e3) {
                            e = e3;
                            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(WorkerWrapper.f15773zyhKq, String.format("%s failed because it threw an exception/error", str), e);
                            WorkerWrapper.this.m15822jtfZsNJMlC();
                        }
                    } catch (Throwable th) {
                        WorkerWrapper.this.m15822jtfZsNJMlC();
                        throw th;
                    }
                }
            }, this.f15781zyhKqkFVO.mo16115ixm());
        } catch (Throwable th) {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m15821zyhKq() {
        if (!this.f15785sNJMlCixm) {
            return false;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15773zyhKq, String.format("Work interrupted for %s", this.f15776OXoBRS), new Throwable[0]);
        WorkInfo.State stateMo15987EcrQTnpuWeU = this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(this.f15787EcrQTnpuWeUz);
        if (stateMo15987EcrQTnpuWeU == null) {
            m15814lCixm(false);
        } else {
            m15814lCixm(!stateMo15987EcrQTnpuWeU.m15695RSAaYb());
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m15822jtfZsNJMlC() {
        if (!m15821zyhKq()) {
            this.f15786Cixm.m14814ixm();
            try {
                WorkInfo.State stateMo15987EcrQTnpuWeU = this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(this.f15787EcrQTnpuWeUz);
                this.f15786Cixm.mo15771jtfZsNJMlC().mo15975zyhKqkFVOX(this.f15787EcrQTnpuWeUz);
                if (stateMo15987EcrQTnpuWeU == null) {
                    m15814lCixm(false);
                } else if (stateMo15987EcrQTnpuWeU == WorkInfo.State.RUNNING) {
                    m15817ixm(this.f15774lCixm);
                } else if (!stateMo15987EcrQTnpuWeU.m15695RSAaYb()) {
                    m15823qkFVOXoBRSAaY();
                }
                this.f15786Cixm.m14813ixm();
                this.f15786Cixm.m14820qkFVOXoBRSAaY();
            } catch (Throwable th) {
                this.f15786Cixm.m14820qkFVOXoBRSAaY();
                throw th;
            }
        }
        List list = this.f15778VOXoBRSAa;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Scheduler) it.next()).mo15745oBRSAaY(this.f15787EcrQTnpuWeUz);
            }
            Schedulers.m15746EcrQTnpuWeUzy(this.f15783ZsNJMlCixm, this.f15786Cixm, this.f15778VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15823qkFVOXoBRSAaY() {
        this.f15786Cixm.m14814ixm();
        try {
            this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, this.f15787EcrQTnpuWeUz);
            this.f15780XoBRSAaYbLdHgw.mo15991sNJMlCixm(this.f15787EcrQTnpuWeUz, System.currentTimeMillis());
            this.f15780XoBRSAaYbLdHgw.mo15985RSAaYb(this.f15787EcrQTnpuWeUz, -1L);
            this.f15786Cixm.m14813ixm();
        } finally {
            this.f15786Cixm.m14820qkFVOXoBRSAaY();
            m15814lCixm(true);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m15824oBRSAaY(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f15780XoBRSAaYbLdHgw.mo15987EcrQTnpuWeU(str2) != WorkInfo.State.CANCELLED) {
                this.f15780XoBRSAaYbLdHgw.mo15983EcrQTnpuWeUzy(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.f15782eUzyhK.mo15948EcrQTnpuWeUzy(str2));
        }
    }
}
