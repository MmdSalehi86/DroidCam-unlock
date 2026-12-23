package androidx.work.impl.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTag;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EnqueueRunnable implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String f16062VOXoBRSAa = Logger.m15677jtfZsNJMlC("EnqueueRunnable");

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final OperationImpl f16063EcrQTnpuWeUz = new OperationImpl();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WorkContinuationImpl f16064hKqkFVOX;

    public EnqueueRunnable(WorkContinuationImpl workContinuationImpl) {
        this.f16064hKqkFVOX = workContinuationImpl;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m16042EcrQTnpuWeUzy(WorkContinuationImpl workContinuationImpl) {
        boolean zM16043ixm = m16043ixm(workContinuationImpl.m15758qkFVOXoBRSAaY(), workContinuationImpl.m15757jtfZsNJMlC(), (String[]) WorkContinuationImpl.m15748DjtfZs(workContinuationImpl).toArray(new String[0]), workContinuationImpl.m15751RSAaYb(), workContinuationImpl.m15750EcrQTnpuWeUzy());
        workContinuationImpl.m15756YbLdHgwGPDjtfZsN();
        return zM16043ixm;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0134 A[PHI: r0 r8 r11 r12 r13
  0x0134: PHI (r0v1 java.lang.String[]) = 
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v13 java.lang.String[])
  (r0v13 java.lang.String[])
 binds: [B:28:0x0062, B:29:0x0064, B:31:0x0072, B:80:0x0133, B:79:0x0131] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0062, B:29:0x0064, B:31:0x0072, B:80:0x0133, B:79:0x0131] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0062, B:29:0x0064, B:31:0x0072, B:80:0x0133, B:79:0x0131] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0062, B:29:0x0064, B:31:0x0072, B:80:0x0133, B:79:0x0131] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0062, B:29:0x0064, B:31:0x0072, B:80:0x0133, B:79:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m16043ixm(WorkManagerImpl workManagerImpl, List list, String[] strArr, String str, ExistingWorkPolicy existingWorkPolicy) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
        boolean z4 = true;
        boolean z5 = strArr2 != null && strArr2.length > 0;
        if (z5) {
            z = true;
            z2 = false;
            z3 = false;
            for (String str2 : strArr2) {
                WorkSpec workSpecMo16007zyhKqkFVOX = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16007zyhKqkFVOX(str2);
                if (workSpecMo16007zyhKqkFVOX == null) {
                    Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f16062VOXoBRSAa, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                WorkInfo.State state = workSpecMo16007zyhKqkFVOX.f15989EcrQTnpuWeUzy;
                z &= state == WorkInfo.State.SUCCEEDED;
                if (state == WorkInfo.State.FAILED) {
                    z3 = true;
                } else if (state == WorkInfo.State.CANCELLED) {
                    z2 = true;
                }
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z5) {
            z4 = false;
        } else {
            List<WorkSpec.IdAndState> listMo16008oBRSAaY = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16008oBRSAaY(str);
            if (listMo16008oBRSAaY.isEmpty()) {
                z4 = false;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                DependencyDao dependencyDaoMo15770xm = workDatabaseM15798RSAaYbLdHgwGP.mo15770xm();
                List arrayList = new ArrayList();
                for (WorkSpec.IdAndState idAndState : listMo16008oBRSAaY) {
                    if (!dependencyDaoMo15770xm.mo15949RSAaYb(idAndState.f16008zyhKqkFVOX)) {
                        WorkInfo.State state2 = idAndState.f16007EcrQTnpuWeUzy;
                        boolean z6 = (state2 == WorkInfo.State.SUCCEEDED) & z;
                        if (state2 == WorkInfo.State.FAILED) {
                            z3 = true;
                        } else if (state2 == WorkInfo.State.CANCELLED) {
                            z2 = true;
                        }
                        arrayList.add(idAndState.f16008zyhKqkFVOX);
                        z = z6;
                    }
                }
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z2 || z3)) {
                    WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
                    Iterator it = workSpecDaoMo15767zyhKqkFVO.mo16008oBRSAaY(str).iterator();
                    while (it.hasNext()) {
                        workSpecDaoMo15767zyhKqkFVO.mo15999zyhKqkFVOX(((WorkSpec.IdAndState) it.next()).f16008zyhKqkFVOX);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z2 = false;
                    z3 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z5 = strArr2.length > 0;
                z4 = false;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    Iterator it2 = listMo16008oBRSAaY.iterator();
                    while (it2.hasNext()) {
                        WorkInfo.State state3 = ((WorkSpec.IdAndState) it2.next()).f16007EcrQTnpuWeUzy;
                        if (state3 == WorkInfo.State.ENQUEUED || state3 == WorkInfo.State.RUNNING) {
                            return false;
                        }
                    }
                }
                CancelWorkRunnable.m16036ixm(str, workManagerImpl, false).run();
                WorkSpecDao workSpecDaoMo15767zyhKqkFVO2 = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
                Iterator it3 = listMo16008oBRSAaY.iterator();
                while (it3.hasNext()) {
                    workSpecDaoMo15767zyhKqkFVO2.mo15999zyhKqkFVOX(((WorkSpec.IdAndState) it3.next()).f16008zyhKqkFVOX);
                }
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            WorkRequest workRequest = (WorkRequest) it4.next();
            WorkSpec workSpecM15707ixm = workRequest.m15707ixm();
            if (!z5 || z) {
                if (workSpecM15707ixm.m15978RSAaYb()) {
                    workSpecM15707ixm.f16001zyhKq = 0L;
                } else {
                    workSpecM15707ixm.f16001zyhKq = jCurrentTimeMillis;
                }
            } else if (z3) {
                workSpecM15707ixm.f15989EcrQTnpuWeUzy = WorkInfo.State.FAILED;
            } else if (z2) {
                workSpecM15707ixm.f15989EcrQTnpuWeUzy = WorkInfo.State.CANCELLED;
            } else {
                workSpecM15707ixm.f15989EcrQTnpuWeUzy = WorkInfo.State.BLOCKED;
            }
            if (Build.VERSION.SDK_INT <= 25) {
                m16044qkFVOXoBRSAaY(workSpecM15707ixm);
            }
            if (workSpecM15707ixm.f15989EcrQTnpuWeUzy == WorkInfo.State.ENQUEUED) {
                z4 = true;
            }
            workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo15998puWeUzyhK(workSpecM15707ixm);
            if (z5) {
                int length = strArr2.length;
                int i = 0;
                while (i < length) {
                    workDatabaseM15798RSAaYbLdHgwGP.mo15770xm().mo15951zyhKqkFVOX(new Dependency(workRequest.m15708zyhKqkFVOX(), strArr2[i]));
                    i++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            Iterator it6 = workRequest.m15706EcrQTnpuWeUzy().iterator();
            while (it6.hasNext()) {
                workDatabaseM15798RSAaYbLdHgwGP.mo15764lCixm().mo16022zyhKqkFVOX(new WorkTag((String) it6.next(), workRequest.m15708zyhKqkFVOX()));
            }
            if (!zIsEmpty) {
                workDatabaseM15798RSAaYbLdHgwGP.mo15769LdHgwGPDjtfZsNJM().mo15971zyhKqkFVOX(new WorkName(str, workRequest.m15708zyhKqkFVOX()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z4;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m16044qkFVOXoBRSAaY(WorkSpec workSpec) {
        Constraints constraints = workSpec.f15992fZsNJMl;
        String str = workSpec.f15997ixm;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (constraints.m15633jtfZsNJMlC() || constraints.m15625lCixm()) {
            Data.Builder builder = new Data.Builder();
            builder.m15657ixm(workSpec.f16006oBRSAaY).m15659oBRSAaY("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            workSpec.f15997ixm = ConstraintTrackingWorker.class.getName();
            workSpec.f16006oBRSAaY = builder.m15658zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m16045oBRSAaY(WorkContinuationImpl workContinuationImpl) {
        List<WorkContinuationImpl> listM15759oBRSAaY = workContinuationImpl.m15759oBRSAaY();
        boolean z = false;
        if (listM15759oBRSAaY != null) {
            boolean zM16045oBRSAaY = false;
            for (WorkContinuationImpl workContinuationImpl2 : listM15759oBRSAaY) {
                if (workContinuationImpl2.m15752fZsNJMl()) {
                    Logger.m15676ixm().mo15681puWeUzyhK(f16062VOXoBRSAa, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", workContinuationImpl2.m15753ixm())), new Throwable[0]);
                } else {
                    zM16045oBRSAaY |= m16045oBRSAaY(workContinuationImpl2);
                }
            }
            z = zM16045oBRSAaY;
        }
        return m16042EcrQTnpuWeUzy(workContinuationImpl) | z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f16064hKqkFVOX.m15754puWeUzyhK()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f16064hKqkFVOX));
            }
            if (m16047zyhKqkFVOX()) {
                PackageManagerHelper.m16063zyhKqkFVOX(this.f16064hKqkFVOX.m15758qkFVOXoBRSAaY().m15801puWeUzyhK(), RescheduleReceiver.class, true);
                m16048jtfZsNJMlC();
            }
            this.f16063EcrQTnpuWeUz.m15728zyhKqkFVOX(Operation.f15656zyhKqkFVOX);
        } catch (Throwable th) {
            this.f16063EcrQTnpuWeUz.m15728zyhKqkFVOX(new Operation.State.FAILURE(th));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Operation m16046RSAaYb() {
        return this.f16063EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m16047zyhKqkFVOX() {
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f16064hKqkFVOX.m15758qkFVOXoBRSAaY().m15798RSAaYbLdHgwGP();
        workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
        try {
            boolean zM16045oBRSAaY = m16045oBRSAaY(this.f16064hKqkFVOX);
            workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
            return zM16045oBRSAaY;
        } finally {
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m16048jtfZsNJMlC() {
        WorkManagerImpl workManagerImplM15758qkFVOXoBRSAaY = this.f16064hKqkFVOX.m15758qkFVOXoBRSAaY();
        Schedulers.m15746EcrQTnpuWeUzy(workManagerImplM15758qkFVOXoBRSAaY.m15794lCixm(), workManagerImplM15758qkFVOXoBRSAaY.m15798RSAaYbLdHgwGP(), workManagerImplM15758qkFVOXoBRSAaY.m15802zyhKq());
    }
}
