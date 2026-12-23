package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import java.util.BitSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1007o5 extends Drawable implements InterfaceC1163ri, TintAwareDrawable {

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final oBRSAaY[] f19650Cixm;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final C1028oi f19651SAaYbLdH = C1028oi.m21032zyhKqkFVOX().m21086zyhKqkFVOX(0, 0.0f).m21078qkFVOXoB();

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final Paint f19652zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final String f19653MlCixm = "o5";

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public float[] f19654vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Matrix f19655lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public float[] f19656;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final C0983ni f19657xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final Paint f19658OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public PorterDuffColorFilter f19659zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Path f19660EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final C1118qi.qkFVOXoBRSAaY[] f19661VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public C1028oi f19662LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final C1118qi.qkFVOXoBRSAaY[] f19663RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final RectF f19664XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f19665zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Region f19666eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Path f19667ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final RectF f19668x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Region f19669OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public PorterDuffColorFilter f19670YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public RSAaYb f19671Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final C1073pi f19672sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final RectF f19673Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ixm f19674EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public SpringAnimation[] f19675YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Paint f19676YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final BitSet f19677LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f19678ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final C1073pi.EcrQTnpuWeUzy f19679VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f19680Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f19681jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f19682Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public SpringForce f19683tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C1028oi.ixm f19684hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements C1073pi.EcrQTnpuWeUzy {
        public EcrQTnpuWeUzy() {
        }

        @Override // com.dev47apps.obsdroidcam.C1073pi.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo21000EcrQTnpuWeUzy(C1118qi c1118qi, Matrix matrix, int i) {
            C1007o5.this.f19677LdHgwGPDjtfZsNJM.set(i + 4, c1118qi.m21240oBRSAaY());
            C1007o5.this.f19663RSAaY[i] = c1118qi.m21236jtfZsNJMlC(matrix);
        }

        @Override // com.dev47apps.obsdroidcam.C1073pi.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo21001zyhKqkFVOX(C1118qi c1118qi, Matrix matrix, int i) {
            C1007o5.this.f19677LdHgwGPDjtfZsNJM.set(i, c1118qi.m21240oBRSAaY());
            C1007o5.this.f19661VOXoBRSAa[i] = c1118qi.m21236jtfZsNJMlC(matrix);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public interface RSAaYb {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo19697zyhKqkFVOX(float f);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements C1028oi.ixm {
        public zyhKqkFVOX() {
        }

        @Override // com.dev47apps.obsdroidcam.C1028oi.ixm
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public InterfaceC2307eUzyhKqk mo21002zyhKqkFVOX(InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
            return interfaceC2307eUzyhKqk instanceof C0667gf ? interfaceC2307eUzyhKqk : new C2583ZsNJMlCi(-C1007o5.this.m20976Cixm(), interfaceC2307eUzyhKqk);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static class oBRSAaY extends FloatPropertyCompat {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f19710EcrQTnpuWeUzy;

        public oBRSAaY(int i) {
            super("cornerSizeAtIndex" + i);
            this.f19710EcrQTnpuWeUzy = i;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo5994EcrQTnpuWeUzy(C1007o5 c1007o5, float f) {
            if (c1007o5.f19654vIEcrQTnpuWeU == null || c1007o5.f19654vIEcrQTnpuWeU[this.f19710EcrQTnpuWeUzy] == f) {
                return;
            }
            c1007o5.f19654vIEcrQTnpuWeU[this.f19710EcrQTnpuWeUzy] = f;
            if (c1007o5.f19671Cixm != null) {
                c1007o5.f19671Cixm.mo19697zyhKqkFVOX(c1007o5.m20979EcrQTnpuWeUz());
            }
            c1007o5.invalidateSelf();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public float mo5997zyhKqkFVOX(C1007o5 c1007o5) {
            if (c1007o5.f19654vIEcrQTnpuWeU != null) {
                return c1007o5.f19654vIEcrQTnpuWeU[this.f19710EcrQTnpuWeUzy];
            }
            return 0.0f;
        }
    }

    static {
        int i = 0;
        Paint paint = new Paint(1);
        f19652zyhK = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f19650Cixm = new oBRSAaY[4];
        while (true) {
            oBRSAaY[] obrsaayArr = f19650Cixm;
            if (i >= obrsaayArr.length) {
                return;
            }
            obrsaayArr[i] = new oBRSAaY(i);
            i++;
        }
    }

    public C1007o5() {
        this(new C1028oi());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static C1007o5 m20937OXoBRSAaYbL(Context context, float f, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(AbstractC0827k5.m20608ixm(context, AbstractC0844ke.colorSurface, C1007o5.class.getSimpleName()));
        }
        C1007o5 c1007o5 = new C1007o5();
        c1007o5.m20955zyhKq(context);
        c1007o5.m20973Cixm(colorStateList);
        c1007o5.m20947(f);
        return c1007o5;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static int m20939Cixm(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f19676YbLdHgw.setColorFilter(this.f19659zyhKq);
        int alpha = this.f19676YbLdHgw.getAlpha();
        this.f19676YbLdHgw.setAlpha(m20939Cixm(alpha, this.f19674EcrQTnpuWeUz.f19702zyhKq));
        this.f19658OXoBRS.setColorFilter(this.f19670YbLdHgwGPDjtfZsN);
        this.f19658OXoBRS.setStrokeWidth(this.f19674EcrQTnpuWeUz.f19696qkFVOXoB);
        int alpha2 = this.f19658OXoBRS.getAlpha();
        this.f19658OXoBRS.setAlpha(m20939Cixm(alpha2, this.f19674EcrQTnpuWeUz.f19702zyhKq));
        if (m20993VOXoBRSAaYb()) {
            if (this.f19681jtfZsNJMlC) {
                m20984YbLdHgwGPDjtfZsN(m20989AaYbLdHgwGPDjtfZ(), this.f19667ZsNJMlCixm);
                this.f19681jtfZsNJMlC = false;
            }
            m20987ixm(canvas);
            m20978ixm(canvas);
        }
        if (m20975sNJMlCixm()) {
            if (this.f19665zyhKqkFVO) {
                m20988zyhKq();
                this.f19665zyhKqkFVO = false;
            }
            mo20967sNJMlCixm(canvas);
        }
        this.f19676YbLdHgw.setAlpha(alpha);
        this.f19658OXoBRS.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19674EcrQTnpuWeUz.f19702zyhKq;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f19674EcrQTnpuWeUz;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f19674EcrQTnpuWeUz.f19706OXoBRSAaYbL == 2) {
            return;
        }
        RectF rectFM20989AaYbLdHgwGPDjtfZ = m20989AaYbLdHgwGPDjtfZ();
        if (rectFM20989AaYbLdHgwGPDjtfZ.isEmpty()) {
            return;
        }
        float fM20974qkFVOXoB = m20974qkFVOXoB(rectFM20989AaYbLdHgwGPDjtfZ, this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX, this.f19654vIEcrQTnpuWeU);
        if (fM20974qkFVOXoB >= 0.0f) {
            outline.setRoundRect(getBounds(), fM20974qkFVOXoB * this.f19674EcrQTnpuWeUz.f19687DjtfZs);
            return;
        }
        if (this.f19681jtfZsNJMlC) {
            m20984YbLdHgwGPDjtfZsN(rectFM20989AaYbLdHgwGPDjtfZ, this.f19667ZsNJMlCixm);
            this.f19681jtfZsNJMlC = false;
        }
        AbstractC1700kFVOXoB.m23051lCixm(outline, this.f19667ZsNJMlCixm);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f19674EcrQTnpuWeUz.f19689fZsNJMl;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f19666eUzyhK.set(getBounds());
        m20984YbLdHgwGPDjtfZsN(m20989AaYbLdHgwGPDjtfZ(), this.f19667ZsNJMlCixm);
        this.f19669OXoBRSAa.setPath(this.f19667ZsNJMlCixm, this.f19666eUzyhK);
        this.f19666eUzyhK.op(this.f19669OXoBRSAa, Region.Op.DIFFERENCE);
        return this.f19666eUzyhK;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f19681jtfZsNJMlC = true;
        this.f19665zyhKqkFVO = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f19674EcrQTnpuWeUz.f19699puWeUzyhK;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f19674EcrQTnpuWeUz.f19705qkFVOXoBRSAaY;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f19674EcrQTnpuWeUz.f19703jtfZsNJMlC;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f19674EcrQTnpuWeUz.f19708oBRSAaY;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        C0761ik c0761ik = this.f19674EcrQTnpuWeUz.f19686EcrQTnpuWeUzy;
        return c0761ik != null && c0761ik.m20484jtfZsNJMlC();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f19674EcrQTnpuWeUz = new ixm(this.f19674EcrQTnpuWeUz);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f19681jtfZsNJMlC = true;
        this.f19665zyhKqkFVO = true;
        super.onBoundsChange(rect);
        if (this.f19674EcrQTnpuWeUz.f19686EcrQTnpuWeUzy != null && !rect.isEmpty()) {
            m20997oBRSAaYb(getState(), this.f19682Cixm);
        }
        this.f19682Cixm = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.dev47apps.obsdroidcam.Sl.EcrQTnpuWeUzy
    public boolean onStateChange(int[] iArr) {
        if (this.f19674EcrQTnpuWeUz.f19686EcrQTnpuWeUzy != null) {
            m20954AaYbLdH(iArr);
        }
        boolean z = m20948x30d4d93a(iArr) || m20981qkFVOXoB();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19702zyhKq != i) {
            ixmVar.f19702zyhKq = i;
            m20971YbLdHgwGPDjtfZsN();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19674EcrQTnpuWeUz.f19688RSAaYb = colorFilter;
        m20971YbLdHgwGPDjtfZsN();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1163ri
    public void setShapeAppearanceModel(C1028oi c1028oi) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        ixmVar.f19700zyhKqkFVOX = c1028oi;
        ixmVar.f19686EcrQTnpuWeUzy = null;
        this.f19654vIEcrQTnpuWeU = null;
        this.f19656 = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f19674EcrQTnpuWeUz.f19699puWeUzyhK = colorStateList;
        m20981qkFVOXoB();
        m20971YbLdHgwGPDjtfZsN();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19691lCixm != mode) {
            ixmVar.f19691lCixm = mode;
            m20981qkFVOXoB();
            m20971YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m20940vIEcrQTnpuWeU(SpringForce springForce) {
        if (this.f19683tfZsNJMlCixm == springForce) {
            return;
        }
        this.f19683tfZsNJMlCixm = springForce;
        int i = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.f19675YbLdHgwG;
            if (i >= springAnimationArr.length) {
                m20997oBRSAaYb(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (springAnimationArr[i] == null) {
                    springAnimationArr[i] = new SpringAnimation(this, f19650Cixm[i]);
                }
                this.f19675YbLdHgwG[i].m6032EcrQTnpuWeU(new SpringForce().m6044jtfZsNJMlC(springForce.m6043zyhKqkFVOX()).m6042puWeUzyhK(springForce.m6041ixm()));
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void m20941RSAaYbLdHg(int i) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19706OXoBRSAaYbL != i) {
            ixmVar.f19706OXoBRSAaYbL = i;
            m20971YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m20942DjtfZs(RectF rectF, Path path) {
        C1073pi c1073pi = this.f19672sNJMlCixm;
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        c1073pi.m21166RSAaYb(ixmVar.f19700zyhKqkFVOX, this.f19654vIEcrQTnpuWeU, ixmVar.f19687DjtfZs, rectF, this.f19679VOXoBRSAaYb, path);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void m20943hKqkFVOXoB(ColorStateList colorStateList) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19703jtfZsNJMlC != colorStateList) {
            ixmVar.f19703jtfZsNJMlC = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m20944fZsNJMlCixm() {
        float fM20953OXoBRS = m20953OXoBRS();
        this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl = (int) Math.ceil(0.75f * fM20953OXoBRS);
        this.f19674EcrQTnpuWeUz.f19697ixm = (int) Math.ceil(fM20953OXoBRS * 0.25f);
        m20981qkFVOXoB();
        m20971YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int m20945lCixm() {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        return (int) (((double) ixmVar.f19697ixm) * Math.cos(Math.toRadians(ixmVar.f19692lCixm)));
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public void m20946EcrQTnpuW(float f, ColorStateList colorStateList) {
        m20998jtfZsNJMl(f);
        m20943hKqkFVOXoB(colorStateList);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m20947(float f) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19690EcrQTnpuWeU != f) {
            ixmVar.f19690EcrQTnpuWeU = f;
            m20944fZsNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final boolean m20948x30d4d93a(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f19674EcrQTnpuWeUz.f19708oBRSAaY == null || color2 == (colorForState2 = this.f19674EcrQTnpuWeUz.f19708oBRSAaY.getColorForState(iArr, (color2 = this.f19676YbLdHgw.getColor())))) {
            z = false;
        } else {
            this.f19676YbLdHgw.setColor(colorForState2);
            z = true;
        }
        if (this.f19674EcrQTnpuWeUz.f19703jtfZsNJMlC == null || color == (colorForState = this.f19674EcrQTnpuWeUz.f19703jtfZsNJMlC.getColorForState(iArr, (color = this.f19658OXoBRS.getColor())))) {
            return z;
        }
        this.f19658OXoBRS.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final PorterDuffColorFilter m20949fZsNJMl(Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iM20992zyhKqkFVOX = m20992zyhKqkFVOX(color);
        this.f19680Cixm = iM20992zyhKqkFVOX;
        if (iM20992zyhKqkFVOX != color) {
            return new PorterDuffColorFilter(iM20992zyhKqkFVOX, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m20950xb13f1487() {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        int i = ixmVar.f19706OXoBRSAaYbL;
        if (i == 1 || ixmVar.f19694DjtfZsNJMl <= 0) {
            return false;
        }
        return i == 2 || m20996tfZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final PorterDuffColorFilter m20951EcrQTnpuWeU(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? m20949fZsNJMl(paint, z) : m20972RSAaYbLdHgwGP(colorStateList, mode, z);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m20952Cixm(float f) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19695RSAaYbLdHgwGP != f) {
            ixmVar.f19695RSAaYbLdHgwGP = f;
            m20944fZsNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public float m20953OXoBRS() {
        return m20957VOXoBRSAa() + m20982YbLdHgw();
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m20954AaYbLdH(int[] iArr) {
        m20997oBRSAaYb(iArr, false);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m20955zyhKq(Context context) {
        this.f19674EcrQTnpuWeUz.f19698ixm = new KqkFVOXoBRSAaY(context);
        m20944fZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ColorStateList m20956EcrQTnpuWeU() {
        return this.f19674EcrQTnpuWeUz.f19703jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float m20957VOXoBRSAa() {
        return this.f19674EcrQTnpuWeUz.f19690EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m20958LdHgwGPDjtfZ(Canvas canvas) {
        canvas.translate(m20961zyhKqkFVO(), m20945lCixm());
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ColorStateList m20959RSAaY() {
        return this.f19674EcrQTnpuWeUz.f19708oBRSAaY;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public float m20960XoBRSAaYbLdHgw() {
        return this.f19674EcrQTnpuWeUz.f19696qkFVOXoB;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int m20961zyhKqkFVO() {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        return (int) (((double) ixmVar.f19697ixm) * Math.sin(Math.toRadians(ixmVar.f19692lCixm)));
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void m20962kFVOXoBRSAaY(C0761ik c0761ik) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19686EcrQTnpuWeUzy != c0761ik) {
            ixmVar.f19686EcrQTnpuWeUzy = c0761ik;
            m20997oBRSAaYb(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m20963lCixm(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m20990xm(canvas, paint, path, this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX, this.f19654vIEcrQTnpuWeU, rectF);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public float m20964eUzyhK() {
        float[] fArr = this.f19654vIEcrQTnpuWeU;
        return fArr != null ? fArr[3] : this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX.m21051OXoBRSAaYbL().mo20363zyhKqkFVOX(m20989AaYbLdHgwGPDjtfZ());
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m20965SAaYbLdH(RSAaYb rSAaYb) {
        this.f19671Cixm = rSAaYb;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public C1028oi m20966ZsNJMlCixm() {
        return this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void mo20967sNJMlCixm(Canvas canvas) {
        m20990xm(canvas, this.f19658OXoBRS, this.f19660EcrQTnpuWeU, this.f19662LdHgwGPDjtfZ, this.f19656, m20999hKqkFVOX());
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m20968DjtfZsNJMl(Canvas canvas) {
        if (this.f19677LdHgwGPDjtfZsNJM.cardinality() > 0) {
            Log.w(f19653MlCixm, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f19674EcrQTnpuWeUz.f19697ixm != 0) {
            canvas.drawPath(this.f19667ZsNJMlCixm, this.f19657xb13f1487.m20906ixm());
        }
        for (int i = 0; i < 4; i++) {
            this.f19661VOXoBRSAa[i].m21264EcrQTnpuWeUzy(this.f19657xb13f1487, this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl, canvas);
            this.f19663RSAaY[i].m21264EcrQTnpuWeUzy(this.f19657xb13f1487, this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl, canvas);
        }
        if (this.f19678ixm) {
            int iM20961zyhKqkFVO = m20961zyhKqkFVO();
            int iM20945lCixm = m20945lCixm();
            canvas.translate(-iM20961zyhKqkFVO, -iM20945lCixm);
            canvas.drawPath(this.f19667ZsNJMlCixm, f19652zyhK);
            canvas.translate(iM20961zyhKqkFVO, iM20945lCixm);
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean m20969x6428a58a() {
        if (this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX.m21050xm(m20989AaYbLdHgwGPDjtfZ())) {
            return true;
        }
        float[] fArr = this.f19654vIEcrQTnpuWeU;
        return fArr != null && AbstractC1412x5.m21870zyhKqkFVOX(fArr) && this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX.m21040lCixm();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public float m20970OXoBRSAa() {
        float[] fArr = this.f19654vIEcrQTnpuWeU;
        return fArr != null ? fArr[0] : this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX.m21044ixm().mo20363zyhKqkFVOX(m20989AaYbLdHgwGPDjtfZ());
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m20971YbLdHgwGPDjtfZsN() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final PorterDuffColorFilter m20972RSAaYbLdHgwGP(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m20992zyhKqkFVOX(colorForState);
        }
        this.f19680Cixm = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m20973Cixm(ColorStateList colorStateList) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19708oBRSAaY != colorStateList) {
            ixmVar.f19708oBRSAaY = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final float m20974qkFVOXoB(RectF rectF, C1028oi c1028oi, float[] fArr) {
        if (fArr == null) {
            if (c1028oi.m21050xm(rectF)) {
                return c1028oi.m21051OXoBRSAaYbL().mo20363zyhKqkFVOX(rectF);
            }
            return -1.0f;
        }
        if (AbstractC1412x5.m21870zyhKqkFVOX(fArr) && c1028oi.m21040lCixm()) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m20975sNJMlCixm() {
        Paint.Style style = this.f19674EcrQTnpuWeUz.f19693sNJMlCixm;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f19658OXoBRS.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final float m20976Cixm() {
        if (m20975sNJMlCixm()) {
            return this.f19658OXoBRS.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m20977xm() {
        this.f19662LdHgwGPDjtfZ = m20966ZsNJMlCixm().m21045EcrQTnpuWeUz(this.f19684hKqkFVOX);
        float[] fArr = this.f19654vIEcrQTnpuWeU;
        if (fArr == null) {
            this.f19656 = null;
            return;
        }
        if (this.f19656 == null) {
            this.f19656 = new float[fArr.length];
        }
        float fM20976Cixm = m20976Cixm();
        int i = 0;
        while (true) {
            float[] fArr2 = this.f19654vIEcrQTnpuWeU;
            if (i >= fArr2.length) {
                return;
            }
            this.f19656[i] = Math.max(0.0f, fArr2[i] - fM20976Cixm);
            i++;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m20978ixm(Canvas canvas) {
        m20990xm(canvas, this.f19676YbLdHgw, this.f19667ZsNJMlCixm, this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX, this.f19654vIEcrQTnpuWeU, m20989AaYbLdHgwGPDjtfZ());
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float m20979EcrQTnpuWeUz() {
        float fMo20363zyhKqkFVOX;
        float fMo20363zyhKqkFVOX2;
        float[] fArr = this.f19654vIEcrQTnpuWeU;
        if (fArr != null) {
            fMo20363zyhKqkFVOX = (fArr[3] + fArr[2]) - fArr[1];
            fMo20363zyhKqkFVOX2 = fArr[0];
        } else {
            RectF rectFM20989AaYbLdHgwGPDjtfZ = m20989AaYbLdHgwGPDjtfZ();
            fMo20363zyhKqkFVOX = (this.f19672sNJMlCixm.m21173jtfZsNJMlC(3, m20966ZsNJMlCixm()).mo20363zyhKqkFVOX(rectFM20989AaYbLdHgwGPDjtfZ) + this.f19672sNJMlCixm.m21173jtfZsNJMlC(2, m20966ZsNJMlCixm()).mo20363zyhKqkFVOX(rectFM20989AaYbLdHgwGPDjtfZ)) - this.f19672sNJMlCixm.m21173jtfZsNJMlC(1, m20966ZsNJMlCixm()).mo20363zyhKqkFVOX(rectFM20989AaYbLdHgwGPDjtfZ);
            fMo20363zyhKqkFVOX2 = this.f19672sNJMlCixm.m21173jtfZsNJMlC(0, m20966ZsNJMlCixm()).mo20363zyhKqkFVOX(rectFM20989AaYbLdHgwGPDjtfZ);
        }
        return (fMo20363zyhKqkFVOX - fMo20363zyhKqkFVOX2) / 2.0f;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m20980YbLdHgwG(InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        setShapeAppearanceModel(this.f19674EcrQTnpuWeUz.f19700zyhKqkFVOX.m21053hKqkFVOX(interfaceC2307eUzyhKqk));
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final boolean m20981qkFVOXoB() {
        PorterDuffColorFilter porterDuffColorFilter = this.f19659zyhKq;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f19670YbLdHgwGPDjtfZsN;
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        this.f19659zyhKq = m20951EcrQTnpuWeU(ixmVar.f19699puWeUzyhK, ixmVar.f19691lCixm, this.f19676YbLdHgw, true);
        ixm ixmVar2 = this.f19674EcrQTnpuWeUz;
        this.f19670YbLdHgwGPDjtfZsN = m20951EcrQTnpuWeU(ixmVar2.f19705qkFVOXoBRSAaY, ixmVar2.f19691lCixm, this.f19658OXoBRS, false);
        ixm ixmVar3 = this.f19674EcrQTnpuWeUz;
        if (ixmVar3.f19704xm) {
            this.f19657xb13f1487.m20905RSAaYb(ixmVar3.f19699puWeUzyhK.getColorForState(getState(), 0));
        }
        return (ObjectsCompat.m4736zyhKqkFVOX(porterDuffColorFilter, this.f19659zyhKq) && ObjectsCompat.m4736zyhKqkFVOX(porterDuffColorFilter2, this.f19670YbLdHgwGPDjtfZsN)) ? false : true;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public float m20982YbLdHgw() {
        return this.f19674EcrQTnpuWeUz.f19707zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public void m20983zyhK(int i, int i2, int i3, int i4) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19689fZsNJMl == null) {
            ixmVar.f19689fZsNJMl = new Rect();
        }
        this.f19674EcrQTnpuWeUz.f19689fZsNJMl.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m20984YbLdHgwGPDjtfZsN(RectF rectF, Path path) {
        m20942DjtfZs(rectF, path);
        if (this.f19674EcrQTnpuWeUz.f19701YbLdHgwGPDjtfZsN != 1.0f) {
            this.f19655lCixm.reset();
            Matrix matrix = this.f19655lCixm;
            float f = this.f19674EcrQTnpuWeUz.f19701YbLdHgwGPDjtfZsN;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f19655lCixm);
        }
        path.computeBounds(this.f19668x6428a58a, true);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float m20985LdHgwGPDjtfZsNJM() {
        return this.f19674EcrQTnpuWeUz.f19687DjtfZs;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m20986MlCixm(float f) {
        ixm ixmVar = this.f19674EcrQTnpuWeUz;
        if (ixmVar.f19687DjtfZs != f) {
            ixmVar.f19687DjtfZs = f;
            this.f19681jtfZsNJMlC = true;
            this.f19665zyhKqkFVO = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m20987ixm(Canvas canvas) {
        if (m20950xb13f1487()) {
            canvas.save();
            m20958LdHgwGPDjtfZ(canvas);
            if (!this.f19678ixm) {
                m20968DjtfZsNJMl(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f19668x6428a58a.width() - getBounds().width());
            int iHeight = (int) (this.f19668x6428a58a.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f19668x6428a58a.width()) + (this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl * 2) + iWidth, ((int) this.f19668x6428a58a.height()) + (this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl) - iWidth;
            float f2 = (getBounds().top - this.f19674EcrQTnpuWeUz.f19694DjtfZsNJMl) - iHeight;
            canvas2.translate(-f, -f2);
            m20968DjtfZsNJMl(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m20988zyhKq() {
        m20977xm();
        this.f19672sNJMlCixm.m21166RSAaYb(this.f19662LdHgwGPDjtfZ, this.f19656, this.f19674EcrQTnpuWeUz.f19687DjtfZs, m20999hKqkFVOX(), null, this.f19660EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public RectF m20989AaYbLdHgwGPDjtfZ() {
        this.f19673Cixm.set(getBounds());
        return this.f19673Cixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m20990xm(Canvas canvas, Paint paint, Path path, C1028oi c1028oi, float[] fArr, RectF rectF) {
        float fM20974qkFVOXoB = m20974qkFVOXoB(rectF, c1028oi, fArr);
        if (fM20974qkFVOXoB < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = fM20974qkFVOXoB * this.f19674EcrQTnpuWeUz.f19687DjtfZs;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m20991JMlC(float f, int i) {
        m20998jtfZsNJMl(f);
        m20943hKqkFVOXoB(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int m20992zyhKqkFVOX(int i) {
        float fM20953OXoBRS = m20953OXoBRS() + m20995jtfZsNJMlC();
        KqkFVOXoBRSAaY kqkFVOXoBRSAaY = this.f19674EcrQTnpuWeUz.f19698ixm;
        return kqkFVOXoBRSAaY != null ? kqkFVOXoBRSAaY.m25256ixm(i, fM20953OXoBRS) : i;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m20993VOXoBRSAaYb() {
        Paint.Style style = this.f19674EcrQTnpuWeUz.f19693sNJMlCixm;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean m20994Cixm() {
        KqkFVOXoBRSAaY kqkFVOXoBRSAaY = this.f19674EcrQTnpuWeUz.f19698ixm;
        return kqkFVOXoBRSAaY != null && kqkFVOXoBRSAaY.m25255RSAaYb();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float m20995jtfZsNJMlC() {
        return this.f19674EcrQTnpuWeUz.f19695RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean m20996tfZsNJMlCixm() {
        return (m20969x6428a58a() || this.f19667ZsNJMlCixm.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m20997oBRSAaYb(int[] iArr, boolean z) {
        RectF rectFM20989AaYbLdHgwGPDjtfZ = m20989AaYbLdHgwGPDjtfZ();
        if (this.f19674EcrQTnpuWeUz.f19686EcrQTnpuWeUzy == null || rectFM20989AaYbLdHgwGPDjtfZ.isEmpty()) {
            return;
        }
        boolean z2 = z | (this.f19683tfZsNJMlCixm == null);
        if (this.f19654vIEcrQTnpuWeU == null) {
            this.f19654vIEcrQTnpuWeU = new float[4];
        }
        C1028oi c1028oiM20481RSAaYb = this.f19674EcrQTnpuWeUz.f19686EcrQTnpuWeUzy.m20481RSAaYb(iArr);
        for (int i = 0; i < 4; i++) {
            float fMo20363zyhKqkFVOX = this.f19672sNJMlCixm.m21173jtfZsNJMlC(i, c1028oiM20481RSAaYb).mo20363zyhKqkFVOX(rectFM20989AaYbLdHgwGPDjtfZ);
            if (z2) {
                this.f19654vIEcrQTnpuWeU[i] = fMo20363zyhKqkFVOX;
            }
            SpringAnimation springAnimation = this.f19675YbLdHgwG[i];
            if (springAnimation != null) {
                springAnimation.m6031DjtfZs(fMo20363zyhKqkFVOX);
                if (z2) {
                    this.f19675YbLdHgwG[i].m6036zyhKqkFVOX();
                }
            }
        }
        if (z2) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public void m20998jtfZsNJMl(float f) {
        this.f19674EcrQTnpuWeUz.f19696qkFVOXoB = f;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final RectF m20999hKqkFVOX() {
        this.f19664XoBRSAaYbLdHgw.set(m20989AaYbLdHgwGPDjtfZ());
        float fM20976Cixm = m20976Cixm();
        this.f19664XoBRSAaYbLdHgw.inset(fM20976Cixm, fM20976Cixm);
        return this.f19664XoBRSAaYbLdHgw;
    }

    public C1007o5(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C1028oi.m21035oBRSAaY(context, attributeSet, i, i2).m21078qkFVOXoB());
    }

    public C1007o5(C1028oi c1028oi) {
        this(new ixm(c1028oi, null));
    }

    public C1007o5(ixm ixmVar) {
        C1073pi c1073pi;
        this.f19684hKqkFVOX = new zyhKqkFVOX();
        this.f19661VOXoBRSAa = new C1118qi.qkFVOXoBRSAaY[4];
        this.f19663RSAaY = new C1118qi.qkFVOXoBRSAaY[4];
        this.f19677LdHgwGPDjtfZsNJM = new BitSet(8);
        this.f19655lCixm = new Matrix();
        this.f19667ZsNJMlCixm = new Path();
        this.f19660EcrQTnpuWeU = new Path();
        this.f19673Cixm = new RectF();
        this.f19664XoBRSAaYbLdHgw = new RectF();
        this.f19666eUzyhK = new Region();
        this.f19669OXoBRSAa = new Region();
        Paint paint = new Paint(1);
        this.f19676YbLdHgw = paint;
        Paint paint2 = new Paint(1);
        this.f19658OXoBRS = paint2;
        this.f19657xb13f1487 = new C0983ni();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c1073pi = C1073pi.m21163fZsNJMl();
        } else {
            c1073pi = new C1073pi();
        }
        this.f19672sNJMlCixm = c1073pi;
        this.f19668x6428a58a = new RectF();
        this.f19678ixm = true;
        this.f19682Cixm = true;
        this.f19675YbLdHgwG = new SpringAnimation[4];
        this.f19674EcrQTnpuWeUz = ixmVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m20981qkFVOXoB();
        m20948x30d4d93a(getState());
        this.f19679VOXoBRSAaYb = new EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o5$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public C0761ik f19686EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f19687DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ColorFilter f19688RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Rect f19689fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public float f19690EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public PorterDuff.Mode f19691lCixm;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f19692lCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public Paint.Style f19693sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f19694DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public float f19695RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public float f19696qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f19697ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public KqkFVOXoBRSAaY f19698ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ColorStateList f19699puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public C1028oi f19700zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f19701YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f19702zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ColorStateList f19703jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public boolean f19704xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ColorStateList f19705qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f19706OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public float f19707zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ColorStateList f19708oBRSAaY;

        public ixm(C1028oi c1028oi, KqkFVOXoBRSAaY kqkFVOXoBRSAaY) {
            this.f19708oBRSAaY = null;
            this.f19703jtfZsNJMlC = null;
            this.f19705qkFVOXoBRSAaY = null;
            this.f19699puWeUzyhK = null;
            this.f19691lCixm = PorterDuff.Mode.SRC_IN;
            this.f19689fZsNJMl = null;
            this.f19701YbLdHgwGPDjtfZsN = 1.0f;
            this.f19687DjtfZs = 1.0f;
            this.f19702zyhKq = 255;
            this.f19695RSAaYbLdHgwGP = 0.0f;
            this.f19690EcrQTnpuWeU = 0.0f;
            this.f19707zyhKqkFVOX = 0.0f;
            this.f19706OXoBRSAaYbL = 0;
            this.f19694DjtfZsNJMl = 0;
            this.f19697ixm = 0;
            this.f19692lCixm = 0;
            this.f19704xm = false;
            this.f19693sNJMlCixm = Paint.Style.FILL_AND_STROKE;
            this.f19700zyhKqkFVOX = c1028oi;
            this.f19698ixm = kqkFVOXoBRSAaY;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1007o5 c1007o5 = new C1007o5(this);
            c1007o5.f19681jtfZsNJMlC = true;
            c1007o5.f19665zyhKqkFVO = true;
            return c1007o5;
        }

        public ixm(ixm ixmVar) {
            this.f19708oBRSAaY = null;
            this.f19703jtfZsNJMlC = null;
            this.f19705qkFVOXoBRSAaY = null;
            this.f19699puWeUzyhK = null;
            this.f19691lCixm = PorterDuff.Mode.SRC_IN;
            this.f19689fZsNJMl = null;
            this.f19701YbLdHgwGPDjtfZsN = 1.0f;
            this.f19687DjtfZs = 1.0f;
            this.f19702zyhKq = 255;
            this.f19695RSAaYbLdHgwGP = 0.0f;
            this.f19690EcrQTnpuWeU = 0.0f;
            this.f19707zyhKqkFVOX = 0.0f;
            this.f19706OXoBRSAaYbL = 0;
            this.f19694DjtfZsNJMl = 0;
            this.f19697ixm = 0;
            this.f19692lCixm = 0;
            this.f19704xm = false;
            this.f19693sNJMlCixm = Paint.Style.FILL_AND_STROKE;
            this.f19700zyhKqkFVOX = ixmVar.f19700zyhKqkFVOX;
            this.f19686EcrQTnpuWeUzy = ixmVar.f19686EcrQTnpuWeUzy;
            this.f19698ixm = ixmVar.f19698ixm;
            this.f19696qkFVOXoB = ixmVar.f19696qkFVOXoB;
            this.f19688RSAaYb = ixmVar.f19688RSAaYb;
            this.f19708oBRSAaY = ixmVar.f19708oBRSAaY;
            this.f19703jtfZsNJMlC = ixmVar.f19703jtfZsNJMlC;
            this.f19691lCixm = ixmVar.f19691lCixm;
            this.f19699puWeUzyhK = ixmVar.f19699puWeUzyhK;
            this.f19702zyhKq = ixmVar.f19702zyhKq;
            this.f19701YbLdHgwGPDjtfZsN = ixmVar.f19701YbLdHgwGPDjtfZsN;
            this.f19697ixm = ixmVar.f19697ixm;
            this.f19706OXoBRSAaYbL = ixmVar.f19706OXoBRSAaYbL;
            this.f19704xm = ixmVar.f19704xm;
            this.f19687DjtfZs = ixmVar.f19687DjtfZs;
            this.f19695RSAaYbLdHgwGP = ixmVar.f19695RSAaYbLdHgwGP;
            this.f19690EcrQTnpuWeU = ixmVar.f19690EcrQTnpuWeU;
            this.f19707zyhKqkFVOX = ixmVar.f19707zyhKqkFVOX;
            this.f19694DjtfZsNJMl = ixmVar.f19694DjtfZsNJMl;
            this.f19692lCixm = ixmVar.f19692lCixm;
            this.f19705qkFVOXoBRSAaY = ixmVar.f19705qkFVOXoBRSAaY;
            this.f19693sNJMlCixm = ixmVar.f19693sNJMlCixm;
            if (ixmVar.f19689fZsNJMl != null) {
                this.f19689fZsNJMl = new Rect(ixmVar.f19689fZsNJMl);
            }
        }
    }
}
