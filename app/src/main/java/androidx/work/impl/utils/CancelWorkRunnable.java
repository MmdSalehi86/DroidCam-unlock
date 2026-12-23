package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class CancelWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final OperationImpl f16053hKqkFVOX = new OperationImpl();

    /* JADX INFO: renamed from: androidx.work.impl.utils.CancelWorkRunnable$4, reason: invalid class name */
    class AnonymousClass4 extends CancelWorkRunnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ WorkManagerImpl f16061EcrQTnpuWeUz;

        @Override // androidx.work.impl.utils.CancelWorkRunnable
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo16037puWeUzyhK() {
            WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f16061EcrQTnpuWeUz.m15798RSAaYbLdHgwGP();
            workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
            try {
                Iterator it = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo15984DjtfZs().iterator();
                while (it.hasNext()) {
                    m16038zyhKqkFVOX(this.f16061EcrQTnpuWeUz, (String) it.next());
                }
                new PreferenceUtils(this.f16061EcrQTnpuWeUz.m15798RSAaYbLdHgwGP()).m16066RSAaYb(System.currentTimeMillis());
                workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
            } finally {
                workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static CancelWorkRunnable m16034EcrQTnpuWeUzy(final UUID uuid, final WorkManagerImpl workManagerImpl) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.1
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
            public void mo16037puWeUzyhK() {
                WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
                workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
                try {
                    m16038zyhKqkFVOX(workManagerImpl, uuid.toString());
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    m16040qkFVOXoBRSAaY(workManagerImpl);
                } catch (Throwable th) {
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static CancelWorkRunnable m16035RSAaYb(final String str, final WorkManagerImpl workManagerImpl) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.2
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
            public void mo16037puWeUzyhK() {
                WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
                workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
                try {
                    Iterator it = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo15995ixm(str).iterator();
                    while (it.hasNext()) {
                        m16038zyhKqkFVOX(workManagerImpl, (String) it.next());
                    }
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    m16040qkFVOXoBRSAaY(workManagerImpl);
                } catch (Throwable th) {
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static CancelWorkRunnable m16036ixm(final String str, final WorkManagerImpl workManagerImpl, final boolean z) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.3
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
            public void mo16037puWeUzyhK() {
                WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
                workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
                try {
                    Iterator it = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16001zyhKq(str).iterator();
                    while (it.hasNext()) {
                        m16038zyhKqkFVOX(workManagerImpl, (String) it.next());
                    }
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    if (z) {
                        m16040qkFVOXoBRSAaY(workManagerImpl);
                    }
                } catch (Throwable th) {
                    workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                    throw th;
                }
            }
        };
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo16037puWeUzyhK();
            this.f16053hKqkFVOX.m15728zyhKqkFVOX(Operation.f15656zyhKqkFVOX);
        } catch (Throwable th) {
            this.f16053hKqkFVOX.m15728zyhKqkFVOX(new Operation.State.FAILURE(th));
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract void mo16037puWeUzyhK();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m16038zyhKqkFVOX(WorkManagerImpl workManagerImpl, String str) {
        m16039jtfZsNJMlC(workManagerImpl.m15798RSAaYbLdHgwGP(), str);
        workManagerImpl.m15799qkFVOXoB().m15731DjtfZs(str);
        Iterator it = workManagerImpl.m15802zyhKq().iterator();
        while (it.hasNext()) {
            ((Scheduler) it.next()).mo15745oBRSAaY(str);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m16039jtfZsNJMlC(WorkDatabase workDatabase, String str) {
        WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabase.mo15767zyhKqkFVO();
        DependencyDao dependencyDaoMo15770xm = workDatabase.mo15770xm();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State stateMo15987EcrQTnpuWeU = workSpecDaoMo15767zyhKqkFVO.mo15987EcrQTnpuWeU(str2);
            if (stateMo15987EcrQTnpuWeU != WorkInfo.State.SUCCEEDED && stateMo15987EcrQTnpuWeU != WorkInfo.State.FAILED) {
                workSpecDaoMo15767zyhKqkFVO.mo15983EcrQTnpuWeUzy(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(dependencyDaoMo15770xm.mo15948EcrQTnpuWeUzy(str2));
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m16040qkFVOXoBRSAaY(WorkManagerImpl workManagerImpl) {
        Schedulers.m15746EcrQTnpuWeUzy(workManagerImpl.m15794lCixm(), workManagerImpl.m15798RSAaYbLdHgwGP(), workManagerImpl.m15802zyhKq());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Operation m16041oBRSAaY() {
        return this.f16053hKqkFVOX;
    }
}
