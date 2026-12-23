package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class Processor implements ExecutionListener, ForegroundProcessor {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final String f15710XoBRSAaYbLdHgw = Logger.m15677jtfZsNJMlC("Processor");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public List f15711lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Configuration f15713VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TaskExecutor f15714RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Context f15718EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public WorkDatabase f15719LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Map f15715zyhKqkFVO = new HashMap();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Map f15720jtfZsNJMlC = new HashMap();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Set f15716ZsNJMlCixm = new HashSet();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final List f15712EcrQTnpuWeU = new ArrayList();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public PowerManager.WakeLock f15721hKqkFVOX = null;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Object f15717Cixm = new Object();

    public static class FutureListener implements Runnable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public InterfaceFutureC0647g3 f15722VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public String f15723EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public ExecutionListener f15724hKqkFVOX;

        public FutureListener(ExecutionListener executionListener, String str, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
            this.f15724hKqkFVOX = executionListener;
            this.f15723EcrQTnpuWeUz = str;
            this.f15722VOXoBRSAa = interfaceFutureC0647g3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f15722VOXoBRSAa.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f15724hKqkFVOX.mo15727RSAaYb(this.f15723EcrQTnpuWeUz, zBooleanValue);
        }
    }

    public Processor(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List list) {
        this.f15718EcrQTnpuWeUz = context;
        this.f15713VOXoBRSAa = configuration;
        this.f15714RSAaY = taskExecutor;
        this.f15719LdHgwGPDjtfZsNJM = workDatabase;
        this.f15711lCixm = list;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m15729oBRSAaY(String str, WorkerWrapper workerWrapper) {
        if (workerWrapper == null) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        workerWrapper.m15812RSAaYb();
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo15730EcrQTnpuWeUzy(String str) {
        synchronized (this.f15717Cixm) {
            this.f15720jtfZsNJMlC.remove(str);
            m15735qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m15731DjtfZs(String str) {
        boolean zM15729oBRSAaY;
        synchronized (this.f15717Cixm) {
            try {
                boolean z = true;
                Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f15716ZsNJMlCixm.add(str);
                WorkerWrapper workerWrapper = (WorkerWrapper) this.f15720jtfZsNJMlC.remove(str);
                if (workerWrapper == null) {
                    z = false;
                }
                if (workerWrapper == null) {
                    workerWrapper = (WorkerWrapper) this.f15715zyhKqkFVO.remove(str);
                }
                zM15729oBRSAaY = m15729oBRSAaY(str, workerWrapper);
                if (z) {
                    m15735qkFVOXoB();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM15729oBRSAaY;
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        synchronized (this.f15717Cixm) {
            try {
                this.f15715zyhKqkFVO.remove(str);
                Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
                Iterator it = this.f15712EcrQTnpuWeU.iterator();
                while (it.hasNext()) {
                    ((ExecutionListener) it.next()).mo15727RSAaYb(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m15732fZsNJMl(String str) {
        return m15739YbLdHgwGPDjtfZsN(str, null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m15733lCixm(ExecutionListener executionListener) {
        synchronized (this.f15717Cixm) {
            this.f15712EcrQTnpuWeU.remove(executionListener);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m15734RSAaYbLdHgwGP(String str) {
        boolean zM15729oBRSAaY;
        synchronized (this.f15717Cixm) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zM15729oBRSAaY = m15729oBRSAaY(str, (WorkerWrapper) this.f15715zyhKqkFVO.remove(str));
        }
        return zM15729oBRSAaY;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m15735qkFVOXoB() {
        synchronized (this.f15717Cixm) {
            try {
                if (this.f15720jtfZsNJMlC.isEmpty()) {
                    try {
                        this.f15718EcrQTnpuWeUz.startService(SystemForegroundDispatcher.m15936oBRSAaY(this.f15718EcrQTnpuWeUz));
                    } catch (Throwable th) {
                        Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15710XoBRSAaYbLdHgw, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f15721hKqkFVOX;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f15721hKqkFVOX = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m15736ixm(ExecutionListener executionListener) {
        synchronized (this.f15717Cixm) {
            this.f15712EcrQTnpuWeU.add(executionListener);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m15737puWeUzyhK(String str) {
        boolean zContainsKey;
        synchronized (this.f15717Cixm) {
            zContainsKey = this.f15720jtfZsNJMlC.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo15738zyhKqkFVOX(String str, ForegroundInfo foregroundInfo) {
        synchronized (this.f15717Cixm) {
            try {
                Logger.m15676ixm().mo15680RSAaYb(f15710XoBRSAaYbLdHgw, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                WorkerWrapper workerWrapper = (WorkerWrapper) this.f15715zyhKqkFVO.remove(str);
                if (workerWrapper != null) {
                    if (this.f15721hKqkFVOX == null) {
                        PowerManager.WakeLock wakeLockM16082EcrQTnpuWeUzy = WakeLocks.m16082EcrQTnpuWeUzy(this.f15718EcrQTnpuWeUz, "ProcessorForegroundLck");
                        this.f15721hKqkFVOX = wakeLockM16082EcrQTnpuWeUzy;
                        wakeLockM16082EcrQTnpuWeUzy.acquire();
                    }
                    this.f15720jtfZsNJMlC.put(str, workerWrapper);
                    ContextCompat.m4033zyhKq(this.f15718EcrQTnpuWeUz, SystemForegroundDispatcher.m15934ixm(this.f15718EcrQTnpuWeUz, str, foregroundInfo));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m15739YbLdHgwGPDjtfZsN(String str, WorkerParameters.RuntimeExtras runtimeExtras) throws Throwable {
        Throwable th;
        synchronized (this.f15717Cixm) {
            try {
                try {
                    if (!m15742qkFVOXoBRSAaY(str)) {
                        WorkerWrapper workerWrapperM15827zyhKqkFVOX = new WorkerWrapper.Builder(this.f15718EcrQTnpuWeUz, this.f15713VOXoBRSAa, this.f15714RSAaY, this, this.f15719LdHgwGPDjtfZsNJM, str).m15826ixm(this.f15711lCixm).m15825EcrQTnpuWeUzy(runtimeExtras).m15827zyhKqkFVOX();
                        InterfaceFutureC0647g3 interfaceFutureC0647g3M15810EcrQTnpuWeUzy = workerWrapperM15827zyhKqkFVOX.m15810EcrQTnpuWeUzy();
                        interfaceFutureC0647g3M15810EcrQTnpuWeUzy.mo2251qkFVOXoB(new FutureListener(this, str, interfaceFutureC0647g3M15810EcrQTnpuWeUzy), this.f15714RSAaY.mo16116zyhKqkFVOX());
                        this.f15715zyhKqkFVO.put(str, workerWrapperM15827zyhKqkFVOX);
                        this.f15714RSAaY.mo16115ixm().execute(workerWrapperM15827zyhKqkFVOX);
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                        return true;
                    }
                    try {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m15740zyhKq(String str) {
        boolean zM15729oBRSAaY;
        synchronized (this.f15717Cixm) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15710XoBRSAaYbLdHgw, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zM15729oBRSAaY = m15729oBRSAaY(str, (WorkerWrapper) this.f15720jtfZsNJMlC.remove(str));
        }
        return zM15729oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m15741jtfZsNJMlC(String str) {
        boolean zContains;
        synchronized (this.f15717Cixm) {
            zContains = this.f15716ZsNJMlCixm.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m15742qkFVOXoBRSAaY(String str) {
        boolean z;
        synchronized (this.f15717Cixm) {
            try {
                z = this.f15715zyhKqkFVO.containsKey(str) || this.f15720jtfZsNJMlC.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
