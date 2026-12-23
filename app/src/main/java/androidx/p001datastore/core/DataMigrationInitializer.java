package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0005*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/datastore/core/DataMigrationInitializer;", "T", "", "<init>", "()V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Companion", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataMigrationInitializer<T> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ;\u0010\u000f\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Landroidx/datastore/core/DataMigrationInitializer$Companion;", "", "<init>", "()V", "T", "", "Landroidx/datastore/core/DataMigration;", "migrations", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "Lcom/dev47apps/obsdroidcam/Ho;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Ljava/util/List;)Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;", "api", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Ljava/util/List;Landroidx/datastore/core/InitializerApi;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final InterfaceC1999vIEcrQ m5839EcrQTnpuWeUzy(List migrations) {
            N.m18278jtfZsNJMlC(migrations, "migrations");
            return new DataMigrationInitializer$Companion$getInitializer$1(migrations, null);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x006f  */
        /* JADX WARN: Code duplicated, block: B:37:0x009a  */
        /* JADX WARN: Code duplicated, block: B:39:0x009d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Object m5840ixm(List list, InitializerApi initializerApi, vIEcrQTn viecrqtn) throws Throwable {
            DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
            List list2;
            C0365Ye c0365Ye;
            Iterator<T> it;
            Throwable th;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs;
            if (viecrqtn instanceof DataMigrationInitializer$Companion$runMigrations$1) {
                dataMigrationInitializer$Companion$runMigrations$1 = (DataMigrationInitializer$Companion$runMigrations$1) viecrqtn;
                int i = dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM;
                if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                    dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                } else {
                    dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(this, viecrqtn);
                }
            } else {
                dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(this, viecrqtn);
            }
            Object obj = dataMigrationInitializer$Companion$runMigrations$1.f5748VOXoBRSAa;
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i2 = dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM;
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                ArrayList arrayList = new ArrayList();
                InterfaceC1999vIEcrQ dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(list, arrayList, null);
                dataMigrationInitializer$Companion$runMigrations$1.f5752hKqkFVOX = arrayList;
                dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM = 1;
                if (initializerApi.mo5848zyhKqkFVOX(dataMigrationInitializer$Companion$runMigrations$2, dataMigrationInitializer$Companion$runMigrations$1) != objM18390jtfZsNJMlC) {
                    list2 = arrayList;
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 == 1) {
                list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.f5752hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) dataMigrationInitializer$Companion$runMigrations$1.f5750EcrQTnpuWeUz;
                c0365Ye = (C0365Ye) dataMigrationInitializer$Companion$runMigrations$1.f5752hKqkFVOX;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } catch (Throwable th2) {
                    Object obj2 = c0365Ye.f18220hKqkFVOX;
                    if (obj2 == null) {
                        c0365Ye.f18220hKqkFVOX = th2;
                    } else {
                        N.m18273ixm(obj2);
                        AbstractC2015x88314b18.m24459zyhKqkFVOX((Throwable) c0365Ye.f18220hKqkFVOX, th2);
                    }
                }
            }
            while (it.hasNext()) {
                interfaceC1907DjtfZs = (InterfaceC1907DjtfZs) it.next();
                dataMigrationInitializer$Companion$runMigrations$1.f5752hKqkFVOX = c0365Ye;
                dataMigrationInitializer$Companion$runMigrations$1.f5750EcrQTnpuWeUz = it;
                dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM = 2;
                if (interfaceC1907DjtfZs.invoke(dataMigrationInitializer$Companion$runMigrations$1) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            th = (Throwable) c0365Ye.f18220hKqkFVOX;
            if (th == null) {
                return Ho.f16996zyhKqkFVOX;
            }
            throw th;
            c0365Ye = new C0365Ye();
            it = list2.iterator();
            while (it.hasNext()) {
                interfaceC1907DjtfZs = (InterfaceC1907DjtfZs) it.next();
                dataMigrationInitializer$Companion$runMigrations$1.f5752hKqkFVOX = c0365Ye;
                dataMigrationInitializer$Companion$runMigrations$1.f5750EcrQTnpuWeUz = it;
                dataMigrationInitializer$Companion$runMigrations$1.f5751LdHgwGPDjtfZsNJM = 2;
                if (interfaceC1907DjtfZs.invoke(dataMigrationInitializer$Companion$runMigrations$1) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            th = (Throwable) c0365Ye.f18220hKqkFVOX;
            if (th == null) {
                return Ho.f16996zyhKqkFVOX;
            }
            throw th;
        }

        private Companion() {
        }
    }
}
