package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC0323Sf;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC1052p5;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.C1028oi;
import com.dev47apps.obsdroidcam.D8;
import com.dev47apps.obsdroidcam.InterfaceC0782j5;
import com.dev47apps.obsdroidcam.InterfaceC1163ri;
import com.dev47apps.obsdroidcam.Pl;
import com.dev47apps.obsdroidcam.Rl;
import com.dev47apps.obsdroidcam.X4;
import com.google.android.material.chip.Chip;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.zyhKqkFVOX.InterfaceC0119zyhKqkFVOX, InterfaceC1163ri, Checkable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public View.OnClickListener f49246lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public CharSequence f49247xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f49248OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final Rect f49249zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f49250EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f49251XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public RippleDrawable f49252zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f49253eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public CompoundButton.OnCheckedChangeListener f49254ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f49255OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final RectF f49256YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f49257sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f49258Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f49259YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public com.google.android.material.chip.zyhKqkFVOX f49260LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final ixm f49261VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final Rl f49262Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public InsetDrawable f49263jtfZsNJMlC;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final int f49243x6428a58a = AbstractC1249te.Widget_MaterialComponents_Chip_Action;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final Rect f49244ixm = new Rect();

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final int[] f49245Cixm = {R.attr.state_selected};

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final int[] f49242LdHgwGPDjtfZ = {R.attr.state_checkable};

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends ViewOutlineProvider {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f49260LdHgwGPDjtfZsNJM != null) {
                Chip.this.f49260LdHgwGPDjtfZsNJM.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm extends ExploreByTouchHelper {
        public ixm(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
        public void mo5718xb13f1487(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m5328hKqkFVOXoB(Chip.this.m46062OXoBRSAaYbL());
            accessibilityNodeInfoCompat.m5342AaYbLdH(Chip.this.isClickable());
            accessibilityNodeInfoCompat.m5333x30d4d93a(Chip.this.getAccessibilityClassName());
            accessibilityNodeInfoCompat.m5334lCixm(Chip.this.getText());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
        public int mo5724RSAaY(float f, float f2) {
            return (Chip.this.m46059zyhKq() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
        public boolean mo5733OXoBRSAa(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.m46054ixm();
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
        public void mo5736sNJMlCixm(int i, boolean z) {
            if (i == 1) {
                Chip.this.f49253eUzyhK = z;
            }
            if (Chip.this.f49260LdHgwGPDjtfZsNJM.m46092x6321fc81(Chip.this.f49253eUzyhK)) {
                Chip.this.refreshDrawableState();
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
        public void mo5741LdHgwGPDjtfZsNJM(List list) {
            list.add(0);
            if (Chip.this.m46059zyhKq() && Chip.this.m46051DjtfZsNJMl() && Chip.this.f49246lCixm != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
        public void mo5748VOXoBRSAaYb(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            CharSequence charSequence = SnuEYR.maKlZ;
            if (i != 1) {
                accessibilityNodeInfoCompat.m5376qkFVOXoB(charSequence);
                accessibilityNodeInfoCompat.m5354kFVOXoBRSAaY(Chip.f49244ixm);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.m5376qkFVOXoB(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i2 = AbstractC1159re.mtrl_chip_close_icon_content_description;
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                accessibilityNodeInfoCompat.m5376qkFVOXoB(context.getString(i2, charSequence).trim());
            }
            accessibilityNodeInfoCompat.m5354kFVOXoBRSAaY(Chip.this.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5526lCixm);
            accessibilityNodeInfoCompat.m5329fZsNJMlCixm(Chip.this.isEnabled());
            accessibilityNodeInfoCompat.m5333x30d4d93a(Button.class.getName());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends Rl {
        public zyhKqkFVOX() {
        }

        @Override // com.dev47apps.obsdroidcam.Rl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo18567EcrQTnpuWeUzy(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.f49260LdHgwGPDjtfZsNJM.m46105x1ca0eae6() ? Chip.this.f49260LdHgwGPDjtfZsNJM.m46123fZsNJMlCixm() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // com.dev47apps.obsdroidcam.Rl
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo18568zyhKqkFVOX(int i) {
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.chipStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f49256YbLdHgwGPDjtfZsN.setEmpty();
        if (m46059zyhKq() && this.f49246lCixm != null) {
            this.f49260LdHgwGPDjtfZsNJM.m46141hKqkFVOXoB(this.f49256YbLdHgwGPDjtfZsN);
        }
        return this.f49256YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f49249zyhKq.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f49249zyhKq;
    }

    private Pl getTextAppearance() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46083GPDjtfZsNJ();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f49251XoBRSAaYbLdHgw != z) {
            this.f49251XoBRSAaYbLdHgw = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f49258Cixm != z) {
            this.f49258Cixm = z;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m46036EcrQTnpuWeUzy(Chip chip, CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f49254ZsNJMlCixm;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f49257sNJMlCixm) {
            return this.f49261VOXoBRSAaYb.m5745xm(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f49257sNJMlCixm) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f49261VOXoBRSAaYb.m5730sNJMlCixm(keyEvent) || this.f49261VOXoBRSAaYb.m5722VOXoBRSAa() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if ((zyhkqkfvox == null || !zyhkqkfvox.m46203ZsNJMlCi()) ? false : this.f49260LdHgwGPDjtfZsNJM.m46199x6fab2f24(m46045DjtfZs())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f49247xb13f1487)) {
            return this.f49247xb13f1487;
        }
        if (!m46062OXoBRSAaYbL()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f49263jtfZsNJMlC;
        return insetDrawable == null ? this.f49260LdHgwGPDjtfZsNJM : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46147EcrQTnpuWeUzy();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46103kFVOXoB();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46120TnpuWeUzyhK();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return Math.max(0.0f, zyhkqkfvox.m46148npuWeUzy());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f49260LdHgwGPDjtfZsNJM;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46126XoBRSAaYbLdH();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46139qkFVOXoBRSAaY();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46137RSAaYbLdHgwGPDjt();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46166();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46071GPDjtfZsNJMl();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46079sNJMl();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46111NJMlC();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46169sNJMlCixm();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46175DjtfZsNJ();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46170sNJMlCi();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46194OXoBRSAaYbLdHg();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46085lCixm();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46127xad4fce11();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46116vIEcrQTnpuWeUz();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46119npuWeUzy();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f49257sNJMlCixm && (this.f49261VOXoBRSAaYb.m5722VOXoBRSAa() == 1 || this.f49261VOXoBRSAaYb.m5744AaYbLdHgwGPDjtfZ() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public D8 getHideMotionSpec() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46142ZsNJMlCixm();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46190VOXoBRSAa();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46204ixm();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46173oBRSAaYbLdHgwGPDj();
        }
        return null;
    }

    public C1028oi getShapeAppearanceModel() {
        return this.f49260LdHgwGPDjtfZsNJM.m20966ZsNJMlCixm();
    }

    public D8 getShowMotionSpec() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46101xa7fb02d5();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46189hKqkFVOX();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            return zyhkqkfvox.m46159fZsNJMlCixm();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1052p5.m21120jtfZsNJMlC(this, this.f49260LdHgwGPDjtfZsNJM);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f49245Cixm);
        }
        if (m46062OXoBRSAaYbL()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f49242LdHgwGPDjtfZ);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.f49257sNJMlCixm) {
            this.f49261VOXoBRSAaYb.m5728eUzyhK(z, i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m46062OXoBRSAaYbL());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f49259YbLdHgw != i) {
            this.f49259YbLdHgw = i;
            m46047VOXoBRSAa();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f49258Cixm) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.f49258Cixm) {
                    m46054ixm();
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f49247xb13f1487 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f49252zyhKqkFVO) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f49252zyhKqkFVO) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46183bLdHgwGPDj(z);
        }
    }

    public void setCheckableResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46157bLdHgwGPD(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox == null) {
            this.f49250EcrQTnpuWeU = z;
        } else if (zyhkqkfvox.m46081RSAaYbLdHg()) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46191hKqkFVOXo(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46188oBRSAaYbLdHgw(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46136EcrQTnpuWeU(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46110YbLdHgwGPDjtf(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46193hKqkFVOX(i);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46109xm(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46073GPDjtfZsN(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46186xm(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46115zyhKqkFVO(i);
        }
    }

    public void setChipDrawable(com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox2 = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox2 != zyhkqkfvox) {
            m46050sNJMlCixm(zyhkqkfvox2);
            this.f49260LdHgwGPDjtfZsNJM = zyhkqkfvox;
            zyhkqkfvox.m46140ixm(false);
            m46057YbLdHgwGPDjtfZsN(this.f49260LdHgwGPDjtfZsNJM);
            m46053qkFVOXoB(this.f49248OXoBRS);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46154xd142c30e(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46099npuWeUzy(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46117Cixm(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46082oBRSAaYbL(i);
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46153zyh(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46097xe272e21e(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46143RSAaYbLdHgwGP(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46132gwGPDjtfZsNJM(i);
        }
    }

    public void setChipIconVisible(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46086YbLdHgwGPDjtfZ(i);
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46144puWeUzyhKqkFVO(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46106x28790d1(i);
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46098tfZsNJM(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46124Cixm(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46094oBRSAaYb(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46070TnpuWeUzyh(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46146oBRS(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46197Cixm(i);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46172RSAaYbLdHgw(drawable);
        }
        m46060AaYbLdHgwGPDjtfZ();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46133HgwGPDjtfZsNJM(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46118QTnpuWeUzyhK(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46156ixm(i);
        }
    }

    public void setCloseIconResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46090ZsNJMl(i);
        }
        m46060AaYbLdHgwGPDjtfZ();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46080xm(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46149GPDjtfZsNJ(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46181Cixm(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46185NJMlCixm(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46160xd714511d(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46150XoB(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m20947(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f49260LdHgwGPDjtfZsNJM == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46155puWeUzyhKqkFV(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f49255OXoBRSAa = z;
        m46053qkFVOXoB(this.f49248OXoBRS);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(D8 d8) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46077x2c73e2ee(d8);
        }
    }

    public void setHideMotionSpecResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46161m(i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46074Cixm(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46184YbLdHgwGPDjtfZsN(i);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46167fZsNJMl(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46178XoBRS(i);
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC0782j5 interfaceC0782j5) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f49260LdHgwGPDjtfZsNJM == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46088hKqkFV(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f49254ZsNJMlCixm = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f49246lCixm = onClickListener;
        m46060AaYbLdHgwGPDjtfZ();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46122zyhKqkFV(colorStateList);
        }
        if (this.f49260LdHgwGPDjtfZsNJM.m46135sNJMlCixm()) {
            return;
        }
        m46055EcrQTnpuWeUz();
    }

    public void setRippleColorResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46182oBR(i);
            if (this.f49260LdHgwGPDjtfZsNJM.m46135sNJMlCixm()) {
                return;
            }
            m46055EcrQTnpuWeUz();
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1163ri
    public void setShapeAppearanceModel(C1028oi c1028oi) {
        this.f49260LdHgwGPDjtfZsNJM.setShapeAppearanceModel(c1028oi);
    }

    public void setShowMotionSpec(D8 d8) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46162wGPDjtf(d8);
        }
    }

    public void setShowMotionSpecResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46084QTnpuWeUzyhKqkF(i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(zyhkqkfvox.m46105x1ca0eae6() ? null : charSequence, bufferType);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox2 = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox2 != null) {
            zyhkqkfvox2.m46202ixm(charSequence);
        }
    }

    public void setTextAppearance(Pl pl) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46113oBRSAa(pl);
        }
        m46048RSAaY();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46107TnpuWeUzyh(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46179xfc7664fc(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46093YbLdHgwGPDjt(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
        }
        m46048RSAaY();
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46072EcrQTnpuWeUzy(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46131YbLdHgwGPDjtfZsNJM(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int[] m46045DjtfZs() {
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.f49253eUzyhK) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.f49251XoBRSAaYbLdHgw) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.f49258Cixm) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.f49253eUzyhK) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.f49251XoBRSAaYbLdHgw) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.f49258Cixm) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m46046EcrQTnpuWeU() {
        setOutlineProvider(new EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m46047VOXoBRSAa() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox;
        if (TextUtils.isEmpty(getText()) || (zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM) == null) {
            return;
        }
        int iM46126XoBRSAaYbLdH = (int) (zyhkqkfvox.m46126XoBRSAaYbLdH() + this.f49260LdHgwGPDjtfZsNJM.m46189hKqkFVOX() + this.f49260LdHgwGPDjtfZsNJM.m46177bLdHgwGPDjtfZs());
        int iM46079sNJMl = (int) (this.f49260LdHgwGPDjtfZsNJM.m46079sNJMl() + this.f49260LdHgwGPDjtfZsNJM.m46159fZsNJMlCixm() + this.f49260LdHgwGPDjtfZsNJM.m46195oBRSAaYbLdHgwGPD());
        if (this.f49263jtfZsNJMlC != null) {
            Rect rect = new Rect();
            this.f49263jtfZsNJMlC.getPadding(rect);
            iM46079sNJMl += rect.left;
            iM46126XoBRSAaYbLdH += rect.right;
        }
        setPaddingRelative(iM46079sNJMl, getPaddingTop(), iM46126XoBRSAaYbLdH, getPaddingBottom());
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m46048RSAaY() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            paint.drawableState = zyhkqkfvox.getState();
        }
        Pl textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m18556EcrQTnpuWeU(getContext(), paint, this.f49262Cixm);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m46049lCixm() {
        if (this.f49263jtfZsNJMlC != null) {
            this.f49263jtfZsNJMlC = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m46064hKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m46050sNJMlCixm(com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox) {
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46087VOXoBRSAa(null);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m46051DjtfZsNJMl() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        return zyhkqkfvox != null && zyhkqkfvox.m46165vIEcr();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m46052RSAaYbLdHgwGP(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context, attributeSet, AbstractC1294ue.Chip, i, f49243x6428a58a, new int[0]);
        this.f49255OXoBRSAa = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_ensureMinTouchTargetSize, false);
        this.f49248OXoBRS = (int) Math.ceil(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipMinTouchTargetSize, X4.m19327oBRSAaY(context)));
        typedArrayM20378lCixm.recycle();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m46053qkFVOXoB(int i) {
        this.f49248OXoBRS = i;
        if (!m46061xm()) {
            if (this.f49263jtfZsNJMlC != null) {
                m46049lCixm();
            } else {
                m46064hKqkFVOX();
            }
            return false;
        }
        int iMax = Math.max(0, i - this.f49260LdHgwGPDjtfZsNJM.getIntrinsicHeight());
        int iMax2 = Math.max(0, i - this.f49260LdHgwGPDjtfZsNJM.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f49263jtfZsNJMlC != null) {
                m46049lCixm();
            } else {
                m46064hKqkFVOX();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f49263jtfZsNJMlC != null) {
            Rect rect = new Rect();
            this.f49263jtfZsNJMlC.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                m46064hKqkFVOX();
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        m46063zyhKqkFVOX(i2, i3, i2, i3);
        m46064hKqkFVOX();
        return true;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m46054ixm() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f49246lCixm;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.f49257sNJMlCixm) {
            this.f49261VOXoBRSAaYb.m5750Cixm(1, 1);
        }
        return z;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m46055EcrQTnpuWeUz() {
        this.f49252zyhKqkFVO = new RippleDrawable(AbstractC0323Sf.m18831zyhKqkFVOX(this.f49260LdHgwGPDjtfZsNJM.m46173oBRSAaYbLdHgwGPDj()), getBackgroundDrawable(), null);
        this.f49260LdHgwGPDjtfZsNJM.m46089Cixm(false);
        setBackground(this.f49252zyhKqkFVO);
        m46047VOXoBRSAa();
    }

    @Override // com.google.android.material.chip.zyhKqkFVOX.InterfaceC0119zyhKqkFVOX
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo46056zyhKqkFVOX() {
        m46053qkFVOXoB(this.f49248OXoBRS);
        requestLayout();
        invalidateOutline();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m46057YbLdHgwGPDjtfZsN(com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox) {
        zyhkqkfvox.m46087VOXoBRSAa(this);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m46059zyhKq() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        return (zyhkqkfvox == null || zyhkqkfvox.m46175DjtfZsNJ() == null) ? false : true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m46060AaYbLdHgwGPDjtfZ() {
        if (m46059zyhKq() && m46051DjtfZsNJMl() && this.f49246lCixm != null) {
            ViewCompat.m4955kFVOXoBRSAaY(this, this.f49261VOXoBRSAaYb);
            this.f49257sNJMlCixm = true;
        } else {
            ViewCompat.m4955kFVOXoBRSAaY(this, null);
            this.f49257sNJMlCixm = false;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m46061xm() {
        return this.f49255OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m46062OXoBRSAaYbL() {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        return zyhkqkfvox != null && zyhkqkfvox.m46081RSAaYbLdHg();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m46063zyhKqkFVOX(int i, int i2, int i3, int i4) {
        this.f49263jtfZsNJMlC = new InsetDrawable((Drawable) this.f49260LdHgwGPDjtfZsNJM, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m46064hKqkFVOX() {
        m46055EcrQTnpuWeUz();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        int i2 = f49243x6428a58a;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        this.f49249zyhKq = new Rect();
        this.f49256YbLdHgwGPDjtfZsN = new RectF();
        this.f49262Cixm = new zyhKqkFVOX();
        Context context2 = getContext();
        m46058LdHgwGPDjtfZsNJM(attributeSet);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvoxM46065fZsNJMlCix = com.google.android.material.chip.zyhKqkFVOX.m46065fZsNJMlCix(context2, attributeSet, i, i2);
        m46052RSAaYbLdHgwGP(context2, attributeSet, i);
        setChipDrawable(zyhkqkfvoxM46065fZsNJMlCix);
        zyhkqkfvoxM46065fZsNJMlCix.m20947(getElevation());
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.Chip, i, i2, new int[0]);
        boolean zHasValue = typedArrayM20378lCixm.hasValue(AbstractC1294ue.Chip_shapeAppearance);
        typedArrayM20378lCixm.recycle();
        this.f49261VOXoBRSAaYb = new ixm(this);
        m46060AaYbLdHgwGPDjtfZ();
        if (!zHasValue) {
            m46046EcrQTnpuWeU();
        }
        setChecked(this.f49250EcrQTnpuWeU);
        setText(zyhkqkfvoxM46065fZsNJMlCix.m46123fZsNJMlCixm());
        setEllipsize(zyhkqkfvoxM46065fZsNJMlCix.m46119npuWeUzy());
        m46048RSAaY();
        if (!this.f49260LdHgwGPDjtfZsNJM.m46105x1ca0eae6()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m46047VOXoBRSAa();
        if (m46061xm()) {
            setMinHeight(this.f49248OXoBRS);
        }
        this.f49259YbLdHgw = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.dev47apps.obsdroidcam.㱅äჀo㮘Bᇧí㸽üᨮÎᚥÔẨýᬨR㘶SᙖA㵛Ñ㽷a㩪ê㫄ã㜰æ㷼Y㭢ÐጳbᙎÓ㨿Lጣd㥰Hᦕì
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Chip.m46036EcrQTnpuWeUzy(this.f23308zyhKqkFVOX, compoundButton, z);
            }
        });
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46176(z);
        }
        m46060AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m46058LdHgwGPDjtfZsNJM(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException(QoFXof.BjdAoa);
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46187ZsNJMlCi(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46196XoB(z);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46134x1804d471(i);
        }
        m46048RSAaY();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        com.google.android.material.chip.zyhKqkFVOX zyhkqkfvox = this.f49260LdHgwGPDjtfZsNJM;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.m46134x1804d471(i);
        }
        m46048RSAaY();
    }
}
