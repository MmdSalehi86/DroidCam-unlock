package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.U8;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J7\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"androidx/datastore/core/SingleProcessDataStore$readAndInit$api$1", "Landroidx/datastore/core/InitializerApi;", "Lkotlin/Function2;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "", "transform", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SingleProcessDataStore$readAndInit$api$1<T> implements InitializerApi<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ C0344Ve f5826EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ SingleProcessDataStore f5827RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ C0365Ye f5828ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ U8 f5829zyhKqkFVOX;

    public SingleProcessDataStore$readAndInit$api$1(U8 u8, C0344Ve c0344Ve, C0365Ye c0365Ye, SingleProcessDataStore singleProcessDataStore) {
        this.f5829zyhKqkFVOX = u8;
        this.f5826EcrQTnpuWeUzy = c0344Ve;
        this.f5828ixm = c0365Ye;
        this.f5827RSAaYb = singleProcessDataStore;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.p001datastore.core.InitializerApi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo5848zyhKqkFVOX(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$readAndInit$api$1$updateData$1 singleProcessDataStore$readAndInit$api$1$updateData$1;
        U8 u8;
        SingleProcessDataStore singleProcessDataStore;
        C0344Ve c0344Ve;
        C0365Ye c0365Ye;
        U8 u9;
        U8 u10;
        SingleProcessDataStore singleProcessDataStore2;
        Object obj;
        C0365Ye c0365Ye2;
        if (viecrqtn instanceof SingleProcessDataStore$readAndInit$api$1$updateData$1) {
            singleProcessDataStore$readAndInit$api$1$updateData$1 = (SingleProcessDataStore$readAndInit$api$1$updateData$1) viecrqtn;
            int i = singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, viecrqtn);
        }
        Object obj2 = singleProcessDataStore$readAndInit$api$1$updateData$1.f5836jtfZsNJMlC;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                u8 = this.f5829zyhKqkFVOX;
                C0344Ve c0344Ve2 = this.f5826EcrQTnpuWeUzy;
                C0365Ye c0365Ye3 = this.f5828ixm;
                singleProcessDataStore = this.f5827RSAaYb;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX = interfaceC1999vIEcrQ;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz = u8;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa = c0344Ve2;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5832RSAaY = c0365Ye3;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5835LdHgwGPDjtfZsNJM = singleProcessDataStore;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm = 1;
                if (u8.mo18936EcrQTnpuWeUzy(null, singleProcessDataStore$readAndInit$api$1$updateData$1) != objM18390jtfZsNJMlC) {
                    c0344Ve = c0344Ve2;
                    c0365Ye = c0365Ye3;
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa;
                    c0365Ye2 = (C0365Ye) singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz;
                    u9 = (U8) singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX;
                    try {
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                        c0365Ye2.f18220hKqkFVOX = obj;
                        c0365Ye = c0365Ye2;
                        Object obj3 = c0365Ye.f18220hKqkFVOX;
                        u9.mo18937zyhKqkFVOX(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        u9.mo18937zyhKqkFVOX(null);
                        throw th;
                    }
                }
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa;
                c0365Ye = (C0365Ye) singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz;
                u10 = (U8) singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                    if (!N.m18265EcrQTnpuWeUzy(obj2, c0365Ye.f18220hKqkFVOX)) {
                        singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX = u10;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz = c0365Ye;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa = obj2;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm = 3;
                        if (singleProcessDataStore2.m5879EcrQTnpuWeUz(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) != objM18390jtfZsNJMlC) {
                            obj = obj2;
                            c0365Ye2 = c0365Ye;
                            u9 = u10;
                            c0365Ye2.f18220hKqkFVOX = obj;
                            c0365Ye = c0365Ye2;
                        }
                        return objM18390jtfZsNJMlC;
                    }
                    u9 = u10;
                    Object obj4 = c0365Ye.f18220hKqkFVOX;
                    u9.mo18937zyhKqkFVOX(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    u9 = u10;
                    u9.mo18937zyhKqkFVOX(null);
                    throw th;
                }
            }
            SingleProcessDataStore singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.f5835LdHgwGPDjtfZsNJM;
            c0365Ye = (C0365Ye) singleProcessDataStore$readAndInit$api$1$updateData$1.f5832RSAaY;
            c0344Ve = (C0344Ve) singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa;
            U8 u11 = (U8) singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz;
            InterfaceC1999vIEcrQ interfaceC1999vIEcrQ2 = (InterfaceC1999vIEcrQ) singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            singleProcessDataStore = singleProcessDataStore3;
            interfaceC1999vIEcrQ = interfaceC1999vIEcrQ2;
            u8 = u11;
            if (c0344Ve.f18051hKqkFVOX) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = c0365Ye.f18220hKqkFVOX;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX = u8;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz = c0365Ye;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa = singleProcessDataStore;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5832RSAaY = null;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5835LdHgwGPDjtfZsNJM = null;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm = 2;
            Object objInvoke = interfaceC1999vIEcrQ.invoke(obj5, singleProcessDataStore$readAndInit$api$1$updateData$1);
            if (objInvoke != objM18390jtfZsNJMlC) {
                u10 = u8;
                obj2 = objInvoke;
                singleProcessDataStore2 = singleProcessDataStore;
                if (!N.m18265EcrQTnpuWeUzy(obj2, c0365Ye.f18220hKqkFVOX)) {
                    singleProcessDataStore$readAndInit$api$1$updateData$1.f5837hKqkFVOX = u10;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.f5834EcrQTnpuWeUz = c0365Ye;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.f5831VOXoBRSAa = obj2;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.f5830lCixm = 3;
                    if (singleProcessDataStore2.m5879EcrQTnpuWeUz(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) != objM18390jtfZsNJMlC) {
                        obj = obj2;
                        c0365Ye2 = c0365Ye;
                        u9 = u10;
                        c0365Ye2.f18220hKqkFVOX = obj;
                        c0365Ye = c0365Ye2;
                    }
                } else {
                    u9 = u10;
                }
                Object obj6 = c0365Ye.f18220hKqkFVOX;
                u9.mo18937zyhKqkFVOX(null);
                return obj6;
            }
            return objM18390jtfZsNJMlC;
        } catch (Throwable th3) {
            th = th3;
            u9 = u8;
            u9.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }
}
