package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.dev47apps.obsdroidcam.A8;
import com.dev47apps.obsdroidcam.AbstractC0395ab;
import com.dev47apps.obsdroidcam.AbstractC0619fc;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1069pe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1350vp;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.C1398ws;
import com.dev47apps.obsdroidcam.C1554ixm;
import com.dev47apps.obsdroidcam.C2351hKqkFVOXoBRSA;
import com.dev47apps.obsdroidcam.Gj;
import com.dev47apps.obsdroidcam.InterfaceC2579zyhK;
import com.dev47apps.obsdroidcam.QTnpuWeUzyhKqkFVO;
import com.google.android.material.button.MaterialButton;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.util.Calendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class ixm<S> extends AbstractC0619fc {

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public MaterialButton f49377lCixm;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public DjtfZs f49378fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public View f49379JMlC;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public A8 f49380puWeUzyh;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public View f49381tfZsNJ;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public C1554ixm f49382hKqkFVO;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public View f49383zyhKq;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public RecyclerView f49384EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public View f49385qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public com.google.android.material.datepicker.zyhKqkFVOX f49386Cixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public int f49387HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public AccessibilityManager f49388fZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public RecyclerView f49389x9b5a29ab;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public static final Object f49375EcrQTnpuWeUzy = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public static final Object f49373kFVOXoB = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public static final Object f49374TnpuWeUzyhK = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public static final Object f49376npuWeUzy = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ int f49391hKqkFVOX;

        public EcrQTnpuWeUzy(int i) {
            this.f49391hKqkFVOX = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ixm.this.f49389x9b5a29ab.m14235GPDjtfZsNJ(this.f49391hKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: invalid class name */
    public enum DjtfZs {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends Gj {

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final /* synthetic */ int f49396Cixm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RSAaYb(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.f49396Cixm = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ */
        public void mo14122xm(RecyclerView.State state, int[] iArr) {
            if (this.f49396Cixm == 0) {
                iArr[0] = ixm.this.f49389x9b5a29ab.getWidth();
                iArr[1] = ixm.this.f49389x9b5a29ab.getWidth();
            } else {
                iArr[0] = ixm.this.f49389x9b5a29ab.getHeight();
                iArr[1] = ixm.this.f49389x9b5a29ab.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: invalid class name */
    public class fZsNJMl implements View.OnClickListener {
        public fZsNJMl() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ixm.this.m46249Cixm();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: invalid class name */
    public class lCixm extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ com.google.android.material.datepicker.jtfZsNJMlC f49399zyhKqkFVOX;

        public lCixm(com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc) {
            this.f49399zyhKqkFVOX = jtfzsnjmlc;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13925EcrQTnpuWeUzy(RecyclerView recyclerView, int i, int i2) {
            int iM14100puWeUzyhKqkFVO = i < 0 ? ixm.this.m46245HgwGPDjtfZsNJM().m14100puWeUzyhKqkFVO() : ixm.this.m46245HgwGPDjtfZsNJM().m14080tfZsNJM();
            A8 a8M46271RSAaYb = this.f49399zyhKqkFVOX.m46271RSAaYb(iM14100puWeUzyhKqkFVO);
            ixm.this.f49380puWeUzyh = a8M46271RSAaYb;
            ixm.this.f49377lCixm.setText(this.f49399zyhKqkFVOX.m46275oBRSAaY(iM14100puWeUzyhKqkFVO));
            ixm.this.m46250NJMlCixm(this.f49399zyhKqkFVOX.m46273jtfZsNJMlC(a8M46271RSAaYb));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: invalid class name */
    public interface qkFVOXoB {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo46253zyhKqkFVOX(long j);
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name and collision with other inner class name */
    public class C0120ixm extends AccessibilityDelegateCompat {
        public C0120ixm() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5408oBRSAaYb(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
    public class puWeUzyhK extends AccessibilityDelegateCompat {
        public puWeUzyhK() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, ixm.this.f49381tfZsNJ.getVisibility() == 0 ? ixm.this.m6563ixm(AbstractC1159re.mtrl_picker_toggle_to_year_selection) : ixm.this.m6563ixm(AbstractC1159re.mtrl_picker_toggle_to_day_selection)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements View.OnClickListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ com.google.android.material.datepicker.jtfZsNJMlC f49403hKqkFVOX;

        public zyhKqkFVOX(com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc) {
            this.f49403hKqkFVOX = jtfzsnjmlc;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ixm.this.m46241ZsNJMl(this.f49403hKqkFVOX.m46271RSAaYb(ixm.this.m46245HgwGPDjtfZsNJM().m14080tfZsNJM() - 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: invalid class name */
    public class YbLdHgwGPDjtfZsN implements View.OnClickListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ com.google.android.material.datepicker.jtfZsNJMlC f49405hKqkFVOX;

        public YbLdHgwGPDjtfZsN(com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc) {
            this.f49405hKqkFVOX = jtfzsnjmlc;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ixm.this.m46241ZsNJMl(this.f49405hKqkFVOX.m46271RSAaYb(ixm.this.m46245HgwGPDjtfZsNJM().m14100puWeUzyhKqkFVO() + 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public class jtfZsNJMlC extends AccessibilityDelegateCompat {
        public jtfZsNJMlC() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public class qkFVOXoBRSAaY extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Calendar f49409zyhKqkFVOX = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Calendar f49407EcrQTnpuWeUzy = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();

        public qkFVOXoBRSAaY() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo13898lCixm(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            if ((recyclerView.getAdapter() instanceof C1398ws) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                ixm.m46233gwGPDjtfZsNJM(ixm.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public class oBRSAaY implements qkFVOXoB {
        public oBRSAaY() {
        }

        @Override // com.google.android.material.datepicker.ixm.qkFVOXoB
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo46253zyhKqkFVOX(long j) {
            if (ixm.this.f49386Cixm.m46265qkFVOXoBRSAaY().mo46208OXoBRS(j)) {
                ixm.m46233gwGPDjtfZsNJM(ixm.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC2579zyhK m46233gwGPDjtfZsNJM(ixm ixmVar) {
        ixmVar.getClass();
        return null;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public static int m46236npuWeUzy(Context context) {
        return context.getResources().getDimensionPixelSize(AbstractC0934me.mtrl_calendar_day_height);
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public static int m46237RSAaYbLdHgw(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC0934me.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC0934me.mtrl_calendar_days_of_week_height);
        int i = com.google.android.material.datepicker.oBRSAaY.f49432LdHgwGPDjtfZsNJM;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(AbstractC0934me.mtrl_calendar_day_height) * i) + ((i - 1) * resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(AbstractC0934me.mtrl_calendar_bottom_padding);
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public C1554ixm m46239TnpuWeUzyh() {
        return this.f49382hKqkFVO;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public void mo6448yhKqkFVOX(Bundle bundle) {
        super.mo6448yhKqkFVOX(bundle);
        if (bundle == null) {
            bundle = m6573OXoBRSAaYbL();
        }
        this.f49387HgwGPDjtfZsNJMl = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC2092ixm.m24710zyhKqkFVOX(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f49386Cixm = (com.google.android.material.datepicker.zyhKqkFVOX) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        AbstractC2092ixm.m24710zyhKqkFVOX(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f49380puWeUzyh = (A8) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public void m46240xm(DjtfZs djtfZs) {
        this.f49378fZsNJMlCix = djtfZs;
        if (djtfZs == DjtfZs.YEAR) {
            this.f49384EcrQTnpuWeUzyhK.getLayoutManager().mo14125qkFVOXoBRS(((C1398ws) this.f49384EcrQTnpuWeUzyhK.getAdapter()).m21797ixm(this.f49380puWeUzyh.f16473VOXoBRSAa));
            this.f49385qkFVOXoBRSAaY.setVisibility(0);
            this.f49381tfZsNJ.setVisibility(8);
            this.f49383zyhKq.setVisibility(8);
            this.f49379JMlC.setVisibility(8);
            return;
        }
        if (djtfZs == DjtfZs.DAY) {
            this.f49385qkFVOXoBRSAaY.setVisibility(8);
            this.f49381tfZsNJ.setVisibility(0);
            this.f49383zyhKq.setVisibility(0);
            this.f49379JMlC.setVisibility(0);
            m46241ZsNJMl(this.f49380puWeUzyh);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0619fc
    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL */
    public boolean mo20298oBRSAaYbL(AbstractC0395ab abstractC0395ab) {
        return super.mo20298oBRSAaYbL(abstractC0395ab);
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public void m46241ZsNJMl(A8 a8) {
        com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc = (com.google.android.material.datepicker.jtfZsNJMlC) this.f49389x9b5a29ab.getAdapter();
        int iM46273jtfZsNJMlC = jtfzsnjmlc.m46273jtfZsNJMlC(a8);
        AccessibilityManager accessibilityManager = this.f49388fZsNJMl;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iM46273jtfZsNJMlC2 = iM46273jtfZsNJMlC - jtfzsnjmlc.m46273jtfZsNJMlC(this.f49380puWeUzyh);
            boolean z = Math.abs(iM46273jtfZsNJMlC2) > 3;
            boolean z2 = iM46273jtfZsNJMlC2 > 0;
            this.f49380puWeUzyh = a8;
            if (z && z2) {
                this.f49389x9b5a29ab.m14332bLdHgwGPDjt(iM46273jtfZsNJMlC - 3);
                m46248ixm(iM46273jtfZsNJMlC);
            } else if (z) {
                this.f49389x9b5a29ab.m14332bLdHgwGPDjt(iM46273jtfZsNJMlC + 3);
                m46248ixm(iM46273jtfZsNJMlC);
            } else {
                m46248ixm(iM46273jtfZsNJMlC);
            }
        } else {
            this.f49380puWeUzyh = a8;
            this.f49389x9b5a29ab.m14332bLdHgwGPDjt(iM46273jtfZsNJMlC);
        }
        m46250NJMlCixm(iM46273jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public com.google.android.material.datepicker.zyhKqkFVOX m46242oBRSAaYb() {
        return this.f49386Cixm;
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public final void m46243tfZsNJM(View view, com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(AbstractC1024oe.month_navigation_fragment_toggle);
        this.f49377lCixm = materialButton;
        materialButton.setTag(f49376npuWeUzy);
        ViewCompat.m4955kFVOXoBRSAaY(this.f49377lCixm, new puWeUzyhK());
        View viewFindViewById = view.findViewById(AbstractC1024oe.month_navigation_previous);
        this.f49383zyhKq = viewFindViewById;
        viewFindViewById.setTag(f49373kFVOXoB);
        View viewFindViewById2 = view.findViewById(AbstractC1024oe.month_navigation_next);
        this.f49379JMlC = viewFindViewById2;
        viewFindViewById2.setTag(f49374TnpuWeUzyhK);
        this.f49385qkFVOXoBRSAaY = view.findViewById(AbstractC1024oe.mtrl_calendar_year_selector_frame);
        this.f49381tfZsNJ = view.findViewById(AbstractC1024oe.mtrl_calendar_day_selector_frame);
        m46240xm(DjtfZs.DAY);
        this.f49377lCixm.setText(this.f49380puWeUzyh.m16929EcrQTnpuWeU());
        this.f49389x9b5a29ab.m14308YbLdHgwGPDjtfZsN(new lCixm(jtfzsnjmlc));
        this.f49377lCixm.setOnClickListener(new fZsNJMl());
        this.f49379JMlC.setOnClickListener(new YbLdHgwGPDjtfZsN(jtfzsnjmlc));
        this.f49383zyhKq.setOnClickListener(new zyhKqkFVOX(jtfzsnjmlc));
        m46250NJMlCixm(jtfzsnjmlc.m46273jtfZsNJMlC(this.f49380puWeUzyh));
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public final RecyclerView.ItemDecoration m46244Cixm() {
        return new qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public LinearLayoutManager m46245HgwGPDjtfZsNJM() {
        return (LinearLayoutManager) this.f49389x9b5a29ab.getLayoutManager();
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public A8 m46246oBRS() {
        return this.f49380puWeUzyh;
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public final void m46247GPDjtfZsNJ() {
        ViewCompat.m4955kFVOXoBRSAaY(this.f49389x9b5a29ab, new jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public final void m46248ixm(int i) {
        this.f49389x9b5a29ab.post(new EcrQTnpuWeUzy(i));
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public View mo6565Cixm(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m6518lCixm(), this.f49387HgwGPDjtfZsNJMl);
        this.f49382hKqkFVO = new C1554ixm(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f49388fZsNJMl = (AccessibilityManager) m6505gwGPDjtfZsNJ().getSystemService("accessibility");
        A8 a8M46259DjtfZs = this.f49386Cixm.m46259DjtfZs();
        if (com.google.android.material.datepicker.RSAaYb.m46217NJMlCixm(contextThemeWrapper)) {
            i = AbstractC1114qe.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = AbstractC1114qe.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        viewInflate.setMinimumHeight(m46237RSAaYbLdHgw(m6505gwGPDjtfZsNJ()));
        GridView gridView = (GridView) viewInflate.findViewById(AbstractC1024oe.mtrl_calendar_days_of_week);
        ViewCompat.m4955kFVOXoBRSAaY(gridView, new C0120ixm());
        int iM46261lCixm = this.f49386Cixm.m46261lCixm();
        gridView.setAdapter((ListAdapter) (iM46261lCixm > 0 ? new C2351hKqkFVOXoBRSA(iM46261lCixm) : new C2351hKqkFVOXoBRSA()));
        gridView.setNumColumns(a8M46259DjtfZs.f16474RSAaY);
        gridView.setEnabled(false);
        this.f49389x9b5a29ab = (RecyclerView) viewInflate.findViewById(AbstractC1024oe.mtrl_calendar_months);
        this.f49389x9b5a29ab.setLayoutManager(new RSAaYb(m6518lCixm(), i2, false, i2));
        this.f49389x9b5a29ab.setTag(f49375EcrQTnpuWeUzy);
        com.google.android.material.datepicker.jtfZsNJMlC jtfzsnjmlc = new com.google.android.material.datepicker.jtfZsNJMlC(contextThemeWrapper, null, this.f49386Cixm, null, new oBRSAaY());
        this.f49389x9b5a29ab.setAdapter(jtfzsnjmlc);
        int integer = contextThemeWrapper.getResources().getInteger(AbstractC1069pe.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(AbstractC1024oe.mtrl_calendar_year_selector_frame);
        this.f49384EcrQTnpuWeUzyhK = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f49384EcrQTnpuWeUzyhK.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f49384EcrQTnpuWeUzyhK.setAdapter(new C1398ws(this));
            this.f49384EcrQTnpuWeUzyhK.m14303puWeUzyhK(m46244Cixm());
        }
        if (viewInflate.findViewById(AbstractC1024oe.month_navigation_fragment_toggle) != null) {
            m46243tfZsNJM(viewInflate, jtfzsnjmlc);
        }
        if (!com.google.android.material.datepicker.RSAaYb.m46217NJMlCixm(contextThemeWrapper)) {
            new PagerSnapHelper().m14613EcrQTnpuWeUzy(this.f49389x9b5a29ab);
        }
        this.f49389x9b5a29ab.m14332bLdHgwGPDjt(jtfzsnjmlc.m46273jtfZsNJMlC(this.f49380puWeUzyh));
        m46247GPDjtfZsNJ();
        return viewInflate;
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public void m46249Cixm() {
        DjtfZs djtfZs = this.f49378fZsNJMlCix;
        DjtfZs djtfZs2 = DjtfZs.YEAR;
        if (djtfZs == djtfZs2) {
            m46240xm(DjtfZs.DAY);
            this.f49389x9b5a29ab.announceForAccessibility(m6563ixm(AbstractC1159re.mtrl_picker_toggled_to_day_selection));
        } else if (djtfZs == DjtfZs.DAY) {
            m46240xm(djtfZs2);
            this.f49384EcrQTnpuWeUzyhK.announceForAccessibility(m6563ixm(AbstractC1159re.mtrl_picker_toggled_to_year_selection));
        }
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public final void m46250NJMlCixm(int i) {
        this.f49379JMlC.setEnabled(i + 1 < this.f49389x9b5a29ab.getAdapter().getItemCount());
        this.f49383zyhKq.setEnabled(i - 1 >= 0);
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public InterfaceC2579zyhK m46251Cixm() {
        return null;
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public static ixm m46232QTnpuWeUzyhK(InterfaceC2579zyhK interfaceC2579zyhK, int i, com.google.android.material.datepicker.zyhKqkFVOX zyhkqkfvox, QTnpuWeUzyhKqkFVO qTnpuWeUzyhKqkFVO) {
        ixm ixmVar = new ixm();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC2579zyhK);
        bundle.putParcelable(TmKfQlOa.crCPjesVSMhws, zyhkqkfvox);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", qTnpuWeUzyhKqkFVO);
        bundle.putParcelable("CURRENT_MONTH_KEY", zyhkqkfvox.m46264YbLdHgwGPDjtfZsN());
        ixmVar.m6489x6321fc81(bundle);
        return ixmVar;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
        super.mo6459RSAaYbLdHgwGPDjt(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f49387HgwGPDjtfZsNJMl);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f49386Cixm);
        bundle.putParcelable(dlDaqGe.jNdhw, null);
        bundle.putParcelable(JmghxPSwNM.NPwhatetxLZdMO, this.f49380puWeUzyh);
    }
}
