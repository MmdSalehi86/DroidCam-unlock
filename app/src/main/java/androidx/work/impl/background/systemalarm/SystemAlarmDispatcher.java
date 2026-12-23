package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.SerialExecutor;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmDispatcher implements ExecutionListener {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String f15850Cixm = Logger.m15677jtfZsNJMlC("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final List f15851lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public CommandsCompletedListener f15852EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WorkTimer f15853VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Processor f15854RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Handler f15855zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Intent f15856ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final TaskExecutor f15857EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final WorkManagerImpl f15858LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final CommandHandler f15859jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15860hKqkFVOX;

    public static class AddRunnable implements Runnable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f15862VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Intent f15863EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SystemAlarmDispatcher f15864hKqkFVOX;

        public AddRunnable(SystemAlarmDispatcher systemAlarmDispatcher, Intent intent, int i) {
            this.f15864hKqkFVOX = systemAlarmDispatcher;
            this.f15863EcrQTnpuWeUz = intent;
            this.f15862VOXoBRSAa = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15864hKqkFVOX.m15868zyhKqkFVOX(this.f15863EcrQTnpuWeUz, this.f15862VOXoBRSAa);
        }
    }

    public interface CommandsCompletedListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo15873EcrQTnpuWeUzy();
    }

    public static class DequeueAndCheckForCompletion implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SystemAlarmDispatcher f15865hKqkFVOX;

        public DequeueAndCheckForCompletion(SystemAlarmDispatcher systemAlarmDispatcher) {
            this.f15865hKqkFVOX = systemAlarmDispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15865hKqkFVOX.m15866ixm();
        }
    }

    public SystemAlarmDispatcher(Context context) {
        this(context, null, null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m15861EcrQTnpuWeUzy() {
        if (this.f15855zyhKqkFVO.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m15862DjtfZs() {
        m15861EcrQTnpuWeUzy();
        PowerManager.WakeLock wakeLockM16082EcrQTnpuWeUzy = WakeLocks.m16082EcrQTnpuWeUzy(this.f15860hKqkFVOX, "ProcessCommand");
        try {
            wakeLockM16082EcrQTnpuWeUzy.acquire();
            this.f15858LdHgwGPDjtfZsNJM.m15793EcrQTnpuWeU().mo16114EcrQTnpuWeUzy(new Runnable() { // from class: androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.1
                @Override // java.lang.Runnable
                public void run() {
                    SystemAlarmDispatcher systemAlarmDispatcher;
                    DequeueAndCheckForCompletion dequeueAndCheckForCompletion;
                    synchronized (SystemAlarmDispatcher.this.f15851lCixm) {
                        SystemAlarmDispatcher systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                        systemAlarmDispatcher2.f15856ZsNJMlCixm = (Intent) systemAlarmDispatcher2.f15851lCixm.get(0);
                    }
                    Intent intent = SystemAlarmDispatcher.this.f15856ZsNJMlCixm;
                    if (intent != null) {
                        String action = intent.getAction();
                        int intExtra = SystemAlarmDispatcher.this.f15856ZsNJMlCixm.getIntExtra("KEY_START_ID", 0);
                        Logger loggerM15676ixm = Logger.m15676ixm();
                        String str = SystemAlarmDispatcher.f15850Cixm;
                        loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Processing command %s, %s", SystemAlarmDispatcher.this.f15856ZsNJMlCixm, Integer.valueOf(intExtra)), new Throwable[0]);
                        PowerManager.WakeLock wakeLockM16082EcrQTnpuWeUzy2 = WakeLocks.m16082EcrQTnpuWeUzy(SystemAlarmDispatcher.this.f15860hKqkFVOX, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                        try {
                            Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockM16082EcrQTnpuWeUzy2), new Throwable[0]);
                            wakeLockM16082EcrQTnpuWeUzy2.acquire();
                            SystemAlarmDispatcher systemAlarmDispatcher3 = SystemAlarmDispatcher.this;
                            systemAlarmDispatcher3.f15859jtfZsNJMlC.m15848RSAaYbLdHgwGP(systemAlarmDispatcher3.f15856ZsNJMlCixm, intExtra, systemAlarmDispatcher3);
                            Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM16082EcrQTnpuWeUzy2), new Throwable[0]);
                            wakeLockM16082EcrQTnpuWeUzy2.release();
                            systemAlarmDispatcher = SystemAlarmDispatcher.this;
                            dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                        } catch (Throwable th) {
                            try {
                                Logger loggerM15676ixm2 = Logger.m15676ixm();
                                String str2 = SystemAlarmDispatcher.f15850Cixm;
                                loggerM15676ixm2.mo15679EcrQTnpuWeUzy(str2, "Unexpected error in onHandleIntent", th);
                                Logger.m15676ixm().mo15682zyhKqkFVOX(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM16082EcrQTnpuWeUzy2), new Throwable[0]);
                                wakeLockM16082EcrQTnpuWeUzy2.release();
                                systemAlarmDispatcher = SystemAlarmDispatcher.this;
                                dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                            } catch (Throwable th2) {
                                Logger.m15676ixm().mo15682zyhKqkFVOX(SystemAlarmDispatcher.f15850Cixm, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM16082EcrQTnpuWeUzy2), new Throwable[0]);
                                wakeLockM16082EcrQTnpuWeUzy2.release();
                                SystemAlarmDispatcher systemAlarmDispatcher4 = SystemAlarmDispatcher.this;
                                systemAlarmDispatcher4.m15869YbLdHgwGPDjtfZsN(new DequeueAndCheckForCompletion(systemAlarmDispatcher4));
                                throw th2;
                            }
                        }
                        systemAlarmDispatcher.m15869YbLdHgwGPDjtfZsN(dequeueAndCheckForCompletion);
                    }
                }
            });
        } finally {
            wakeLockM16082EcrQTnpuWeUzy.release();
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        m15869YbLdHgwGPDjtfZsN(new AddRunnable(this, CommandHandler.m15841ixm(this.f15860hKqkFVOX, str, z), 0));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m15863fZsNJMl() {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15850Cixm, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f15854RSAaY.m15733lCixm(this);
        this.f15853VOXoBRSAa.m16087zyhKqkFVOX();
        this.f15852EcrQTnpuWeU = null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m15864lCixm(String str) {
        m15861EcrQTnpuWeUzy();
        synchronized (this.f15851lCixm) {
            try {
                Iterator it = this.f15851lCixm.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m15865qkFVOXoB(CommandsCompletedListener commandsCompletedListener) {
        if (this.f15852EcrQTnpuWeU != null) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15850Cixm, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f15852EcrQTnpuWeU = commandsCompletedListener;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m15866ixm() {
        Logger loggerM15676ixm = Logger.m15676ixm();
        String str = f15850Cixm;
        loggerM15676ixm.mo15682zyhKqkFVOX(str, "Checking if commands are complete.", new Throwable[0]);
        m15861EcrQTnpuWeUzy();
        synchronized (this.f15851lCixm) {
            try {
                if (this.f15856ZsNJMlCixm != null) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Removing command %s", this.f15856ZsNJMlCixm), new Throwable[0]);
                    if (!((Intent) this.f15851lCixm.remove(0)).equals(this.f15856ZsNJMlCixm)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f15856ZsNJMlCixm = null;
                }
                SerialExecutor serialExecutorMo16115ixm = this.f15857EcrQTnpuWeUz.mo16115ixm();
                if (!this.f15859jtfZsNJMlC.m15851zyhKq() && this.f15851lCixm.isEmpty() && !serialExecutorMo16115ixm.m16074EcrQTnpuWeUzy()) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(str, "No more commands & intents.", new Throwable[0]);
                    CommandsCompletedListener commandsCompletedListener = this.f15852EcrQTnpuWeU;
                    if (commandsCompletedListener != null) {
                        commandsCompletedListener.mo15873EcrQTnpuWeUzy();
                    }
                } else if (!this.f15851lCixm.isEmpty()) {
                    m15862DjtfZs();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public WorkTimer m15867puWeUzyhK() {
        return this.f15853VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m15868zyhKqkFVOX(Intent intent, int i) {
        Logger loggerM15676ixm = Logger.m15676ixm();
        String str = f15850Cixm;
        loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        m15861EcrQTnpuWeUzy();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Logger.m15676ixm().mo15681puWeUzyhK(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m15864lCixm("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.f15851lCixm) {
            try {
                boolean zIsEmpty = this.f15851lCixm.isEmpty();
                this.f15851lCixm.add(intent);
                if (zIsEmpty) {
                    m15862DjtfZs();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m15869YbLdHgwGPDjtfZsN(Runnable runnable) {
        this.f15855zyhKqkFVO.post(runnable);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TaskExecutor m15870jtfZsNJMlC() {
        return this.f15857EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public WorkManagerImpl m15871qkFVOXoBRSAaY() {
        return this.f15858LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Processor m15872oBRSAaY() {
        return this.f15854RSAaY;
    }

    public SystemAlarmDispatcher(Context context, Processor processor, WorkManagerImpl workManagerImpl) {
        Context applicationContext = context.getApplicationContext();
        this.f15860hKqkFVOX = applicationContext;
        this.f15859jtfZsNJMlC = new CommandHandler(applicationContext);
        this.f15853VOXoBRSAa = new WorkTimer();
        workManagerImpl = workManagerImpl == null ? WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(context) : workManagerImpl;
        this.f15858LdHgwGPDjtfZsNJM = workManagerImpl;
        processor = processor == null ? workManagerImpl.m15799qkFVOXoB() : processor;
        this.f15854RSAaY = processor;
        this.f15857EcrQTnpuWeUz = workManagerImpl.m15793EcrQTnpuWeU();
        processor.m15736ixm(this);
        this.f15851lCixm = new ArrayList();
        this.f15856ZsNJMlCixm = null;
        this.f15855zyhKqkFVO = new Handler(Looper.getMainLooper());
    }
}
