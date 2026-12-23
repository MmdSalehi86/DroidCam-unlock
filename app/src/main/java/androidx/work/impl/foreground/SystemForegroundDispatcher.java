package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundDispatcher implements WorkConstraintsCallback, ExecutionListener {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String f15922Cixm = Logger.m15677jtfZsNJMlC("SystemFgDispatcher");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Set f15923lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Callback f15924EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final TaskExecutor f15925VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Object f15926RSAaY = new Object();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Map f15927zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final WorkConstraintsTracker f15928ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public WorkManagerImpl f15929EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f15930LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Map f15931jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f15932hKqkFVOX;

    public interface Callback {
        void stop();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        void mo15944RSAaYb(int i, int i2, Notification notification);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        void mo15945jtfZsNJMlC(int i);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        void mo15946oBRSAaY(int i, Notification notification);
    }

    public SystemForegroundDispatcher(Context context) {
        this.f15932hKqkFVOX = context;
        WorkManagerImpl workManagerImplM15790YbLdHgwGPDjtfZsN = WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(context);
        this.f15929EcrQTnpuWeUz = workManagerImplM15790YbLdHgwGPDjtfZsN;
        TaskExecutor taskExecutorM15793EcrQTnpuWeU = workManagerImplM15790YbLdHgwGPDjtfZsN.m15793EcrQTnpuWeU();
        this.f15925VOXoBRSAa = taskExecutorM15793EcrQTnpuWeU;
        this.f15930LdHgwGPDjtfZsNJM = null;
        this.f15931jtfZsNJMlC = new LinkedHashMap();
        this.f15923lCixm = new HashSet();
        this.f15927zyhKqkFVO = new HashMap();
        this.f15928ZsNJMlCixm = new WorkConstraintsTracker(this.f15932hKqkFVOX, taskExecutorM15793EcrQTnpuWeU, this);
        this.f15929EcrQTnpuWeUz.m15799qkFVOXoB().m15736ixm(this);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Intent m15934ixm(Context context, String str, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.m15662ixm());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.m15663zyhKqkFVOX());
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.m15661EcrQTnpuWeUzy());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Intent m15935zyhKqkFVOX(Context context, String str, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.m15662ixm());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.m15663zyhKqkFVOX());
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.m15661EcrQTnpuWeUzy());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Intent m15936oBRSAaY(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15830EcrQTnpuWeUzy(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15922Cixm, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f15929EcrQTnpuWeUz.m15796sNJMlCixm(str);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m15937DjtfZs(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m15939lCixm(intent);
            m15941puWeUzyhK(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m15941puWeUzyhK(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m15943qkFVOXoBRSAaY(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m15938fZsNJMl(intent);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        Map.Entry entry;
        synchronized (this.f15926RSAaY) {
            try {
                WorkSpec workSpec = (WorkSpec) this.f15927zyhKqkFVO.remove(str);
                if (workSpec != null ? this.f15923lCixm.remove(workSpec) : false) {
                    this.f15928ZsNJMlCixm.m15894RSAaYb(this.f15923lCixm);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) this.f15931jtfZsNJMlC.remove(str);
        if (str.equals(this.f15930LdHgwGPDjtfZsNJM) && this.f15931jtfZsNJMlC.size() > 0) {
            Iterator it = this.f15931jtfZsNJMlC.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f15930LdHgwGPDjtfZsNJM = (String) entry.getKey();
            if (this.f15924EcrQTnpuWeU != null) {
                ForegroundInfo foregroundInfo2 = (ForegroundInfo) entry.getValue();
                this.f15924EcrQTnpuWeU.mo15944RSAaYb(foregroundInfo2.m15662ixm(), foregroundInfo2.m15663zyhKqkFVOX(), foregroundInfo2.m15661EcrQTnpuWeUzy());
                this.f15924EcrQTnpuWeU.mo15945jtfZsNJMlC(foregroundInfo2.m15662ixm());
            }
        }
        Callback callback = this.f15924EcrQTnpuWeU;
        if (foregroundInfo == null || callback == null) {
            return;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15922Cixm, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(foregroundInfo.m15662ixm()), str, Integer.valueOf(foregroundInfo.m15663zyhKqkFVOX())), new Throwable[0]);
        callback.mo15945jtfZsNJMlC(foregroundInfo.m15662ixm());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m15938fZsNJMl(Intent intent) {
        Logger.m15676ixm().mo15680RSAaYb(f15922Cixm, "Stopping foreground service", new Throwable[0]);
        Callback callback = this.f15924EcrQTnpuWeU;
        if (callback != null) {
            callback.stop();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15939lCixm(Intent intent) {
        Logger.m15676ixm().mo15680RSAaYb(f15922Cixm, String.format("Started foreground service %s", intent), new Throwable[0]);
        final String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        final WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f15929EcrQTnpuWeUz.m15798RSAaYbLdHgwGP();
        this.f15925VOXoBRSAa.mo16114EcrQTnpuWeUzy(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                WorkSpec workSpecMo16007zyhKqkFVOX = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16007zyhKqkFVOX(stringExtra);
                if (workSpecMo16007zyhKqkFVOX == null || !workSpecMo16007zyhKqkFVOX.m15977EcrQTnpuWeUzy()) {
                    return;
                }
                synchronized (SystemForegroundDispatcher.this.f15926RSAaY) {
                    SystemForegroundDispatcher.this.f15927zyhKqkFVO.put(stringExtra, workSpecMo16007zyhKqkFVOX);
                    SystemForegroundDispatcher.this.f15923lCixm.add(workSpecMo16007zyhKqkFVOX);
                    SystemForegroundDispatcher systemForegroundDispatcher = SystemForegroundDispatcher.this;
                    systemForegroundDispatcher.f15928ZsNJMlCixm.m15894RSAaYb(systemForegroundDispatcher.f15923lCixm);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m15940qkFVOXoB(Callback callback) {
        if (this.f15924EcrQTnpuWeU != null) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15922Cixm, "A callback already exists.", new Throwable[0]);
        } else {
            this.f15924EcrQTnpuWeU = callback;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15941puWeUzyhK(Intent intent) {
        int iM15663zyhKqkFVOX = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15922Cixm, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f15924EcrQTnpuWeU == null) {
            return;
        }
        this.f15931jtfZsNJMlC.put(stringExtra, new ForegroundInfo(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f15930LdHgwGPDjtfZsNJM)) {
            this.f15930LdHgwGPDjtfZsNJM = stringExtra;
            this.f15924EcrQTnpuWeU.mo15944RSAaYb(intExtra, intExtra2, notification);
            return;
        }
        this.f15924EcrQTnpuWeU.mo15946oBRSAaY(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f15931jtfZsNJMlC.entrySet().iterator();
        while (it.hasNext()) {
            iM15663zyhKqkFVOX |= ((ForegroundInfo) ((Map.Entry) it.next()).getValue()).m15663zyhKqkFVOX();
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) this.f15931jtfZsNJMlC.get(this.f15930LdHgwGPDjtfZsNJM);
        if (foregroundInfo != null) {
            this.f15924EcrQTnpuWeU.mo15944RSAaYb(foregroundInfo.m15662ixm(), iM15663zyhKqkFVOX, foregroundInfo.m15661EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m15942YbLdHgwGPDjtfZsN() {
        this.f15924EcrQTnpuWeU = null;
        synchronized (this.f15926RSAaY) {
            this.f15928ZsNJMlCixm.m15897oBRSAaY();
        }
        this.f15929EcrQTnpuWeUz.m15799qkFVOXoB().m15733lCixm(this);
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo15833jtfZsNJMlC(List list) {
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15943qkFVOXoBRSAaY(Intent intent) {
        Logger.m15676ixm().mo15680RSAaYb(f15922Cixm, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f15929EcrQTnpuWeUz.m15804jtfZsNJMlC(UUID.fromString(stringExtra));
    }
}
