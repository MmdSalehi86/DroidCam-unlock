package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.customview.view.AbsSavedState;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1052p5;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.C0559e5;
import com.dev47apps.obsdroidcam.C0761ik;
import com.dev47apps.obsdroidcam.C0805jk;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1028oi;
import com.dev47apps.obsdroidcam.F8;
import com.dev47apps.obsdroidcam.InterfaceC1163ri;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC1163ri {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public float f49133vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ColorStateList f49134lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public float f49135;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f49136xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f49137OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f49138zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public String f49139EcrQTnpuWeU;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f49140LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final C0559e5 f49141RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f49142XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public PorterDuff.Mode f49143zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f49144eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Drawable f49145ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f49146x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f49147OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f49148YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public SpringAnimation f49149Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public float f49150sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f49151Cixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f49152YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f49153YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final LinkedHashSet f49154LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f49155ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f49156VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public LinearLayout.LayoutParams f49157Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f49158jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f49159Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public C0805jk f49160tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final int[] f49132MlCixm = {R.attr.state_checkable};

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final int[] f49130SAaYbLdH = {R.attr.state_checked};

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final int f49131zyhK = AbstractC1249te.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final int f49129Cixm = AbstractC0844ke.materialSizeOverlay;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final FloatPropertyCompat f49128RSAaYbLdHg = new zyhKqkFVOX("widthIncrease");

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public interface EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo45872zyhKqkFVOX(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends AbsSavedState {
        public static final Parcelable.Creator<ixm> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f49161VOXoBRSAa;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public ixm createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new ixm(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public ixm[] newArray(int i) {
                return new ixm[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public ixm createFromParcel(Parcel parcel) {
                return new ixm(parcel, null);
            }
        }

        public ixm(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f49161VOXoBRSAa ? 1 : 0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m45873EcrQTnpuWeUzy(Parcel parcel) {
            this.f49161VOXoBRSAa = parcel.readInt() == 1;
        }

        public ixm(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m45873EcrQTnpuWeUzy(parcel);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends FloatPropertyCompat {
        public zyhKqkFVOX(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo5994EcrQTnpuWeUzy(MaterialButton materialButton, float f) {
            materialButton.setDisplayedWidthIncrease(f);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public float mo5997zyhKqkFVOX(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.materialButtonStyle);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.f49133vIEcrQTnpuWeU;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        C1007o5 c1007o5M20113qkFVOXoBRSAaY;
        if (this.f49146x6428a58a && this.f49159Cixm && (c1007o5M20113qkFVOXoBRSAaY = this.f49141RSAaY.m20113qkFVOXoBRSAaY()) != null) {
            return (int) (c1007o5M20113qkFVOXoBRSAaY.m20979EcrQTnpuWeUz() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z) {
        if (!m45865puWeUzyhK() || this.f49153YbLdHgw == z) {
            return;
        }
        this.f49153YbLdHgw = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).m45882sNJMlCixm(this, this.f49153YbLdHgw);
        }
        if (this.f49137OXoBRS) {
            return;
        }
        this.f49137OXoBRS = true;
        Iterator it = this.f49154LdHgwGPDjtfZsNJM.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
        this.f49137OXoBRS = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        if (this.f49133vIEcrQTnpuWeU != f) {
            this.f49133vIEcrQTnpuWeU = f;
            m45864ixm();
            invalidate();
            if (getParent() instanceof com.google.android.material.button.zyhKqkFVOX) {
                ((com.google.android.material.button.zyhKqkFVOX) getParent()).m45902YbLdHgwGPDjtfZsN(this, (int) this.f49133vIEcrQTnpuWeU);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m45853EcrQTnpuWeUzy(MaterialButton materialButton) {
        materialButton.f49155ixm = materialButton.getOpticalCenterShift();
        materialButton.m45864ixm();
        materialButton.invalidate();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m45855ixm(MaterialButton materialButton, float f) {
        int i = (int) (f * 0.11f);
        if (materialButton.f49155ixm != i) {
            materialButton.f49155ixm = i;
            materialButton.m45864ixm();
            materialButton.invalidate();
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f49139EcrQTnpuWeU)) {
            return (m45865puWeUzyhK() ? CompoundButton.class : Button.class).getName();
        }
        return this.f49139EcrQTnpuWeU;
    }

    public int getAllowedWidthDecrease() {
        return this.f49140LdHgwGPDjtfZ;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20078EcrQTnpuWeUzy();
        }
        return 0;
    }

    public SpringForce getCornerSpringForce() {
        return this.f49141RSAaY.m20102ixm();
    }

    public Drawable getIcon() {
        return this.f49145ZsNJMlCixm;
    }

    public int getIconGravity() {
        return this.f49136xb13f1487;
    }

    public int getIconPadding() {
        return this.f49147OXoBRSAa;
    }

    public int getIconSize() {
        return this.f49151Cixm;
    }

    public ColorStateList getIconTint() {
        return this.f49134lCixm;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f49143zyhKqkFVO;
    }

    public int getInsetBottom() {
        return this.f49141RSAaY.m20081RSAaYb();
    }

    public int getInsetTop() {
        return this.f49141RSAaY.m20116oBRSAaY();
    }

    public ColorStateList getRippleColor() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20086lCixm();
        }
        return null;
    }

    public C1028oi getShapeAppearanceModel() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20082fZsNJMl();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public C0761ik getStateListShapeAppearanceModel() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20107YbLdHgwGPDjtfZsN();
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20079DjtfZs();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m45867zyhKq()) {
            return this.f49141RSAaY.m20099qkFVOXoB();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m45867zyhKq() ? this.f49141RSAaY.m20109zyhKq() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m45867zyhKq() ? this.f49141RSAaY.m20098RSAaYbLdHgwGP() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f49153YbLdHgw;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m45867zyhKq()) {
            AbstractC1052p5.m21120jtfZsNJMlC(this, this.f49141RSAaY.m20113qkFVOXoBRSAaY());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m45865puWeUzyhK()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f49132MlCixm);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f49130SAaYbLdH);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m45865puWeUzyhK());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        m45861DjtfZsNJMl(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.f49156VOXoBRSAaYb != i6) {
            this.f49156VOXoBRSAaYb = i6;
            this.f49150sNJMlCixm = -1.0f;
        }
        if (this.f49150sNJMlCixm == -1.0f) {
            this.f49150sNJMlCixm = getMeasuredWidth();
            if (this.f49157Cixm == null && (getParent() instanceof com.google.android.material.button.zyhKqkFVOX) && ((com.google.android.material.button.zyhKqkFVOX) getParent()).getButtonSizeChange() != null) {
                this.f49157Cixm = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f49157Cixm);
                layoutParams.width = (int) this.f49150sNJMlCixm;
                setLayoutParams(layoutParams);
            }
        }
        if (this.f49140LdHgwGPDjtfZ == -1) {
            if (this.f49145ZsNJMlCixm == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f49151Cixm;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f49145ZsNJMlCixm.getIntrinsicWidth();
                }
                i5 = iconPadding + intrinsicWidth;
            }
            this.f49140LdHgwGPDjtfZ = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.f49138zyhKq == -1) {
            this.f49138zyhKq = getPaddingStart();
        }
        if (this.f49148YbLdHgwGPDjtfZsN == -1) {
            this.f49148YbLdHgwGPDjtfZsN = getPaddingEnd();
        }
        this.f49159Cixm = m45857DjtfZs();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ixm)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ixm ixmVar = (ixm) parcelable;
        super.onRestoreInstanceState(ixmVar.m5711zyhKqkFVOX());
        setChecked(ixmVar.f49161VOXoBRSAa);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        ixm ixmVar = new ixm(super.onSaveInstanceState());
        ixmVar.f49161VOXoBRSAa = this.f49153YbLdHgw;
        return ixmVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m45861DjtfZsNJMl(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (isEnabled() && this.f49141RSAaY.m20096DjtfZsNJMl()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f49145ZsNJMlCixm != null) {
            if (this.f49145ZsNJMlCixm.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f49139EcrQTnpuWeU = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20092lCixm(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20095sNJMlCixm(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    public void setCornerRadius(int i) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20110AaYbLdHgwGPDjtfZ(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m45867zyhKq()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(SpringForce springForce) {
        this.f49141RSAaY.m20103EcrQTnpuWeUz(springForce);
    }

    public void setDisplayedWidthDecrease(int i) {
        this.f49135 = Math.min(i, this.f49140LdHgwGPDjtfZ);
        m45864ixm();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20113qkFVOXoBRSAaY().m20947(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f49145ZsNJMlCixm != drawable) {
            this.f49145ZsNJMlCixm = drawable;
            m45870OXoBRSAaYbL(true);
            m45861DjtfZsNJMl(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f49136xb13f1487 != i) {
            this.f49136xb13f1487 = i;
            m45861DjtfZsNJMl(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f49147OXoBRSAa != i) {
            this.f49147OXoBRSAa = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f49151Cixm != i) {
            this.f49151Cixm = i;
            m45870OXoBRSAaYbL(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f49134lCixm != colorStateList) {
            this.f49134lCixm = colorStateList;
            m45870OXoBRSAaYbL(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f49143zyhKqkFVO != mode) {
            this.f49143zyhKqkFVO = mode;
            m45870OXoBRSAaYbL(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(AppCompatResources.m559zyhKqkFVOX(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.f49141RSAaY.m20088VOXoBRSAa(i);
    }

    public void setInsetTop(int i) {
        this.f49141RSAaY.m20089RSAaY(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        this.f49158jtfZsNJMlC = ecrQTnpuWeUzy;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.f49146x6428a58a != z) {
            this.f49146x6428a58a = z;
            if (z) {
                this.f49141RSAaY.m20119hKqkFVOX(new C1007o5.RSAaYb() { // from class: com.dev47apps.obsdroidcam.b5
                    @Override // com.dev47apps.obsdroidcam.C1007o5.RSAaYb
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                    public final void mo19697zyhKqkFVOX(float f) {
                        MaterialButton.m45855ixm(this.f18452zyhKqkFVOX, f);
                    }
                });
            } else {
                this.f49141RSAaY.m20119hKqkFVOX(null);
            }
            post(new Runnable() { // from class: com.dev47apps.obsdroidcam.c5
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.m45853EcrQTnpuWeUzy(this.f18507hKqkFVOX);
                }
            });
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f49158jtfZsNJMlC;
        if (ecrQTnpuWeUzy != null) {
            ecrQTnpuWeUzy.mo45872zyhKqkFVOX(this, z);
        }
        super.setPressed(z);
        m45862RSAaYbLdHgwGP(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20108LdHgwGPDjtfZsNJM(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m45867zyhKq()) {
            setRippleColor(AppCompatResources.m559zyhKqkFVOX(getContext(), i));
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1163ri
    public void setShapeAppearanceModel(C1028oi c1028oi) {
        if (!m45867zyhKq()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f49141RSAaY.m20118jtfZsNJMlC(c1028oi);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20091zyhKqkFVO(z);
        }
    }

    public void setSizeChange(C0805jk c0805jk) {
        if (this.f49160tfZsNJMlCixm != c0805jk) {
            this.f49160tfZsNJMlCixm = c0805jk;
            m45862RSAaYbLdHgwGP(true);
        }
    }

    public void setStateListShapeAppearanceModel(C0761ik c0761ik) {
        if (!m45867zyhKq()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        if (this.f49141RSAaY.m20102ixm() == null && c0761ik.m20484jtfZsNJMlC()) {
            this.f49141RSAaY.m20103EcrQTnpuWeUz(m45868jtfZsNJMlC());
        }
        this.f49141RSAaY.m20080lCixm(c0761ik);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20094ZsNJMlCixm(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m45867zyhKq()) {
            setStrokeColor(AppCompatResources.m559zyhKqkFVOX(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20087EcrQTnpuWeU(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m45867zyhKq()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20100Cixm(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m45867zyhKq()) {
            this.f49141RSAaY.m20090XoBRSAaYbLdHgw(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        m45861DjtfZsNJMl(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.f49141RSAaY.m20093eUzyhK(z);
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.f49150sNJMlCixm = -1.0f;
        super.setWidth(i);
    }

    public void setWidthChangeMax(int i) {
        if (this.f49152YbLdHgwG != i) {
            this.f49152YbLdHgwG = i;
            m45862RSAaYbLdHgwGP(true);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f49153YbLdHgw);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m45857DjtfZs() {
        return (getParent() instanceof com.google.android.material.button.zyhKqkFVOX) && ((com.google.android.material.button.zyhKqkFVOX) getParent()).getOrientation() == 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m45858fZsNJMl() {
        int i = this.f49136xb13f1487;
        return i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m45859EcrQTnpuWeU() {
        LinearLayout.LayoutParams layoutParams = this.f49157Cixm;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.f49157Cixm = null;
            this.f49150sNJMlCixm = -1.0f;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m45860lCixm() {
        int i = this.f49136xb13f1487;
        return i == 3 || i == 4;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m45861DjtfZsNJMl(int i, int i2) {
        if (this.f49145ZsNJMlCixm == null || getLayout() == null) {
            return;
        }
        if (!m45858fZsNJMl() && !m45860lCixm()) {
            if (m45866YbLdHgwGPDjtfZsN()) {
                this.f49142XoBRSAaYbLdHgw = 0;
                if (this.f49136xb13f1487 == 16) {
                    this.f49144eUzyhK = 0;
                    m45870OXoBRSAaYbL(false);
                    return;
                }
                int intrinsicHeight = this.f49151Cixm;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f49145ZsNJMlCixm.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f49147OXoBRSAa) - getPaddingBottom()) / 2);
                if (this.f49144eUzyhK != iMax) {
                    this.f49144eUzyhK = iMax;
                    m45870OXoBRSAaYbL(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f49144eUzyhK = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i3 = this.f49136xb13f1487;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i3 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f49142XoBRSAaYbLdHgw = 0;
            m45870OXoBRSAaYbL(false);
            return;
        }
        int intrinsicWidth = this.f49151Cixm;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f49145ZsNJMlCixm.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.f49147OXoBRSAa) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m45863qkFVOXoB() != (this.f49136xb13f1487 == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f49142XoBRSAaYbLdHgw != textLayoutWidth) {
            this.f49142XoBRSAaYbLdHgw = textLayoutWidth;
            m45870OXoBRSAaYbL(false);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45862RSAaYbLdHgwGP(boolean z) {
        if (this.f49160tfZsNJMlCixm == null) {
            return;
        }
        if (this.f49149Cixm == null) {
            m45869qkFVOXoBRSAaY();
        }
        if (this.f49159Cixm) {
            this.f49149Cixm.m6031DjtfZs(Math.min(this.f49152YbLdHgwG, this.f49160tfZsNJMlCixm.m20595oBRSAaY(getDrawableState()).f19301zyhKqkFVOX.m20596zyhKqkFVOX(getWidth())));
            if (z) {
                this.f49149Cixm.m6036zyhKqkFVOX();
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m45863qkFVOXoB() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m45864ixm() {
        int i = (int) (this.f49133vIEcrQTnpuWeU - this.f49135);
        int i2 = (i / 2) + this.f49155ixm;
        getLayoutParams().width = (int) (this.f49150sNJMlCixm + i);
        setPaddingRelative(this.f49138zyhKq + i2, getPaddingTop(), (this.f49148YbLdHgwGPDjtfZsN + i) - i2, getPaddingBottom());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m45865puWeUzyhK() {
        C0559e5 c0559e5 = this.f49141RSAaY;
        return c0559e5 != null && c0559e5.m20114OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m45866YbLdHgwGPDjtfZsN() {
        int i = this.f49136xb13f1487;
        return i == 16 || i == 32;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m45867zyhKq() {
        C0559e5 c0559e5 = this.f49141RSAaY;
        return (c0559e5 == null || c0559e5.m20115zyhKqkFVOX()) ? false : true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SpringForce m45868jtfZsNJMlC() {
        return F8.m17440puWeUzyhK(getContext(), AbstractC0844ke.motionSpringFastSpatial, AbstractC1249te.Motion_Material3_Spring_Standard_Fast_Spatial);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m45869qkFVOXoBRSAaY() {
        SpringAnimation springAnimation = new SpringAnimation(this, f49128RSAaYbLdHg);
        this.f49149Cixm = springAnimation;
        springAnimation.m6032EcrQTnpuWeU(m45868jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m45870OXoBRSAaYbL(boolean z) {
        Drawable drawable = this.f49145ZsNJMlCixm;
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
            this.f49145ZsNJMlCixm = drawableMutate;
            drawableMutate.setTintList(this.f49134lCixm);
            PorterDuff.Mode mode = this.f49143zyhKqkFVO;
            if (mode != null) {
                this.f49145ZsNJMlCixm.setTintMode(mode);
            }
            int intrinsicWidth = this.f49151Cixm;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f49145ZsNJMlCixm.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f49151Cixm;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f49145ZsNJMlCixm.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f49145ZsNJMlCixm;
            int i = this.f49142XoBRSAaYbLdHgw;
            int i2 = this.f49144eUzyhK;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.f49145ZsNJMlCixm.setVisible(true, z);
        }
        if (z) {
            m45871zyhKqkFVOX();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!m45858fZsNJMl() || drawable3 == this.f49145ZsNJMlCixm) && ((!m45860lCixm() || drawable5 == this.f49145ZsNJMlCixm) && (!m45866YbLdHgwGPDjtfZsN() || drawable4 == this.f49145ZsNJMlCixm))) {
            return;
        }
        m45871zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m45871zyhKqkFVOX() {
        if (m45858fZsNJMl()) {
            setCompoundDrawablesRelative(this.f49145ZsNJMlCixm, null, null, null);
        } else if (m45860lCixm()) {
            setCompoundDrawablesRelative(null, null, this.f49145ZsNJMlCixm, null);
        } else if (m45866YbLdHgwGPDjtfZsN()) {
            setCompoundDrawablesRelative(null, this.f49145ZsNJMlCixm, null, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        int i2 = f49131zyhK;
        super(AbstractC1232t5.m21399oBRSAaY(context, attributeSet, i, i2, new int[]{f49129Cixm}), attributeSet, i);
        this.f49154LdHgwGPDjtfZsNJM = new LinkedHashSet();
        this.f49153YbLdHgw = false;
        this.f49137OXoBRS = false;
        this.f49156VOXoBRSAaYb = -1;
        this.f49150sNJMlCixm = -1.0f;
        this.f49138zyhKq = -1;
        this.f49148YbLdHgwGPDjtfZsN = -1;
        this.f49140LdHgwGPDjtfZ = -1;
        Context context2 = getContext();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialButton, i, i2, new int[0]);
        this.f49147OXoBRSAa = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.MaterialButton_iconPadding, 0);
        this.f49143zyhKqkFVO = AbstractC1531zq.m22046lCixm(typedArrayM20378lCixm.getInt(AbstractC1294ue.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f49134lCixm = AbstractC0962n5.m20824zyhKqkFVOX(getContext(), typedArrayM20378lCixm, AbstractC1294ue.MaterialButton_iconTint);
        this.f49145ZsNJMlCixm = AbstractC0962n5.m20821RSAaYb(getContext(), typedArrayM20378lCixm, AbstractC1294ue.MaterialButton_icon);
        this.f49136xb13f1487 = typedArrayM20378lCixm.getInteger(AbstractC1294ue.MaterialButton_iconGravity, 1);
        this.f49151Cixm = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.MaterialButton_iconSize, 0);
        C0761ik c0761ikM20477EcrQTnpuWeUzy = C0761ik.m20477EcrQTnpuWeUzy(context2, typedArrayM20378lCixm, AbstractC1294ue.MaterialButton_shapeAppearance);
        C1028oi c1028oiM20483ixm = c0761ikM20477EcrQTnpuWeUzy != null ? c0761ikM20477EcrQTnpuWeUzy.m20483ixm(true) : C1028oi.m21035oBRSAaY(context2, attributeSet, i, i2).m21078qkFVOXoB();
        boolean z = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialButton_opticalCenterEnabled, false);
        C0559e5 c0559e5 = new C0559e5(this, c1028oiM20483ixm);
        this.f49141RSAaY = c0559e5;
        c0559e5.m20101ixm(typedArrayM20378lCixm);
        setCheckedInternal(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialButton_android_checked, false));
        if (c0761ikM20477EcrQTnpuWeUzy != null) {
            c0559e5.m20103EcrQTnpuWeUz(m45868jtfZsNJMlC());
            c0559e5.m20080lCixm(c0761ikM20477EcrQTnpuWeUzy);
        }
        setOpticalCenterEnabled(z);
        typedArrayM20378lCixm.recycle();
        setCompoundDrawablePadding(this.f49147OXoBRSAa);
        m45870OXoBRSAaYbL(this.f49145ZsNJMlCixm != null);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (m45867zyhKq()) {
            if (drawable != getBackground()) {
                Log.w(wOsbJFEvz.RbHA, "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f49141RSAaY.m20112xm();
                super.setBackgroundDrawable(drawable);
                return;
            }
            getBackground().setState(drawable.getState());
            return;
        }
        super.setBackgroundDrawable(drawable);
    }
}
