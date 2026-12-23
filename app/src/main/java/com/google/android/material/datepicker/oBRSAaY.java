package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.dev47apps.obsdroidcam.A8;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1350vp;
import com.dev47apps.obsdroidcam.C1554ixm;
import com.dev47apps.obsdroidcam.C2122zyhKqkFVO;
import com.dev47apps.obsdroidcam.InterfaceC2579zyhK;
import com.dev47apps.obsdroidcam.QTnpuWeUzyhKqkFVO;
import com.dev47apps.obsdroidcam.eUzyhKqkFVOX;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class oBRSAaY extends BaseAdapter {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final int f49432LdHgwGPDjtfZsNJM = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN().getMaximum(4);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final int f49433jtfZsNJMlC = (AbstractC1350vp.m21682YbLdHgwGPDjtfZsN().getMaximum(5) + AbstractC1350vp.m21682YbLdHgwGPDjtfZsN().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public C1554ixm f49434VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zyhKqkFVOX f49435RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Collection f49436EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final A8 f49437hKqkFVOX;

    public oBRSAaY(A8 a8, InterfaceC2579zyhK interfaceC2579zyhK, zyhKqkFVOX zyhkqkfvox, QTnpuWeUzyhKqkFVO qTnpuWeUzyhKqkFVO) {
        this.f49437hKqkFVOX = a8;
        this.f49435RSAaY = zyhkqkfvox;
        this.f49436EcrQTnpuWeUz = interfaceC2579zyhK.m26056YbLdHgwGPDjtfZsN();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f49433jtfZsNJMlC;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f49437hKqkFVOX.f16474RSAaY;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m46276EcrQTnpuWeUzy() {
        return this.f49437hKqkFVOX.m16932YbLdHgwGPDjtfZsN(this.f49435RSAaY.m46261lCixm());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m46277DjtfZs(int i) {
        return (i - m46276EcrQTnpuWeUzy()) + 1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < m46276EcrQTnpuWeUzy() || i > m46287YbLdHgwGPDjtfZsN()) {
            return null;
        }
        return Long.valueOf(this.f49437hKqkFVOX.m16928DjtfZs(m46277DjtfZs(i)));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m46279fZsNJMl(long j) {
        return AbstractC1350vp.m21677lCixm().getTimeInMillis() == j;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m46280EcrQTnpuWeU(int i) {
        return i >= m46276EcrQTnpuWeUzy() && i <= m46287YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m46281lCixm(long j) {
        throw null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m46282RSAaYbLdHgwGP(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f49436EcrQTnpuWeUz.iterator();
        while (it.hasNext()) {
            m46288zyhKq(materialCalendarGridView, ((Long) it.next()).longValue());
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m46283qkFVOXoB(TextView textView, long j, int i) {
        C2122zyhKqkFVO c2122zyhKqkFVO;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(m46284ixm(textView.getContext(), j));
        if (this.f49435RSAaY.m46265qkFVOXoBRSAaY().mo46208OXoBRS(j)) {
            textView.setEnabled(true);
            boolean zM46285puWeUzyhK = m46285puWeUzyhK(j);
            textView.setSelected(zM46285puWeUzyhK);
            if (zM46285puWeUzyhK) {
                c2122zyhKqkFVO = this.f49434VOXoBRSAa.f20543EcrQTnpuWeUzy;
            } else {
                c2122zyhKqkFVO = m46279fZsNJMl(j) ? this.f49434VOXoBRSAa.f20545ixm : this.f49434VOXoBRSAa.f20547zyhKqkFVOX;
            }
        } else {
            textView.setEnabled(false);
            c2122zyhKqkFVO = this.f49434VOXoBRSAa.f20549qkFVOXoBRSAaY;
        }
        c2122zyhKqkFVO.m24884EcrQTnpuWeUzy(textView);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m46284ixm(Context context, long j) {
        return eUzyhKqkFVOX.m22743zyhKqkFVOX(context, j, m46279fZsNJMl(j), m46281lCixm(j), m46290qkFVOXoBRSAaY(j));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m46285puWeUzyhK(long j) {
        throw null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m46286zyhKqkFVOX(int i) {
        return m46276EcrQTnpuWeUzy() + (i - 1);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m46287YbLdHgwGPDjtfZsN() {
        return (m46276EcrQTnpuWeUzy() + this.f49437hKqkFVOX.f16477LdHgwGPDjtfZsNJM) - 1;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m46288zyhKq(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (A8.m16926lCixm(j).equals(this.f49437hKqkFVOX)) {
            int iM16931qkFVOXoB = this.f49437hKqkFVOX.m16931qkFVOXoB(j);
            m46283qkFVOXoB((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m46286zyhKqkFVOX(iM16931qkFVOXoB) - materialCalendarGridView.getFirstVisiblePosition()), j, iM16931qkFVOXoB);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m46289jtfZsNJMlC(Context context) {
        if (this.f49434VOXoBRSAa == null) {
            this.f49434VOXoBRSAa = new C1554ixm(context);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m46290qkFVOXoBRSAaY(long j) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        m46289jtfZsNJMlC(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1114qe.mtrl_calendar_day, viewGroup, false);
        }
        int iM46276EcrQTnpuWeUzy = i - m46276EcrQTnpuWeUzy();
        if (iM46276EcrQTnpuWeUzy >= 0) {
            A8 a8 = this.f49437hKqkFVOX;
            if (iM46276EcrQTnpuWeUzy >= a8.f16477LdHgwGPDjtfZsNJM) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iM46276EcrQTnpuWeUzy + 1;
                textView.setTag(a8);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i2 = -1;
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        m46283qkFVOXoB(textView, item.longValue(), i2);
        return textView;
    }
}
