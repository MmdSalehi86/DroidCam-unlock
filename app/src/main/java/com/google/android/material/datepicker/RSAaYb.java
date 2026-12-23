package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.dev47apps.obsdroidcam.A8;
import com.dev47apps.obsdroidcam.AbstractC0395ab;
import com.dev47apps.obsdroidcam.AbstractC0619fc;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0979ne;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC1547zyhKqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1142r5;
import com.dev47apps.obsdroidcam.InterfaceC2579zyhK;
import com.dev47apps.obsdroidcam.ViewOnTouchListenerC0911m;
import com.dev47apps.obsdroidcam.X4;
import com.google.android.material.datepicker.RSAaYb;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class RSAaYb<S> extends DialogFragment {

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public com.google.android.material.datepicker.zyhKqkFVOX f49338GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public ixm f49339sNJMl;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public CharSequence f49340GPDjtfZsNJ;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public CharSequence f49341lCixm;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public int f49342xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean f49343xa7fb02d5;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public int f49344NJMlC;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public int f49345vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public TextView f49346npuWeUzy;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public CharSequence f49348fZsNJMlCixm;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public int f49350xad4fce11;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public CharSequence f49351xb182ba07;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public int f49352RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public CharSequence f49354hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public TextView f49355ZsNJMlCixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public AbstractC0619fc f49357;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public CharSequence f49358sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public int f49359sNJMlCi;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public Button f49360oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public boolean f49361DjtfZsNJ;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public CharSequence f49362bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public CheckableImageButton f49363VOXoBRSAa;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public int f49364OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public C1007o5 f49365ixm;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public static final Object f49337hKqkFVOX = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public static final Object f49336fZsNJMlCixm = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public static final Object f49335Cixm = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final LinkedHashSet f49347TnpuWeUzyhK = new LinkedHashSet();

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final LinkedHashSet f49356npuWeUzy = new LinkedHashSet();

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final LinkedHashSet f49349XoBRSAaYbLdH = new LinkedHashSet();

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final LinkedHashSet f49353qkFVOXoBRSAaY = new LinkedHashSet();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AbstractC0395ab {
        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ View f49367EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ int f49368RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final /* synthetic */ int f49369ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ int f49370zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ int f49372oBRSAaY;

        public zyhKqkFVOX(int i, View view, int i2, int i3, int i4) {
            this.f49370zyhKqkFVOX = i;
            this.f49367EcrQTnpuWeUzy = view;
            this.f49369ixm = i2;
            this.f49368RSAaYb = i3;
            this.f49372oBRSAaY = i4;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public WindowInsetsCompat mo424zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat) {
            Insets insetsM5241jtfZsNJMlC = windowInsetsCompat.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
            if (this.f49370zyhKqkFVOX >= 0) {
                this.f49367EcrQTnpuWeUzy.getLayoutParams().height = this.f49370zyhKqkFVOX + insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy;
                View view2 = this.f49367EcrQTnpuWeUzy;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f49367EcrQTnpuWeUzy;
            view3.setPadding(this.f49369ixm + insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX, this.f49368RSAaYb + insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy, this.f49372oBRSAaY + insetsM5241jtfZsNJMlC.f4909ixm, view3.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public static int m46211xm(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_content_padding);
        int i = A8.m16925fZsNJMl().f16474RSAaY;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(AbstractC0934me.mtrl_calendar_day_width) * i) + ((i - 1) * resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_month_horizontal_padding));
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public static CharSequence m46212QTnpuWeUzyhK(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    private InterfaceC2579zyhK m46213HgwGPDjtfZsNJM() {
        AbstractC2092ixm.m24710zyhKqkFVOX(m6573OXoBRSAaYbL().getParcelable("DATE_SELECTOR_KEY"));
        return null;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public static boolean m46214XoB(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(X4.m19325jtfZsNJMlC(context, AbstractC0844ke.materialCalendarStyle, ixm.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public static boolean m46215xd714511d(Context context) {
        return m46214XoB(context, AbstractC0844ke.nestedScrollable);
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public static Drawable m46216npuWeUzy(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AppCompatResources.m558EcrQTnpuWeUzy(context, AbstractC0979ne.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.m558EcrQTnpuWeUzy(context, AbstractC0979ne.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public static boolean m46217NJMlCixm(Context context) {
        return m46214XoB(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public static /* synthetic */ void m46218Cixm(RSAaYb rSAaYb, View view) {
        rSAaYb.m46213HgwGPDjtfZsNJM();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f49349XoBRSAaYbLdH.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f49353qkFVOXoBRSAaY.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m6485();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public void mo6447GPDjtfZsNJMl() {
        this.f49357.m20299zyh();
        super.mo6447GPDjtfZsNJMl();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public final void mo6448yhKqkFVOX(Bundle bundle) {
        super.mo6448yhKqkFVOX(bundle);
        if (bundle == null) {
            bundle = m6573OXoBRSAaYbL();
        }
        this.f49352RSAaYbLdHgwGPDjt = bundle.getInt("OVERRIDE_THEME_RES_ID");
        AbstractC2092ixm.m24710zyhKqkFVOX(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f49338GPDjtfZsNJMl = (com.google.android.material.datepicker.zyhKqkFVOX) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        AbstractC2092ixm.m24710zyhKqkFVOX(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f49344NJMlC = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f49358sNJMlCixm = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f49359sNJMlCi = bundle.getInt("INPUT_MODE_KEY");
        this.f49364OXoBRSAaYbLdHg = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f49341lCixm = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f49350xad4fce11 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f49351xb182ba07 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f49345vIEcrQTnpuWeUz = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f49354hKqkFVOXoB = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f49342xb6ca75cb = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f49362bLdHgwGPDjt = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f49358sNJMlCixm;
        if (text == null) {
            text = m6505gwGPDjtfZsNJ().getResources().getText(this.f49344NJMlC);
        }
        this.f49348fZsNJMlCixm = text;
        this.f49340GPDjtfZsNJ = m46212QTnpuWeUzyhK(text);
    }

    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public final void m46219x2c73e2ee(CheckableImageButton checkableImageButton) {
        this.f49363VOXoBRSAa.setContentDescription(this.f49359sNJMlCi == 1 ? checkableImageButton.getContext().getString(AbstractC1159re.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(AbstractC1159re.mtrl_picker_toggle_to_text_input_mode));
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public void m46220VOXoBRSAa(String str) {
        this.f49355ZsNJMlCixm.setContentDescription(m46224ixm());
        this.f49355ZsNJMlCixm.setText(str);
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public String m46221ZsNJMl() {
        m46213HgwGPDjtfZsNJM();
        m6518lCixm();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
        super.mo6459RSAaYbLdHgwGPDjt(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f49352RSAaYbLdHgwGPDjt);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        com.google.android.material.datepicker.zyhKqkFVOX.EcrQTnpuWeUzy ecrQTnpuWeUzy = new com.google.android.material.datepicker.zyhKqkFVOX.EcrQTnpuWeUzy(this.f49338GPDjtfZsNJMl);
        ixm ixmVar = this.f49339sNJMl;
        A8 a8M46246oBRS = ixmVar == null ? null : ixmVar.m46246oBRS();
        if (a8M46246oBRS != null) {
            ecrQTnpuWeUzy.m46266EcrQTnpuWeUzy(a8M46246oBRS.f16478jtfZsNJMlC);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", ecrQTnpuWeUzy.m46267zyhKqkFVOX());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f49344NJMlC);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f49358sNJMlCixm);
        bundle.putInt("INPUT_MODE_KEY", this.f49359sNJMlCi);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f49364OXoBRSAaYbLdHg);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f49341lCixm);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f49350xad4fce11);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f49351xb182ba07);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f49345vIEcrQTnpuWeUz);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f49354hKqkFVOXoB);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f49342xb6ca75cb);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f49362bLdHgwGPDjt);
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public final int m46222GPDjtfZsNJ(Context context) {
        int i = this.f49352RSAaYbLdHgwGPDjt;
        if (i != 0) {
            return i;
        }
        m46213HgwGPDjtfZsNJM();
        throw null;
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public final void m46223puWeUzyhKqkFV() {
        this.f49346npuWeUzy.setText((this.f49359sNJMlCi == 1 && m46228x6fab2f24()) ? this.f49340GPDjtfZsNJ : this.f49348fZsNJMlCixm);
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public final String m46224ixm() {
        m46213HgwGPDjtfZsNJM();
        m6505gwGPDjtfZsNJ();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final View mo6565Cixm(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f49361DjtfZsNJ ? AbstractC1114qe.mtrl_picker_fullscreen : AbstractC1114qe.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f49361DjtfZsNJ) {
            viewInflate.findViewById(AbstractC1024oe.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m46211xm(context), -2));
        } else {
            viewInflate.findViewById(AbstractC1024oe.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m46211xm(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(AbstractC1024oe.mtrl_picker_header_selection_text);
        this.f49355ZsNJMlCixm = textView;
        textView.setAccessibilityLiveRegion(1);
        this.f49363VOXoBRSAa = (CheckableImageButton) viewInflate.findViewById(AbstractC1024oe.mtrl_picker_header_toggle);
        this.f49346npuWeUzy = (TextView) viewInflate.findViewById(AbstractC1024oe.mtrl_picker_title_text);
        m46227Cixm(context);
        this.f49360oBRSAaYbLdHgwGPDj = (Button) viewInflate.findViewById(AbstractC1024oe.confirm_button);
        m46213HgwGPDjtfZsNJM();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public void mo6464() {
        super.mo6464();
        Window window = m6455Cixm().getWindow();
        if (this.f49361DjtfZsNJ) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f49365ixm);
            m46225RSAaYbLdHgw(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m6490xb13f1487().getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f49365ixm, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC0911m(m6455Cixm(), rect));
        }
        m46226();
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public final void m46225RSAaYbLdHgw(Window window) {
        if (this.f49343xa7fb02d5) {
            return;
        }
        View viewFindViewById = m6574Cixm().findViewById(AbstractC1024oe.fullscreen_header);
        AbstractC1547zyhKqkFVOXoB.m22126zyhKqkFVOX(window, true, AbstractC1531zq.m22044RSAaYb(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        ViewCompat.m4976qkFVOXoB(viewFindViewById, new zyhKqkFVOX(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.f49343xa7fb02d5 = true;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public final void m46226() {
        int iM46222GPDjtfZsNJ = m46222GPDjtfZsNJ(m6505gwGPDjtfZsNJ());
        m46213HgwGPDjtfZsNJM();
        ixm ixmVarM46232QTnpuWeUzyhK = ixm.m46232QTnpuWeUzyhK(null, iM46222GPDjtfZsNJ, this.f49338GPDjtfZsNJMl, null);
        this.f49339sNJMl = ixmVarM46232QTnpuWeUzyhK;
        AbstractC0619fc abstractC0619fcM21295xe272e21e = ixmVarM46232QTnpuWeUzyhK;
        if (this.f49359sNJMlCi == 1) {
            m46213HgwGPDjtfZsNJM();
            abstractC0619fcM21295xe272e21e = C1142r5.m21295xe272e21e(null, iM46222GPDjtfZsNJ, this.f49338GPDjtfZsNJMl);
        }
        this.f49357 = abstractC0619fcM21295xe272e21e;
        m46223puWeUzyhKqkFV();
        m46220VOXoBRSAa(m46221ZsNJMl());
        FragmentTransaction fragmentTransactionM6706EcrQTnpuWeU = m6544ixm().m6706EcrQTnpuWeU();
        fragmentTransactionM6706EcrQTnpuWeU.m6924zyhKqkFVOX(AbstractC1024oe.mtrl_calendar_frame, this.f49357);
        fragmentTransactionM6706EcrQTnpuWeU.mo6397fZsNJMl();
        this.f49357.mo20298oBRSAaYbL(new EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public final void m46227Cixm(Context context) {
        this.f49363VOXoBRSAa.setTag(f49335Cixm);
        this.f49363VOXoBRSAa.setImageDrawable(m46216npuWeUzy(context));
        this.f49363VOXoBRSAa.setChecked(this.f49359sNJMlCi != 0);
        ViewCompat.m4955kFVOXoBRSAaY(this.f49363VOXoBRSAa, null);
        m46219x2c73e2ee(this.f49363VOXoBRSAa);
        this.f49363VOXoBRSAa.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.l5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RSAaYb.m46218Cixm(this.f19395hKqkFVOX, view);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ */
    public final Dialog mo471XoB(Bundle bundle) {
        Dialog dialog = new Dialog(m6505gwGPDjtfZsNJ(), m46222GPDjtfZsNJ(m6505gwGPDjtfZsNJ()));
        Context context = dialog.getContext();
        this.f49361DjtfZsNJ = m46217NJMlCixm(context);
        int i = AbstractC0844ke.materialCalendarStyle;
        int i2 = AbstractC1249te.Widget_MaterialComponents_MaterialCalendar;
        this.f49365ixm = new C1007o5(context, null, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1294ue.MaterialCalendar, i, i2);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC1294ue.MaterialCalendar_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f49365ixm.m20955zyhKq(context);
        this.f49365ixm.m20973Cixm(ColorStateList.valueOf(color));
        this.f49365ixm.m20947(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public final boolean m46228x6fab2f24() {
        return m6490xb13f1487().getConfiguration().orientation == 2;
    }
}
