package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int f1592xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final WeakHashMap f1593OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ColorStateList f1594zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f1595LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final SearchView f1596eUzyhK;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f1597x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final SearchableInfo f1598OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f1599YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f1600sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Context f1601YbLdHgw;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f1602ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f1603VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f1604Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f1605Cixm;

    public static final class ChildViewCache {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TextView f1606EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final ImageView f1607RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ImageView f1608ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TextView f1609zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ImageView f1610oBRSAaY;

        public ChildViewCache(View view) {
            this.f1609zyhKqkFVOX = (TextView) view.findViewById(R.id.text1);
            this.f1606EcrQTnpuWeUzy = (TextView) view.findViewById(R.id.text2);
            this.f1608ixm = (ImageView) view.findViewById(R.id.icon1);
            this.f1607RSAaYb = (ImageView) view.findViewById(R.id.icon2);
            this.f1610oBRSAaY = (ImageView) view.findViewById(androidx.appcompat.R.id.edit_query);
        }
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1603VOXoBRSAaYb = false;
        this.f1600sNJMlCixm = 1;
        this.f1599YbLdHgwGPDjtfZsN = -1;
        this.f1604Cixm = -1;
        this.f1597x6428a58a = -1;
        this.f1602ixm = -1;
        this.f1605Cixm = -1;
        this.f1595LdHgwGPDjtfZ = -1;
        this.f1596eUzyhK = searchView;
        this.f1598OXoBRSAa = searchableInfo;
        this.f1592xb13f1487 = searchView.getSuggestionCommitIconResId();
        this.f1601YbLdHgw = context;
        this.f1593OXoBRS = weakHashMap;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static String m1469xm(Cursor cursor, String str) {
        return m1470jtfZsNJMlC(cursor, cursor.getColumnIndex(str));
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static String m1470jtfZsNJMlC(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        String strM1469xm;
        String strM1469xm2;
        if (cursor == null) {
            return null;
        }
        String strM1469xm3 = m1469xm(cursor, "suggest_intent_query");
        if (strM1469xm3 != null) {
            return strM1469xm3;
        }
        if (this.f1598OXoBRSAa.shouldRewriteQueryFromData() && (strM1469xm2 = m1469xm(cursor, "suggest_intent_data")) != null) {
            return strM1469xm2;
        }
        if (!this.f1598OXoBRSAa.shouldRewriteQueryFromText() || (strM1469xm = m1469xm(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM1469xm;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewMo5707qkFVOXoBRSAaY = mo5707qkFVOXoBRSAaY(this.f1601YbLdHgw, mo5703EcrQTnpuWeUzy(), viewGroup);
            if (viewMo5707qkFVOXoBRSAaY != null) {
                ((ChildViewCache) viewMo5707qkFVOXoBRSAaY.getTag()).f1609zyhKqkFVOX.setText(e.toString());
            }
            return viewMo5707qkFVOXoBRSAaY;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m1482Cixm(mo5703EcrQTnpuWeUzy());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m1482Cixm(mo5703EcrQTnpuWeUzy());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1596eUzyhK.m1440ixm((CharSequence) tag);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m1471lCixm(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo1472RSAaYb(View view, Context context, Cursor cursor) {
        ChildViewCache childViewCache = (ChildViewCache) view.getTag();
        int i = this.f1595LdHgwGPDjtfZ;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (childViewCache.f1609zyhKqkFVOX != null) {
            m1479ZsNJMlCixm(childViewCache.f1609zyhKqkFVOX, m1470jtfZsNJMlC(cursor, this.f1599YbLdHgwGPDjtfZsN));
        }
        if (childViewCache.f1606EcrQTnpuWeUzy != null) {
            String strM1470jtfZsNJMlC = m1470jtfZsNJMlC(cursor, this.f1597x6428a58a);
            CharSequence charSequenceM1481DjtfZsNJMl = strM1470jtfZsNJMlC != null ? m1481DjtfZsNJMl(strM1470jtfZsNJMlC) : m1470jtfZsNJMlC(cursor, this.f1604Cixm);
            if (TextUtils.isEmpty(charSequenceM1481DjtfZsNJMl)) {
                TextView textView = childViewCache.f1609zyhKqkFVOX;
                if (textView != null) {
                    textView.setSingleLine(false);
                    childViewCache.f1609zyhKqkFVOX.setMaxLines(2);
                }
            } else {
                TextView textView2 = childViewCache.f1609zyhKqkFVOX;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    childViewCache.f1609zyhKqkFVOX.setMaxLines(1);
                }
            }
            m1479ZsNJMlCixm(childViewCache.f1606EcrQTnpuWeUzy, charSequenceM1481DjtfZsNJMl);
        }
        ImageView imageView = childViewCache.f1608ixm;
        if (imageView != null) {
            m1471lCixm(imageView, m1475VOXoBRSAa(cursor), 4);
        }
        ImageView imageView2 = childViewCache.f1607RSAaYb;
        if (imageView2 != null) {
            m1471lCixm(imageView2, m1476RSAaY(cursor), 8);
        }
        int i3 = this.f1600sNJMlCixm;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            childViewCache.f1610oBRSAaY.setVisibility(8);
            return;
        }
        childViewCache.f1610oBRSAaY.setVisibility(0);
        childViewCache.f1610oBRSAaY.setTag(childViewCache.f1609zyhKqkFVOX.getText());
        childViewCache.f1610oBRSAaY.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public View mo1473lCixm(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo1473lCixm = super.mo1473lCixm(context, cursor, viewGroup);
        viewMo1473lCixm.setTag(new ChildViewCache(viewMo1473lCixm));
        ((ImageView) viewMo1473lCixm.findViewById(androidx.appcompat.R.id.edit_query)).setImageResource(this.f1592xb13f1487);
        return viewMo1473lCixm;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m1474EcrQTnpuWeU(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1593OXoBRS.put(str, drawable.getConstantState());
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Drawable m1475VOXoBRSAa(Cursor cursor) {
        int i = this.f1602ixm;
        if (i == -1) {
            return null;
        }
        Drawable drawableM1485EcrQTnpuWeUz = m1485EcrQTnpuWeUz(cursor.getString(i));
        return drawableM1485EcrQTnpuWeUz != null ? drawableM1485EcrQTnpuWeUz : m1480sNJMlCixm();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Drawable m1476RSAaY(Cursor cursor) {
        int i = this.f1605Cixm;
        if (i == -1) {
            return null;
        }
        return m1485EcrQTnpuWeUz(cursor.getString(i));
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m1477zyhKqkFVO(int i) {
        this.f1600sNJMlCixm = i;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Drawable m1478lCixm(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f1593OXoBRS.containsKey(strFlattenToShortString)) {
            Drawable drawableM1483ixm = m1483ixm(componentName);
            this.f1593OXoBRS.put(strFlattenToShortString, drawableM1483ixm != null ? drawableM1483ixm.getConstantState() : null);
            return drawableM1483ixm;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1593OXoBRS.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1601YbLdHgw.getResources());
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m1479ZsNJMlCixm(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Drawable m1480sNJMlCixm() {
        Drawable drawableM1478lCixm = m1478lCixm(this.f1598OXoBRSAa.getSearchActivity());
        return drawableM1478lCixm != null ? drawableM1478lCixm : this.f1601YbLdHgw.getPackageManager().getDefaultActivityIcon();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final CharSequence m1481DjtfZsNJMl(CharSequence charSequence) {
        if (this.f1594zyhKq == null) {
            TypedValue typedValue = new TypedValue();
            this.f1601YbLdHgw.getTheme().resolveAttribute(androidx.appcompat.R.attr.textColorSearchUrl, typedValue, true);
            this.f1594zyhKq = this.f1601YbLdHgw.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1594zyhKq, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Drawable m1483ixm(ComponentName componentName) {
        PackageManager packageManager = this.f1601YbLdHgw.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SuggestionsAdapter", e.toString());
            return null;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Cursor mo1484ixm(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f1596eUzyhK.getVisibility() == 0 && this.f1596eUzyhK.getWindowVisibility() == 0) {
            try {
                Cursor cursorM1487LdHgwGPDjtfZsNJM = m1487LdHgwGPDjtfZsNJM(this.f1598OXoBRSAa, string, 50);
                if (cursorM1487LdHgwGPDjtfZsNJM != null) {
                    cursorM1487LdHgwGPDjtfZsNJM.getCount();
                    return cursorM1487LdHgwGPDjtfZsNJM;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Drawable m1485EcrQTnpuWeUz(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1601YbLdHgw.getPackageName() + "/" + i;
            Drawable drawableM1489zyhKqkFVOX = m1489zyhKqkFVOX(str2);
            if (drawableM1489zyhKqkFVOX != null) {
                return drawableM1489zyhKqkFVOX;
            }
            Drawable drawableM4036oBRSAaY = ContextCompat.m4036oBRSAaY(this.f1601YbLdHgw, i);
            m1474EcrQTnpuWeU(str2, drawableM4036oBRSAaY);
            return drawableM4036oBRSAaY;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM1489zyhKqkFVOX2 = m1489zyhKqkFVOX(str);
            if (drawableM1489zyhKqkFVOX2 != null) {
                return drawableM1489zyhKqkFVOX2;
            }
            Drawable drawableM1488AaYbLdHgwGPDjtfZ = m1488AaYbLdHgwGPDjtfZ(Uri.parse(str));
            m1474EcrQTnpuWeU(str, drawableM1488AaYbLdHgwGPDjtfZ);
            return drawableM1488AaYbLdHgwGPDjtfZ;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo1486zyhKqkFVOX(Cursor cursor) {
        if (this.f1603VOXoBRSAaYb) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo1486zyhKqkFVOX(cursor);
            if (cursor != null) {
                this.f1599YbLdHgwGPDjtfZsN = cursor.getColumnIndex("suggest_text_1");
                this.f1604Cixm = cursor.getColumnIndex("suggest_text_2");
                this.f1597x6428a58a = cursor.getColumnIndex("suggest_text_2_url");
                this.f1602ixm = cursor.getColumnIndex("suggest_icon_1");
                this.f1605Cixm = cursor.getColumnIndex("suggest_icon_2");
                this.f1595LdHgwGPDjtfZ = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Cursor m1487LdHgwGPDjtfZsNJM(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme(AppLovinEventTypes.USER_VIEWED_CONTENT).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.f1601YbLdHgw.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Drawable m1488AaYbLdHgwGPDjtfZ(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m1490hKqkFVOX(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f1601YbLdHgw.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e2) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Drawable m1489zyhKqkFVOX(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1593OXoBRS.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Drawable m1490hKqkFVOX(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1601YbLdHgw.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m1482Cixm(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean(SqRlGGiSd.IeZadUOHerctmk);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(xcsxTCsNzokgj.TUJjtIeuM, "Search suggestions cursor threw exception.", e);
            View viewMo1473lCixm = mo1473lCixm(this.f1601YbLdHgw, mo5703EcrQTnpuWeUzy(), viewGroup);
            if (viewMo1473lCixm != null) {
                ((ChildViewCache) viewMo1473lCixm.getTag()).f1609zyhKqkFVOX.setText(e.toString());
            }
            return viewMo1473lCixm;
        }
    }
}
