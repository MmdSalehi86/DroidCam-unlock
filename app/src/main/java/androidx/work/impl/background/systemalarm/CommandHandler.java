package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CommandHandler implements ExecutionListener {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f15824RSAaY = Logger.m15677jtfZsNJMlC("CommandHandler");

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15827hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f15826EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f15825VOXoBRSAa = new Object();

    public CommandHandler(Context context) {
        this.f15827hKqkFVOX = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Intent m15839EcrQTnpuWeUzy(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m15840qkFVOXoB(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Intent m15841ixm(Context context, String str, boolean z) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        return intent;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Intent m15842zyhKqkFVOX(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Intent m15843jtfZsNJMlC(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Intent m15844oBRSAaY(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m15845DjtfZs(Intent intent, SystemAlarmDispatcher systemAlarmDispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15824RSAaY, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        systemAlarmDispatcher.m15871qkFVOXoBRSAaY().m15803AaYbLdHgwGPDjtfZ(string);
        Alarms.m15838zyhKqkFVOX(this.f15827hKqkFVOX, systemAlarmDispatcher.m15871qkFVOXoBRSAaY(), string);
        systemAlarmDispatcher.mo15727RSAaYb(string, false);
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        synchronized (this.f15825VOXoBRSAa) {
            try {
                ExecutionListener executionListener = (ExecutionListener) this.f15826EcrQTnpuWeUz.remove(str);
                if (executionListener != null) {
                    executionListener.mo15727RSAaYb(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m15846fZsNJMl(Intent intent, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15824RSAaY, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        systemAlarmDispatcher.m15871qkFVOXoBRSAaY().m15797DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15847lCixm(Intent intent, int i) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15824RSAaY, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        mo15727RSAaYb(string, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m15848RSAaYbLdHgwGP(Intent intent, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m15852qkFVOXoBRSAaY(intent, i, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m15846fZsNJMl(intent, i, systemAlarmDispatcher);
            return;
        }
        if (!m15840qkFVOXoB(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15824RSAaY, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m15850YbLdHgwGPDjtfZsN(intent, i, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m15849puWeUzyhK(intent, i, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m15845DjtfZs(intent, systemAlarmDispatcher);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m15847lCixm(intent, i);
        } else {
            Logger.m15676ixm().mo15681puWeUzyhK(f15824RSAaY, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15849puWeUzyhK(Intent intent, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        Bundle extras = intent.getExtras();
        synchronized (this.f15825VOXoBRSAa) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                Logger loggerM15676ixm = Logger.m15676ixm();
                String str = f15824RSAaY;
                loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f15826EcrQTnpuWeUz.containsKey(string)) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    DelayMetCommandHandler delayMetCommandHandler = new DelayMetCommandHandler(this.f15827hKqkFVOX, i, string, systemAlarmDispatcher);
                    this.f15826EcrQTnpuWeUz.put(string, delayMetCommandHandler);
                    delayMetCommandHandler.m15860oBRSAaY();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m15850YbLdHgwGPDjtfZsN(Intent intent, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        Logger loggerM15676ixm = Logger.m15676ixm();
        String str = f15824RSAaY;
        loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = systemAlarmDispatcher.m15871qkFVOXoBRSAaY().m15798RSAaYbLdHgwGP();
        workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
        try {
            WorkSpec workSpecMo16007zyhKqkFVOX = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16007zyhKqkFVOX(string);
            if (workSpecMo16007zyhKqkFVOX == null) {
                Logger.m15676ixm().mo15681puWeUzyhK(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (workSpecMo16007zyhKqkFVOX.f15989EcrQTnpuWeUzy.m15695RSAaYb()) {
                Logger.m15676ixm().mo15681puWeUzyhK(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jM15980zyhKqkFVOX = workSpecMo16007zyhKqkFVOX.m15980zyhKqkFVOX();
            if (workSpecMo16007zyhKqkFVOX.m15977EcrQTnpuWeUzy()) {
                Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jM15980zyhKqkFVOX)), new Throwable[0]);
                Alarms.m15837ixm(this.f15827hKqkFVOX, systemAlarmDispatcher.m15871qkFVOXoBRSAaY(), string, jM15980zyhKqkFVOX);
                systemAlarmDispatcher.m15869YbLdHgwGPDjtfZsN(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, m15842zyhKqkFVOX(this.f15827hKqkFVOX), i));
            } else {
                Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jM15980zyhKqkFVOX)), new Throwable[0]);
                Alarms.m15837ixm(this.f15827hKqkFVOX, systemAlarmDispatcher.m15871qkFVOXoBRSAaY(), string, jM15980zyhKqkFVOX);
            }
            workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
        } finally {
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m15851zyhKq() {
        boolean z;
        synchronized (this.f15825VOXoBRSAa) {
            z = !this.f15826EcrQTnpuWeUz.isEmpty();
        }
        return z;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15852qkFVOXoBRSAaY(Intent intent, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15824RSAaY, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new ConstraintsCommandHandler(this.f15827hKqkFVOX, i, systemAlarmDispatcher).m15856zyhKqkFVOX();
    }
}
