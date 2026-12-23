package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.BuildCompat;
import androidx.work.Configuration;
import androidx.work.InitializationExceptionHandler;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabasePathHelper;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import com.dev47apps.obsdroidcam.AbstractC2575x94f3b467;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f16065RSAaY = Logger.m15677jtfZsNJMlC("ForceStopRunnable");

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final long f16066LdHgwGPDjtfZsNJM = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f16067VOXoBRSAa = 0;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final WorkManagerImpl f16068EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f16069hKqkFVOX;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final String f16070zyhKqkFVOX = Logger.m15677jtfZsNJMlC("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            Logger.m15676ixm().mo15683qkFVOXoBRSAaY(f16070zyhKqkFVOX, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.m16051qkFVOXoBRSAaY(context);
        }
    }

    public ForceStopRunnable(Context context, WorkManagerImpl workManagerImpl) {
        this.f16069hKqkFVOX = context.getApplicationContext();
        this.f16068EcrQTnpuWeUz = workManagerImpl;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static PendingIntent m16049RSAaYb(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, m16050ixm(context), i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Intent m16050ixm(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m16051qkFVOXoBRSAaY(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM16049RSAaYb = m16049RSAaYb(context, BuildCompat.m4526EcrQTnpuWeUzy() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f16066LdHgwGPDjtfZsNJM;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM16049RSAaYb);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (m16056jtfZsNJMlC()) {
                while (true) {
                    WorkDatabasePathHelper.m15777oBRSAaY(this.f16069hKqkFVOX);
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        m16052EcrQTnpuWeUzy();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e) {
                        i = this.f16067VOXoBRSAa + 1;
                        this.f16067VOXoBRSAa = i;
                        if (i >= 3) {
                            Logger loggerM15676ixm = Logger.m15676ixm();
                            String str = f16065RSAaY;
                            loggerM15676ixm.mo15679EcrQTnpuWeUzy(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            InitializationExceptionHandler initializationExceptionHandlerM15607RSAaYb = this.f16068EcrQTnpuWeUz.m15794lCixm().m15607RSAaYb();
                            if (initializationExceptionHandlerM15607RSAaYb == null) {
                                throw illegalStateException;
                            }
                            Logger.m15676ixm().mo15682zyhKqkFVOX(str, "Routing exception to the specified exception handler", illegalStateException);
                            initializationExceptionHandlerM15607RSAaYb.m15665zyhKqkFVOX(illegalStateException);
                            break;
                        }
                        Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e);
                        m16053lCixm(((long) this.f16067VOXoBRSAa) * 300);
                    }
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e);
                    m16053lCixm(((long) this.f16067VOXoBRSAa) * 300);
                }
            }
            this.f16068EcrQTnpuWeUz.m15807OXoBRSAaYbL();
        } catch (Throwable th) {
            this.f16068EcrQTnpuWeUz.m15807OXoBRSAaYbL();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m16052EcrQTnpuWeUzy() {
        boolean zM16055zyhKqkFVOX = m16055zyhKqkFVOX();
        if (m16054puWeUzyhK()) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, "Rescheduling Workers.", new Throwable[0]);
            this.f16068EcrQTnpuWeUz.m15797DjtfZsNJMl();
            this.f16068EcrQTnpuWeUz.m15792DjtfZs().m16068oBRSAaY(false);
        } else if (m16057oBRSAaY()) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f16068EcrQTnpuWeUz.m15797DjtfZsNJMl();
        } else if (zM16055zyhKqkFVOX) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, "Found unfinished work, scheduling it.", new Throwable[0]);
            Schedulers.m15746EcrQTnpuWeUzy(this.f16068EcrQTnpuWeUz.m15794lCixm(), this.f16068EcrQTnpuWeUz.m15798RSAaYbLdHgwGP(), this.f16068EcrQTnpuWeUz.m15802zyhKq());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m16053lCixm(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m16054puWeUzyhK() {
        return this.f16068EcrQTnpuWeUz.m15792DjtfZs().m16065EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m16055zyhKqkFVOX() {
        boolean zM15882lCixm = SystemJobScheduler.m15882lCixm(this.f16069hKqkFVOX, this.f16068EcrQTnpuWeUz);
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f16068EcrQTnpuWeUz.m15798RSAaYbLdHgwGP();
        WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
        WorkProgressDao workProgressDaoMo15771jtfZsNJMlC = workDatabaseM15798RSAaYbLdHgwGP.mo15771jtfZsNJMlC();
        workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
        try {
            List<WorkSpec> listMo16000YbLdHgwGPDjtfZsN = workSpecDaoMo15767zyhKqkFVO.mo16000YbLdHgwGPDjtfZsN();
            boolean z = (listMo16000YbLdHgwGPDjtfZsN == null || listMo16000YbLdHgwGPDjtfZsN.isEmpty()) ? false : true;
            if (z) {
                for (WorkSpec workSpec : listMo16000YbLdHgwGPDjtfZsN) {
                    workSpecDaoMo15767zyhKqkFVO.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, workSpec.f15999zyhKqkFVOX);
                    workSpecDaoMo15767zyhKqkFVO.mo15985RSAaYb(workSpec.f15999zyhKqkFVOX, -1L);
                }
            }
            workProgressDaoMo15771jtfZsNJMlC.mo15973EcrQTnpuWeUzy();
            workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
            return z || zM15882lCixm;
        } catch (Throwable th) {
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m16056jtfZsNJMlC() {
        Configuration configurationM15794lCixm = this.f16068EcrQTnpuWeUz.m15794lCixm();
        if (TextUtils.isEmpty(configurationM15794lCixm.m15611ixm())) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zM16070EcrQTnpuWeUzy = ProcessUtils.m16070EcrQTnpuWeUzy(this.f16069hKqkFVOX, configurationM15794lCixm);
        Logger.m15676ixm().mo15682zyhKqkFVOX(f16065RSAaY, String.format("Is default app process = %s", Boolean.valueOf(zM16070EcrQTnpuWeUzy)), new Throwable[0]);
        return zM16070EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m16057oBRSAaY() {
        try {
            PendingIntent pendingIntentM16049RSAaYb = m16049RSAaYb(this.f16069hKqkFVOX, BuildCompat.m4526EcrQTnpuWeUzy() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentM16049RSAaYb != null) {
                    pendingIntentM16049RSAaYb.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f16069hKqkFVOX.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i = 0; i < historicalProcessExitReasons.size(); i++) {
                        if (AbstractC2575x94f3b467.m26053zyhKqkFVOX(historicalProcessExitReasons.get(i)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM16049RSAaYb == null) {
                m16051qkFVOXoBRSAaY(this.f16069hKqkFVOX);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e) {
            e = e;
            Logger.m15676ixm().mo15681puWeUzyhK(f16065RSAaY, "Ignoring exception", e);
            return true;
        } catch (SecurityException e2) {
            e = e2;
            Logger.m15676ixm().mo15681puWeUzyhK(f16065RSAaY, "Ignoring exception", e);
            return true;
        }
    }
}
