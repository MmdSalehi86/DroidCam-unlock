package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.TextViewCompat;
import com.dev47apps.obsdroidcam.AbstractC0629fm;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl;
import com.dev47apps.obsdroidcam.C0295Pb;
import com.dev47apps.obsdroidcam.C0439ba;
import com.dev47apps.obsdroidcam.C1772x24f88646;
import com.dev47apps.obsdroidcam.C2064eUzyh;
import com.dev47apps.obsdroidcam.hKqkFVOXoBR;
import com.dev47apps.obsdroidcam.kFVOXoBRSAaYb;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.textfield.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class zyhKqkFVOX extends LinearLayout {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final RSAaYb f49622lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final TextView f49623xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public CharSequence f49624OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final AccessibilityManager f49625zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final LinkedHashSet f49626EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CheckableImageButton f49627VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ColorStateList f49628RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public PorterDuff.Mode f49629XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final CheckableImageButton f49630zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f49631eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f49632ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final TextInputLayout.qkFVOXoBRSAaY f49633x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public ImageView.ScaleType f49634OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public AccessibilityManager.TouchExplorationStateChangeListener f49635YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public EditText f49636sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ColorStateList f49637Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final FrameLayout f49638EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public View.OnLongClickListener f49639YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public PorterDuff.Mode f49640LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f49641VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final TextWatcher f49642Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public View.OnLongClickListener f49643jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TextInputLayout f49644hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.textfield.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements TextInputLayout.qkFVOXoBRSAaY {
        public EcrQTnpuWeUzy() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.qkFVOXoBRSAaY
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo46476zyhKqkFVOX(TextInputLayout textInputLayout) {
            if (zyhKqkFVOX.this.f49636sNJMlCixm == textInputLayout.getEditText()) {
                return;
            }
            if (zyhKqkFVOX.this.f49636sNJMlCixm != null) {
                zyhKqkFVOX.this.f49636sNJMlCixm.removeTextChangedListener(zyhKqkFVOX.this.f49642Cixm);
                if (zyhKqkFVOX.this.f49636sNJMlCixm.getOnFocusChangeListener() == zyhKqkFVOX.this.m46520qkFVOXoB().mo22760oBRSAaY()) {
                    zyhKqkFVOX.this.f49636sNJMlCixm.setOnFocusChangeListener(null);
                }
            }
            zyhKqkFVOX.this.f49636sNJMlCixm = textInputLayout.getEditText();
            if (zyhKqkFVOX.this.f49636sNJMlCixm != null) {
                zyhKqkFVOX.this.f49636sNJMlCixm.addTextChangedListener(zyhKqkFVOX.this.f49642Cixm);
            }
            zyhKqkFVOX.this.m46520qkFVOXoB().mo18445zyhKq(zyhKqkFVOX.this.f49636sNJMlCixm);
            zyhKqkFVOX zyhkqkfvox = zyhKqkFVOX.this;
            zyhkqkfvox.m46485RSAaYbLdHg(zyhkqkfvox.m46520qkFVOXoB());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final zyhKqkFVOX f49646EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f49647RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f49648ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SparseArray f49649zyhKqkFVOX = new SparseArray();

        public RSAaYb(zyhKqkFVOX zyhkqkfvox, TintTypedArray tintTypedArray) {
            this.f49646EcrQTnpuWeUzy = zyhkqkfvox;
            this.f49648ixm = tintTypedArray.m1536zyhKq(AbstractC1294ue.TextInputLayout_endIconDrawable, 0);
            this.f49647RSAaYb = tintTypedArray.m1536zyhKq(AbstractC1294ue.TextInputLayout_passwordToggleDrawable, 0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AbstractC2309tfZsNJMl m46555EcrQTnpuWeUzy(int i) {
            if (i == -1) {
                return new C2064eUzyh(this.f49646EcrQTnpuWeUzy);
            }
            if (i == 0) {
                return new C0439ba(this.f49646EcrQTnpuWeUzy);
            }
            if (i == 1) {
                return new C0295Pb(this.f49646EcrQTnpuWeUzy, this.f49647RSAaYb);
            }
            if (i == 2) {
                return new hKqkFVOXoBR(this.f49646EcrQTnpuWeUzy);
            }
            if (i == 3) {
                return new C1772x24f88646(this.f49646EcrQTnpuWeUzy);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public AbstractC2309tfZsNJMl m46556ixm(int i) {
            AbstractC2309tfZsNJMl abstractC2309tfZsNJMl = (AbstractC2309tfZsNJMl) this.f49649zyhKqkFVOX.get(i);
            if (abstractC2309tfZsNJMl != null) {
                return abstractC2309tfZsNJMl;
            }
            AbstractC2309tfZsNJMl abstractC2309tfZsNJMlM46555EcrQTnpuWeUzy = m46555EcrQTnpuWeUzy(i);
            this.f49649zyhKqkFVOX.append(i, abstractC2309tfZsNJMlM46555EcrQTnpuWeUzy);
            return abstractC2309tfZsNJMlM46555EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements View.OnAttachStateChangeListener {
        public ixm() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            zyhKqkFVOX.this.m46540qkFVOXoBRSAaY();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            zyhKqkFVOX.this.m46529YbLdHgw();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
    public class C0123zyhKqkFVOX extends AbstractC0629fm {
        public C0123zyhKqkFVOX() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            zyhKqkFVOX.this.m46520qkFVOXoB().mo22756zyhKqkFVOX(editable);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC0629fm, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            zyhKqkFVOX.this.m46520qkFVOXoB().mo18437EcrQTnpuWeUzy(charSequence, i, i2, i3);
        }
    }

    public zyhKqkFVOX(TextInputLayout textInputLayout, TintTypedArray tintTypedArray) {
        super(textInputLayout.getContext());
        this.f49632ZsNJMlCixm = 0;
        this.f49626EcrQTnpuWeU = new LinkedHashSet();
        this.f49642Cixm = new C0123zyhKqkFVOX();
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
        this.f49633x6428a58a = ecrQTnpuWeUzy;
        this.f49625zyhKq = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f49644hKqkFVOX = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f49638EcrQTnpuWeUz = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM46499lCixm = m46499lCixm(this, layoutInflaterFrom, AbstractC1024oe.text_input_error_icon);
        this.f49627VOXoBRSAa = checkableImageButtonM46499lCixm;
        CheckableImageButton checkableImageButtonM46499lCixm2 = m46499lCixm(frameLayout, layoutInflaterFrom, AbstractC1024oe.text_input_end_icon);
        this.f49630zyhKqkFVO = checkableImageButtonM46499lCixm2;
        this.f49622lCixm = new RSAaYb(this, tintTypedArray);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f49623xb13f1487 = appCompatTextView;
        m46534LdHgwGPDjtfZsNJM(tintTypedArray);
        m46505RSAaY(tintTypedArray);
        m46547jtfZsNJMlC(tintTypedArray);
        frameLayout.addView(checkableImageButtonM46499lCixm2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM46499lCixm);
        textInputLayout.m46416fZsNJMl(ecrQTnpuWeUzy);
        addOnAttachStateChangeListener(new ixm());
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m46483vIEcrQTnpuWeU(boolean z) {
        if (m46490lCixm() != z) {
            this.f49630zyhKqkFVO.setVisibility(z ? 0 : 8);
            m46550oBRSAaYbLdHgwGPD();
            m46543Cixm();
            this.f49644hKqkFVOX.m46471oBRSAaYb();
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m46484yhKqkFVOX() {
        int visibility = this.f49623xb13f1487.getVisibility();
        int i = (this.f49624OXoBRS == null || this.f49641VOXoBRSAaYb) ? 8 : 0;
        if (visibility != i) {
            m46520qkFVOXoB().mo22759zyhKqkFVOX(i == 0);
        }
        m46550oBRSAaYbLdHgwGPD();
        this.f49623xb13f1487.setVisibility(i);
        this.f49644hKqkFVOX.m46471oBRSAaYb();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m46485RSAaYbLdHg(AbstractC2309tfZsNJMl abstractC2309tfZsNJMl) {
        if (this.f49636sNJMlCixm == null) {
            return;
        }
        if (abstractC2309tfZsNJMl.mo22760oBRSAaY() != null) {
            this.f49636sNJMlCixm.setOnFocusChangeListener(abstractC2309tfZsNJMl.mo22760oBRSAaY());
        }
        if (abstractC2309tfZsNJMl.mo22758qkFVOXoBRSAaY() != null) {
            this.f49630zyhKqkFVO.setOnFocusChangeListener(abstractC2309tfZsNJMl.mo22758qkFVOXoBRSAaY());
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m46486yhKqkFVOXoB() {
        this.f49627VOXoBRSAa.setVisibility(m46514DjtfZsNJMl() != null && this.f49644hKqkFVOX.m46417xb13f1487() && this.f49644hKqkFVOX.m46454MlCixm() ? 0 : 8);
        m46550oBRSAaYbLdHgwGPD();
        m46543Cixm();
        if (m46503VOXoBRSAa()) {
            return;
        }
        this.f49644hKqkFVOX.m46471oBRSAaYb();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public CharSequence m46487DjtfZs() {
        return this.f49630zyhKqkFVO.getContentDescription();
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void m46488hKqkFVOXoB(Drawable drawable) {
        this.f49630zyhKqkFVO.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m46489fZsNJMlCixm(AbstractC2309tfZsNJMl abstractC2309tfZsNJMl) {
        abstractC2309tfZsNJMl.mo18442DjtfZsNJMl();
        this.f49635YbLdHgwGPDjtfZsN = abstractC2309tfZsNJMl.mo23443puWeUzyhK();
        m46540qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m46490lCixm() {
        return this.f49638EcrQTnpuWeUz.getVisibility() == 0 && this.f49630zyhKqkFVO.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public void m46491EcrQTnpuW(int i) {
        m46488hKqkFVOXoB(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m46492(int i) {
        m46519Cixm(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
        m46510eUzyhK();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public void m46493x30d4d93a(ColorStateList colorStateList) {
        this.f49637Cixm = colorStateList;
        kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, colorStateList, this.f49629XoBRSAaYbLdHgw);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m46494fZsNJMl(int i) {
        Iterator it = this.f49626EcrQTnpuWeU.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m46495xb13f1487(boolean z) {
        this.f49630zyhKqkFVO.setCheckable(z);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m46496EcrQTnpuWeU() {
        return this.f49632ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m46497Cixm(PorterDuff.Mode mode) {
        if (this.f49640LdHgwGPDjtfZsNJM != mode) {
            this.f49640LdHgwGPDjtfZsNJM = mode;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49627VOXoBRSAa, this.f49628RSAaY, mode);
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m46498OXoBRS(boolean z) {
        this.f49630zyhKqkFVO.setActivated(z);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final CheckableImageButton m46499lCixm(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(AbstractC1114qe.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        kFVOXoBRSAaYb.m22651oBRSAaY(checkableImageButton);
        if (AbstractC0962n5.m20826qkFVOXoBRSAaY(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public void m46500AaYbLdH(PorterDuff.Mode mode) {
        this.f49629XoBRSAaYbLdHgw = mode;
        kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm, mode);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m46501zyhKq(int i) {
        m46517YbLdHgwGPDjtfZsN(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m46502EcrQTnpuWeU(boolean z) {
        this.f49641VOXoBRSAaYb = z;
        m46484yhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m46503VOXoBRSAa() {
        return this.f49632ZsNJMlCixm != 0;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m46504LdHgwGPDjtfZ(ImageView.ScaleType scaleType) {
        this.f49634OXoBRSAa = scaleType;
        kFVOXoBRSAaYb.m22644fZsNJMl(this.f49630zyhKqkFVO, scaleType);
        kFVOXoBRSAaYb.m22644fZsNJMl(this.f49627VOXoBRSAa, scaleType);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m46505RSAaY(TintTypedArray tintTypedArray) {
        int i = AbstractC1294ue.TextInputLayout_passwordToggleEnabled;
        if (!tintTypedArray.m1529DjtfZsNJMl(i)) {
            int i2 = AbstractC1294ue.TextInputLayout_endIconTint;
            if (tintTypedArray.m1529DjtfZsNJMl(i2)) {
                this.f49637Cixm = AbstractC0962n5.m20820EcrQTnpuWeUzy(getContext(), tintTypedArray, i2);
            }
            int i3 = AbstractC1294ue.TextInputLayout_endIconTintMode;
            if (tintTypedArray.m1529DjtfZsNJMl(i3)) {
                this.f49629XoBRSAaYbLdHgw = AbstractC1531zq.m22046lCixm(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i3, -1), null);
            }
        }
        int i4 = AbstractC1294ue.TextInputLayout_endIconMode;
        if (tintTypedArray.m1529DjtfZsNJMl(i4)) {
            m46515x6428a58a(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i4, 0));
            int i5 = AbstractC1294ue.TextInputLayout_endIconContentDescription;
            if (tintTypedArray.m1529DjtfZsNJMl(i5)) {
                m46522sNJMlCixm(tintTypedArray.m1526EcrQTnpuWeU(i5));
            }
            m46495xb13f1487(tintTypedArray.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_endIconCheckable, true));
        } else if (tintTypedArray.m1529DjtfZsNJMl(i)) {
            int i6 = AbstractC1294ue.TextInputLayout_passwordToggleTint;
            if (tintTypedArray.m1529DjtfZsNJMl(i6)) {
                this.f49637Cixm = AbstractC0962n5.m20820EcrQTnpuWeUzy(getContext(), tintTypedArray, i6);
            }
            int i7 = AbstractC1294ue.TextInputLayout_passwordToggleTintMode;
            if (tintTypedArray.m1529DjtfZsNJMl(i7)) {
                this.f49629XoBRSAaYbLdHgw = AbstractC1531zq.m22046lCixm(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i7, -1), null);
            }
            m46515x6428a58a(tintTypedArray.m1534zyhKqkFVOX(i, false) ? 1 : 0);
            m46522sNJMlCixm(tintTypedArray.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_passwordToggleContentDescription));
        }
        m46546Cixm(tintTypedArray.m1538jtfZsNJMlC(AbstractC1294ue.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(AbstractC0934me.mtrl_min_touch_target_size)));
        int i8 = AbstractC1294ue.TextInputLayout_endIconScaleType;
        if (tintTypedArray.m1529DjtfZsNJMl(i8)) {
            m46504LdHgwGPDjtfZ(kFVOXoBRSAaYb.m22642EcrQTnpuWeUzy(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i8, -1)));
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m46506XoBRSAaYbLdHgw() {
        kFVOXoBRSAaYb.m22643RSAaYb(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m46507zyhKqkFVO() {
        return m46503VOXoBRSAa() && this.f49630zyhKqkFVO.isChecked();
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void m46508kFVOXoBRSAaY(int i) {
        m46542JMlC(i != 0 ? getResources().getText(i) : null);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public CharSequence m46509lCixm() {
        return this.f49630zyhKqkFVO.getContentDescription();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m46510eUzyhK() {
        kFVOXoBRSAaYb.m22643RSAaYb(this.f49644hKqkFVOX, this.f49627VOXoBRSAa, this.f49628RSAaY);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m46511SAaYbLdH(View.OnLongClickListener onLongClickListener) {
        this.f49643jtfZsNJMlC = onLongClickListener;
        kFVOXoBRSAaYb.m22645lCixm(this.f49627VOXoBRSAa, onLongClickListener);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean m46512ZsNJMlCixm() {
        return this.f49627VOXoBRSAa.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public CharSequence m46513sNJMlCixm() {
        return this.f49624OXoBRS;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Drawable m46514DjtfZsNJMl() {
        return this.f49627VOXoBRSAa.getDrawable();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m46515x6428a58a(int i) {
        if (this.f49632ZsNJMlCixm == i) {
            return;
        }
        m46533sNJMlC(m46520qkFVOXoB());
        int i2 = this.f49632ZsNJMlCixm;
        this.f49632ZsNJMlCixm = i;
        m46494fZsNJMl(i2);
        m46483vIEcrQTnpuWeU(i != 0);
        AbstractC2309tfZsNJMl abstractC2309tfZsNJMlM46520qkFVOXoB = m46520qkFVOXoB();
        m46501zyhKq(m46525ixm(abstractC2309tfZsNJMlM46520qkFVOXoB));
        m46545VOXoBRSAaYb(abstractC2309tfZsNJMlM46520qkFVOXoB.mo18444ixm());
        m46495xb13f1487(abstractC2309tfZsNJMlM46520qkFVOXoB.mo18438DjtfZs());
        if (!abstractC2309tfZsNJMlM46520qkFVOXoB.mo23434lCixm(this.f49644hKqkFVOX.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f49644hKqkFVOX.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        m46489fZsNJMlCixm(abstractC2309tfZsNJMlM46520qkFVOXoB);
        m46536ixm(abstractC2309tfZsNJMlM46520qkFVOXoB.mo18446jtfZsNJMlC());
        EditText editText = this.f49636sNJMlCixm;
        if (editText != null) {
            abstractC2309tfZsNJMlM46520qkFVOXoB.mo18445zyhKq(editText);
            m46485RSAaYbLdHg(abstractC2309tfZsNJMlM46520qkFVOXoB);
        }
        kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm, this.f49629XoBRSAaYbLdHgw);
        m46516OXoBRSAa(true);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m46516OXoBRSAa(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC2309tfZsNJMl abstractC2309tfZsNJMlM46520qkFVOXoB = m46520qkFVOXoB();
        boolean z3 = true;
        if (!abstractC2309tfZsNJMlM46520qkFVOXoB.mo18438DjtfZs() || (zIsChecked = this.f49630zyhKqkFVO.isChecked()) == abstractC2309tfZsNJMlM46520qkFVOXoB.mo18443qkFVOXoB()) {
            z2 = false;
        } else {
            this.f49630zyhKqkFVO.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!abstractC2309tfZsNJMlM46520qkFVOXoB.mo23432fZsNJMl() || (zIsActivated = this.f49630zyhKqkFVO.isActivated()) == abstractC2309tfZsNJMlM46520qkFVOXoB.mo23444YbLdHgwGPDjtfZsN()) {
            z3 = z2;
        } else {
            m46498OXoBRS(!zIsActivated);
        }
        if (z || z3) {
            m46506XoBRSAaYbLdHgw();
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m46517YbLdHgwGPDjtfZsN(Drawable drawable) {
        this.f49630zyhKqkFVO.setImageDrawable(drawable);
        if (drawable != null) {
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm, this.f49629XoBRSAaYbLdHgw);
            m46506XoBRSAaYbLdHgw();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int m46518RSAaYbLdHgwGP() {
        return this.f49631eUzyhK;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m46519Cixm(Drawable drawable) {
        this.f49627VOXoBRSAa.setImageDrawable(drawable);
        m46486yhKqkFVOXoB();
        kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49627VOXoBRSAa, this.f49628RSAaY, this.f49640LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public AbstractC2309tfZsNJMl m46520qkFVOXoB() {
        return this.f49622lCixm.m46556ixm(this.f49632ZsNJMlCixm);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m46521HgwGPDjtf(boolean z) {
        if (!z || m46537zyhKq() == null) {
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm, this.f49629XoBRSAaYbLdHgw);
            return;
        }
        Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(m46537zyhKq()).mutate();
        drawableMutate.setTint(this.f49644hKqkFVOX.getErrorCurrentTextColors());
        this.f49630zyhKqkFVO.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m46522sNJMlCixm(CharSequence charSequence) {
        if (m46487DjtfZs() != charSequence) {
            this.f49630zyhKqkFVO.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m46523Cixm() {
        m46486yhKqkFVOXoB();
        m46510eUzyhK();
        m46506XoBRSAaYbLdHgw();
        if (m46520qkFVOXoB().mo23442ixm()) {
            m46521HgwGPDjtf(this.f49644hKqkFVOX.m46454MlCixm());
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public void m46524xm(int i) {
        TextViewCompat.m5664zyhKq(this.f49623xb13f1487, i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m46525ixm(AbstractC2309tfZsNJMl abstractC2309tfZsNJMl) {
        int i = this.f49622lCixm.f49648ixm;
        return i == 0 ? abstractC2309tfZsNJMl.mo18439RSAaYb() : i;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public TextView m46526EcrQTnpuWeUz() {
        return this.f49623xb13f1487;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m46527YbLdHgwG(PorterDuff.Mode mode) {
        if (this.f49629XoBRSAaYbLdHgw != mode) {
            this.f49629XoBRSAaYbLdHgw = mode;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, this.f49637Cixm, mode);
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public void m46528qkFVOXoB(ColorStateList colorStateList) {
        this.f49623xb13f1487.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m46529YbLdHgw() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f49635YbLdHgwGPDjtfZsN;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f49625zyhKq) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m46530puWeUzyhK() {
        this.f49630zyhKqkFVO.performClick();
        this.f49630zyhKqkFVO.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public void m46531zyhK(ColorStateList colorStateList) {
        if (this.f49628RSAaY != colorStateList) {
            this.f49628RSAaY = colorStateList;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49627VOXoBRSAa, colorStateList, this.f49640LdHgwGPDjtfZsNJM);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public CheckableImageButton m46532YbLdHgwGPDjtfZsN() {
        if (m46512ZsNJMlCixm()) {
            return this.f49627VOXoBRSAa;
        }
        if (m46503VOXoBRSAa() && m46490lCixm()) {
            return this.f49630zyhKqkFVO;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m46533sNJMlC(AbstractC2309tfZsNJMl abstractC2309tfZsNJMl) {
        m46529YbLdHgw();
        this.f49635YbLdHgwGPDjtfZsN = null;
        abstractC2309tfZsNJMl.mo18440lCixm();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m46534LdHgwGPDjtfZsNJM(TintTypedArray tintTypedArray) {
        int i = AbstractC1294ue.TextInputLayout_errorIconTint;
        if (tintTypedArray.m1529DjtfZsNJMl(i)) {
            this.f49628RSAaY = AbstractC0962n5.m20820EcrQTnpuWeUzy(getContext(), tintTypedArray, i);
        }
        int i2 = AbstractC1294ue.TextInputLayout_errorIconTintMode;
        if (tintTypedArray.m1529DjtfZsNJMl(i2)) {
            this.f49640LdHgwGPDjtfZsNJM = AbstractC1531zq.m22046lCixm(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i2, -1), null);
        }
        int i3 = AbstractC1294ue.TextInputLayout_errorIconDrawable;
        if (tintTypedArray.m1529DjtfZsNJMl(i3)) {
            m46519Cixm(tintTypedArray.m1539qkFVOXoBRSAaY(i3));
        }
        this.f49627VOXoBRSAa.setContentDescription(getResources().getText(AbstractC1159re.error_icon_content_description));
        this.f49627VOXoBRSAa.setImportantForAccessibility(2);
        this.f49627VOXoBRSAa.setClickable(false);
        this.f49627VOXoBRSAa.setPressable(false);
        this.f49627VOXoBRSAa.setCheckable(false);
        this.f49627VOXoBRSAa.setFocusable(false);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m46535MlCixm(View.OnClickListener onClickListener) {
        kFVOXoBRSAaYb.m22647puWeUzyhK(this.f49627VOXoBRSAa, onClickListener, this.f49643jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m46536ixm(View.OnClickListener onClickListener) {
        kFVOXoBRSAaYb.m22647puWeUzyhK(this.f49630zyhKqkFVO, onClickListener, this.f49639YbLdHgw);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public Drawable m46537zyhKq() {
        return this.f49630zyhKqkFVO.getDrawable();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public ColorStateList m46538AaYbLdHgwGPDjtfZ() {
        return this.f49623xb13f1487.getTextColors();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Drawable m46539xm() {
        return this.f49630zyhKqkFVO.getDrawable();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m46540qkFVOXoBRSAaY() {
        if (this.f49635YbLdHgwGPDjtfZsN == null || this.f49625zyhKq == null || !isAttachedToWindow()) {
            return;
        }
        this.f49625zyhKq.addTouchExplorationStateChangeListener(this.f49635YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public CheckableImageButton m46541OXoBRSAaYbL() {
        return this.f49630zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m46542JMlC(CharSequence charSequence) {
        this.f49630zyhKqkFVO.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m46543Cixm() {
        if (this.f49644hKqkFVOX.f49593LdHgwGPDjtfZsNJM == null) {
            return;
        }
        this.f49623xb13f1487.setPaddingRelative(getContext().getResources().getDimensionPixelSize(AbstractC0934me.material_input_text_to_prefix_suffix_padding), this.f49644hKqkFVOX.f49593LdHgwGPDjtfZsNJM.getPaddingTop(), (m46490lCixm() || m46512ZsNJMlCixm()) ? 0 : this.f49644hKqkFVOX.f49593LdHgwGPDjtfZsNJM.getPaddingEnd(), this.f49644hKqkFVOX.f49593LdHgwGPDjtfZsNJM.getPaddingBottom());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ImageView.ScaleType m46544zyhKqkFVOX() {
        return this.f49634OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m46545VOXoBRSAaYb(int i) {
        m46522sNJMlCixm(i != 0 ? getResources().getText(i) : null);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m46546Cixm(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.f49631eUzyhK) {
            this.f49631eUzyhK = i;
            kFVOXoBRSAaYb.m22650qkFVOXoBRSAaY(this.f49630zyhKqkFVO, i);
            kFVOXoBRSAaYb.m22650qkFVOXoBRSAaY(this.f49627VOXoBRSAa, i);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m46547jtfZsNJMlC(TintTypedArray tintTypedArray) {
        this.f49623xb13f1487.setVisibility(8);
        this.f49623xb13f1487.setId(AbstractC1024oe.textinput_suffix_text);
        this.f49623xb13f1487.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f49623xb13f1487.setAccessibilityLiveRegion(1);
        m46524xm(tintTypedArray.m1536zyhKq(AbstractC1294ue.TextInputLayout_suffixTextAppearance, 0));
        int i = AbstractC1294ue.TextInputLayout_suffixTextColor;
        if (tintTypedArray.m1529DjtfZsNJMl(i)) {
            m46528qkFVOXoB(tintTypedArray.m1532ixm(i));
        }
        m46551oBRSAaYb(tintTypedArray.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_suffixText));
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m46548Cixm(View.OnLongClickListener onLongClickListener) {
        this.f49639YbLdHgw = onLongClickListener;
        kFVOXoBRSAaYb.m22645lCixm(this.f49630zyhKqkFVO, onLongClickListener);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void m46549tfZsNJMlCixm(ColorStateList colorStateList) {
        if (this.f49637Cixm != colorStateList) {
            this.f49637Cixm = colorStateList;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f49644hKqkFVOX, this.f49630zyhKqkFVO, colorStateList, this.f49629XoBRSAaYbLdHgw);
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m46550oBRSAaYbLdHgwGPD() {
        this.f49638EcrQTnpuWeUz.setVisibility((this.f49630zyhKqkFVO.getVisibility() != 0 || m46512ZsNJMlCixm()) ? 8 : 0);
        setVisibility((m46490lCixm() || m46512ZsNJMlCixm() || ((this.f49624OXoBRS == null || this.f49641VOXoBRSAaYb) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public void m46551oBRSAaYb(CharSequence charSequence) {
        this.f49624OXoBRS = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f49623xb13f1487.setText(charSequence);
        m46484yhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public void m46552jtfZsNJMl(boolean z) {
        if (z && this.f49632ZsNJMlCixm != 1) {
            m46515x6428a58a(1);
        } else {
            if (z) {
                return;
            }
            m46515x6428a58a(0);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m46553hKqkFVOX() {
        return getPaddingEnd() + this.f49623xb13f1487.getPaddingEnd() + ((m46490lCixm() || m46512ZsNJMlCixm()) ? this.f49630zyhKqkFVO.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f49630zyhKqkFVO.getLayoutParams()).getMarginStart() : 0);
    }
}
