package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.TintTypedArray;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ImageView f769lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f770xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public LayoutInflater f771OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Drawable f772EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public RadioButton f773VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TextView f774RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Context f775XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ImageView f776zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f777eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public LinearLayout f778ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Drawable f779OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f780Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ImageView f781EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f782YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public CheckBox f783LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public TextView f784jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public MenuItemImpl f785hKqkFVOX;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f771OXoBRS == null) {
            this.f771OXoBRS = LayoutInflater.from(getContext());
        }
        return this.f771OXoBRS;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f776zyhKqkFVO;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f769lCixm;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f769lCixm.getLayoutParams();
        rect.top += this.f769lCixm.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f785hKqkFVOX;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f772EcrQTnpuWeU);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f774RSAaY = textView;
        int i = this.f780Cixm;
        if (i != -1) {
            textView.setTextAppearance(this.f775XoBRSAaYbLdHgw, i);
        }
        this.f784jtfZsNJMlC = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f776zyhKqkFVO = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f779OXoBRSAa);
        }
        this.f769lCixm = (ImageView) findViewById(R.id.group_divider);
        this.f778ZsNJMlCixm = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f781EcrQTnpuWeUz != null && this.f777eUzyhK) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f781EcrQTnpuWeUz.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f773VOXoBRSAa == null && this.f783LdHgwGPDjtfZsNJM == null) {
            return;
        }
        if (this.f785hKqkFVOX.m824qkFVOXoB()) {
            if (this.f773VOXoBRSAa == null) {
                m744qkFVOXoBRSAaY();
            }
            compoundButton = this.f773VOXoBRSAa;
            view = this.f783LdHgwGPDjtfZsNJM;
        } else {
            if (this.f783LdHgwGPDjtfZsNJM == null) {
                m745oBRSAaY();
            }
            compoundButton = this.f783LdHgwGPDjtfZsNJM;
            view = this.f773VOXoBRSAa;
        }
        if (z) {
            compoundButton.setChecked(this.f785hKqkFVOX.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f783LdHgwGPDjtfZsNJM;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f773VOXoBRSAa;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f785hKqkFVOX.m824qkFVOXoB()) {
            if (this.f773VOXoBRSAa == null) {
                m744qkFVOXoBRSAaY();
            }
            compoundButton = this.f773VOXoBRSAa;
        } else {
            if (this.f783LdHgwGPDjtfZsNJM == null) {
                m745oBRSAaY();
            }
            compoundButton = this.f783LdHgwGPDjtfZsNJM;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f770xb13f1487 = z;
        this.f777eUzyhK = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f769lCixm;
        if (imageView != null) {
            imageView.setVisibility((this.f782YbLdHgw || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f785hKqkFVOX.m827EcrQTnpuWeUz() || this.f770xb13f1487;
        if (z || this.f777eUzyhK) {
            ImageView imageView = this.f781EcrQTnpuWeUz;
            if (imageView == null && drawable == null && !this.f777eUzyhK) {
                return;
            }
            if (imageView == null) {
                m743jtfZsNJMlC();
            }
            if (drawable == null && !this.f777eUzyhK) {
                this.f781EcrQTnpuWeUz.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f781EcrQTnpuWeUz;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f781EcrQTnpuWeUz.getVisibility() != 0) {
                this.f781EcrQTnpuWeUz.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f774RSAaY.getVisibility() != 8) {
                this.f774RSAaY.setVisibility(8);
            }
        } else {
            this.f774RSAaY.setText(charSequence);
            if (this.f774RSAaY.getVisibility() != 0) {
                this.f774RSAaY.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m740EcrQTnpuWeUzy(View view, int i) {
        LinearLayout linearLayout = this.f778ZsNJMlCixm;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo686RSAaYb(MenuItemImpl menuItemImpl, int i) {
        this.f785hKqkFVOX = menuItemImpl;
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setTitle(menuItemImpl.m817lCixm(this));
        setCheckable(menuItemImpl.isCheckable());
        m741puWeUzyhK(menuItemImpl.m818VOXoBRSAa(), menuItemImpl.m834qkFVOXoBRSAaY());
        setIcon(menuItemImpl.getIcon());
        setEnabled(menuItemImpl.isEnabled());
        setSubMenuArrowVisible(menuItemImpl.hasSubMenu());
        setContentDescription(menuItemImpl.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo689ixm() {
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m741puWeUzyhK(boolean z, char c) {
        int i = (z && this.f785hKqkFVOX.m818VOXoBRSAa()) ? 0 : 8;
        if (i == 0) {
            this.f784jtfZsNJMlC.setText(this.f785hKqkFVOX.m828puWeUzyhK());
        }
        if (this.f784jtfZsNJMlC.getVisibility() != i) {
            this.f784jtfZsNJMlC.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m742zyhKqkFVOX(View view) {
        m740EcrQTnpuWeUzy(view, -1);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m743jtfZsNJMlC() {
        ImageView imageView = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f781EcrQTnpuWeUz = imageView;
        m740EcrQTnpuWeUzy(imageView, 0);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m744qkFVOXoBRSAaY() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f773VOXoBRSAa = radioButton;
        m742zyhKqkFVOX(radioButton);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m745oBRSAaY() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f783LdHgwGPDjtfZsNJM = checkBox;
        m742zyhKqkFVOX(checkBox);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(getContext(), attributeSet, R.styleable.MenuView, i, 0);
        this.f772EcrQTnpuWeU = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.MenuView_android_itemBackground);
        this.f780Cixm = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f777eUzyhK = tintTypedArrayM1521xm.m1534zyhKqkFVOX(R.styleable.MenuView_preserveIconSpacing, false);
        this.f775XoBRSAaYbLdHgw = context;
        this.f779OXoBRSAa = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f782YbLdHgw = typedArrayObtainStyledAttributes.hasValue(0);
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        typedArrayObtainStyledAttributes.recycle();
    }
}
