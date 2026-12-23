package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.ActivityChooserModelClient {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ImageView f1064lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f1065xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f1066OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ActionProvider f1067EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final View f1068VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Drawable f1069RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final ViewTreeObserver.OnGlobalLayoutListener f1070XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final FrameLayout f1071zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public ListPopupWindow f1072eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int f1073ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f1074OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final DataSetObserver f1075Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Callbacks f1076EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f1077YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final FrameLayout f1078LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f1079VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ImageView f1080jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ActivityChooserViewAdapter f1081hKqkFVOX;

    public class ActivityChooserViewAdapter extends BaseAdapter {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f1087VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f1088RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f1089EcrQTnpuWeUz = 4;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f1090LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public ActivityChooserModel f1092hKqkFVOX;

        public ActivityChooserViewAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iM973jtfZsNJMlC = this.f1092hKqkFVOX.m973jtfZsNJMlC();
            if (!this.f1087VOXoBRSAa && this.f1092hKqkFVOX.m969puWeUzyhK() != null) {
                iM973jtfZsNJMlC--;
            }
            int iMin = Math.min(iM973jtfZsNJMlC, this.f1089EcrQTnpuWeUz);
            return this.f1090LdHgwGPDjtfZsNJM ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.f1087VOXoBRSAa && this.f1092hKqkFVOX.m969puWeUzyhK() != null) {
                i++;
            }
            return this.f1092hKqkFVOX.m975oBRSAaY(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.f1090LdHgwGPDjtfZsNJM && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(R.id.title)).setText(ActivityChooserView.this.getContext().getString(R.string.abc_activity_chooser_view_see_all));
                return viewInflate;
            }
            if (view == null || view.getId() != R.id.list_item) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(R.id.icon);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(R.id.title)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f1087VOXoBRSAa && i == 0 && this.f1088RSAaY) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ActivityChooserModel m985EcrQTnpuWeUzy() {
            return this.f1092hKqkFVOX;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m986RSAaYb() {
            return this.f1092hKqkFVOX.m965lCixm();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m987fZsNJMl(boolean z) {
            if (this.f1090LdHgwGPDjtfZsNJM != z) {
                this.f1090LdHgwGPDjtfZsNJM = z;
                notifyDataSetChanged();
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m988lCixm(boolean z, boolean z2) {
            if (this.f1087VOXoBRSAa == z && this.f1088RSAaY == z2) {
                return;
            }
            this.f1087VOXoBRSAa = z;
            this.f1088RSAaY = z2;
            notifyDataSetChanged();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ResolveInfo m989ixm() {
            return this.f1092hKqkFVOX.m969puWeUzyhK();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m990puWeUzyhK(int i) {
            if (this.f1089EcrQTnpuWeUz != i) {
                this.f1089EcrQTnpuWeUz = i;
                notifyDataSetChanged();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m991zyhKqkFVOX() {
            return this.f1092hKqkFVOX.m973jtfZsNJMlC();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m992jtfZsNJMlC() {
            int i = this.f1089EcrQTnpuWeUz;
            this.f1089EcrQTnpuWeUz = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            int iMax = 0;
            View view = null;
            for (int i2 = 0; i2 < count; i2++) {
                view = getView(i2, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.f1089EcrQTnpuWeUz = i;
            return iMax;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m993qkFVOXoBRSAaY(ActivityChooserModel activityChooserModel) {
            ActivityChooserModel activityChooserModelM985EcrQTnpuWeUzy = ActivityChooserView.this.f1081hKqkFVOX.m985EcrQTnpuWeUzy();
            if (activityChooserModelM985EcrQTnpuWeUzy != null && ActivityChooserView.this.isShown()) {
                activityChooserModelM985EcrQTnpuWeUzy.unregisterObserver(ActivityChooserView.this.f1075Cixm);
            }
            this.f1092hKqkFVOX = activityChooserModel;
            if (activityChooserModel != null && ActivityChooserView.this.isShown()) {
                activityChooserModel.registerObserver(ActivityChooserView.this.f1075Cixm);
            }
            notifyDataSetChanged();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m994oBRSAaY() {
            return this.f1087VOXoBRSAa;
        }
    }

    public class Callbacks implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public Callbacks() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1071zyhKqkFVO) {
                if (view != activityChooserView.f1078LdHgwGPDjtfZsNJM) {
                    throw new IllegalArgumentException();
                }
                activityChooserView.f1077YbLdHgw = false;
                activityChooserView.m981RSAaYb(activityChooserView.f1066OXoBRS);
                return;
            }
            activityChooserView.m983zyhKqkFVOX();
            Intent intentM961EcrQTnpuWeUzy = ActivityChooserView.this.f1081hKqkFVOX.m985EcrQTnpuWeUzy().m961EcrQTnpuWeUzy(ActivityChooserView.this.f1081hKqkFVOX.m985EcrQTnpuWeUzy().m974qkFVOXoBRSAaY(ActivityChooserView.this.f1081hKqkFVOX.m989ixm()));
            if (intentM961EcrQTnpuWeUzy != null) {
                intentM961EcrQTnpuWeUzy.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentM961EcrQTnpuWeUzy);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m995zyhKqkFVOX();
            ActionProvider actionProvider = ActivityChooserView.this.f1067EcrQTnpuWeU;
            if (actionProvider != null) {
                actionProvider.m4782YbLdHgwGPDjtfZsN(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            int itemViewType = ((ActivityChooserViewAdapter) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m981RSAaYb(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.m983zyhKqkFVOX();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (activityChooserView.f1077YbLdHgw) {
                if (i > 0) {
                    activityChooserView.f1081hKqkFVOX.m985EcrQTnpuWeUzy().m966RSAaYbLdHgwGP(i);
                    return;
                }
                return;
            }
            if (!activityChooserView.f1081hKqkFVOX.m994oBRSAaY()) {
                i++;
            }
            Intent intentM961EcrQTnpuWeUzy = ActivityChooserView.this.f1081hKqkFVOX.m985EcrQTnpuWeUzy().m961EcrQTnpuWeUzy(i);
            if (intentM961EcrQTnpuWeUzy != null) {
                intentM961EcrQTnpuWeUzy.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentM961EcrQTnpuWeUzy);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1071zyhKqkFVO) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f1081hKqkFVOX.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f1077YbLdHgw = true;
                activityChooserView2.m981RSAaYb(activityChooserView2.f1066OXoBRS);
            }
            return true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m995zyhKqkFVOX() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f1074OXoBRSAa;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }
    }

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static final int[] f1094hKqkFVOX = {android.R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray tintTypedArrayM1519lCixm = TintTypedArray.m1519lCixm(context, attributeSet, f1094hKqkFVOX);
            setBackgroundDrawable(tintTypedArrayM1519lCixm.m1539qkFVOXoBRSAaY(0));
            tintTypedArrayM1519lCixm.m1537AaYbLdHgwGPDjtfZ();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserModel getDataModel() {
        return this.f1081hKqkFVOX.m985EcrQTnpuWeUzy();
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.f1072eUzyhK == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f1072eUzyhK = listPopupWindow;
            listPopupWindow.mo1114RSAaYbLdHgwGP(this.f1081hKqkFVOX);
            this.f1072eUzyhK.m1341LdHgwGPDjtfZsNJM(this);
            this.f1072eUzyhK.m1336Cixm(true);
            this.f1072eUzyhK.m1330eUzyhK(this.f1076EcrQTnpuWeUz);
            this.f1072eUzyhK.m1327XoBRSAaYbLdHgw(this.f1076EcrQTnpuWeUz);
        }
        return this.f1072eUzyhK;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel activityChooserModelM985EcrQTnpuWeUzy = this.f1081hKqkFVOX.m985EcrQTnpuWeUzy();
        if (activityChooserModelM985EcrQTnpuWeUzy != null) {
            activityChooserModelM985EcrQTnpuWeUzy.registerObserver(this.f1075Cixm);
        }
        this.f1065xb13f1487 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel activityChooserModelM985EcrQTnpuWeUzy = this.f1081hKqkFVOX.m985EcrQTnpuWeUzy();
        if (activityChooserModelM985EcrQTnpuWeUzy != null) {
            activityChooserModelM985EcrQTnpuWeUzy.unregisterObserver(this.f1075Cixm);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1070XoBRSAaYbLdHgw);
        }
        if (m980EcrQTnpuWeUzy()) {
            m983zyhKqkFVOX();
        }
        this.f1065xb13f1487 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1068VOXoBRSAa.layout(0, 0, i3 - i, i4 - i2);
        if (m980EcrQTnpuWeUzy()) {
            return;
        }
        m983zyhKqkFVOX();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view = this.f1068VOXoBRSAa;
        if (this.f1071zyhKqkFVO.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(ActivityChooserModel activityChooserModel) {
        this.f1081hKqkFVOX.m993qkFVOXoBRSAaY(activityChooserModel);
        if (m980EcrQTnpuWeUzy()) {
            m983zyhKqkFVOX();
            m982ixm();
        }
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f1079VOXoBRSAaYb = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f1080jtfZsNJMlC.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1080jtfZsNJMlC.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.f1066OXoBRS = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1074OXoBRSAa = onDismissListener;
    }

    public void setProvider(ActionProvider actionProvider) {
        this.f1067EcrQTnpuWeU = actionProvider;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m980EcrQTnpuWeUzy() {
        return getListPopupWindow().mo727zyhKqkFVOX();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m981RSAaYb(int i) {
        if (this.f1081hKqkFVOX.m985EcrQTnpuWeUzy() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.f1070XoBRSAaYbLdHgw);
        ?? r0 = this.f1071zyhKqkFVO.getVisibility() == 0 ? 1 : 0;
        int iM991zyhKqkFVOX = this.f1081hKqkFVOX.m991zyhKqkFVOX();
        if (i == Integer.MAX_VALUE || iM991zyhKqkFVOX <= i + r0) {
            this.f1081hKqkFVOX.m987fZsNJMl(false);
            this.f1081hKqkFVOX.m990puWeUzyhK(i);
        } else {
            this.f1081hKqkFVOX.m987fZsNJMl(true);
            this.f1081hKqkFVOX.m990puWeUzyhK(i - 1);
        }
        ListPopupWindow listPopupWindow = getListPopupWindow();
        if (listPopupWindow.mo727zyhKqkFVOX()) {
            return;
        }
        if (this.f1077YbLdHgw || r0 == 0) {
            this.f1081hKqkFVOX.m988lCixm(true, r0);
        } else {
            this.f1081hKqkFVOX.m988lCixm(false, false);
        }
        listPopupWindow.m1328zyhKqkFVO(Math.min(this.f1081hKqkFVOX.m992jtfZsNJMlC(), this.f1073ZsNJMlCixm));
        listPopupWindow.show();
        ActionProvider actionProvider = this.f1067EcrQTnpuWeU;
        if (actionProvider != null) {
            actionProvider.m4782YbLdHgwGPDjtfZsN(true);
        }
        listPopupWindow.mo718lCixm().setContentDescription(getContext().getString(R.string.abc_activitychooserview_choose_application));
        listPopupWindow.mo718lCixm().setSelector(new ColorDrawable(0));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m982ixm() {
        if (m980EcrQTnpuWeUzy() || !this.f1065xb13f1487) {
            return false;
        }
        this.f1077YbLdHgw = false;
        m981RSAaYb(this.f1066OXoBRS);
        return true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m983zyhKqkFVOX() {
        if (!m980EcrQTnpuWeUzy()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1070XoBRSAaYbLdHgw);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m984oBRSAaY() {
        if (this.f1081hKqkFVOX.getCount() > 0) {
            this.f1078LdHgwGPDjtfZsNJM.setEnabled(true);
        } else {
            this.f1078LdHgwGPDjtfZsNJM.setEnabled(false);
        }
        int iM991zyhKqkFVOX = this.f1081hKqkFVOX.m991zyhKqkFVOX();
        int iM986RSAaYb = this.f1081hKqkFVOX.m986RSAaYb();
        if (iM991zyhKqkFVOX == 1 || (iM991zyhKqkFVOX > 1 && iM986RSAaYb > 0)) {
            this.f1071zyhKqkFVO.setVisibility(0);
            ResolveInfo resolveInfoM989ixm = this.f1081hKqkFVOX.m989ixm();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1064lCixm.setImageDrawable(resolveInfoM989ixm.loadIcon(packageManager));
            if (this.f1079VOXoBRSAaYb != 0) {
                this.f1071zyhKqkFVO.setContentDescription(getContext().getString(this.f1079VOXoBRSAaYb, resolveInfoM989ixm.loadLabel(packageManager)));
            }
        } else {
            this.f1071zyhKqkFVO.setVisibility(8);
        }
        if (this.f1071zyhKqkFVO.getVisibility() == 0) {
            this.f1068VOXoBRSAa.setBackgroundDrawable(this.f1069RSAaY);
        } else {
            this.f1068VOXoBRSAa.setBackgroundDrawable(null);
        }
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1075Cixm = new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.f1081hKqkFVOX.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.f1081hKqkFVOX.notifyDataSetInvalidated();
            }
        };
        this.f1070XoBRSAaYbLdHgw = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (ActivityChooserView.this.m980EcrQTnpuWeUzy()) {
                    if (!ActivityChooserView.this.isShown()) {
                        ActivityChooserView.this.getListPopupWindow().dismiss();
                        return;
                    }
                    ActivityChooserView.this.getListPopupWindow().show();
                    ActionProvider actionProvider = ActivityChooserView.this.f1067EcrQTnpuWeU;
                    if (actionProvider != null) {
                        actionProvider.m4782YbLdHgwGPDjtfZsN(true);
                    }
                }
            }
        };
        this.f1066OXoBRS = 4;
        int[] iArr = R.styleable.ActivityChooserView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ViewCompat.m4944Cixm(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        this.f1066OXoBRS = typedArrayObtainStyledAttributes.getInt(R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        Callbacks callbacks = new Callbacks();
        this.f1076EcrQTnpuWeUz = callbacks;
        View viewFindViewById = findViewById(R.id.activity_chooser_view_content);
        this.f1068VOXoBRSAa = viewFindViewById;
        this.f1069RSAaY = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.default_activity_button);
        this.f1071zyhKqkFVO = frameLayout;
        frameLayout.setOnClickListener(callbacks);
        frameLayout.setOnLongClickListener(callbacks);
        int i2 = R.id.image;
        this.f1064lCixm = (ImageView) frameLayout.findViewById(i2);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.expand_activities_button);
        frameLayout2.setOnClickListener(callbacks);
        frameLayout2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: androidx.appcompat.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                AccessibilityNodeInfoCompat.m5319TnpuWeUzyhK(accessibilityNodeInfo).m5331EcrQTnpuW(true);
            }
        });
        frameLayout2.setOnTouchListener(new ForwardingListener(frameLayout2) { // from class: androidx.appcompat.widget.ActivityChooserView.4
            @Override // androidx.appcompat.widget.ForwardingListener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public ShowableListMenu mo692EcrQTnpuWeUzy() {
                return ActivityChooserView.this.getListPopupWindow();
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public boolean mo939RSAaYb() {
                ActivityChooserView.this.m983zyhKqkFVOX();
                return true;
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public boolean mo693ixm() {
                ActivityChooserView.this.m982ixm();
                return true;
            }
        });
        this.f1078LdHgwGPDjtfZsNJM = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i2);
        this.f1080jtfZsNJMlC = imageView;
        imageView.setImageDrawable(drawable);
        ActivityChooserViewAdapter activityChooserViewAdapter = new ActivityChooserViewAdapter();
        this.f1081hKqkFVOX = activityChooserViewAdapter;
        activityChooserViewAdapter.registerDataSetObserver(new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.m984oBRSAaY();
            }
        });
        Resources resources = context.getResources();
        this.f1073ZsNJMlCixm = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }
}
