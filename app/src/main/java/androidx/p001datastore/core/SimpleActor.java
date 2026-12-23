package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2299Cixm;
import com.dev47apps.obsdroidcam.AbstractC2511kFVOXoBRSAa;
import com.dev47apps.obsdroidcam.C1823SAaYbLdH;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2373wGPDjtfZ;
import com.dev47apps.obsdroidcam.N;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R3\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Landroidx/datastore/core/SimpleActor;", "T", "", "Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "scope", "Lkotlin/Function1;", "", "Lcom/dev47apps/obsdroidcam/Ho;", "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "consumeMessage", "<init>", "(Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;Lcom/dev47apps/obsdroidcam/ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs;Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;)V", "msg", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "(Ljava/lang/Object;)V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;", "Lcom/dev47apps/obsdroidcam/㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ;", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "Lcom/dev47apps/obsdroidcam/㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ;", "messageQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "Ljava/util/concurrent/atomic/AtomicInteger;", "remainingMessages", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SimpleActor<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC1999vIEcrQ consumeMessage;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
    public final AtomicInteger remainingMessages;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC2373wGPDjtfZ messageQueue;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC2206gwGPDjtfZsNJM scope;

    /* JADX INFO: renamed from: androidx.datastore.core.SimpleActor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "ex", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    public static final class AnonymousClass1 extends AbstractC1004o2 implements InterfaceC1907DjtfZs {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1999vIEcrQ f5769VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ SimpleActor f5770EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1907DjtfZs f5771hKqkFVOX;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC1907DjtfZs interfaceC1907DjtfZs, SimpleActor simpleActor, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
            super(1);
            this.f5771hKqkFVOX = interfaceC1907DjtfZs;
            this.f5770EcrQTnpuWeUz = simpleActor;
            this.f5769VOXoBRSAa = interfaceC1999vIEcrQ;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m5858zyhKqkFVOX((Throwable) obj);
            return Ho.f16996zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m5858zyhKqkFVOX(Throwable th) {
            Ho ho;
            this.f5771hKqkFVOX.invoke(th);
            this.f5770EcrQTnpuWeUz.messageQueue.mo21368DjtfZs(th);
            do {
                Object objM25936RSAaYb = AbstractC2511kFVOXoBRSAa.m25936RSAaYb(this.f5770EcrQTnpuWeUz.messageQueue.mo19050jtfZsNJMlC());
                if (objM25936RSAaYb == null) {
                    ho = null;
                } else {
                    this.f5769VOXoBRSAa.invoke(objM25936RSAaYb, th);
                    ho = Ho.f16996zyhKqkFVOX;
                }
            } while (ho != null);
        }
    }

    public SimpleActor(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC1907DjtfZs interfaceC1907DjtfZs, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ2) {
        N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onComplete");
        N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "onUndeliveredElement");
        N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ2, "consumeMessage");
        this.scope = interfaceC2206gwGPDjtfZsNJM;
        this.consumeMessage = interfaceC1999vIEcrQ2;
        this.messageQueue = AbstractC2299Cixm.m25472EcrQTnpuWeUzy(Integer.MAX_VALUE, null, null, 6, null);
        this.remainingMessages = new AtomicInteger(0);
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq);
        if (interfaceC0912m0 == null) {
            return;
        }
        interfaceC0912m0.mo20341vIEcrQTnpuWeU(new AnonymousClass1(interfaceC1907DjtfZs, this, interfaceC1999vIEcrQ));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m5857oBRSAaY(Object msg) {
        Object objMo21371zyhKqkFVOX = this.messageQueue.mo21371zyhKqkFVOX(msg);
        if (objMo21371zyhKqkFVOX instanceof AbstractC2511kFVOXoBRSAa.zyhKqkFVOX) {
            Throwable thM25937ixm = AbstractC2511kFVOXoBRSAa.m25937ixm(objMo21371zyhKqkFVOX);
            if (thM25937ixm != null) {
                throw thM25937ixm;
            }
            throw new C1823SAaYbLdH("Channel was closed normally");
        }
        if (!AbstractC2511kFVOXoBRSAa.m25939jtfZsNJMlC(objMo21371zyhKqkFVOX)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.remainingMessages.getAndIncrement() == 0) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.scope, null, null, new SimpleActor$offer$2(this, null), 3, null);
        }
    }
}
