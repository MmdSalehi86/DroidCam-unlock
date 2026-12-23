package com.dev47apps.obsdroidcam;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OXoBRSAaYbL extends K implements InterfaceFutureC0647g3 {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean f23216RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Object f23217zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final C1319v2 f23218LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f23219jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile YbLdHgwGPDjtfZsN f23220VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile oBRSAaY f23221EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Object f23222hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static abstract class EcrQTnpuWeUzy {
        public EcrQTnpuWeUzy() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract boolean mo25655EcrQTnpuWeUzy(OXoBRSAaYbL oXoBRSAaYbL, Object obj, Object obj2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract oBRSAaY mo25656RSAaYb(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract boolean mo25657ixm(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean mo25658zyhKqkFVOX(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay, oBRSAaY obrsaay2);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public abstract void mo25659jtfZsNJMlC(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public abstract void mo25660qkFVOXoBRSAaY(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, Thread thread);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public abstract YbLdHgwGPDjtfZsN mo25661oBRSAaY(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static final class RSAaYb {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final RSAaYb f23223EcrQTnpuWeUzy = new RSAaYb(new zyhKqkFVOX("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Throwable f23224zyhKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends Throwable {
            public zyhKqkFVOX(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public RSAaYb(Throwable th) {
            this.f23224zyhKqkFVOX = (Throwable) AbstractC0342Vc.m19211fZsNJMl(th);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: invalid class name */
    public static final class fZsNJMl extends EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final long f23225EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final long f23226RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final long f23227ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final Unsafe f23228zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final long f23229jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final long f23230oBRSAaY;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements PrivilegedExceptionAction {
            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new zyhKqkFVOX());
            }
            try {
                f23227ixm = unsafe.objectFieldOffset(OXoBRSAaYbL.class.getDeclaredField("ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"));
                f23225EcrQTnpuWeUzy = unsafe.objectFieldOffset(OXoBRSAaYbL.class.getDeclaredField("ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"));
                f23226RSAaYb = unsafe.objectFieldOffset(OXoBRSAaYbL.class.getDeclaredField("㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
                f23230oBRSAaY = unsafe.objectFieldOffset(YbLdHgwGPDjtfZsN.class.getDeclaredField("㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"));
                f23229jtfZsNJMlC = unsafe.objectFieldOffset(YbLdHgwGPDjtfZsN.class.getDeclaredField("ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"));
                f23228zyhKqkFVOX = unsafe;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        }

        public fZsNJMl() {
            super();
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo25655EcrQTnpuWeUzy(OXoBRSAaYbL oXoBRSAaYbL, Object obj, Object obj2) {
            return BG.m17000zyhKqkFVOX(f23228zyhKqkFVOX, oXoBRSAaYbL, f23226RSAaYb, obj, obj2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public oBRSAaY mo25656RSAaYb(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay) {
            oBRSAaY obrsaay2;
            do {
                obrsaay2 = oXoBRSAaYbL.f23221EcrQTnpuWeUz;
                if (obrsaay == obrsaay2) {
                    break;
                }
            } while (!mo25658zyhKqkFVOX(oXoBRSAaYbL, obrsaay2, obrsaay));
            return obrsaay2;
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo25657ixm(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            return BG.m17000zyhKqkFVOX(f23228zyhKqkFVOX, oXoBRSAaYbL, f23227ixm, ybLdHgwGPDjtfZsN, ybLdHgwGPDjtfZsN2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo25658zyhKqkFVOX(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay, oBRSAaY obrsaay2) {
            return BG.m17000zyhKqkFVOX(f23228zyhKqkFVOX, oXoBRSAaYbL, f23225EcrQTnpuWeUzy, obrsaay, obrsaay2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo25659jtfZsNJMlC(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            f23228zyhKqkFVOX.putObject(ybLdHgwGPDjtfZsN, f23229jtfZsNJMlC, ybLdHgwGPDjtfZsN2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo25660qkFVOXoBRSAaY(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, Thread thread) {
            f23228zyhKqkFVOX.putObject(ybLdHgwGPDjtfZsN, f23230oBRSAaY, thread);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public YbLdHgwGPDjtfZsN mo25661oBRSAaY(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2;
            do {
                ybLdHgwGPDjtfZsN2 = oXoBRSAaYbL.f23220VOXoBRSAa;
                if (ybLdHgwGPDjtfZsN == ybLdHgwGPDjtfZsN2) {
                    break;
                }
            } while (!mo25657ixm(oXoBRSAaYbL, ybLdHgwGPDjtfZsN2, ybLdHgwGPDjtfZsN));
            return ybLdHgwGPDjtfZsN2;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: invalid class name */
    public static abstract class lCixm extends OXoBRSAaYbL implements puWeUzyhK {
        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
            super.mo2251qkFVOXoB(runnable, executor);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL, java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return super.get(j, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final ixm f23231RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final ixm f23232ixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Throwable f23233EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f23234zyhKqkFVOX;

        static {
            if (OXoBRSAaYbL.f23216RSAaY) {
                f23231RSAaYb = null;
                f23232ixm = null;
            } else {
                f23231RSAaYb = new ixm(false, null);
                f23232ixm = new ixm(true, null);
            }
        }

        public ixm(boolean z, Throwable th) {
            this.f23234zyhKqkFVOX = z;
            this.f23233EcrQTnpuWeUzy = th;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
    public interface puWeUzyhK extends InterfaceFutureC0647g3 {
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: invalid class name */
    public static final class YbLdHgwGPDjtfZsN {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final YbLdHgwGPDjtfZsN f23235ixm = new YbLdHgwGPDjtfZsN(false);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile YbLdHgwGPDjtfZsN f23236EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile Thread f23237zyhKqkFVOX;

        public YbLdHgwGPDjtfZsN(boolean z) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m25663EcrQTnpuWeUzy() {
            Thread thread = this.f23237zyhKqkFVOX;
            if (thread != null) {
                this.f23237zyhKqkFVOX = null;
                LockSupport.unpark(thread);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m25664zyhKqkFVOX(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            OXoBRSAaYbL.f23219jtfZsNJMlC.mo25659jtfZsNJMlC(this, ybLdHgwGPDjtfZsN);
        }

        public YbLdHgwGPDjtfZsN() {
            OXoBRSAaYbL.f23219jtfZsNJMlC.mo25660qkFVOXoBRSAaY(this, Thread.currentThread());
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public static final class jtfZsNJMlC extends EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f23238EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f23239RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f23240ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f23241zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AtomicReferenceFieldUpdater f23242oBRSAaY;

        public jtfZsNJMlC(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f23241zyhKqkFVOX = atomicReferenceFieldUpdater;
            this.f23238EcrQTnpuWeUzy = atomicReferenceFieldUpdater2;
            this.f23240ixm = atomicReferenceFieldUpdater3;
            this.f23239RSAaYb = atomicReferenceFieldUpdater4;
            this.f23242oBRSAaY = atomicReferenceFieldUpdater5;
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo25655EcrQTnpuWeUzy(OXoBRSAaYbL oXoBRSAaYbL, Object obj, Object obj2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f23242oBRSAaY, oXoBRSAaYbL, obj, obj2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public oBRSAaY mo25656RSAaYb(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay) {
            return (oBRSAaY) this.f23239RSAaYb.getAndSet(oXoBRSAaYbL, obrsaay);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo25657ixm(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f23240ixm, oXoBRSAaYbL, ybLdHgwGPDjtfZsN, ybLdHgwGPDjtfZsN2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo25658zyhKqkFVOX(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay, oBRSAaY obrsaay2) {
            return AbstractC1691zyhKq.m22949zyhKqkFVOX(this.f23239RSAaYb, oXoBRSAaYbL, obrsaay, obrsaay2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo25659jtfZsNJMlC(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            this.f23238EcrQTnpuWeUzy.lazySet(ybLdHgwGPDjtfZsN, ybLdHgwGPDjtfZsN2);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo25660qkFVOXoBRSAaY(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, Thread thread) {
            this.f23241zyhKqkFVOX.lazySet(ybLdHgwGPDjtfZsN, thread);
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public YbLdHgwGPDjtfZsN mo25661oBRSAaY(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            return (YbLdHgwGPDjtfZsN) this.f23240ixm.getAndSet(oXoBRSAaYbL, ybLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public static final class qkFVOXoBRSAaY extends EcrQTnpuWeUzy {
        public qkFVOXoBRSAaY() {
            super();
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo25655EcrQTnpuWeUzy(OXoBRSAaYbL oXoBRSAaYbL, Object obj, Object obj2) {
            synchronized (oXoBRSAaYbL) {
                try {
                    if (oXoBRSAaYbL.f23222hKqkFVOX != obj) {
                        return false;
                    }
                    oXoBRSAaYbL.f23222hKqkFVOX = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public oBRSAaY mo25656RSAaYb(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay) {
            oBRSAaY obrsaay2;
            synchronized (oXoBRSAaYbL) {
                try {
                    obrsaay2 = oXoBRSAaYbL.f23221EcrQTnpuWeUz;
                    if (obrsaay2 != obrsaay) {
                        oXoBRSAaYbL.f23221EcrQTnpuWeUz = obrsaay;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obrsaay2;
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo25657ixm(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            synchronized (oXoBRSAaYbL) {
                try {
                    if (oXoBRSAaYbL.f23220VOXoBRSAa != ybLdHgwGPDjtfZsN) {
                        return false;
                    }
                    oXoBRSAaYbL.f23220VOXoBRSAa = ybLdHgwGPDjtfZsN2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo25658zyhKqkFVOX(OXoBRSAaYbL oXoBRSAaYbL, oBRSAaY obrsaay, oBRSAaY obrsaay2) {
            synchronized (oXoBRSAaYbL) {
                try {
                    if (oXoBRSAaYbL.f23221EcrQTnpuWeUz != obrsaay) {
                        return false;
                    }
                    oXoBRSAaYbL.f23221EcrQTnpuWeUz = obrsaay2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo25659jtfZsNJMlC(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2) {
            ybLdHgwGPDjtfZsN.f23236EcrQTnpuWeUzy = ybLdHgwGPDjtfZsN2;
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo25660qkFVOXoBRSAaY(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN, Thread thread) {
            ybLdHgwGPDjtfZsN.f23237zyhKqkFVOX = thread;
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public YbLdHgwGPDjtfZsN mo25661oBRSAaY(OXoBRSAaYbL oXoBRSAaYbL, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2;
            synchronized (oXoBRSAaYbL) {
                try {
                    ybLdHgwGPDjtfZsN2 = oXoBRSAaYbL.f23220VOXoBRSAa;
                    if (ybLdHgwGPDjtfZsN2 != ybLdHgwGPDjtfZsN) {
                        oXoBRSAaYbL.f23220VOXoBRSAa = ybLdHgwGPDjtfZsN;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return ybLdHgwGPDjtfZsN2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z;
        Throwable th;
        EcrQTnpuWeUzy jtfzsnjmlc;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f23216RSAaY = z;
        f23218LdHgwGPDjtfZsNJM = new C1319v2(OXoBRSAaYbL.class);
        ?? r3 = 0;
        r3 = 0;
        try {
            jtfzsnjmlc = new fZsNJMl();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                jtfzsnjmlc = new jtfZsNJMlC(AtomicReferenceFieldUpdater.newUpdater(YbLdHgwGPDjtfZsN.class, Thread.class, "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"), AtomicReferenceFieldUpdater.newUpdater(YbLdHgwGPDjtfZsN.class, YbLdHgwGPDjtfZsN.class, "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"), AtomicReferenceFieldUpdater.newUpdater(OXoBRSAaYbL.class, YbLdHgwGPDjtfZsN.class, "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"), AtomicReferenceFieldUpdater.newUpdater(OXoBRSAaYbL.class, oBRSAaY.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"), AtomicReferenceFieldUpdater.newUpdater(OXoBRSAaYbL.class, Object.class, "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
            } catch (Error | Exception e2) {
                qkFVOXoBRSAaY qkfvoxobrsaay = new qkFVOXoBRSAaY();
                r3 = e2;
                jtfzsnjmlc = qkfvoxobrsaay;
            }
        }
        f23219jtfZsNJMlC = jtfzsnjmlc;
        if (r3 != 0) {
            C1319v2 c1319v2 = f23218LdHgwGPDjtfZsNJM;
            Logger loggerM21635zyhKqkFVOX = c1319v2.m21635zyhKqkFVOX();
            Level level = Level.SEVERE;
            loggerM21635zyhKqkFVOX.log(level, "UnsafeAtomicHelper is broken!", th);
            c1319v2.m21635zyhKqkFVOX().log(level, "SafeAtomicHelper is broken!", r3);
        }
        f23217zyhKqkFVO = new Object();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static Object m25635ixm(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static CancellationException m25638zyhKq(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m25641OXoBRSAaYbL(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f23218LdHgwGPDjtfZsNJM.m21635zyhKqkFVOX().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m25642zyhKqkFVOX(OXoBRSAaYbL oXoBRSAaYbL, boolean z) {
        oXoBRSAaYbL.m25649sNJMlCixm();
        if (z) {
            oXoBRSAaYbL.m25648lCixm();
        }
        oXoBRSAaYbL.mo21545YbLdHgwGPDjtfZsN();
        oBRSAaY obrsaayM25651RSAaYbLdHgwGP = oXoBRSAaYbL.m25651RSAaYbLdHgwGP(null);
        while (obrsaayM25651RSAaYbLdHgwGP != null) {
            oBRSAaY obrsaay = obrsaayM25651RSAaYbLdHgwGP.f23245ixm;
            Runnable runnable = obrsaayM25651RSAaYbLdHgwGP.f23246zyhKqkFVOX;
            Objects.requireNonNull(runnable);
            Executor executor = obrsaayM25651RSAaYbLdHgwGP.f23244EcrQTnpuWeUzy;
            Objects.requireNonNull(executor);
            m25641OXoBRSAaYbL(runnable, executor);
            obrsaayM25651RSAaYbLdHgwGP = obrsaay;
        }
    }

    public boolean cancel(boolean z) {
        ixm ixmVar;
        Object obj = this.f23222hKqkFVOX;
        if (obj == null) {
            if (f23216RSAaY) {
                ixmVar = new ixm(z, new CancellationException("Future.cancel() was called."));
            } else {
                ixmVar = z ? ixm.f23232ixm : ixm.f23231RSAaYb;
                Objects.requireNonNull(ixmVar);
            }
            if (f23219jtfZsNJMlC.mo25655EcrQTnpuWeUzy(this, obj, ixmVar)) {
                m25642zyhKqkFVOX(this, z);
                return true;
            }
        }
        return false;
    }

    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f23222hKqkFVOX;
        if (obj != null) {
            return m25650DjtfZsNJMl(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN = this.f23220VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN != YbLdHgwGPDjtfZsN.f23235ixm) {
                YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2 = new YbLdHgwGPDjtfZsN();
                while (true) {
                    ybLdHgwGPDjtfZsN2.m25664zyhKqkFVOX(ybLdHgwGPDjtfZsN);
                    if (f23219jtfZsNJMlC.mo25657ixm(this, ybLdHgwGPDjtfZsN, ybLdHgwGPDjtfZsN2)) {
                        do {
                            AbstractC0191Cb.m17174zyhKqkFVOX(this, nanos);
                            if (Thread.interrupted()) {
                                m25653AaYbLdHgwGPDjtfZ(ybLdHgwGPDjtfZsN2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f23222hKqkFVOX;
                            if (obj2 != null) {
                                return m25650DjtfZsNJMl(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m25653AaYbLdHgwGPDjtfZ(ybLdHgwGPDjtfZsN2);
                        break;
                    }
                    ybLdHgwGPDjtfZsN = this.f23220VOXoBRSAa;
                    if (ybLdHgwGPDjtfZsN == YbLdHgwGPDjtfZsN.f23235ixm) {
                    }
                }
            }
            Object obj3 = this.f23222hKqkFVOX;
            Objects.requireNonNull(obj3);
            return m25650DjtfZsNJMl(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f23222hKqkFVOX;
            if (obj4 != null) {
                return m25650DjtfZsNJMl(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public boolean isCancelled() {
        return this.f23222hKqkFVOX instanceof ixm;
    }

    public boolean isDone() {
        return this.f23222hKqkFVOX != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m25646lCixm(sb);
        } else {
            m25645fZsNJMl(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m25644DjtfZs(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m25645fZsNJMl(StringBuilder sb) {
        String strM17135zyhKqkFVOX;
        int length = sb.length();
        sb.append("PENDING");
        try {
            strM17135zyhKqkFVOX = Bk.m17135zyhKqkFVOX(mo16993xm());
        } catch (Exception | StackOverflowError e) {
            strM17135zyhKqkFVOX = "Exception thrown from implementation: " + e.getClass();
        }
        if (strM17135zyhKqkFVOX != null) {
            sb.append(", info=[");
            sb.append(strM17135zyhKqkFVOX);
            sb.append("]");
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            m25646lCixm(sb);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m25646lCixm(StringBuilder sb) {
        try {
            Object objM25635ixm = m25635ixm(this);
            sb.append("SUCCESS, result=[");
            m25644DjtfZs(sb, objM25635ixm);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m25647VOXoBRSAa() {
        Object obj = this.f23222hKqkFVOX;
        return (obj instanceof ixm) && ((ixm) obj).f23234zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m25648lCixm() {
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m25649sNJMlCixm() {
        for (YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsNMo25661oBRSAaY = f23219jtfZsNJMlC.mo25661oBRSAaY(this, YbLdHgwGPDjtfZsN.f23235ixm); ybLdHgwGPDjtfZsNMo25661oBRSAaY != null; ybLdHgwGPDjtfZsNMo25661oBRSAaY = ybLdHgwGPDjtfZsNMo25661oBRSAaY.f23236EcrQTnpuWeUzy) {
            ybLdHgwGPDjtfZsNMo25661oBRSAaY.m25663EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Object m25650DjtfZsNJMl(Object obj) throws ExecutionException {
        if (obj instanceof ixm) {
            throw m25638zyhKq("Task was cancelled.", ((ixm) obj).f23233EcrQTnpuWeUzy);
        }
        if (obj instanceof RSAaYb) {
            throw new ExecutionException(((RSAaYb) obj).f23224zyhKqkFVOX);
        }
        return obj == f23217zyhKqkFVO ? AbstractC0206Ea.m17319EcrQTnpuWeUzy() : obj;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final oBRSAaY m25651RSAaYbLdHgwGP(oBRSAaY obrsaay) {
        oBRSAaY obrsaay2 = obrsaay;
        oBRSAaY obrsaayMo25656RSAaYb = f23219jtfZsNJMlC.mo25656RSAaYb(this, oBRSAaY.f23243RSAaYb);
        while (obrsaayMo25656RSAaYb != null) {
            oBRSAaY obrsaay3 = obrsaayMo25656RSAaYb.f23245ixm;
            obrsaayMo25656RSAaYb.f23245ixm = obrsaay2;
            obrsaay2 = obrsaayMo25656RSAaYb;
            obrsaayMo25656RSAaYb = obrsaay3;
        }
        return obrsaay2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        oBRSAaY obrsaay;
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(runnable, "Runnable was null.");
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(executor, "Executor was null.");
        if (!isDone() && (obrsaay = this.f23221EcrQTnpuWeUz) != oBRSAaY.f23243RSAaYb) {
            oBRSAaY obrsaay2 = new oBRSAaY(runnable, executor);
            do {
                obrsaay2.f23245ixm = obrsaay;
                if (f23219jtfZsNJMlC.mo25658zyhKqkFVOX(this, obrsaay, obrsaay2)) {
                    return;
                } else {
                    obrsaay = this.f23221EcrQTnpuWeUz;
                }
            } while (obrsaay != oBRSAaY.f23243RSAaYb);
        }
        m25641OXoBRSAaYbL(runnable, executor);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m25652EcrQTnpuWeUz(Throwable th) {
        if (!f23219jtfZsNJMlC.mo25655EcrQTnpuWeUzy(this, null, new RSAaYb((Throwable) AbstractC0342Vc.m19211fZsNJMl(th)))) {
            return false;
        }
        m25642zyhKqkFVOX(this, false);
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.K
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Throwable mo17853zyhKqkFVOX() {
        if (!(this instanceof puWeUzyhK)) {
            return null;
        }
        Object obj = this.f23222hKqkFVOX;
        if (obj instanceof RSAaYb) {
            return ((RSAaYb) obj).f23224zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo21545YbLdHgwGPDjtfZsN() {
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m25653AaYbLdHgwGPDjtfZ(YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
        ybLdHgwGPDjtfZsN.f23237zyhKqkFVOX = null;
        while (true) {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2 = this.f23220VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN2 == YbLdHgwGPDjtfZsN.f23235ixm) {
                return;
            }
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN3 = null;
            while (ybLdHgwGPDjtfZsN2 != null) {
                YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN4 = ybLdHgwGPDjtfZsN2.f23236EcrQTnpuWeUzy;
                if (ybLdHgwGPDjtfZsN2.f23237zyhKqkFVOX != null) {
                    ybLdHgwGPDjtfZsN3 = ybLdHgwGPDjtfZsN2;
                } else if (ybLdHgwGPDjtfZsN3 != null) {
                    ybLdHgwGPDjtfZsN3.f23236EcrQTnpuWeUzy = ybLdHgwGPDjtfZsN4;
                    if (ybLdHgwGPDjtfZsN3.f23237zyhKqkFVOX == null) {
                    }
                } else if (!f23219jtfZsNJMlC.mo25657ixm(this, ybLdHgwGPDjtfZsN2, ybLdHgwGPDjtfZsN4)) {
                }
                ybLdHgwGPDjtfZsN2 = ybLdHgwGPDjtfZsN4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public String mo16993xm() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m25654hKqkFVOX(Object obj) {
        if (obj == null) {
            obj = f23217zyhKqkFVO;
        }
        if (!f23219jtfZsNJMlC.mo25655EcrQTnpuWeUzy(this, null, obj)) {
            return false;
        }
        m25642zyhKqkFVOX(this, false);
        return true;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static final class oBRSAaY {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final oBRSAaY f23243RSAaYb = new oBRSAaY();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f23244EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public oBRSAaY f23245ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Runnable f23246zyhKqkFVOX;

        public oBRSAaY(Runnable runnable, Executor executor) {
            this.f23246zyhKqkFVOX = runnable;
            this.f23244EcrQTnpuWeUzy = executor;
        }

        public oBRSAaY() {
            this.f23246zyhKqkFVOX = null;
            this.f23244EcrQTnpuWeUzy = null;
        }
    }

    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f23222hKqkFVOX;
            if (obj2 != null) {
                return m25650DjtfZsNJMl(obj2);
            }
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN = this.f23220VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN != YbLdHgwGPDjtfZsN.f23235ixm) {
                YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN2 = new YbLdHgwGPDjtfZsN();
                do {
                    ybLdHgwGPDjtfZsN2.m25664zyhKqkFVOX(ybLdHgwGPDjtfZsN);
                    if (f23219jtfZsNJMlC.mo25657ixm(this, ybLdHgwGPDjtfZsN, ybLdHgwGPDjtfZsN2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f23222hKqkFVOX;
                            } else {
                                m25653AaYbLdHgwGPDjtfZ(ybLdHgwGPDjtfZsN2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return m25650DjtfZsNJMl(obj);
                    }
                    ybLdHgwGPDjtfZsN = this.f23220VOXoBRSAa;
                } while (ybLdHgwGPDjtfZsN != YbLdHgwGPDjtfZsN.f23235ixm);
            }
            Object obj3 = this.f23222hKqkFVOX;
            Objects.requireNonNull(obj3);
            return m25650DjtfZsNJMl(obj3);
        }
        throw new InterruptedException();
    }
}
