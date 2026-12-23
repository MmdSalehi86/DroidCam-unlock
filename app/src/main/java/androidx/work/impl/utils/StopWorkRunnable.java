package androidx.work.impl.utils;

import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpecDao;

/* JADX INFO: loaded from: classes.dex */
public class StopWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f16104RSAaY = Logger.m15677jtfZsNJMlC("StopWorkRunnable");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f16105VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f16106EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WorkManagerImpl f16107hKqkFVOX;

    public StopWorkRunnable(WorkManagerImpl workManagerImpl, String str, boolean z) {
        this.f16107hKqkFVOX = workManagerImpl;
        this.f16106EcrQTnpuWeUz = str;
        this.f16105VOXoBRSAa = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM15734RSAaYbLdHgwGP;
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f16107hKqkFVOX.m15798RSAaYbLdHgwGP();
        Processor processorM15799qkFVOXoB = this.f16107hKqkFVOX.m15799qkFVOXoB();
        WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
        workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
        try {
            boolean zM15737puWeUzyhK = processorM15799qkFVOXoB.m15737puWeUzyhK(this.f16106EcrQTnpuWeUz);
            if (this.f16105VOXoBRSAa) {
                zM15734RSAaYbLdHgwGP = this.f16107hKqkFVOX.m15799qkFVOXoB().m15740zyhKq(this.f16106EcrQTnpuWeUz);
            } else {
                if (!zM15737puWeUzyhK && workSpecDaoMo15767zyhKqkFVO.mo15987EcrQTnpuWeU(this.f16106EcrQTnpuWeUz) == WorkInfo.State.RUNNING) {
                    workSpecDaoMo15767zyhKqkFVO.mo15983EcrQTnpuWeUzy(WorkInfo.State.ENQUEUED, this.f16106EcrQTnpuWeUz);
                }
                zM15734RSAaYbLdHgwGP = this.f16107hKqkFVOX.m15799qkFVOXoB().m15734RSAaYbLdHgwGP(this.f16106EcrQTnpuWeUz);
            }
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16104RSAaY, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f16106EcrQTnpuWeUz, Boolean.valueOf(zM15734RSAaYbLdHgwGP)), new Throwable[0]);
            workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
        } finally {
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
        }
    }
}
