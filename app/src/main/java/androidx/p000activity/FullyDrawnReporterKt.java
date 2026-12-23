package androidx.p000activity;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0776j;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "Lcom/dev47apps/obsdroidcam/Ho;", "", "reporter", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroidx/activity/FullyDrawnReporter;Lcom/dev47apps/obsdroidcam/ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FullyDrawnReporterKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.dev47apps.obsdroidcam.Ho, java.lang.Object] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object m59zyhKqkFVOX(FullyDrawnReporter fullyDrawnReporter, InterfaceC1907DjtfZs interfaceC1907DjtfZs, vIEcrQTn viecrqtn) throws Throwable {
        FullyDrawnReporterKt$reportWhenComplete$1 fullyDrawnReporterKt$reportWhenComplete$1;
        FullyDrawnReporter fullyDrawnReporter2;
        if (viecrqtn instanceof FullyDrawnReporterKt$reportWhenComplete$1) {
            fullyDrawnReporterKt$reportWhenComplete$1 = (FullyDrawnReporterKt$reportWhenComplete$1) viecrqtn;
            int i = fullyDrawnReporterKt$reportWhenComplete$1.f56VOXoBRSAa;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                fullyDrawnReporterKt$reportWhenComplete$1.f56VOXoBRSAa = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                fullyDrawnReporterKt$reportWhenComplete$1 = new FullyDrawnReporterKt$reportWhenComplete$1(viecrqtn);
            }
        } else {
            fullyDrawnReporterKt$reportWhenComplete$1 = new FullyDrawnReporterKt$reportWhenComplete$1(viecrqtn);
        }
        Object obj = fullyDrawnReporterKt$reportWhenComplete$1.f57EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = fullyDrawnReporterKt$reportWhenComplete$1.f56VOXoBRSAa;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                fullyDrawnReporter.m54EcrQTnpuWeUzy();
                if (fullyDrawnReporter.m55RSAaYb()) {
                    return Ho.f16996zyhKqkFVOX;
                }
                fullyDrawnReporterKt$reportWhenComplete$1.f58hKqkFVOX = fullyDrawnReporter;
                fullyDrawnReporterKt$reportWhenComplete$1.f56VOXoBRSAa = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (interfaceC1907DjtfZs.invoke(fullyDrawnReporterKt$reportWhenComplete$1) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) fullyDrawnReporterKt$reportWhenComplete$1.f58hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            fullyDrawnReporter2.m57jtfZsNJMlC();
            AbstractC0776j.m20547zyhKqkFVOX(1);
            fullyDrawnReporter = Ho.f16996zyhKqkFVOX;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            fullyDrawnReporter.m57jtfZsNJMlC();
            AbstractC0776j.m20547zyhKqkFVOX(1);
            throw th;
        }
    }
}
