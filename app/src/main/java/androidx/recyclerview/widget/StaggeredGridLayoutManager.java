package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int[] f14437xb13f1487;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f14439EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public BitSet f14441RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f14442XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public OrientationHelper f14444lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f14446ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f14447sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public SavedState f14450Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Span[] f14451ixm;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f14455AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public OrientationHelper f14456xm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final LayoutState f14459hKqkFVOX;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f14448DjtfZsNJMl = -1;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f14452EcrQTnpuWeUz = false;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f14440VOXoBRSAa = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f14454LdHgwGPDjtfZsNJM = -1;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f14458jtfZsNJMlC = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public LazySpanLookup f14443zyhKqkFVO = new LazySpanLookup();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f14436lCixm = 2;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Rect f14445eUzyhK = new Rect();

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final AnchorInfo f14449OXoBRSAa = new AnchorInfo();

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f14453YbLdHgw = false;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f14438OXoBRS = true;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Runnable f14457VOXoBRSAaYb = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m14661zyh();
        }
    };

    public class AnchorInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14461EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14462RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f14463ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14464zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int[] f14465jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f14467oBRSAaY;

        public AnchorInfo() {
            m14683ixm();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14681EcrQTnpuWeUzy(int i) {
            if (this.f14463ixm) {
                this.f14461EcrQTnpuWeUzy = StaggeredGridLayoutManager.this.f14444lCixm.mo14199lCixm() - i;
            } else {
                this.f14461EcrQTnpuWeUzy = StaggeredGridLayoutManager.this.f14444lCixm.mo14202qkFVOXoB() + i;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14682RSAaYb(Span[] spanArr) {
            int length = spanArr.length;
            int[] iArr = this.f14465jtfZsNJMlC;
            if (iArr == null || iArr.length < length) {
                this.f14465jtfZsNJMlC = new int[StaggeredGridLayoutManager.this.f14451ixm.length];
            }
            for (int i = 0; i < length; i++) {
                this.f14465jtfZsNJMlC[i] = spanArr[i].m14712EcrQTnpuWeU(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14683ixm() {
            this.f14464zyhKqkFVOX = -1;
            this.f14461EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f14463ixm = false;
            this.f14462RSAaYb = false;
            this.f14467oBRSAaY = false;
            int[] iArr = this.f14465jtfZsNJMlC;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14684zyhKqkFVOX() {
            this.f14461EcrQTnpuWeUzy = this.f14463ixm ? StaggeredGridLayoutManager.this.f14444lCixm.mo14199lCixm() : StaggeredGridLayoutManager.this.f14444lCixm.mo14202qkFVOXoB();
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f14468jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Span f14469oBRSAaY;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m14685oBRSAaY() {
            return this.f14468jtfZsNJMlC;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public boolean f14476lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public boolean f14477EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f14478VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int[] f14479RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public List f14480zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public boolean f14481ZsNJMlCixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f14482EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f14483LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int[] f14484jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f14485hKqkFVOX;

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f14485hKqkFVOX);
            parcel.writeInt(this.f14482EcrQTnpuWeUz);
            parcel.writeInt(this.f14478VOXoBRSAa);
            if (this.f14478VOXoBRSAa > 0) {
                parcel.writeIntArray(this.f14479RSAaY);
            }
            parcel.writeInt(this.f14483LdHgwGPDjtfZsNJM);
            if (this.f14483LdHgwGPDjtfZsNJM > 0) {
                parcel.writeIntArray(this.f14484jtfZsNJMlC);
            }
            parcel.writeInt(this.f14476lCixm ? 1 : 0);
            parcel.writeInt(this.f14481ZsNJMlCixm ? 1 : 0);
            parcel.writeInt(this.f14477EcrQTnpuWeU ? 1 : 0);
            parcel.writeList(this.f14480zyhKqkFVO);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14704EcrQTnpuWeUzy() {
            this.f14479RSAaY = null;
            this.f14478VOXoBRSAa = 0;
            this.f14483LdHgwGPDjtfZsNJM = 0;
            this.f14484jtfZsNJMlC = null;
            this.f14480zyhKqkFVO = null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14705zyhKqkFVOX() {
            this.f14479RSAaY = null;
            this.f14478VOXoBRSAa = 0;
            this.f14485hKqkFVOX = -1;
            this.f14482EcrQTnpuWeUz = -1;
        }

        public SavedState(Parcel parcel) {
            this.f14485hKqkFVOX = parcel.readInt();
            this.f14482EcrQTnpuWeUz = parcel.readInt();
            int i = parcel.readInt();
            this.f14478VOXoBRSAa = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f14479RSAaY = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f14483LdHgwGPDjtfZsNJM = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f14484jtfZsNJMlC = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f14476lCixm = parcel.readInt() == 1;
            this.f14481ZsNJMlCixm = parcel.readInt() == 1;
            this.f14477EcrQTnpuWeU = parcel.readInt() == 1;
            this.f14480zyhKqkFVO = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f14478VOXoBRSAa = savedState.f14478VOXoBRSAa;
            this.f14485hKqkFVOX = savedState.f14485hKqkFVOX;
            this.f14482EcrQTnpuWeUz = savedState.f14482EcrQTnpuWeUz;
            this.f14479RSAaY = savedState.f14479RSAaY;
            this.f14483LdHgwGPDjtfZsNJM = savedState.f14483LdHgwGPDjtfZsNJM;
            this.f14484jtfZsNJMlC = savedState.f14484jtfZsNJMlC;
            this.f14476lCixm = savedState.f14476lCixm;
            this.f14481ZsNJMlCixm = savedState.f14481ZsNJMlCixm;
            this.f14477EcrQTnpuWeU = savedState.f14477EcrQTnpuWeU;
            this.f14480zyhKqkFVO = savedState.f14480zyhKqkFVO;
        }
    }

    public class Span {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f14491oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ArrayList f14489zyhKqkFVOX = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14487RSAaYb = 0;

        public Span(int i) {
            this.f14491oBRSAaY = i;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14708EcrQTnpuWeUzy(boolean z, int i) {
            int iM14709DjtfZs = z ? m14709DjtfZs(BRSAaYbLdHgw.MUTABLE_FLAG_MASK) : m14712EcrQTnpuWeU(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
            m14729oBRSAaY();
            if (iM14709DjtfZs == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iM14709DjtfZs >= StaggeredGridLayoutManager.this.f14444lCixm.mo14199lCixm()) {
                if (z || iM14709DjtfZs <= StaggeredGridLayoutManager.this.f14444lCixm.mo14202qkFVOXoB()) {
                    if (i != Integer.MIN_VALUE) {
                        iM14709DjtfZs += i;
                    }
                    this.f14488ixm = iM14709DjtfZs;
                    this.f14486EcrQTnpuWeUzy = iM14709DjtfZs;
                }
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int m14709DjtfZs(int i) {
            int i2 = this.f14488ixm;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f14489zyhKqkFVOX.size() == 0) {
                return i;
            }
            m14719ixm();
            return this.f14488ixm;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14710RSAaYb() {
            LazySpanLookup.FullSpanItem fullSpanItemM14698jtfZsNJMlC;
            View view = (View) this.f14489zyhKqkFVOX.get(0);
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            this.f14486EcrQTnpuWeUzy = StaggeredGridLayoutManager.this.f14444lCixm.mo14207qkFVOXoBRSAaY(view);
            if (layoutParamsM14723zyhKq.f14468jtfZsNJMlC && (fullSpanItemM14698jtfZsNJMlC = StaggeredGridLayoutManager.this.f14443zyhKqkFVO.m14698jtfZsNJMlC(layoutParamsM14723zyhKq.m14496zyhKqkFVOX())) != null && fullSpanItemM14698jtfZsNJMlC.f14474EcrQTnpuWeUz == -1) {
                this.f14486EcrQTnpuWeUzy -= fullSpanItemM14698jtfZsNJMlC.m14701zyhKqkFVOX(this.f14491oBRSAaY);
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int m14711fZsNJMl() {
            return this.f14487RSAaYb;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int m14712EcrQTnpuWeU(int i) {
            int i2 = this.f14486EcrQTnpuWeUzy;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f14489zyhKqkFVOX.size() == 0) {
                return i;
            }
            m14710RSAaYb();
            return this.f14486EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int m14713lCixm(int i, int i2, boolean z) {
            return m14720puWeUzyhK(i, i2, false, false, z);
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m14714lCixm(View view) {
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            layoutParamsM14723zyhKq.f14469oBRSAaY = this;
            this.f14489zyhKqkFVOX.add(0, view);
            this.f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            if (this.f14489zyhKqkFVOX.size() == 1) {
                this.f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            }
            if (layoutParamsM14723zyhKq.m14495ixm() || layoutParamsM14723zyhKq.m14493EcrQTnpuWeUzy()) {
                this.f14487RSAaYb += StaggeredGridLayoutManager.this.f14444lCixm.mo14210oBRSAaY(view);
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m14715DjtfZsNJMl() {
            int size = this.f14489zyhKqkFVOX.size();
            View view = (View) this.f14489zyhKqkFVOX.remove(size - 1);
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            layoutParamsM14723zyhKq.f14469oBRSAaY = null;
            if (layoutParamsM14723zyhKq.m14495ixm() || layoutParamsM14723zyhKq.m14493EcrQTnpuWeUzy()) {
                this.f14487RSAaYb -= StaggeredGridLayoutManager.this.f14444lCixm.mo14210oBRSAaY(view);
            }
            if (size == 1) {
                this.f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            }
            this.f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int m14716RSAaYbLdHgwGP() {
            int i = this.f14486EcrQTnpuWeUzy;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m14710RSAaYb();
            return this.f14486EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public View m14717qkFVOXoB(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f14489zyhKqkFVOX.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f14489zyhKqkFVOX.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f14452EcrQTnpuWeUz && staggeredGridLayoutManager.m14484jtfZsNJMl(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f14452EcrQTnpuWeUz && staggeredGridLayoutManager2.m14484jtfZsNJMl(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f14489zyhKqkFVOX.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) this.f14489zyhKqkFVOX.get(i3);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f14452EcrQTnpuWeUz && staggeredGridLayoutManager3.m14484jtfZsNJMl(view3) <= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f14452EcrQTnpuWeUz && staggeredGridLayoutManager4.m14484jtfZsNJMl(view3) >= i) || !view3.hasFocusable()) {
                    break;
                }
                i3++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void m14718ixm() {
            View view = (View) this.f14489zyhKqkFVOX.remove(0);
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            layoutParamsM14723zyhKq.f14469oBRSAaY = null;
            if (this.f14489zyhKqkFVOX.size() == 0) {
                this.f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            }
            if (layoutParamsM14723zyhKq.m14495ixm() || layoutParamsM14723zyhKq.m14493EcrQTnpuWeUzy()) {
                this.f14487RSAaYb -= StaggeredGridLayoutManager.this.f14444lCixm.mo14210oBRSAaY(view);
            }
            this.f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14719ixm() {
            LazySpanLookup.FullSpanItem fullSpanItemM14698jtfZsNJMlC;
            ArrayList arrayList = this.f14489zyhKqkFVOX;
            View view = (View) arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            this.f14488ixm = StaggeredGridLayoutManager.this.f14444lCixm.mo14196RSAaYb(view);
            if (layoutParamsM14723zyhKq.f14468jtfZsNJMlC && (fullSpanItemM14698jtfZsNJMlC = StaggeredGridLayoutManager.this.f14443zyhKqkFVO.m14698jtfZsNJMlC(layoutParamsM14723zyhKq.m14496zyhKqkFVOX())) != null && fullSpanItemM14698jtfZsNJMlC.f14474EcrQTnpuWeUz == 1) {
                this.f14488ixm += fullSpanItemM14698jtfZsNJMlC.m14701zyhKqkFVOX(this.f14491oBRSAaY);
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int m14720puWeUzyhK(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iMo14202qkFVOXoB = StaggeredGridLayoutManager.this.f14444lCixm.mo14202qkFVOXoB();
            int iMo14199lCixm = StaggeredGridLayoutManager.this.f14444lCixm.mo14199lCixm();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = (View) this.f14489zyhKqkFVOX.get(i);
                int iMo14207qkFVOXoBRSAaY = StaggeredGridLayoutManager.this.f14444lCixm.mo14207qkFVOXoBRSAaY(view);
                int iMo14196RSAaYb = StaggeredGridLayoutManager.this.f14444lCixm.mo14196RSAaYb(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iMo14207qkFVOXoBRSAaY >= iMo14199lCixm : iMo14207qkFVOXoBRSAaY > iMo14199lCixm;
                if (!z3 ? iMo14196RSAaYb > iMo14202qkFVOXoB : iMo14196RSAaYb >= iMo14202qkFVOXoB) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iMo14207qkFVOXoBRSAaY >= iMo14202qkFVOXoB && iMo14196RSAaYb <= iMo14199lCixm) {
                            return StaggeredGridLayoutManager.this.m14484jtfZsNJMl(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.m14484jtfZsNJMl(view);
                        }
                        if (iMo14207qkFVOXoBRSAaY < iMo14202qkFVOXoB || iMo14196RSAaYb > iMo14199lCixm) {
                            return StaggeredGridLayoutManager.this.m14484jtfZsNJMl(view);
                        }
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14721zyhKqkFVOX(View view) {
            LayoutParams layoutParamsM14723zyhKq = m14723zyhKq(view);
            layoutParamsM14723zyhKq.f14469oBRSAaY = this;
            this.f14489zyhKqkFVOX.add(view);
            this.f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            if (this.f14489zyhKqkFVOX.size() == 1) {
                this.f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            }
            if (layoutParamsM14723zyhKq.m14495ixm() || layoutParamsM14723zyhKq.m14493EcrQTnpuWeUzy()) {
                this.f14487RSAaYb += StaggeredGridLayoutManager.this.f14444lCixm.mo14210oBRSAaY(view);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int m14722YbLdHgwGPDjtfZsN() {
            int i = this.f14488ixm;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m14719ixm();
            return this.f14488ixm;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public LayoutParams m14723zyhKq(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m14724jtfZsNJMlC() {
            return StaggeredGridLayoutManager.this.f14452EcrQTnpuWeUz ? m14713lCixm(this.f14489zyhKqkFVOX.size() - 1, -1, true) : m14713lCixm(0, this.f14489zyhKqkFVOX.size(), true);
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m14725xm(int i) {
            this.f14486EcrQTnpuWeUzy = i;
            this.f14488ixm = i;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int m14726qkFVOXoBRSAaY() {
            return StaggeredGridLayoutManager.this.f14452EcrQTnpuWeUz ? m14713lCixm(0, this.f14489zyhKqkFVOX.size(), true) : m14713lCixm(this.f14489zyhKqkFVOX.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m14727OXoBRSAaYbL(int i) {
            int i2 = this.f14486EcrQTnpuWeUzy;
            if (i2 != Integer.MIN_VALUE) {
                this.f14486EcrQTnpuWeUzy = i2 + i;
            }
            int i3 = this.f14488ixm;
            if (i3 != Integer.MIN_VALUE) {
                this.f14488ixm = i3 + i;
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m14728zyhKqkFVOX() {
            this.f14486EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f14488ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14729oBRSAaY() {
            this.f14489zyhKqkFVOX.clear();
            m14728zyhKqkFVOX();
            this.f14487RSAaYb = 0;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties propertiesM14386x30d4d93a = RecyclerView.LayoutManager.m14386x30d4d93a(context, attributeSet, i, i2);
        m14635QTnpuWeUzyhKqkF(propertiesM14386x30d4d93a.f14354zyhKqkFVOX);
        m14647oBRSAa(propertiesM14386x30d4d93a.f14351EcrQTnpuWeUzy);
        m14680ixm(propertiesM14386x30d4d93a.f14353ixm);
        this.f14459hKqkFVOX = new LayoutState();
        m14642tfZsNJM();
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    private int m14623YbLdHgwGPDjtfZ(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        return ScrollbarHelper.m14595ixm(state, this.f14444lCixm, m14658oBRS(!this.f14438OXoBRS), m14629TnpuWeUzyh(!this.f14438OXoBRS), this, this.f14438OXoBRS);
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    private void m14624VOXoBRSAa(View view, int i, int i2, boolean z) {
        m14406EcrQTnpuWeU(view, this.f14445eUzyhK);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.f14445eUzyhK;
        int iM14644x1ca0eae6 = m14644x1ca0eae6(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.f14445eUzyhK;
        int iM14644x1ca0eae7 = m14644x1ca0eae6(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z ? m14422YbLdHgwGPDjtf(view, iM14644x1ca0eae6, iM14644x1ca0eae7, layoutParams) : m14478oBRSAaYbLdHgw(view, iM14644x1ca0eae6, iM14644x1ca0eae7, layoutParams)) {
            view.measure(iM14644x1ca0eae6, iM14644x1ca0eae7);
        }
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    private int m14625gwGPDjtfZsNJM(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        return ScrollbarHelper.m14594EcrQTnpuWeUzy(state, this.f14444lCixm, m14658oBRS(!this.f14438OXoBRS), m14629TnpuWeUzyh(!this.f14438OXoBRS), this, this.f14438OXoBRS, this.f14440VOXoBRSAa);
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    private int m14626RSAaYbLdHgwGP(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        return ScrollbarHelper.m14596zyhKqkFVOX(state, this.f14444lCixm, m14658oBRS(!this.f14438OXoBRS), m14629TnpuWeUzyh(!this.f14438OXoBRS), this, this.f14438OXoBRS);
    }

    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR, reason: contains not printable characters */
    private void m14627oBR() {
        if (this.f14447sNJMlCixm == 1 || !m14671()) {
            this.f14440VOXoBRSAa = this.f14452EcrQTnpuWeUz;
        } else {
            this.f14440VOXoBRSAa = !this.f14452EcrQTnpuWeUz;
        }
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    private int m14628XoB(int i) {
        if (i == 1) {
            return (this.f14447sNJMlCixm != 1 && m14671()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.f14447sNJMlCixm != 1 && m14671()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.f14447sNJMlCixm == 0) {
                return -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 33) {
            if (this.f14447sNJMlCixm == 1) {
                return -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 66) {
            if (this.f14447sNJMlCixm == 0) {
                return 1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 130 && this.f14447sNJMlCixm == 1) {
            return 1;
        }
        return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public View m14629TnpuWeUzyh(boolean z) {
        int iMo14202qkFVOXoB = this.f14444lCixm.mo14202qkFVOXoB();
        int iMo14199lCixm = this.f14444lCixm.mo14199lCixm();
        View view = null;
        for (int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1; iM14473VOXoBRSAaYb >= 0; iM14473VOXoBRSAaYb--) {
            View viewM14405xb13f1487 = m14405xb13f1487(iM14473VOXoBRSAaYb);
            int iMo14207qkFVOXoBRSAaY = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487);
            int iMo14196RSAaYb = this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1487);
            if (iMo14196RSAaYb > iMo14202qkFVOXoB && iMo14207qkFVOXoBRSAaY < iMo14199lCixm) {
                if (iMo14196RSAaYb <= iMo14199lCixm || !z) {
                    return viewM14405xb13f1487;
                }
                if (view == null) {
                    view = viewM14405xb13f1487;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public void mo13944GPDjtfZsNJMl(RecyclerView recyclerView, int i, int i2) {
        m14679x6fab2f24(i, i2, 1);
    }

    /* JADX INFO: renamed from: ၕªᎉº㹺EὈcιr㕴î㾲Qᕮø㳜Tᵓn㻆Ì㜴p㽵uᕯWⵎõ㓦eႭU㴘È㲏É㵗ÚᘇzኌûᚮyဓÅᆎÃሴÄ㩢ï, reason: contains not printable characters */
    public final void m14630EcrQTnpuWeUzy(int i, RecyclerView.State state) {
        int iMo14205zyhKq;
        int iMo14205zyhKq2;
        int iM14577ixm;
        LayoutState layoutState = this.f14459hKqkFVOX;
        boolean z = false;
        layoutState.f14127EcrQTnpuWeUzy = 0;
        layoutState.f14130ixm = i;
        if (!m14465Cixm() || (iM14577ixm = state.m14577ixm()) == -1) {
            iMo14205zyhKq = 0;
            iMo14205zyhKq2 = 0;
        } else {
            if (this.f14440VOXoBRSAa == (iM14577ixm < i)) {
                iMo14205zyhKq = this.f14444lCixm.mo14205zyhKq();
                iMo14205zyhKq2 = 0;
            } else {
                iMo14205zyhKq2 = this.f14444lCixm.mo14205zyhKq();
                iMo14205zyhKq = 0;
            }
        }
        if (m14439YbLdHgwGPDjtfZsN()) {
            this.f14459hKqkFVOX.f14133jtfZsNJMlC = this.f14444lCixm.mo14202qkFVOXoB() - iMo14205zyhKq2;
            this.f14459hKqkFVOX.f14134qkFVOXoBRSAaY = this.f14444lCixm.mo14199lCixm() + iMo14205zyhKq;
        } else {
            this.f14459hKqkFVOX.f14134qkFVOXoBRSAaY = this.f14444lCixm.mo14203puWeUzyhK() + iMo14205zyhKq;
            this.f14459hKqkFVOX.f14133jtfZsNJMlC = -iMo14205zyhKq2;
        }
        LayoutState layoutState2 = this.f14459hKqkFVOX;
        layoutState2.f14131puWeUzyhK = false;
        layoutState2.f14132zyhKqkFVOX = true;
        if (this.f14444lCixm.mo14204YbLdHgwGPDjtfZsN() == 0 && this.f14444lCixm.mo14203puWeUzyhK() == 0) {
            z = true;
        }
        layoutState2.f14129lCixm = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N */
    public boolean mo13946GPDjtfZsN() {
        return this.f14450Cixm == null;
    }

    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public void m14631Cixm(int i, RecyclerView.State state) {
        int iM14650QTnpuWeUzyhK;
        int i2;
        if (i > 0) {
            iM14650QTnpuWeUzyhK = m14664ixm();
            i2 = 1;
        } else {
            iM14650QTnpuWeUzyhK = m14650QTnpuWeUzyhK();
            i2 = -1;
        }
        this.f14459hKqkFVOX.f14132zyhKqkFVOX = true;
        m14630EcrQTnpuWeUzy(iM14650QTnpuWeUzyhK, state);
        m14667wGPDjtf(i2);
        LayoutState layoutState = this.f14459hKqkFVOX;
        layoutState.f14130ixm = iM14650QTnpuWeUzyhK + layoutState.f14128RSAaYb;
        layoutState.f14127EcrQTnpuWeUzy = Math.abs(i);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public final void m14632x2c73e2ee(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        boolean z2;
        SavedState savedState;
        AnchorInfo anchorInfo = this.f14449OXoBRSAa;
        if (!(this.f14450Cixm == null && this.f14454LdHgwGPDjtfZsNJM == -1) && state.m14575EcrQTnpuWeUzy() == 0) {
            m14409xa7fb02d5(recycler);
            anchorInfo.m14683ixm();
            return;
        }
        boolean z3 = (anchorInfo.f14467oBRSAaY && this.f14454LdHgwGPDjtfZsNJM == -1 && this.f14450Cixm == null) ? false : true;
        if (z3) {
            anchorInfo.m14683ixm();
            if (this.f14450Cixm != null) {
                m14648zyhKqkFVO(anchorInfo);
            } else {
                m14627oBR();
                anchorInfo.f14463ixm = this.f14440VOXoBRSAa;
            }
            m14639YbLdHgwGPDjt(state, anchorInfo);
            anchorInfo.f14467oBRSAaY = true;
        }
        if (this.f14450Cixm == null && this.f14454LdHgwGPDjtfZsNJM == -1 && (anchorInfo.f14463ixm != this.f14446ZsNJMlCixm || m14671() != this.f14439EcrQTnpuWeU)) {
            this.f14443zyhKqkFVO.m14686EcrQTnpuWeUzy();
            anchorInfo.f14462RSAaYb = true;
        }
        if (m14473VOXoBRSAaYb() > 0 && ((savedState = this.f14450Cixm) == null || savedState.f14478VOXoBRSAa < 1)) {
            if (anchorInfo.f14462RSAaYb) {
                for (int i = 0; i < this.f14448DjtfZsNJMl; i++) {
                    this.f14451ixm[i].m14729oBRSAaY();
                    int i2 = anchorInfo.f14461EcrQTnpuWeUzy;
                    if (i2 != Integer.MIN_VALUE) {
                        this.f14451ixm[i].m14725xm(i2);
                    }
                }
            } else if (z3 || this.f14449OXoBRSAa.f14465jtfZsNJMlC == null) {
                for (int i3 = 0; i3 < this.f14448DjtfZsNJMl; i3++) {
                    this.f14451ixm[i3].m14708EcrQTnpuWeUzy(this.f14440VOXoBRSAa, anchorInfo.f14461EcrQTnpuWeUzy);
                }
                this.f14449OXoBRSAa.m14682RSAaYb(this.f14451ixm);
            } else {
                for (int i4 = 0; i4 < this.f14448DjtfZsNJMl; i4++) {
                    Span span = this.f14451ixm[i4];
                    span.m14729oBRSAaY();
                    span.m14725xm(this.f14449OXoBRSAa.f14465jtfZsNJMlC[i4]);
                }
            }
        }
        m14458LdHgwGPDjtfZsNJM(recycler);
        this.f14459hKqkFVOX.f14132zyhKqkFVOX = false;
        this.f14453YbLdHgw = false;
        m14653YbLdHgwGPDjtfZsNJM(this.f14456xm.mo14205zyhKq());
        m14630EcrQTnpuWeUzy(anchorInfo.f14464zyhKqkFVOX, state);
        if (anchorInfo.f14463ixm) {
            m14667wGPDjtf(-1);
            m14652Cixm(recycler, this.f14459hKqkFVOX, state);
            m14667wGPDjtf(1);
            LayoutState layoutState = this.f14459hKqkFVOX;
            layoutState.f14130ixm = anchorInfo.f14464zyhKqkFVOX + layoutState.f14128RSAaYb;
            m14652Cixm(recycler, layoutState, state);
        } else {
            m14667wGPDjtf(1);
            m14652Cixm(recycler, this.f14459hKqkFVOX, state);
            m14667wGPDjtf(-1);
            LayoutState layoutState2 = this.f14459hKqkFVOX;
            layoutState2.f14130ixm = anchorInfo.f14464zyhKqkFVOX + layoutState2.f14128RSAaYb;
            m14652Cixm(recycler, layoutState2, state);
        }
        m14651zyhKqkFV();
        if (m14473VOXoBRSAaYb() > 0) {
            if (this.f14440VOXoBRSAa) {
                m14670RSAaYbLdHgw(recycler, state, true);
                m14654HgwGPDjtfZsNJM(recycler, state, false);
            } else {
                m14654HgwGPDjtfZsNJM(recycler, state, true);
                m14670RSAaYbLdHgw(recycler, state, false);
            }
        }
        if (z && !state.m14581oBRSAaY() && this.f14436lCixm != 0 && m14473VOXoBRSAaYb() > 0 && (this.f14453YbLdHgw || m14665xd714511d() != null)) {
            m14461fZsNJMlCixm(this.f14457VOXoBRSAaYb);
            z2 = m14661zyh();
        }
        if (state.m14581oBRSAaY()) {
            this.f14449OXoBRSAa.m14683ixm();
        }
        this.f14446ZsNJMlCixm = anchorInfo.f14463ixm;
        this.f14439EcrQTnpuWeU = m14671();
        if (z2) {
            this.f14449OXoBRSAa.m14683ixm();
            m14632x2c73e2ee(recycler, state, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public void mo13949sNJMl(RecyclerView recyclerView) {
        this.f14443zyhKqkFVO.m14686EcrQTnpuWeUzy();
        m14486ZsNJMlCi();
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public final int m14633xm(int i) {
        int iM14712EcrQTnpuWeU = this.f14451ixm[0].m14712EcrQTnpuWeU(i);
        for (int i2 = 1; i2 < this.f14448DjtfZsNJMl; i2++) {
            int iM14712EcrQTnpuWeU2 = this.f14451ixm[i2].m14712EcrQTnpuWeU(i);
            if (iM14712EcrQTnpuWeU2 > iM14712EcrQTnpuWeU) {
                iM14712EcrQTnpuWeU = iM14712EcrQTnpuWeU2;
            }
        }
        return iM14712EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public final int m14634oBRSAaYbL(int i) {
        if (m14473VOXoBRSAaYb() == 0) {
            return this.f14440VOXoBRSAa ? 1 : -1;
        }
        return (i < m14650QTnpuWeUzyhK()) != this.f14440VOXoBRSAa ? -1 : 1;
    }

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public void m14635QTnpuWeUzyhKqkF(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo14093qkFVOXoB(null);
        if (i == this.f14447sNJMlCixm) {
            return;
        }
        this.f14447sNJMlCixm = i;
        OrientationHelper orientationHelper = this.f14444lCixm;
        this.f14444lCixm = this.f14456xm;
        this.f14456xm = orientationHelper;
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
    public void mo13951lCixm(RecyclerView.State state) {
        super.mo13951lCixm(state);
        this.f14454LdHgwGPDjtfZsNJM = -1;
        this.f14458jtfZsNJMlC = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f14450Cixm = null;
        this.f14449OXoBRSAa.m14683ixm();
    }

    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç, reason: contains not printable characters */
    public final void m14636hKqkFV(RecyclerView.Recycler recycler, int i) {
        while (m14473VOXoBRSAaYb() > 0) {
            View viewM14405xb13f1487 = m14405xb13f1487(0);
            if (this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1487) > i || this.f14444lCixm.mo14198EcrQTnpuWeU(viewM14405xb13f1487) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewM14405xb13f1487.getLayoutParams();
            if (layoutParams.f14468jtfZsNJMlC) {
                for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
                    if (this.f14451ixm[i2].f14489zyhKqkFVOX.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f14448DjtfZsNJMl; i3++) {
                    this.f14451ixm[i3].m14718ixm();
                }
            } else if (layoutParams.f14469oBRSAaY.f14489zyhKqkFVOX.size() == 1) {
                return;
            } else {
                layoutParams.f14469oBRSAaY.m14718ixm();
            }
            m14396GPDjtfZsNJ(viewM14405xb13f1487, recycler);
        }
    }

    /* JADX INFO: renamed from: ᐉÿ㼑C㲅µᾞñᬰåᇵiΩxᒾm㹵Ëⲗëᡚ㣷ႨႯ, reason: contains not printable characters */
    public final void m14637Cixm(Span span, int i, int i2) {
        int iM14711fZsNJMl = span.m14711fZsNJMl();
        if (i == -1) {
            if (span.m14716RSAaYbLdHgwGP() + iM14711fZsNJMl <= i2) {
                this.f14441RSAaY.set(span.f14491oBRSAaY, false);
            }
        } else if (span.m14722YbLdHgwGPDjtfZsN() - iM14711fZsNJMl >= i2) {
            this.f14441RSAaY.set(span.f14491oBRSAaY, false);
        }
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public final int m14638ZsNJMl(int i) {
        int iM14709DjtfZs = this.f14451ixm[0].m14709DjtfZs(i);
        for (int i2 = 1; i2 < this.f14448DjtfZsNJMl; i2++) {
            int iM14709DjtfZs2 = this.f14451ixm[i2].m14709DjtfZs(i);
            if (iM14709DjtfZs2 > iM14709DjtfZs) {
                iM14709DjtfZs = iM14709DjtfZs2;
            }
        }
        return iM14709DjtfZs;
    }

    /* JADX INFO: renamed from: ᓤêႥã㬜æᘸYኳÐ㻯bᇷÓ㽜LᡵdⳁHㇶìᏉg㟘w㯀áⰨGㄐP㭺Dㅇj㘆Ç㢠tᬙâ, reason: contains not printable characters */
    public void m14639YbLdHgwGPDjt(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (m14673xfc7664fc(state, anchorInfo) || m14646TnpuWeUzyh(state, anchorInfo)) {
            return;
        }
        anchorInfo.m14684zyhKqkFVOX();
        anchorInfo.f14464zyhKqkFVOX = 0;
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public final int m14640oBRSAaYb(int i) {
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        for (int i2 = 0; i2 < iM14473VOXoBRSAaYb; i2++) {
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(m14405xb13f1487(i2));
            if (iM14484jtfZsNJMl >= 0 && iM14484jtfZsNJMl < i) {
                return iM14484jtfZsNJMl;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public final boolean m14641xe272e21e(Span span) {
        boolean z;
        if (!this.f14440VOXoBRSAa) {
            if (span.m14716RSAaYbLdHgwGP() > this.f14444lCixm.mo14202qkFVOXoB()) {
                z = span.m14723zyhKq((View) span.f14489zyhKqkFVOX.get(0)).f14468jtfZsNJMlC;
                return !z;
            }
            return false;
        }
        if (span.m14722YbLdHgwGPDjtfZsN() < this.f14444lCixm.mo14199lCixm()) {
            ArrayList arrayList = span.f14489zyhKqkFVOX;
            z = span.m14723zyhKq((View) arrayList.get(arrayList.size() - 1)).f14468jtfZsNJMlC;
            return !z;
        }
        return false;
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public final void m14642tfZsNJM() {
        this.f14444lCixm = OrientationHelper.m14192EcrQTnpuWeUzy(this, this.f14447sNJMlCixm);
        this.f14456xm = OrientationHelper.m14192EcrQTnpuWeUzy(this, 1 - this.f14447sNJMlCixm);
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public boolean m14643npuWeUzy() {
        int iM14712EcrQTnpuWeU = this.f14451ixm[0].m14712EcrQTnpuWeU(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        for (int i = 1; i < this.f14448DjtfZsNJMl; i++) {
            if (this.f14451ixm[i].m14712EcrQTnpuWeU(BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != iM14712EcrQTnpuWeU) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
    public Parcelable mo14082xb6ca75cb() {
        int iM14712EcrQTnpuWeU;
        int iMo14202qkFVOXoB;
        int[] iArr;
        if (this.f14450Cixm != null) {
            return new SavedState(this.f14450Cixm);
        }
        SavedState savedState = new SavedState();
        savedState.f14476lCixm = this.f14452EcrQTnpuWeUz;
        savedState.f14481ZsNJMlCixm = this.f14446ZsNJMlCixm;
        savedState.f14477EcrQTnpuWeU = this.f14439EcrQTnpuWeU;
        LazySpanLookup lazySpanLookup = this.f14443zyhKqkFVO;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f14471zyhKqkFVOX) == null) {
            savedState.f14483LdHgwGPDjtfZsNJM = 0;
        } else {
            savedState.f14484jtfZsNJMlC = iArr;
            savedState.f14483LdHgwGPDjtfZsNJM = iArr.length;
            savedState.f14480zyhKqkFVO = lazySpanLookup.f14470EcrQTnpuWeUzy;
        }
        if (m14473VOXoBRSAaYb() <= 0) {
            savedState.f14485hKqkFVOX = -1;
            savedState.f14482EcrQTnpuWeUz = -1;
            savedState.f14478VOXoBRSAa = 0;
            return savedState;
        }
        savedState.f14485hKqkFVOX = this.f14446ZsNJMlCixm ? m14664ixm() : m14650QTnpuWeUzyhK();
        savedState.f14482EcrQTnpuWeUz = m14678Cixm();
        int i = this.f14448DjtfZsNJMl;
        savedState.f14478VOXoBRSAa = i;
        savedState.f14479RSAaY = new int[i];
        for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
            if (this.f14446ZsNJMlCixm) {
                iM14712EcrQTnpuWeU = this.f14451ixm[i2].m14709DjtfZs(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
                if (iM14712EcrQTnpuWeU != Integer.MIN_VALUE) {
                    iMo14202qkFVOXoB = this.f14444lCixm.mo14199lCixm();
                    iM14712EcrQTnpuWeU -= iMo14202qkFVOXoB;
                }
            } else {
                iM14712EcrQTnpuWeU = this.f14451ixm[i2].m14712EcrQTnpuWeU(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
                if (iM14712EcrQTnpuWeU != Integer.MIN_VALUE) {
                    iMo14202qkFVOXoB = this.f14444lCixm.mo14202qkFVOXoB();
                    iM14712EcrQTnpuWeU -= iMo14202qkFVOXoB;
                }
            }
            savedState.f14479RSAaY[i2] = iM14712EcrQTnpuWeU;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public void mo14083kFVOXoB(AccessibilityEvent accessibilityEvent) {
        super.mo14083kFVOXoB(accessibilityEvent);
        if (m14473VOXoBRSAaYb() > 0) {
            View viewM14658oBRS = m14658oBRS(false);
            View viewM14629TnpuWeUzyh = m14629TnpuWeUzyh(false);
            if (viewM14658oBRS == null || viewM14629TnpuWeUzyh == null) {
                return;
            }
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(viewM14658oBRS);
            int iM14484jtfZsNJMl2 = m14484jtfZsNJMl(viewM14629TnpuWeUzyh);
            if (iM14484jtfZsNJMl < iM14484jtfZsNJMl2) {
                accessibilityEvent.setFromIndex(iM14484jtfZsNJMl);
                accessibilityEvent.setToIndex(iM14484jtfZsNJMl2);
            } else {
                accessibilityEvent.setFromIndex(iM14484jtfZsNJMl2);
                accessibilityEvent.setToIndex(iM14484jtfZsNJMl);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo13955VOXoBRSAa(RecyclerView.State state) {
        return m14625gwGPDjtfZsNJM(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public void mo14418JMlC(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f14443zyhKqkFVO.m14686EcrQTnpuWeUzy();
        for (int i = 0; i < this.f14448DjtfZsNJMl; i++) {
            this.f14451ixm[i].m14729oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N, reason: contains not printable characters */
    public final int m14644x1ca0eae6(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public final LazySpanLookup.FullSpanItem m14645x28790d1(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f14472VOXoBRSAa = new int[this.f14448DjtfZsNJMl];
        for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
            fullSpanItem.f14472VOXoBRSAa[i2] = this.f14451ixm[i2].m14712EcrQTnpuWeU(i) - i;
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô, reason: contains not printable characters */
    public final boolean m14646TnpuWeUzyh(RecyclerView.State state, AnchorInfo anchorInfo) {
        anchorInfo.f14464zyhKqkFVOX = this.f14446ZsNJMlCixm ? m14668npuWeUzy(state.m14575EcrQTnpuWeUzy()) : m14640oBRSAaYb(state.m14575EcrQTnpuWeUzy());
        anchorInfo.f14461EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public int mo13958RSAaY(RecyclerView.State state) {
        return m14623YbLdHgwGPDjtfZ(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public RecyclerView.LayoutParams mo13959XoBRSAaYbLdHgw() {
        return this.f14447sNJMlCixm == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public void mo13960NJMlC(RecyclerView recyclerView, int i, int i2, int i3) {
        m14679x6fab2f24(i, i2, 8);
    }

    /* JADX INFO: renamed from: ᥬäⱚo㒅B㢒íዎüⰔÎᗑÔゟý㭼R㶍SဿA㑺Ñ㭞aᦀê, reason: contains not printable characters */
    public void m14647oBRSAa(int i) {
        mo14093qkFVOXoB(null);
        if (i != this.f14448DjtfZsNJMl) {
            m14660XoB();
            this.f14448DjtfZsNJMl = i;
            this.f14441RSAaY = new BitSet(this.f14448DjtfZsNJMl);
            this.f14451ixm = new Span[this.f14448DjtfZsNJMl];
            for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
                this.f14451ixm[i2] = new Span(i2);
            }
            m14486ZsNJMlCi();
        }
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public final void m14648zyhKqkFVO(AnchorInfo anchorInfo) {
        SavedState savedState = this.f14450Cixm;
        int i = savedState.f14478VOXoBRSAa;
        if (i > 0) {
            if (i == this.f14448DjtfZsNJMl) {
                for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
                    this.f14451ixm[i2].m14729oBRSAaY();
                    SavedState savedState2 = this.f14450Cixm;
                    int iMo14199lCixm = savedState2.f14479RSAaY[i2];
                    if (iMo14199lCixm != Integer.MIN_VALUE) {
                        iMo14199lCixm += savedState2.f14481ZsNJMlCixm ? this.f14444lCixm.mo14199lCixm() : this.f14444lCixm.mo14202qkFVOXoB();
                    }
                    this.f14451ixm[i2].m14725xm(iMo14199lCixm);
                }
            } else {
                savedState.m14704EcrQTnpuWeUzy();
                SavedState savedState3 = this.f14450Cixm;
                savedState3.f14485hKqkFVOX = savedState3.f14482EcrQTnpuWeUz;
            }
        }
        SavedState savedState4 = this.f14450Cixm;
        this.f14439EcrQTnpuWeU = savedState4.f14477EcrQTnpuWeU;
        m14680ixm(savedState4.f14476lCixm);
        m14627oBR();
        SavedState savedState5 = this.f14450Cixm;
        int i3 = savedState5.f14485hKqkFVOX;
        if (i3 != -1) {
            this.f14454LdHgwGPDjtfZsNJM = i3;
            anchorInfo.f14463ixm = savedState5.f14481ZsNJMlCixm;
        } else {
            anchorInfo.f14463ixm = this.f14440VOXoBRSAa;
        }
        if (savedState5.f14483LdHgwGPDjtfZsNJM > 1) {
            LazySpanLookup lazySpanLookup = this.f14443zyhKqkFVO;
            lazySpanLookup.f14471zyhKqkFVOX = savedState5.f14484jtfZsNJMlC;
            lazySpanLookup.f14470EcrQTnpuWeUzy = savedState5.f14480zyhKqkFVO;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo14086lCixm(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iM14709DjtfZs;
        int iM14712EcrQTnpuWeU;
        if (this.f14447sNJMlCixm != 0) {
            i = i2;
        }
        if (m14473VOXoBRSAaYb() == 0 || i == 0) {
            return;
        }
        m14631Cixm(i, state);
        int[] iArr = this.f14437xb13f1487;
        if (iArr == null || iArr.length < this.f14448DjtfZsNJMl) {
            this.f14437xb13f1487 = new int[this.f14448DjtfZsNJMl];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f14448DjtfZsNJMl; i4++) {
            LayoutState layoutState = this.f14459hKqkFVOX;
            if (layoutState.f14128RSAaYb == -1) {
                iM14709DjtfZs = layoutState.f14133jtfZsNJMlC;
                iM14712EcrQTnpuWeU = this.f14451ixm[i4].m14712EcrQTnpuWeU(iM14709DjtfZs);
            } else {
                iM14709DjtfZs = this.f14451ixm[i4].m14709DjtfZs(layoutState.f14134qkFVOXoBRSAaY);
                iM14712EcrQTnpuWeU = this.f14459hKqkFVOX.f14134qkFVOXoBRSAaY;
            }
            int i5 = iM14709DjtfZs - iM14712EcrQTnpuWeU;
            if (i5 >= 0) {
                this.f14437xb13f1487[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.f14437xb13f1487, 0, i3);
        for (int i6 = 0; i6 < i3 && this.f14459hKqkFVOX.m14065zyhKqkFVOX(state); i6++) {
            layoutPrefetchRegistry.mo13940zyhKqkFVOX(this.f14459hKqkFVOX.f14130ixm, this.f14437xb13f1487[i6]);
            LayoutState layoutState2 = this.f14459hKqkFVOX;
            layoutState2.f14130ixm += layoutState2.f14128RSAaYb;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public RecyclerView.LayoutParams mo13963eUzyhK(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public final void m14649Cixm(View view, LayoutParams layoutParams, LayoutState layoutState) {
        if (layoutState.f14135oBRSAaY == 1) {
            if (layoutParams.f14468jtfZsNJMlC) {
                m14677xm(view);
                return;
            } else {
                layoutParams.f14469oBRSAaY.m14721zyhKqkFVOX(view);
                return;
            }
        }
        if (layoutParams.f14468jtfZsNJMlC) {
            m14675YbLdHgwGPDjtfZsN(view);
        } else {
            layoutParams.f14469oBRSAaY.m14714lCixm(view);
        }
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public int m14650QTnpuWeUzyhK() {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        return m14484jtfZsNJMl(m14405xb13f1487(0));
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public final void m14651zyhKqkFV() {
        if (this.f14456xm.mo14204YbLdHgwGPDjtfZsN() == 1073741824) {
            return;
        }
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        float fMax = 0.0f;
        for (int i = 0; i < iM14473VOXoBRSAaYb; i++) {
            View viewM14405xb13f1487 = m14405xb13f1487(i);
            float fMo14210oBRSAaY = this.f14456xm.mo14210oBRSAaY(viewM14405xb13f1487);
            if (fMo14210oBRSAaY >= fMax) {
                if (((LayoutParams) viewM14405xb13f1487.getLayoutParams()).m14685oBRSAaY()) {
                    fMo14210oBRSAaY = (fMo14210oBRSAaY * 1.0f) / this.f14448DjtfZsNJMl;
                }
                fMax = Math.max(fMax, fMo14210oBRSAaY);
            }
        }
        int i2 = this.f14455AaYbLdHgwGPDjtfZ;
        int iRound = Math.round(fMax * this.f14448DjtfZsNJMl);
        if (this.f14456xm.mo14204YbLdHgwGPDjtfZsN() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f14456xm.mo14205zyhKq());
        }
        m14653YbLdHgwGPDjtfZsNJM(iRound);
        if (this.f14455AaYbLdHgwGPDjtfZ == i2) {
            return;
        }
        for (int i3 = 0; i3 < iM14473VOXoBRSAaYb; i3++) {
            View viewM14405xb13f1488 = m14405xb13f1487(i3);
            LayoutParams layoutParams = (LayoutParams) viewM14405xb13f1488.getLayoutParams();
            if (!layoutParams.f14468jtfZsNJMlC) {
                if (m14671() && this.f14447sNJMlCixm == 1) {
                    int i4 = this.f14448DjtfZsNJMl;
                    int i5 = layoutParams.f14469oBRSAaY.f14491oBRSAaY;
                    viewM14405xb13f1488.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f14455AaYbLdHgwGPDjtfZ) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = layoutParams.f14469oBRSAaY.f14491oBRSAaY;
                    int i7 = this.f14455AaYbLdHgwGPDjtfZ * i6;
                    int i8 = i6 * i2;
                    if (this.f14447sNJMlCixm == 1) {
                        viewM14405xb13f1488.offsetLeftAndRight(i7 - i8);
                    } else {
                        viewM14405xb13f1488.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public final int m14652Cixm(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        int iM14638ZsNJMl;
        Span spanM14676NJMlCixm;
        int iM14674Cixm;
        int iMo14210oBRSAaY;
        int iMo14202qkFVOXoB;
        int iMo14210oBRSAaY2;
        ?? r0;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r8 = 0;
        staggeredGridLayoutManager.f14441RSAaY.set(0, staggeredGridLayoutManager.f14448DjtfZsNJMl, true);
        if (staggeredGridLayoutManager.f14459hKqkFVOX.f14129lCixm) {
            i = layoutState.f14135oBRSAaY == 1 ? Integer.MAX_VALUE : BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        } else {
            i = layoutState.f14135oBRSAaY == 1 ? layoutState.f14134qkFVOXoBRSAaY + layoutState.f14127EcrQTnpuWeUzy : layoutState.f14133jtfZsNJMlC - layoutState.f14127EcrQTnpuWeUzy;
        }
        int i2 = i;
        staggeredGridLayoutManager.m14655x1804d471(layoutState.f14135oBRSAaY, i2);
        int iMo14199lCixm = staggeredGridLayoutManager.f14440VOXoBRSAa ? staggeredGridLayoutManager.f14444lCixm.mo14199lCixm() : staggeredGridLayoutManager.f14444lCixm.mo14202qkFVOXoB();
        boolean z = false;
        ?? r1 = staggeredGridLayoutManager;
        while (layoutState.m14065zyhKqkFVOX(state) && (r1.f14459hKqkFVOX.f14129lCixm || !r1.f14441RSAaY.isEmpty())) {
            View viewM14064EcrQTnpuWeUzy = layoutState.m14064EcrQTnpuWeUzy(recycler);
            LayoutParams layoutParams = (LayoutParams) viewM14064EcrQTnpuWeUzy.getLayoutParams();
            int iM14496zyhKqkFVOX = layoutParams.m14496zyhKqkFVOX();
            int iM14699qkFVOXoBRSAaY = r1.f14443zyhKqkFVO.m14699qkFVOXoBRSAaY(iM14496zyhKqkFVOX);
            ?? r5 = iM14699qkFVOXoBRSAaY == -1 ? 1 : r8;
            if (r5 != 0) {
                spanM14676NJMlCixm = layoutParams.f14468jtfZsNJMlC ? r1.f14451ixm[r8] : r1.m14676NJMlCixm(layoutState);
                r1.f14443zyhKqkFVO.m14697zyhKq(iM14496zyhKqkFVOX, spanM14676NJMlCixm);
            } else {
                spanM14676NJMlCixm = r1.f14451ixm[iM14699qkFVOXoBRSAaY];
            }
            Span span = spanM14676NJMlCixm;
            layoutParams.f14469oBRSAaY = span;
            if (layoutState.f14135oBRSAaY == 1) {
                r1.m14403fZsNJMl(viewM14064EcrQTnpuWeUzy);
            } else {
                r1.m14455YbLdHgwGPDjtfZsN(viewM14064EcrQTnpuWeUzy, r8);
            }
            r1.m14663puWeUzyhKqkFV(viewM14064EcrQTnpuWeUzy, layoutParams, r8);
            if (layoutState.f14135oBRSAaY == 1) {
                iMo14210oBRSAaY = layoutParams.f14468jtfZsNJMlC ? r1.m14638ZsNJMl(iMo14199lCixm) : span.m14709DjtfZs(iMo14199lCixm);
                iM14674Cixm = r1.f14444lCixm.mo14210oBRSAaY(viewM14064EcrQTnpuWeUzy) + iMo14210oBRSAaY;
                if (r5 != 0 && layoutParams.f14468jtfZsNJMlC) {
                    LazySpanLookup.FullSpanItem fullSpanItemM14657puWeUzyhKqkFVO = r1.m14657puWeUzyhKqkFVO(iMo14210oBRSAaY);
                    fullSpanItemM14657puWeUzyhKqkFVO.f14474EcrQTnpuWeUz = -1;
                    fullSpanItemM14657puWeUzyhKqkFVO.f14475hKqkFVOX = iM14496zyhKqkFVOX;
                    r1.f14443zyhKqkFVO.m14695zyhKqkFVOX(fullSpanItemM14657puWeUzyhKqkFVO);
                }
            } else {
                iM14674Cixm = layoutParams.f14468jtfZsNJMlC ? r1.m14674Cixm(iMo14199lCixm) : span.m14712EcrQTnpuWeU(iMo14199lCixm);
                iMo14210oBRSAaY = iM14674Cixm - r1.f14444lCixm.mo14210oBRSAaY(viewM14064EcrQTnpuWeUzy);
                if (r5 != 0 && layoutParams.f14468jtfZsNJMlC) {
                    LazySpanLookup.FullSpanItem fullSpanItemM14645x28790d1 = r1.m14645x28790d1(iM14674Cixm);
                    fullSpanItemM14645x28790d1.f14474EcrQTnpuWeUz = 1;
                    fullSpanItemM14645x28790d1.f14475hKqkFVOX = iM14496zyhKqkFVOX;
                    r1.f14443zyhKqkFVO.m14695zyhKqkFVOX(fullSpanItemM14645x28790d1);
                }
            }
            if (layoutParams.f14468jtfZsNJMlC && layoutState.f14128RSAaYb == -1) {
                if (r5 != 0) {
                    r1.f14453YbLdHgw = true;
                } else {
                    if (!(layoutState.f14135oBRSAaY == 1 ? r1.m14662xd142c30e() : r1.m14643npuWeUzy())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM14698jtfZsNJMlC = r1.f14443zyhKqkFVO.m14698jtfZsNJMlC(iM14496zyhKqkFVOX);
                        if (fullSpanItemM14698jtfZsNJMlC != null) {
                            fullSpanItemM14698jtfZsNJMlC.f14473RSAaY = true;
                        }
                        r1.f14453YbLdHgw = true;
                    }
                }
            }
            r1.m14649Cixm(viewM14064EcrQTnpuWeUzy, layoutParams, layoutState);
            if (r1.m14671() && r1.f14447sNJMlCixm == 1) {
                iMo14210oBRSAaY2 = layoutParams.f14468jtfZsNJMlC ? r1.f14456xm.mo14199lCixm() : r1.f14456xm.mo14199lCixm() - (((r1.f14448DjtfZsNJMl - 1) - span.f14491oBRSAaY) * r1.f14455AaYbLdHgwGPDjtfZ);
                iMo14202qkFVOXoB = iMo14210oBRSAaY2 - r1.f14456xm.mo14210oBRSAaY(viewM14064EcrQTnpuWeUzy);
            } else {
                iMo14202qkFVOXoB = layoutParams.f14468jtfZsNJMlC ? r1.f14456xm.mo14202qkFVOXoB() : (span.f14491oBRSAaY * r1.f14455AaYbLdHgwGPDjtfZ) + r1.f14456xm.mo14202qkFVOXoB();
                iMo14210oBRSAaY2 = r1.f14456xm.mo14210oBRSAaY(viewM14064EcrQTnpuWeUzy) + iMo14202qkFVOXoB;
            }
            int i3 = iMo14210oBRSAaY2;
            int i4 = iMo14202qkFVOXoB;
            if (r1.f14447sNJMlCixm == 1) {
                r1.m14416fZsNJMlCix(viewM14064EcrQTnpuWeUzy, i4, iMo14210oBRSAaY, i3, iM14674Cixm);
                r0 = this;
            } else {
                r1.m14416fZsNJMlCix(viewM14064EcrQTnpuWeUzy, iMo14210oBRSAaY, i4, iM14674Cixm, i3);
                r0 = r1;
            }
            if (layoutParams.f14468jtfZsNJMlC) {
                r0.m14655x1804d471(r0.f14459hKqkFVOX.f14135oBRSAaY, i2);
            } else {
                r0.m14637Cixm(span, r0.f14459hKqkFVOX.f14135oBRSAaY, i2);
            }
            r0.m14669fZsNJMl(recycler, r0.f14459hKqkFVOX);
            if (r0.f14459hKqkFVOX.f14131puWeUzyhK && viewM14064EcrQTnpuWeUzy.hasFocusable()) {
                if (layoutParams.f14468jtfZsNJMlC) {
                    r0.f14441RSAaY.clear();
                } else {
                    r0.f14441RSAaY.set(span.f14491oBRSAaY, false);
                }
            }
            z = true;
            r8 = 0;
            r1 = r0;
        }
        if (!z) {
            r1.m14669fZsNJMl(recycler, r1.f14459hKqkFVOX);
        }
        if (r1.f14459hKqkFVOX.f14135oBRSAaY == -1) {
            iM14638ZsNJMl = r1.f14444lCixm.mo14202qkFVOXoB() - r1.m14674Cixm(r1.f14444lCixm.mo14202qkFVOXoB());
        } else {
            iM14638ZsNJMl = r1.m14638ZsNJMl(r1.f14444lCixm.mo14199lCixm()) - r1.f14444lCixm.mo14199lCixm();
        }
        if (iM14638ZsNJMl > 0) {
            return Math.min(layoutState.f14127EcrQTnpuWeUzy, iM14638ZsNJMl);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public int mo14090sNJMlCixm(RecyclerView.State state) {
        return m14626RSAaYbLdHgwGP(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public void mo14436zyhKq(int i) {
        super.mo14436zyhKq(i);
        for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
            this.f14451ixm[i2].m14727OXoBRSAaYbL(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public boolean mo13965DjtfZsNJMl(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: renamed from: ỔYᣭÐ㘍b㝾ÓḞLẸdអHጿì㥂gᅲw㴵á㳫G㝕PᱷD㩏jሖÇᕓtሹâᢇÛ㣈fឍÁᔝà㜄Zᎄè㻦ÙⶻsỶN㵈J㬋À㫪ð㛓M, reason: contains not printable characters */
    public void m14653YbLdHgwGPDjtfZsNJM(int i) {
        this.f14455AaYbLdHgwGPDjtfZ = i / this.f14448DjtfZsNJMl;
        this.f14442XoBRSAaYbLdHgw = View.MeasureSpec.makeMeasureSpec(i, this.f14456xm.mo14204YbLdHgwGPDjtfZsN());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public RecyclerView.LayoutParams mo13967OXoBRSAa(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public final void m14654HgwGPDjtfZsNJM(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iMo14202qkFVOXoB;
        int iM14674Cixm = m14674Cixm(Integer.MAX_VALUE);
        if (iM14674Cixm != Integer.MAX_VALUE && (iMo14202qkFVOXoB = iM14674Cixm - this.f14444lCixm.mo14202qkFVOXoB()) > 0) {
            int iM14656ixm = iMo14202qkFVOXoB - m14656ixm(iMo14202qkFVOXoB, recycler, state);
            if (!z || iM14656ixm <= 0) {
                return;
            }
            this.f14444lCixm.mo14208OXoBRSAaYbL(-iM14656ixm);
        }
    }

    /* JADX INFO: renamed from: ỾäᅫoᕅB㚸í㱛ü㙏ÎᦄÔ㲟ýᙩR㳶SṊAㆰÑᴷaむêⲭã㗛æ㰾YᲆÐ㝵bἓÓἚL㽝dᣢH㭓ì㮃gᑛw㝷á㛜G㲎P㼚D㠃j㫧Ç㚛tၹâ, reason: contains not printable characters */
    public final void m14655x1804d471(int i, int i2) {
        for (int i3 = 0; i3 < this.f14448DjtfZsNJMl; i3++) {
            if (!this.f14451ixm[i3].f14489zyhKqkFVOX.isEmpty()) {
                m14637Cixm(this.f14451ixm[i3], i, i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo14093qkFVOXoB(String str) {
        if (this.f14450Cixm == null) {
            super.mo14093qkFVOXoB(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public PointF mo14095ixm(int i) {
        int iM14634oBRSAaYbL = m14634oBRSAaYbL(i);
        PointF pointF = new PointF();
        if (iM14634oBRSAaYbL == 0) {
            return null;
        }
        if (this.f14447sNJMlCixm == 0) {
            pointF.x = iM14634oBRSAaYbL;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM14634oBRSAaYbL;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public int mo14096EcrQTnpuWeUz(RecyclerView.State state) {
        return m14626RSAaYbLdHgwGP(state);
    }

    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰, reason: contains not printable characters */
    public int m14656ixm(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0 || i == 0) {
            return 0;
        }
        m14631Cixm(i, state);
        int iM14652Cixm = m14652Cixm(recycler, this.f14459hKqkFVOX, state);
        if (this.f14459hKqkFVOX.f14127EcrQTnpuWeUzy >= iM14652Cixm) {
            i = i < 0 ? -iM14652Cixm : iM14652Cixm;
        }
        this.f14444lCixm.mo14208OXoBRSAaYbL(-i);
        this.f14446ZsNJMlCixm = this.f14440VOXoBRSAa;
        LayoutState layoutState = this.f14459hKqkFVOX;
        layoutState.f14127EcrQTnpuWeUzy = 0;
        m14669fZsNJMl(recycler, layoutState);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í */
    public void mo14098hKqkFVOXoB(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f14450Cixm = savedState;
            if (this.f14454LdHgwGPDjtfZsNJM != -1) {
                savedState.m14705zyhKqkFVOX();
                this.f14450Cixm.m14704EcrQTnpuWeUzy();
            }
            m14486ZsNJMlCi();
        }
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public final LazySpanLookup.FullSpanItem m14657puWeUzyhKqkFVO(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f14472VOXoBRSAa = new int[this.f14448DjtfZsNJMl];
        for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
            fullSpanItem.f14472VOXoBRSAa[i2] = i - this.f14451ixm[i2].m14709DjtfZs(i);
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public View m14658oBRS(boolean z) {
        int iMo14202qkFVOXoB = this.f14444lCixm.mo14202qkFVOXoB();
        int iMo14199lCixm = this.f14444lCixm.mo14199lCixm();
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        View view = null;
        for (int i = 0; i < iM14473VOXoBRSAaYb; i++) {
            View viewM14405xb13f1487 = m14405xb13f1487(i);
            int iMo14207qkFVOXoBRSAaY = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487);
            if (this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1487) > iMo14202qkFVOXoB && iMo14207qkFVOXoBRSAaY < iMo14199lCixm) {
                if (iMo14207qkFVOXoBRSAaY >= iMo14202qkFVOXoB || !z) {
                    return viewM14405xb13f1487;
                }
                if (view == null) {
                    view = viewM14405xb13f1487;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public View mo13970EcrQTnpuWeUzy(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View viewM14415EcrQTnpuWeU;
        View viewM14717qkFVOXoB;
        if (m14473VOXoBRSAaYb() == 0 || (viewM14415EcrQTnpuWeU = m14415EcrQTnpuWeU(view)) == null) {
            return null;
        }
        m14627oBR();
        int iM14628XoB = m14628XoB(i);
        if (iM14628XoB == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewM14415EcrQTnpuWeU.getLayoutParams();
        boolean z = layoutParams.f14468jtfZsNJMlC;
        Span span = layoutParams.f14469oBRSAaY;
        int iM14664ixm = iM14628XoB == 1 ? m14664ixm() : m14650QTnpuWeUzyhK();
        m14630EcrQTnpuWeUzy(iM14664ixm, state);
        m14667wGPDjtf(iM14628XoB);
        LayoutState layoutState = this.f14459hKqkFVOX;
        layoutState.f14130ixm = layoutState.f14128RSAaYb + iM14664ixm;
        layoutState.f14127EcrQTnpuWeUzy = (int) (this.f14444lCixm.mo14205zyhKq() * 0.33333334f);
        LayoutState layoutState2 = this.f14459hKqkFVOX;
        layoutState2.f14131puWeUzyhK = true;
        layoutState2.f14132zyhKqkFVOX = false;
        m14652Cixm(recycler, layoutState2, state);
        this.f14446ZsNJMlCixm = this.f14440VOXoBRSAa;
        if (!z && (viewM14717qkFVOXoB = span.m14717qkFVOXoB(iM14664ixm, iM14628XoB)) != null && viewM14717qkFVOXoB != viewM14415EcrQTnpuWeU) {
            return viewM14717qkFVOXoB;
        }
        if (m14666m(iM14628XoB)) {
            for (int i2 = this.f14448DjtfZsNJMl - 1; i2 >= 0; i2--) {
                View viewM14717qkFVOXoB2 = this.f14451ixm[i2].m14717qkFVOXoB(iM14664ixm, iM14628XoB);
                if (viewM14717qkFVOXoB2 != null && viewM14717qkFVOXoB2 != viewM14415EcrQTnpuWeU) {
                    return viewM14717qkFVOXoB2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f14448DjtfZsNJMl; i3++) {
                View viewM14717qkFVOXoB3 = this.f14451ixm[i3].m14717qkFVOXoB(iM14664ixm, iM14628XoB);
                if (viewM14717qkFVOXoB3 != null && viewM14717qkFVOXoB3 != viewM14415EcrQTnpuWeU) {
                    return viewM14717qkFVOXoB3;
                }
            }
        }
        boolean z2 = (this.f14452EcrQTnpuWeUz ^ true) == (iM14628XoB == -1);
        if (!z) {
            View viewMo14094Cixm = mo14094Cixm(z2 ? span.m14724jtfZsNJMlC() : span.m14726qkFVOXoBRSAaY());
            if (viewMo14094Cixm != null && viewMo14094Cixm != viewM14415EcrQTnpuWeU) {
                return viewMo14094Cixm;
            }
        }
        if (m14666m(iM14628XoB)) {
            for (int i4 = this.f14448DjtfZsNJMl - 1; i4 >= 0; i4--) {
                if (i4 != span.f14491oBRSAaY) {
                    View viewMo14094Cixm2 = mo14094Cixm(z2 ? this.f14451ixm[i4].m14724jtfZsNJMlC() : this.f14451ixm[i4].m14726qkFVOXoBRSAaY());
                    if (viewMo14094Cixm2 != null && viewMo14094Cixm2 != viewM14415EcrQTnpuWeU) {
                        return viewMo14094Cixm2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f14448DjtfZsNJMl; i5++) {
                View viewMo14094Cixm3 = mo14094Cixm(z2 ? this.f14451ixm[i5].m14724jtfZsNJMlC() : this.f14451ixm[i5].m14726qkFVOXoBRSAaY());
                if (viewMo14094Cixm3 != null && viewMo14094Cixm3 != viewM14415EcrQTnpuWeU) {
                    return viewMo14094Cixm3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public final int m14659GPDjtfZsNJ(int i) {
        int iM14709DjtfZs = this.f14451ixm[0].m14709DjtfZs(i);
        for (int i2 = 1; i2 < this.f14448DjtfZsNJMl; i2++) {
            int iM14709DjtfZs2 = this.f14451ixm[i2].m14709DjtfZs(i);
            if (iM14709DjtfZs2 < iM14709DjtfZs) {
                iM14709DjtfZs = iM14709DjtfZs2;
            }
        }
        return iM14709DjtfZs;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public void m14660XoB() {
        this.f14443zyhKqkFVO.m14686EcrQTnpuWeUzy();
        m14486ZsNJMlCi();
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public boolean m14661zyh() {
        int iM14650QTnpuWeUzyhK;
        int iM14664ixm;
        if (m14473VOXoBRSAaYb() == 0 || this.f14436lCixm == 0 || !m14393yhKqkFVOXoB()) {
            return false;
        }
        if (this.f14440VOXoBRSAa) {
            iM14650QTnpuWeUzyhK = m14664ixm();
            iM14664ixm = m14650QTnpuWeUzyhK();
        } else {
            iM14650QTnpuWeUzyhK = m14650QTnpuWeUzyhK();
            iM14664ixm = m14664ixm();
        }
        if (iM14650QTnpuWeUzyhK == 0 && m14665xd714511d() != null) {
            this.f14443zyhKqkFVO.m14686EcrQTnpuWeUzy();
            m14466vIEcr();
            m14486ZsNJMlCi();
            return true;
        }
        if (!this.f14453YbLdHgw) {
            return false;
        }
        int i = this.f14440VOXoBRSAa ? -1 : 1;
        int i2 = iM14664ixm + 1;
        LazySpanLookup.FullSpanItem fullSpanItemM14700oBRSAaY = this.f14443zyhKqkFVO.m14700oBRSAaY(iM14650QTnpuWeUzyhK, i2, i, true);
        if (fullSpanItemM14700oBRSAaY == null) {
            this.f14453YbLdHgw = false;
            this.f14443zyhKqkFVO.m14688RSAaYb(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemM14700oBRSAaY2 = this.f14443zyhKqkFVO.m14700oBRSAaY(iM14650QTnpuWeUzyhK, fullSpanItemM14700oBRSAaY.f14475hKqkFVOX, i * (-1), true);
        if (fullSpanItemM14700oBRSAaY2 == null) {
            this.f14443zyhKqkFVO.m14688RSAaYb(fullSpanItemM14700oBRSAaY.f14475hKqkFVOX);
        } else {
            this.f14443zyhKqkFVO.m14688RSAaYb(fullSpanItemM14700oBRSAaY2.f14475hKqkFVOX + 1);
        }
        m14466vIEcr();
        m14486ZsNJMlCi();
        return true;
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public boolean m14662xd142c30e() {
        int iM14709DjtfZs = this.f14451ixm[0].m14709DjtfZs(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        for (int i = 1; i < this.f14448DjtfZsNJMl; i++) {
            if (this.f14451ixm[i].m14709DjtfZs(BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != iM14709DjtfZs) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public final void m14663puWeUzyhKqkFV(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.f14468jtfZsNJMlC) {
            if (this.f14447sNJMlCixm == 1) {
                m14624VOXoBRSAa(view, this.f14442XoBRSAaYbLdHgw, RecyclerView.LayoutManager.m14387sNJMlCixm(m14442Cixm(), m14462MlCixm(), m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
                return;
            } else {
                m14624VOXoBRSAa(view, RecyclerView.LayoutManager.m14387sNJMlCixm(m14457sNJMlC(), m14443HgwGPDjtf(), m14469JMlC() + m14400EcrQTnpuW(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.f14442XoBRSAaYbLdHgw, z);
                return;
            }
        }
        if (this.f14447sNJMlCixm == 1) {
            m14624VOXoBRSAa(view, RecyclerView.LayoutManager.m14387sNJMlCixm(this.f14455AaYbLdHgwGPDjtfZ, m14443HgwGPDjtf(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.m14387sNJMlCixm(m14442Cixm(), m14462MlCixm(), m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
        } else {
            m14624VOXoBRSAa(view, RecyclerView.LayoutManager.m14387sNJMlCixm(m14457sNJMlC(), m14443HgwGPDjtf(), m14469JMlC() + m14400EcrQTnpuW(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.m14387sNJMlCixm(this.f14455AaYbLdHgwGPDjtfZ, m14462MlCixm(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z);
        }
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public int m14664ixm() {
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        if (iM14473VOXoBRSAaYb == 0) {
            return 0;
        }
        return m14484jtfZsNJMl(m14405xb13f1487(iM14473VOXoBRSAaYb - 1));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public View m14665xd714511d() {
        int i;
        View viewM14405xb13f1487;
        int iMo14207qkFVOXoBRSAaY;
        int iMo14207qkFVOXoBRSAaY2;
        boolean z;
        boolean z2;
        int iMo14196RSAaYb;
        int iMo14196RSAaYb2;
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        int i2 = iM14473VOXoBRSAaYb - 1;
        BitSet bitSet = new BitSet(this.f14448DjtfZsNJMl);
        bitSet.set(0, this.f14448DjtfZsNJMl, true);
        byte b = (this.f14447sNJMlCixm == 1 && m14671()) ? (byte) 1 : (byte) -1;
        if (this.f14440VOXoBRSAa) {
            iM14473VOXoBRSAaYb = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < iM14473VOXoBRSAaYb ? 1 : -1;
        while (i2 != iM14473VOXoBRSAaYb) {
            View viewM14405xb13f1488 = m14405xb13f1487(i2);
            LayoutParams layoutParams = (LayoutParams) viewM14405xb13f1488.getLayoutParams();
            if (!bitSet.get(layoutParams.f14469oBRSAaY.f14491oBRSAaY)) {
                if (!layoutParams.f14468jtfZsNJMlC && (i = i2 + i3) != iM14473VOXoBRSAaYb) {
                    viewM14405xb13f1487 = m14405xb13f1487(i);
                    if (this.f14440VOXoBRSAa) {
                        iMo14196RSAaYb = this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1488);
                        iMo14196RSAaYb2 = this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1487);
                        if (iMo14196RSAaYb >= iMo14196RSAaYb2) {
                            if (iMo14196RSAaYb == iMo14196RSAaYb2) {
                                if (layoutParams.f14469oBRSAaY.f14491oBRSAaY - ((LayoutParams) viewM14405xb13f1487.getLayoutParams()).f14469oBRSAaY.f14491oBRSAaY < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo14207qkFVOXoBRSAaY = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1488);
                        iMo14207qkFVOXoBRSAaY2 = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487);
                        if (iMo14207qkFVOXoBRSAaY <= iMo14207qkFVOXoBRSAaY2) {
                            if (iMo14207qkFVOXoBRSAaY == iMo14207qkFVOXoBRSAaY2) {
                                if (layoutParams.f14469oBRSAaY.f14491oBRSAaY - ((LayoutParams) viewM14405xb13f1487.getLayoutParams()).f14469oBRSAaY.f14491oBRSAaY < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            } else if (!m14641xe272e21e(layoutParams.f14469oBRSAaY)) {
                bitSet.clear(layoutParams.f14469oBRSAaY.f14491oBRSAaY);
                if (!layoutParams.f14468jtfZsNJMlC) {
                    viewM14405xb13f1487 = m14405xb13f1487(i);
                    if (this.f14440VOXoBRSAa) {
                        iMo14196RSAaYb = this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1488);
                        iMo14196RSAaYb2 = this.f14444lCixm.mo14196RSAaYb(viewM14405xb13f1487);
                        if (iMo14196RSAaYb >= iMo14196RSAaYb2) {
                            if (iMo14196RSAaYb == iMo14196RSAaYb2) {
                                if (layoutParams.f14469oBRSAaY.f14491oBRSAaY - ((LayoutParams) viewM14405xb13f1487.getLayoutParams()).f14469oBRSAaY.f14491oBRSAaY < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo14207qkFVOXoBRSAaY = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1488);
                        iMo14207qkFVOXoBRSAaY2 = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487);
                        if (iMo14207qkFVOXoBRSAaY <= iMo14207qkFVOXoBRSAaY2) {
                            if (iMo14207qkFVOXoBRSAaY == iMo14207qkFVOXoBRSAaY2) {
                                if (layoutParams.f14469oBRSAaY.f14491oBRSAaY - ((LayoutParams) viewM14405xb13f1487.getLayoutParams()).f14469oBRSAaY.f14491oBRSAaY < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            }
            return viewM14405xb13f1488;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public final boolean m14666m(int i) {
        if (this.f14447sNJMlCixm == 0) {
            return (i == -1) != this.f14440VOXoBRSAa;
        }
        return ((i == -1) == this.f14440VOXoBRSAa) == m14671();
    }

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    public final void m14667wGPDjtf(int i) {
        LayoutState layoutState = this.f14459hKqkFVOX;
        layoutState.f14135oBRSAaY = i;
        layoutState.f14128RSAaYb = this.f14440VOXoBRSAa != (i == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public final int m14668npuWeUzy(int i) {
        for (int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1; iM14473VOXoBRSAaYb >= 0; iM14473VOXoBRSAaYb--) {
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(m14405xb13f1487(iM14473VOXoBRSAaYb));
            if (iM14484jtfZsNJMl >= 0 && iM14484jtfZsNJMl < i) {
                return iM14484jtfZsNJMl;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public int mo13971AaYbLdHgwGPDjtfZ(RecyclerView.State state) {
        return m14625gwGPDjtfZsNJM(state);
    }

    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ, reason: contains not printable characters */
    public final void m14669fZsNJMl(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int iMin;
        if (!layoutState.f14132zyhKqkFVOX || layoutState.f14129lCixm) {
            return;
        }
        if (layoutState.f14127EcrQTnpuWeUzy == 0) {
            if (layoutState.f14135oBRSAaY == -1) {
                m14672XoBRS(recycler, layoutState.f14134qkFVOXoBRSAaY);
                return;
            } else {
                m14636hKqkFV(recycler, layoutState.f14133jtfZsNJMlC);
                return;
            }
        }
        if (layoutState.f14135oBRSAaY == -1) {
            int i = layoutState.f14133jtfZsNJMlC;
            int iM14633xm = i - m14633xm(i);
            m14672XoBRS(recycler, iM14633xm < 0 ? layoutState.f14134qkFVOXoBRSAaY : layoutState.f14134qkFVOXoBRSAaY - Math.min(iM14633xm, layoutState.f14127EcrQTnpuWeUzy));
        } else {
            int iM14659GPDjtfZsNJ = m14659GPDjtfZsNJ(layoutState.f14134qkFVOXoBRSAaY) - layoutState.f14134qkFVOXoBRSAaY;
            if (iM14659GPDjtfZsNJ < 0) {
                iMin = layoutState.f14133jtfZsNJMlC;
            } else {
                iMin = Math.min(iM14659GPDjtfZsNJ, layoutState.f14127EcrQTnpuWeUzy) + layoutState.f14133jtfZsNJMlC;
            }
            m14636hKqkFV(recycler, iMin);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public void mo13972sNJMlCixm(RecyclerView recyclerView, int i, int i2) {
        m14679x6fab2f24(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i */
    public void mo13973sNJMlCi(RecyclerView recyclerView, int i, int i2, Object obj) {
        m14679x6fab2f24(i, i2, 4);
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public final void m14670RSAaYbLdHgw(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iMo14199lCixm;
        int iM14638ZsNJMl = m14638ZsNJMl(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        if (iM14638ZsNJMl != Integer.MIN_VALUE && (iMo14199lCixm = this.f14444lCixm.mo14199lCixm() - iM14638ZsNJMl) > 0) {
            int i = iMo14199lCixm - (-m14656ixm(-iMo14199lCixm, recycler, state));
            if (!z || i <= 0) {
                return;
            }
            this.f14444lCixm.mo14208OXoBRSAaYbL(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public boolean mo14115OXoBRSAaYbL() {
        return this.f14447sNJMlCixm == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷 */
    public int mo13976Cixm(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m14656ixm(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public boolean mo14116Cixm() {
        return this.f14436lCixm != 0;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public boolean m14671() {
        return m14427SAaYbLdH() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public boolean mo14118zyhKqkFVOX() {
        return this.f14447sNJMlCixm == 0;
    }

    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S, reason: contains not printable characters */
    public final void m14672XoBRS(RecyclerView.Recycler recycler, int i) {
        for (int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1; iM14473VOXoBRSAaYb >= 0; iM14473VOXoBRSAaYb--) {
            View viewM14405xb13f1487 = m14405xb13f1487(iM14473VOXoBRSAaYb);
            if (this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487) < i || this.f14444lCixm.mo14209zyhKqkFVOX(viewM14405xb13f1487) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewM14405xb13f1487.getLayoutParams();
            if (layoutParams.f14468jtfZsNJMlC) {
                for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
                    if (this.f14451ixm[i2].f14489zyhKqkFVOX.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f14448DjtfZsNJMl; i3++) {
                    this.f14451ixm[i3].m14715DjtfZsNJMl();
                }
            } else if (layoutParams.f14469oBRSAaY.f14489zyhKqkFVOX.size() == 1) {
                return;
            } else {
                layoutParams.f14469oBRSAaY.m14715DjtfZsNJMl();
            }
            m14396GPDjtfZsNJ(viewM14405xb13f1487, recycler);
        }
    }

    /* JADX INFO: renamed from: 㲡í㹱üᝫÎ㨒ÔᴏýᝈR㣎SⰛA㬭Ñᕈaၮêᡋã㗈æሼY㺭ÐუbḉÓၺLጡdፇHᤃìបgဟw㷩áᰇGᨿP㫬DᲛjᐃÇᬒt㺼âᐸÛ㶪f, reason: contains not printable characters */
    public boolean m14673xfc7664fc(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        if (!state.m14581oBRSAaY() && (i = this.f14454LdHgwGPDjtfZsNJM) != -1) {
            if (i >= 0 && i < state.m14575EcrQTnpuWeUzy()) {
                SavedState savedState = this.f14450Cixm;
                if (savedState == null || savedState.f14485hKqkFVOX == -1 || savedState.f14478VOXoBRSAa < 1) {
                    View viewMo14094Cixm = mo14094Cixm(this.f14454LdHgwGPDjtfZsNJM);
                    if (viewMo14094Cixm != null) {
                        anchorInfo.f14464zyhKqkFVOX = this.f14440VOXoBRSAa ? m14664ixm() : m14650QTnpuWeUzyhK();
                        if (this.f14458jtfZsNJMlC != Integer.MIN_VALUE) {
                            if (anchorInfo.f14463ixm) {
                                anchorInfo.f14461EcrQTnpuWeUzy = (this.f14444lCixm.mo14199lCixm() - this.f14458jtfZsNJMlC) - this.f14444lCixm.mo14196RSAaYb(viewMo14094Cixm);
                            } else {
                                anchorInfo.f14461EcrQTnpuWeUzy = (this.f14444lCixm.mo14202qkFVOXoB() + this.f14458jtfZsNJMlC) - this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewMo14094Cixm);
                            }
                            return true;
                        }
                        if (this.f14444lCixm.mo14210oBRSAaY(viewMo14094Cixm) > this.f14444lCixm.mo14205zyhKq()) {
                            anchorInfo.f14461EcrQTnpuWeUzy = anchorInfo.f14463ixm ? this.f14444lCixm.mo14199lCixm() : this.f14444lCixm.mo14202qkFVOXoB();
                            return true;
                        }
                        int iMo14207qkFVOXoBRSAaY = this.f14444lCixm.mo14207qkFVOXoBRSAaY(viewMo14094Cixm) - this.f14444lCixm.mo14202qkFVOXoB();
                        if (iMo14207qkFVOXoBRSAaY < 0) {
                            anchorInfo.f14461EcrQTnpuWeUzy = -iMo14207qkFVOXoBRSAaY;
                            return true;
                        }
                        int iMo14199lCixm = this.f14444lCixm.mo14199lCixm() - this.f14444lCixm.mo14196RSAaYb(viewMo14094Cixm);
                        if (iMo14199lCixm < 0) {
                            anchorInfo.f14461EcrQTnpuWeUzy = iMo14199lCixm;
                            return true;
                        }
                        anchorInfo.f14461EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    } else {
                        int i2 = this.f14454LdHgwGPDjtfZsNJM;
                        anchorInfo.f14464zyhKqkFVOX = i2;
                        int i3 = this.f14458jtfZsNJMlC;
                        if (i3 == Integer.MIN_VALUE) {
                            anchorInfo.f14463ixm = m14634oBRSAaYbL(i2) == 1;
                            anchorInfo.m14684zyhKqkFVOX();
                        } else {
                            anchorInfo.m14681EcrQTnpuWeUzy(i3);
                        }
                        anchorInfo.f14462RSAaYb = true;
                    }
                } else {
                    anchorInfo.f14461EcrQTnpuWeUzy = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    anchorInfo.f14464zyhKqkFVOX = this.f14454LdHgwGPDjtfZsNJM;
                }
                return true;
            }
            this.f14454LdHgwGPDjtfZsNJM = -1;
            this.f14458jtfZsNJMlC = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â */
    public void mo14474bLdHgwGPDjt(int i) {
        if (i == 0) {
            m14661zyh();
        }
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public final int m14674Cixm(int i) {
        int iM14712EcrQTnpuWeU = this.f14451ixm[0].m14712EcrQTnpuWeU(i);
        for (int i2 = 1; i2 < this.f14448DjtfZsNJMl; i2++) {
            int iM14712EcrQTnpuWeU2 = this.f14451ixm[i2].m14712EcrQTnpuWeU(i);
            if (iM14712EcrQTnpuWeU2 < iM14712EcrQTnpuWeU) {
                iM14712EcrQTnpuWeU = iM14712EcrQTnpuWeU2;
            }
        }
        return iM14712EcrQTnpuWeU;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ */
    public void mo13981bLdHgwGPDj(Rect rect, int i, int i2) {
        int iM14388ixm;
        int iM14388ixm2;
        int iM14469JMlC = m14469JMlC() + m14400EcrQTnpuW();
        int iM14397hKqkFVOXoB = m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY();
        if (this.f14447sNJMlCixm == 1) {
            iM14388ixm2 = RecyclerView.LayoutManager.m14388ixm(i2, rect.height() + iM14397hKqkFVOXoB, m14408Cixm());
            iM14388ixm = RecyclerView.LayoutManager.m14388ixm(i, (this.f14455AaYbLdHgwGPDjtfZ * this.f14448DjtfZsNJMl) + iM14469JMlC, m14392RSAaYbLdHg());
        } else {
            iM14388ixm = RecyclerView.LayoutManager.m14388ixm(i, rect.width() + iM14469JMlC, m14392RSAaYbLdHg());
            iM14388ixm2 = RecyclerView.LayoutManager.m14388ixm(i2, (this.f14455AaYbLdHgwGPDjtfZ * this.f14448DjtfZsNJMl) + iM14397hKqkFVOXoB, m14408Cixm());
        }
        m14404x6321fc81(iM14388ixm, iM14388ixm2);
    }

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
    public final void m14675YbLdHgwGPDjtfZsN(View view) {
        for (int i = this.f14448DjtfZsNJMl - 1; i >= 0; i--) {
            this.f14451ixm[i].m14714lCixm(view);
        }
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public final Span m14676NJMlCixm(LayoutState layoutState) {
        int i;
        int i2;
        int i3;
        if (m14666m(layoutState.f14135oBRSAaY)) {
            i2 = this.f14448DjtfZsNJMl - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.f14448DjtfZsNJMl;
            i2 = 0;
            i3 = 1;
        }
        Span span = null;
        if (layoutState.f14135oBRSAaY == 1) {
            int iMo14202qkFVOXoB = this.f14444lCixm.mo14202qkFVOXoB();
            int i4 = Integer.MAX_VALUE;
            while (i2 != i) {
                Span span2 = this.f14451ixm[i2];
                int iM14709DjtfZs = span2.m14709DjtfZs(iMo14202qkFVOXoB);
                if (iM14709DjtfZs < i4) {
                    span = span2;
                    i4 = iM14709DjtfZs;
                }
                i2 += i3;
            }
            return span;
        }
        int iMo14199lCixm = this.f14444lCixm.mo14199lCixm();
        int i5 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        while (i2 != i) {
            Span span3 = this.f14451ixm[i2];
            int iM14712EcrQTnpuWeU = span3.m14712EcrQTnpuWeU(iMo14199lCixm);
            if (iM14712EcrQTnpuWeU > i5) {
                span = span3;
                i5 = iM14712EcrQTnpuWeU;
            }
            i2 += i3;
        }
        return span;
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public final void m14677xm(View view) {
        for (int i = this.f14448DjtfZsNJMl - 1; i >= 0; i--) {
            this.f14451ixm[i].m14721zyhKqkFVOX(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public void mo14123fZsNJMl(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.mo14123fZsNJMl(recyclerView, recycler);
        m14461fZsNJMlCixm(this.f14457VOXoBRSAaYb);
        for (int i = 0; i < this.f14448DjtfZsNJMl; i++) {
            this.f14451ixm[i].m14729oBRSAaY();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ */
    public void mo14124hKqkFVOX(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.m14559EcrQTnpuWeU(i);
        m14477ZsNJMlCi(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S */
    public void mo14125qkFVOXoBRS(int i) {
        SavedState savedState = this.f14450Cixm;
        if (savedState != null && savedState.f14485hKqkFVOX != i) {
            savedState.m14705zyhKqkFVOX();
        }
        this.f14454LdHgwGPDjtfZsNJM = i;
        this.f14458jtfZsNJMlC = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g */
    public void mo13982OXoBRSAaYbLdHg(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m14632x2c73e2ee(recycler, state, true);
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public int m14678Cixm() {
        View viewM14629TnpuWeUzyh = this.f14440VOXoBRSAa ? m14629TnpuWeUzyh(true) : m14658oBRS(true);
        if (viewM14629TnpuWeUzyh == null) {
            return -1;
        }
        return m14484jtfZsNJMl(viewM14629TnpuWeUzyh);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public final void m14679x6fab2f24(int i, int i2, int i3) {
        int i4;
        int i5;
        int iM14664ixm;
        int iM14664ixm2 = this.f14440VOXoBRSAa ? m14664ixm() : m14650QTnpuWeUzyhK();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.f14443zyhKqkFVO.m14694puWeUzyhK(i5);
            if (i3 != 1) {
                this.f14443zyhKqkFVO.m14689fZsNJMl(i, i2);
            } else if (i3 != 2) {
                this.f14443zyhKqkFVO.m14696YbLdHgwGPDjtfZsN(i, i2);
            } else if (i3 == 8) {
                this.f14443zyhKqkFVO.m14696YbLdHgwGPDjtfZsN(i, 1);
                this.f14443zyhKqkFVO.m14689fZsNJMl(i2, 1);
            }
            if (i4 <= iM14664ixm2) {
                return;
            }
            if (this.f14440VOXoBRSAa) {
                iM14664ixm = m14650QTnpuWeUzyhK();
            } else {
                iM14664ixm = m14664ixm();
            }
            if (i5 <= iM14664ixm) {
                m14486ZsNJMlCi();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.f14443zyhKqkFVO.m14694puWeUzyhK(i5);
        if (i3 != 1) {
            this.f14443zyhKqkFVO.m14689fZsNJMl(i, i2);
        } else if (i3 != 2) {
            this.f14443zyhKqkFVO.m14696YbLdHgwGPDjtfZsN(i, i2);
        } else if (i3 == 8) {
            this.f14443zyhKqkFVO.m14696YbLdHgwGPDjtfZsN(i, 1);
            this.f14443zyhKqkFVO.m14689fZsNJMl(i2, 1);
        }
        if (i4 <= iM14664ixm2) {
            return;
        }
        if (this.f14440VOXoBRSAa) {
            iM14664ixm = m14650QTnpuWeUzyhK();
        } else {
            iM14664ixm = m14664ixm();
        }
        if (i5 <= iM14664ixm) {
            m14486ZsNJMlCi();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
    public void mo14485x9b5a29ab(int i) {
        super.mo14485x9b5a29ab(i);
        for (int i2 = 0; i2 < this.f14448DjtfZsNJMl; i2++) {
            this.f14451ixm[i2].m14727OXoBRSAaYbL(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù */
    public int mo13987gwGPDjtfZ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m14656ixm(i, recycler, state);
    }

    /* JADX INFO: renamed from: 㾓ñ㗕åᦸiቫx㖪m㗽Ëᅽëⳇၜᰙ㭥ᡠ㤥ᬘㄻ㗠ዣᲯいᑹ㞃Ẉ㯆ⴁ, reason: contains not printable characters */
    public void m14680ixm(boolean z) {
        mo14093qkFVOXoB(null);
        SavedState savedState = this.f14450Cixm;
        if (savedState != null && savedState.f14476lCixm != z) {
            savedState.f14476lCixm = z;
        }
        this.f14452EcrQTnpuWeUz = z;
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public int mo13988hKqkFVOX(RecyclerView.State state) {
        return m14623YbLdHgwGPDjtfZ(state);
    }

    public static class LazySpanLookup {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public List f14470EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int[] f14471zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14686EcrQTnpuWeUzy() {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f14470EcrQTnpuWeUzy = null;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m14687DjtfZs(int i, int i2) {
            List list = this.f14470EcrQTnpuWeUzy;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(size);
                int i3 = fullSpanItem.f14475hKqkFVOX;
                if (i3 >= i) {
                    fullSpanItem.f14475hKqkFVOX = i3 + i2;
                }
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m14688RSAaYb(int i) {
            List list = this.f14470EcrQTnpuWeUzy;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f14470EcrQTnpuWeUzy.get(size)).f14475hKqkFVOX >= i) {
                        this.f14470EcrQTnpuWeUzy.remove(size);
                    }
                }
            }
            return m14694puWeUzyhK(i);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m14689fZsNJMl(int i, int i2) {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m14693ixm(i3);
            int[] iArr2 = this.f14471zyhKqkFVOX;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f14471zyhKqkFVOX, i, i3, -1);
            m14687DjtfZs(i, i2);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m14690lCixm(int i) {
            if (this.f14470EcrQTnpuWeUzy == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM14698jtfZsNJMlC = m14698jtfZsNJMlC(i);
            if (fullSpanItemM14698jtfZsNJMlC != null) {
                this.f14470EcrQTnpuWeUzy.remove(fullSpanItemM14698jtfZsNJMlC);
            }
            int size = this.f14470EcrQTnpuWeUzy.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (((FullSpanItem) this.f14470EcrQTnpuWeUzy.get(i2)).f14475hKqkFVOX >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(i2);
            this.f14470EcrQTnpuWeUzy.remove(i2);
            return fullSpanItem.f14475hKqkFVOX;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int m14691RSAaYbLdHgwGP(int i) {
            int length = this.f14471zyhKqkFVOX.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m14692qkFVOXoB(int i, int i2) {
            List list = this.f14470EcrQTnpuWeUzy;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(size);
                int i4 = fullSpanItem.f14475hKqkFVOX;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f14470EcrQTnpuWeUzy.remove(size);
                    } else {
                        fullSpanItem.f14475hKqkFVOX = i4 - i2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14693ixm(int i) {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f14471zyhKqkFVOX = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[m14691RSAaYbLdHgwGP(i)];
                this.f14471zyhKqkFVOX = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f14471zyhKqkFVOX;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int m14694puWeUzyhK(int i) {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iM14690lCixm = m14690lCixm(i);
            if (iM14690lCixm == -1) {
                int[] iArr2 = this.f14471zyhKqkFVOX;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f14471zyhKqkFVOX.length;
            }
            int iMin = Math.min(iM14690lCixm + 1, this.f14471zyhKqkFVOX.length);
            Arrays.fill(this.f14471zyhKqkFVOX, i, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14695zyhKqkFVOX(FullSpanItem fullSpanItem) {
            if (this.f14470EcrQTnpuWeUzy == null) {
                this.f14470EcrQTnpuWeUzy = new ArrayList();
            }
            int size = this.f14470EcrQTnpuWeUzy.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(i);
                if (fullSpanItem2.f14475hKqkFVOX == fullSpanItem.f14475hKqkFVOX) {
                    this.f14470EcrQTnpuWeUzy.remove(i);
                }
                if (fullSpanItem2.f14475hKqkFVOX >= fullSpanItem.f14475hKqkFVOX) {
                    this.f14470EcrQTnpuWeUzy.add(i, fullSpanItem);
                    return;
                }
            }
            this.f14470EcrQTnpuWeUzy.add(fullSpanItem);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m14696YbLdHgwGPDjtfZsN(int i, int i2) {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m14693ixm(i3);
            int[] iArr2 = this.f14471zyhKqkFVOX;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f14471zyhKqkFVOX;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m14692qkFVOXoB(i, i2);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m14697zyhKq(int i, Span span) {
            m14693ixm(i);
            this.f14471zyhKqkFVOX[i] = span.f14491oBRSAaY;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public FullSpanItem m14698jtfZsNJMlC(int i) {
            List list = this.f14470EcrQTnpuWeUzy;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(size);
                if (fullSpanItem.f14475hKqkFVOX == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int m14699qkFVOXoBRSAaY(int i) {
            int[] iArr = this.f14471zyhKqkFVOX;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public FullSpanItem m14700oBRSAaY(int i, int i2, int i3, boolean z) {
            List list = this.f14470EcrQTnpuWeUzy;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f14470EcrQTnpuWeUzy.get(i4);
                int i5 = fullSpanItem.f14475hKqkFVOX;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.f14474EcrQTnpuWeUz == i3 || (z && fullSpanItem.f14473RSAaY))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }
            };

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public int[] f14472VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public boolean f14473RSAaY;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public int f14474EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public int f14475hKqkFVOX;

            public FullSpanItem(Parcel parcel) {
                this.f14475hKqkFVOX = parcel.readInt();
                this.f14474EcrQTnpuWeUz = parcel.readInt();
                this.f14473RSAaY = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f14472VOXoBRSAa = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f14475hKqkFVOX + ", mGapDir=" + this.f14474EcrQTnpuWeUz + ", mHasUnwantedGapAfter=" + this.f14473RSAaY + ", mGapPerSpan=" + Arrays.toString(this.f14472VOXoBRSAa) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f14475hKqkFVOX);
                parcel.writeInt(this.f14474EcrQTnpuWeUz);
                parcel.writeInt(this.f14473RSAaY ? 1 : 0);
                int[] iArr = this.f14472VOXoBRSAa;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f14472VOXoBRSAa);
                }
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int m14701zyhKqkFVOX(int i) {
                int[] iArr = this.f14472VOXoBRSAa;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            public FullSpanItem() {
            }
        }
    }
}
