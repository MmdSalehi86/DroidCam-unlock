package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final LayoutChunkResult f14136lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int[] f14137EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f14138VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f14139RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final AnchorInfo f14140zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public OrientationHelper f14141lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f14142ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f14143sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f14144DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public LayoutState f14145ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f14146EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f14147LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f14148AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f14149xm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public SavedState f14150jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f14151hKqkFVOX;

    public static class AnchorInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14152EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14153RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14154ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public OrientationHelper f14155zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f14156oBRSAaY;

        public AnchorInfo() {
            m14132oBRSAaY();
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f14152EcrQTnpuWeUzy + ", mCoordinate=" + this.f14154ixm + ", mLayoutFromEnd=" + this.f14153RSAaYb + ", mValid=" + this.f14156oBRSAaY + '}';
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14128EcrQTnpuWeUzy(View view, int i) {
            if (this.f14153RSAaYb) {
                this.f14154ixm = this.f14155zyhKqkFVOX.mo14196RSAaYb(view) + this.f14155zyhKqkFVOX.m14201RSAaYbLdHgwGP();
            } else {
                this.f14154ixm = this.f14155zyhKqkFVOX.mo14207qkFVOXoBRSAaY(view);
            }
            this.f14152EcrQTnpuWeUzy = i;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m14129RSAaYb(View view, RecyclerView.State state) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m14495ixm() && layoutParams.m14496zyhKqkFVOX() >= 0 && layoutParams.m14496zyhKqkFVOX() < state.m14575EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14130ixm(View view, int i) {
            int iM14201RSAaYbLdHgwGP = this.f14155zyhKqkFVOX.m14201RSAaYbLdHgwGP();
            if (iM14201RSAaYbLdHgwGP >= 0) {
                m14128EcrQTnpuWeUzy(view, i);
                return;
            }
            this.f14152EcrQTnpuWeUzy = i;
            if (this.f14153RSAaYb) {
                int iMo14199lCixm = (this.f14155zyhKqkFVOX.mo14199lCixm() - iM14201RSAaYbLdHgwGP) - this.f14155zyhKqkFVOX.mo14196RSAaYb(view);
                this.f14154ixm = this.f14155zyhKqkFVOX.mo14199lCixm() - iMo14199lCixm;
                if (iMo14199lCixm > 0) {
                    int iMo14210oBRSAaY = this.f14154ixm - this.f14155zyhKqkFVOX.mo14210oBRSAaY(view);
                    int iMo14202qkFVOXoB = this.f14155zyhKqkFVOX.mo14202qkFVOXoB();
                    int iMin = iMo14210oBRSAaY - (iMo14202qkFVOXoB + Math.min(this.f14155zyhKqkFVOX.mo14207qkFVOXoBRSAaY(view) - iMo14202qkFVOXoB, 0));
                    if (iMin < 0) {
                        this.f14154ixm += Math.min(iMo14199lCixm, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo14207qkFVOXoBRSAaY = this.f14155zyhKqkFVOX.mo14207qkFVOXoBRSAaY(view);
            int iMo14202qkFVOXoB2 = iMo14207qkFVOXoBRSAaY - this.f14155zyhKqkFVOX.mo14202qkFVOXoB();
            this.f14154ixm = iMo14207qkFVOXoBRSAaY;
            if (iMo14202qkFVOXoB2 > 0) {
                int iMo14199lCixm2 = (this.f14155zyhKqkFVOX.mo14199lCixm() - Math.min(0, (this.f14155zyhKqkFVOX.mo14199lCixm() - iM14201RSAaYbLdHgwGP) - this.f14155zyhKqkFVOX.mo14196RSAaYb(view))) - (iMo14207qkFVOXoBRSAaY + this.f14155zyhKqkFVOX.mo14210oBRSAaY(view));
                if (iMo14199lCixm2 < 0) {
                    this.f14154ixm -= Math.min(iMo14202qkFVOXoB2, -iMo14199lCixm2);
                }
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14131zyhKqkFVOX() {
            this.f14154ixm = this.f14153RSAaYb ? this.f14155zyhKqkFVOX.mo14199lCixm() : this.f14155zyhKqkFVOX.mo14202qkFVOXoB();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14132oBRSAaY() {
            this.f14152EcrQTnpuWeUzy = -1;
            this.f14154ixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f14153RSAaYb = false;
            this.f14156oBRSAaY = false;
        }
    }

    public static class LayoutChunkResult {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f14157EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14158RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f14159ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14160zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14133zyhKqkFVOX() {
            this.f14160zyhKqkFVOX = 0;
            this.f14157EcrQTnpuWeUzy = false;
            this.f14159ixm = false;
            this.f14158RSAaYb = false;
        }
    }

    public static class LayoutState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14161EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14163RSAaYb;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f14166qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14167ixm;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f14170YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f14171jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f14172qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14173oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f14169zyhKqkFVOX = true;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f14168puWeUzyhK = 0;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f14165lCixm = 0;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f14164fZsNJMl = false;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public List f14162DjtfZs = null;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14134EcrQTnpuWeUzy(View view) {
            View viewM14138jtfZsNJMlC = m14138jtfZsNJMlC(view);
            if (viewM14138jtfZsNJMlC == null) {
                this.f14163RSAaYb = -1;
            } else {
                this.f14163RSAaYb = ((RecyclerView.LayoutParams) viewM14138jtfZsNJMlC.getLayoutParams()).m14496zyhKqkFVOX();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public View m14135RSAaYb(RecyclerView.Recycler recycler) {
            if (this.f14162DjtfZs != null) {
                return m14139oBRSAaY();
            }
            View viewM14529RSAaYbLdHgwGP = recycler.m14529RSAaYbLdHgwGP(this.f14163RSAaYb);
            this.f14163RSAaYb += this.f14173oBRSAaY;
            return viewM14529RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m14136ixm(RecyclerView.State state) {
            int i = this.f14163RSAaYb;
            return i >= 0 && i < state.m14575EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14137zyhKqkFVOX() {
            m14134EcrQTnpuWeUzy(null);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public View m14138jtfZsNJMlC(View view) {
            int iM14496zyhKqkFVOX;
            int size = this.f14162DjtfZs.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((RecyclerView.ViewHolder) this.f14162DjtfZs.get(i2)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m14495ixm() && (iM14496zyhKqkFVOX = (layoutParams.m14496zyhKqkFVOX() - this.f14163RSAaYb) * this.f14173oBRSAaY) >= 0 && iM14496zyhKqkFVOX < i) {
                    if (iM14496zyhKqkFVOX == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = iM14496zyhKqkFVOX;
                }
            }
            return view2;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final View m14139oBRSAaY() {
            int size = this.f14162DjtfZs.size();
            for (int i = 0; i < size; i++) {
                View view = ((RecyclerView.ViewHolder) this.f14162DjtfZs.get(i)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m14495ixm() && this.f14163RSAaYb == layoutParams.m14496zyhKqkFVOX()) {
                    m14134EcrQTnpuWeUzy(view);
                    return view;
                }
            }
            return null;
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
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

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f14174VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f14175EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f14176hKqkFVOX;

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f14176hKqkFVOX);
            parcel.writeInt(this.f14175EcrQTnpuWeUz);
            parcel.writeInt(this.f14174VOXoBRSAa ? 1 : 0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14140EcrQTnpuWeUzy() {
            this.f14176hKqkFVOX = -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m14141zyhKqkFVOX() {
            return this.f14176hKqkFVOX >= 0;
        }

        public SavedState(Parcel parcel) {
            this.f14176hKqkFVOX = parcel.readInt();
            this.f14175EcrQTnpuWeUz = parcel.readInt();
            this.f14174VOXoBRSAa = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f14176hKqkFVOX = savedState.f14176hKqkFVOX;
            this.f14175EcrQTnpuWeUz = savedState.f14175EcrQTnpuWeUz;
            this.f14174VOXoBRSAa = savedState.f14174VOXoBRSAa;
        }
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f14144DjtfZsNJMl = 1;
        this.f14143sNJMlCixm = false;
        this.f14148AaYbLdHgwGPDjtfZ = false;
        this.f14151hKqkFVOX = false;
        this.f14146EcrQTnpuWeUz = true;
        this.f14138VOXoBRSAa = -1;
        this.f14139RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f14150jtfZsNJMlC = null;
        this.f14140zyhKqkFVO = new AnchorInfo();
        this.f14136lCixm = new LayoutChunkResult();
        this.f14142ZsNJMlCixm = 2;
        this.f14137EcrQTnpuWeU = new int[2];
        m14120YbLdHgwGPDjtfZsN(i);
        m14112fZsNJMl(z);
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    private View m14066QTnpuWeUzyhK() {
        return m14405xb13f1487(this.f14148AaYbLdHgwGPDjtfZ ? m14473VOXoBRSAaYb() - 1 : 0);
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    private View m14067HgwGPDjtfZsNJM() {
        return m14405xb13f1487(this.f14148AaYbLdHgwGPDjtfZ ? 0 : m14473VOXoBRSAaYb() - 1);
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public final View m14068TnpuWeUzyh() {
        return this.f14148AaYbLdHgwGPDjtfZ ? m14091gwGPDjtfZsNJM() : m14084x28790d1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N */
    public boolean mo13946GPDjtfZsN() {
        return this.f14150jtfZsNJMlC == null && this.f14149xm == this.f14151hKqkFVOX;
    }

    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public void m14069Cixm(int i, int i2) {
        this.f14138VOXoBRSAa = i;
        this.f14139RSAaY = i2;
        SavedState savedState = this.f14150jtfZsNJMlC;
        if (savedState != null) {
            savedState.m14140EcrQTnpuWeUzy();
        }
        m14486ZsNJMlCi();
    }

    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public final void m14070x2c73e2ee() {
        if (this.f14144DjtfZsNJMl == 1 || !m14071xm()) {
            this.f14148AaYbLdHgwGPDjtfZ = this.f14143sNJMlCixm;
        } else {
            this.f14148AaYbLdHgwGPDjtfZ = !this.f14143sNJMlCixm;
        }
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public boolean m14071xm() {
        return m14427SAaYbLdH() == 1;
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public int m14072oBRSAaYbL(int i) {
        if (i == 1) {
            return (this.f14144DjtfZsNJMl != 1 && m14071xm()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.f14144DjtfZsNJMl != 1 && m14071xm()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.f14144DjtfZsNJMl == 0) {
                return -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 33) {
            if (this.f14144DjtfZsNJMl == 1) {
                return -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 66) {
            if (this.f14144DjtfZsNJMl == 0) {
                return 1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 130 && this.f14144DjtfZsNJMl == 1) {
            return 1;
        }
        return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public final void m14073QTnpuWeUzyhKqkF(AnchorInfo anchorInfo) {
        m14110wGPDjtf(anchorInfo.f14152EcrQTnpuWeUzy, anchorInfo.f14154ixm);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
    public void mo13951lCixm(RecyclerView.State state) {
        super.mo13951lCixm(state);
        this.f14150jtfZsNJMlC = null;
        this.f14138VOXoBRSAa = -1;
        this.f14139RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f14140zyhKqkFVO.m14132oBRSAaY();
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public View m14074YbLdHgwGPDjtfZ(boolean z, boolean z2) {
        return this.f14148AaYbLdHgwGPDjtfZ ? m14078oBRSAaYb(0, m14473VOXoBRSAaYb(), z, z2) : m14078oBRSAaYb(m14473VOXoBRSAaYb() - 1, -1, z, z2);
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public final void m14075VOXoBRSAa(RecyclerView.Recycler recycler, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        if (!this.f14148AaYbLdHgwGPDjtfZ) {
            for (int i4 = 0; i4 < iM14473VOXoBRSAaYb; i4++) {
                View viewM14405xb13f1487 = m14405xb13f1487(i4);
                if (this.f14141lCixm.mo14196RSAaYb(viewM14405xb13f1487) > i3 || this.f14141lCixm.mo14198EcrQTnpuWeU(viewM14405xb13f1487) > i3) {
                    m14103XoB(recycler, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iM14473VOXoBRSAaYb - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewM14405xb13f1488 = m14405xb13f1487(i6);
            if (this.f14141lCixm.mo14196RSAaYb(viewM14405xb13f1488) > i3 || this.f14141lCixm.mo14198EcrQTnpuWeU(viewM14405xb13f1488) > i3) {
                m14103XoB(recycler, i5, i6);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo14058RSAaYb(View view, View view2, int i, int i2) {
        mo14093qkFVOXoB("Cannot drop a view during a scroll or layout calculation");
        m14079xe272e21e();
        m14070x2c73e2ee();
        int iM14484jtfZsNJMl = m14484jtfZsNJMl(view);
        int iM14484jtfZsNJMl2 = m14484jtfZsNJMl(view2);
        byte b = iM14484jtfZsNJMl < iM14484jtfZsNJMl2 ? (byte) 1 : (byte) -1;
        if (this.f14148AaYbLdHgwGPDjtfZ) {
            if (b == 1) {
                m14069Cixm(iM14484jtfZsNJMl2, this.f14141lCixm.mo14199lCixm() - (this.f14141lCixm.mo14207qkFVOXoBRSAaY(view2) + this.f14141lCixm.mo14210oBRSAaY(view)));
                return;
            } else {
                m14069Cixm(iM14484jtfZsNJMl2, this.f14141lCixm.mo14199lCixm() - this.f14141lCixm.mo14196RSAaYb(view2));
                return;
            }
        }
        if (b == -1) {
            m14069Cixm(iM14484jtfZsNJMl2, this.f14141lCixm.mo14207qkFVOXoBRSAaY(view2));
        } else {
            m14069Cixm(iM14484jtfZsNJMl2, this.f14141lCixm.mo14196RSAaYb(view2) - this.f14141lCixm.mo14210oBRSAaY(view));
        }
    }

    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç, reason: contains not printable characters */
    public final boolean m14076hKqkFV(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        View viewMo13984Cixm;
        boolean z = false;
        if (m14473VOXoBRSAaYb() == 0) {
            return false;
        }
        View viewM14401 = m14401();
        if (viewM14401 != null && anchorInfo.m14129RSAaYb(viewM14401, state)) {
            anchorInfo.m14130ixm(viewM14401, m14484jtfZsNJMl(viewM14401));
            return true;
        }
        boolean z2 = this.f14149xm;
        boolean z3 = this.f14151hKqkFVOX;
        if (z2 != z3 || (viewMo13984Cixm = mo13984Cixm(recycler, state, anchorInfo.f14153RSAaYb, z3)) == null) {
            return false;
        }
        anchorInfo.m14128EcrQTnpuWeUzy(viewMo13984Cixm, m14484jtfZsNJMl(viewMo13984Cixm));
        if (!state.m14581oBRSAaY() && mo13946GPDjtfZsN()) {
            int iMo14207qkFVOXoBRSAaY = this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewMo13984Cixm);
            int iMo14196RSAaYb = this.f14141lCixm.mo14196RSAaYb(viewMo13984Cixm);
            int iMo14202qkFVOXoB = this.f14141lCixm.mo14202qkFVOXoB();
            int iMo14199lCixm = this.f14141lCixm.mo14199lCixm();
            boolean z4 = iMo14196RSAaYb <= iMo14202qkFVOXoB && iMo14207qkFVOXoBRSAaY < iMo14202qkFVOXoB;
            if (iMo14207qkFVOXoBRSAaY >= iMo14199lCixm && iMo14196RSAaYb > iMo14199lCixm) {
                z = true;
            }
            if (z4 || z) {
                if (anchorInfo.f14153RSAaYb) {
                    iMo14202qkFVOXoB = iMo14199lCixm;
                }
                anchorInfo.f14154ixm = iMo14202qkFVOXoB;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public int m14077ZsNJMl() {
        return this.f14144DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public View m14078oBRSAaYb(int i, int i2, boolean z, boolean z2) {
        m14079xe272e21e();
        int i3 = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return this.f14144DjtfZsNJMl == 0 ? this.f14348oBRSAaY.m14736zyhKqkFVOX(i, i2, i4, i3) : this.f14344jtfZsNJMlC.m14736zyhKqkFVOX(i, i2, i4, i3);
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public void m14079xe272e21e() {
        if (this.f14145ixm == null) {
            this.f14145ixm = m14104zyh();
        }
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public int m14080tfZsNJM() {
        View viewM14078oBRSAaYb = m14078oBRSAaYb(m14473VOXoBRSAaYb() - 1, -1, false, true);
        if (viewM14078oBRSAaYb == null) {
            return -1;
        }
        return m14484jtfZsNJMl(viewM14078oBRSAaYb);
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public final int m14081npuWeUzy(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        m14079xe272e21e();
        return ScrollbarHelper.m14594EcrQTnpuWeUzy(state, this.f14141lCixm, m14126XoB(!this.f14146EcrQTnpuWeUz, true), m14074YbLdHgwGPDjtfZ(!this.f14146EcrQTnpuWeUz, true), this, this.f14146EcrQTnpuWeUz, this.f14148AaYbLdHgwGPDjtfZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public Parcelable mo14082xb6ca75cb() {
        if (this.f14150jtfZsNJMlC != null) {
            return new SavedState(this.f14150jtfZsNJMlC);
        }
        SavedState savedState = new SavedState();
        if (m14473VOXoBRSAaYb() <= 0) {
            savedState.m14140EcrQTnpuWeUzy();
            return savedState;
        }
        m14079xe272e21e();
        boolean z = this.f14149xm ^ this.f14148AaYbLdHgwGPDjtfZ;
        savedState.f14174VOXoBRSAa = z;
        if (z) {
            View viewM14067HgwGPDjtfZsNJM = m14067HgwGPDjtfZsNJM();
            savedState.f14175EcrQTnpuWeUz = this.f14141lCixm.mo14199lCixm() - this.f14141lCixm.mo14196RSAaYb(viewM14067HgwGPDjtfZsNJM);
            savedState.f14176hKqkFVOX = m14484jtfZsNJMl(viewM14067HgwGPDjtfZsNJM);
            return savedState;
        }
        View viewM14066QTnpuWeUzyhK = m14066QTnpuWeUzyhK();
        savedState.f14176hKqkFVOX = m14484jtfZsNJMl(viewM14066QTnpuWeUzyhK);
        savedState.f14175EcrQTnpuWeUz = this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14066QTnpuWeUzyhK) - this.f14141lCixm.mo14202qkFVOXoB();
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void mo14083kFVOXoB(AccessibilityEvent accessibilityEvent) {
        super.mo14083kFVOXoB(accessibilityEvent);
        if (m14473VOXoBRSAaYb() > 0) {
            accessibilityEvent.setFromIndex(m14100puWeUzyhKqkFVO());
            accessibilityEvent.setToIndex(m14080tfZsNJM());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo13955VOXoBRSAa(RecyclerView.State state) {
        return m14081npuWeUzy(state);
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public final View m14084x28790d1() {
        return m14089Cixm(m14473VOXoBRSAaYb() - 1, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public int mo13958RSAaY(RecyclerView.State state) {
        return m14087Cixm(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public RecyclerView.LayoutParams mo13959XoBRSAaYbLdHgw() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* JADX INFO: renamed from: ᥬäⱚo㒅B㢒íዎüⰔÎᗑÔゟý㭼R㶍SဿA㑺Ñ㭞aᦀê, reason: contains not printable characters */
    public final void m14085oBRSAa(AnchorInfo anchorInfo) {
        m14127ixm(anchorInfo.f14152EcrQTnpuWeUzy, anchorInfo.f14154ixm);
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ */
    public void mo13962zyhKqkFVO(RecyclerView.State state, LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i = layoutState.f14163RSAaYb;
        if (i < 0 || i >= state.m14575EcrQTnpuWeUzy()) {
            return;
        }
        layoutPrefetchRegistry.mo13940zyhKqkFVOX(i, Math.max(0, layoutState.f14172qkFVOXoBRSAaY));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void mo14086lCixm(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        if (this.f14144DjtfZsNJMl != 0) {
            i = i2;
        }
        if (m14473VOXoBRSAaYb() == 0 || i == 0) {
            return;
        }
        m14079xe272e21e();
        m14097ixm(i > 0 ? 1 : -1, Math.abs(i), true, state);
        mo13962zyhKqkFVO(state, this.f14145ixm, layoutPrefetchRegistry);
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public final int m14087Cixm(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        m14079xe272e21e();
        return ScrollbarHelper.m14595ixm(state, this.f14141lCixm, m14126XoB(!this.f14146EcrQTnpuWeUz, true), m14074YbLdHgwGPDjtfZ(!this.f14146EcrQTnpuWeUz, true), this, this.f14146EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public final boolean m14088zyhKqkFV(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        if (!state.m14581oBRSAaY() && (i = this.f14138VOXoBRSAa) != -1) {
            if (i >= 0 && i < state.m14575EcrQTnpuWeUzy()) {
                anchorInfo.f14152EcrQTnpuWeUzy = this.f14138VOXoBRSAa;
                SavedState savedState = this.f14150jtfZsNJMlC;
                if (savedState != null && savedState.m14141zyhKqkFVOX()) {
                    boolean z = this.f14150jtfZsNJMlC.f14174VOXoBRSAa;
                    anchorInfo.f14153RSAaYb = z;
                    if (z) {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14199lCixm() - this.f14150jtfZsNJMlC.f14175EcrQTnpuWeUz;
                    } else {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14202qkFVOXoB() + this.f14150jtfZsNJMlC.f14175EcrQTnpuWeUz;
                    }
                    return true;
                }
                if (this.f14139RSAaY != Integer.MIN_VALUE) {
                    boolean z2 = this.f14148AaYbLdHgwGPDjtfZ;
                    anchorInfo.f14153RSAaYb = z2;
                    if (z2) {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14199lCixm() - this.f14139RSAaY;
                    } else {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14202qkFVOXoB() + this.f14139RSAaY;
                    }
                    return true;
                }
                View viewMo14094Cixm = mo14094Cixm(this.f14138VOXoBRSAa);
                if (viewMo14094Cixm == null) {
                    if (m14473VOXoBRSAaYb() > 0) {
                        anchorInfo.f14153RSAaYb = (this.f14138VOXoBRSAa < m14484jtfZsNJMl(m14405xb13f1487(0))) == this.f14148AaYbLdHgwGPDjtfZ;
                    }
                    anchorInfo.m14131zyhKqkFVOX();
                } else {
                    if (this.f14141lCixm.mo14210oBRSAaY(viewMo14094Cixm) > this.f14141lCixm.mo14205zyhKq()) {
                        anchorInfo.m14131zyhKqkFVOX();
                        return true;
                    }
                    if (this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewMo14094Cixm) - this.f14141lCixm.mo14202qkFVOXoB() < 0) {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14202qkFVOXoB();
                        anchorInfo.f14153RSAaYb = false;
                        return true;
                    }
                    if (this.f14141lCixm.mo14199lCixm() - this.f14141lCixm.mo14196RSAaYb(viewMo14094Cixm) < 0) {
                        anchorInfo.f14154ixm = this.f14141lCixm.mo14199lCixm();
                        anchorInfo.f14153RSAaYb = true;
                        return true;
                    }
                    anchorInfo.f14154ixm = anchorInfo.f14153RSAaYb ? this.f14141lCixm.mo14196RSAaYb(viewMo14094Cixm) + this.f14141lCixm.m14201RSAaYbLdHgwGP() : this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewMo14094Cixm);
                }
                return true;
            }
            this.f14138VOXoBRSAa = -1;
            this.f14139RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        return false;
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public View m14089Cixm(int i, int i2) {
        int i3;
        int i4;
        m14079xe272e21e();
        if (i2 <= i && i2 >= i) {
            return m14405xb13f1487(i);
        }
        if (this.f14141lCixm.mo14207qkFVOXoBRSAaY(m14405xb13f1487(i)) < this.f14141lCixm.mo14202qkFVOXoB()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.f14144DjtfZsNJMl == 0 ? this.f14348oBRSAaY.m14736zyhKqkFVOX(i, i2, i3, i4) : this.f14344jtfZsNJMlC.m14736zyhKqkFVOX(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int mo14090sNJMlCixm(RecyclerView.State state) {
        return m14105xd142c30e(state);
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public final View m14091gwGPDjtfZsNJM() {
        return m14089Cixm(0, m14473VOXoBRSAaYb());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public boolean mo14092EcrQTnpuWeU() {
        return (m14462MlCixm() == 1073741824 || m14443HgwGPDjtf() == 1073741824 || !m14483oBRSAaYbLdHgwGPD()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo14093qkFVOXoB(String str) {
        if (this.f14150jtfZsNJMlC == null) {
            super.mo14093qkFVOXoB(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public View mo14094Cixm(int i) {
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        if (iM14473VOXoBRSAaYb == 0) {
            return null;
        }
        int iM14484jtfZsNJMl = i - m14484jtfZsNJMl(m14405xb13f1487(0));
        if (iM14484jtfZsNJMl >= 0 && iM14484jtfZsNJMl < iM14473VOXoBRSAaYb) {
            View viewM14405xb13f1487 = m14405xb13f1487(iM14484jtfZsNJMl);
            if (m14484jtfZsNJMl(viewM14405xb13f1487) == i) {
                return viewM14405xb13f1487;
            }
        }
        return super.mo14094Cixm(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PointF mo14095ixm(int i) {
        if (m14473VOXoBRSAaYb() == 0) {
            return null;
        }
        int i2 = (i < m14484jtfZsNJMl(m14405xb13f1487(0))) != this.f14148AaYbLdHgwGPDjtfZ ? -1 : 1;
        return this.f14144DjtfZsNJMl == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int mo14096EcrQTnpuWeUz(RecyclerView.State state) {
        return m14105xd142c30e(state);
    }

    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰, reason: contains not printable characters */
    public final void m14097ixm(int i, int i2, boolean z, RecyclerView.State state) {
        int iMo14202qkFVOXoB;
        this.f14145ixm.f14166qkFVOXoB = m14106puWeUzyhKqkFV();
        this.f14145ixm.f14171jtfZsNJMlC = i;
        int[] iArr = this.f14137EcrQTnpuWeU;
        iArr[0] = 0;
        iArr[1] = 0;
        mo14122xm(state, iArr);
        int iMax = Math.max(0, this.f14137EcrQTnpuWeU[0]);
        int iMax2 = Math.max(0, this.f14137EcrQTnpuWeU[1]);
        boolean z2 = i == 1;
        LayoutState layoutState = this.f14145ixm;
        int i3 = z2 ? iMax2 : iMax;
        layoutState.f14168puWeUzyhK = i3;
        if (!z2) {
            iMax = iMax2;
        }
        layoutState.f14165lCixm = iMax;
        if (z2) {
            layoutState.f14168puWeUzyhK = i3 + this.f14141lCixm.mo14197fZsNJMl();
            View viewM14067HgwGPDjtfZsNJM = m14067HgwGPDjtfZsNJM();
            LayoutState layoutState2 = this.f14145ixm;
            layoutState2.f14173oBRSAaY = this.f14148AaYbLdHgwGPDjtfZ ? -1 : 1;
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(viewM14067HgwGPDjtfZsNJM);
            LayoutState layoutState3 = this.f14145ixm;
            layoutState2.f14163RSAaYb = iM14484jtfZsNJMl + layoutState3.f14173oBRSAaY;
            layoutState3.f14161EcrQTnpuWeUzy = this.f14141lCixm.mo14196RSAaYb(viewM14067HgwGPDjtfZsNJM);
            iMo14202qkFVOXoB = this.f14141lCixm.mo14196RSAaYb(viewM14067HgwGPDjtfZsNJM) - this.f14141lCixm.mo14199lCixm();
        } else {
            View viewM14066QTnpuWeUzyhK = m14066QTnpuWeUzyhK();
            this.f14145ixm.f14168puWeUzyhK += this.f14141lCixm.mo14202qkFVOXoB();
            LayoutState layoutState4 = this.f14145ixm;
            layoutState4.f14173oBRSAaY = this.f14148AaYbLdHgwGPDjtfZ ? 1 : -1;
            int iM14484jtfZsNJMl2 = m14484jtfZsNJMl(viewM14066QTnpuWeUzyhK);
            LayoutState layoutState5 = this.f14145ixm;
            layoutState4.f14163RSAaYb = iM14484jtfZsNJMl2 + layoutState5.f14173oBRSAaY;
            layoutState5.f14161EcrQTnpuWeUzy = this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14066QTnpuWeUzyhK);
            iMo14202qkFVOXoB = (-this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14066QTnpuWeUzyhK)) + this.f14141lCixm.mo14202qkFVOXoB();
        }
        LayoutState layoutState6 = this.f14145ixm;
        layoutState6.f14167ixm = i2;
        if (z) {
            layoutState6.f14167ixm = i2 - iMo14202qkFVOXoB;
        }
        layoutState6.f14172qkFVOXoBRSAaY = iMo14202qkFVOXoB;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void mo14098hKqkFVOXoB(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f14150jtfZsNJMlC = savedState;
            if (this.f14138VOXoBRSAa != -1) {
                savedState.m14140EcrQTnpuWeUzy();
            }
            m14486ZsNJMlCi();
        }
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public int m14099RSAaYbLdHgwGP(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i = layoutState.f14167ixm;
        int i2 = layoutState.f14172qkFVOXoBRSAaY;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                layoutState.f14172qkFVOXoBRSAaY = i2 + i;
            }
            m14108xd714511d(recycler, layoutState);
        }
        int i3 = layoutState.f14167ixm + layoutState.f14168puWeUzyhK;
        LayoutChunkResult layoutChunkResult = this.f14136lCixm;
        while (true) {
            if ((!layoutState.f14166qkFVOXoB && i3 <= 0) || !layoutState.m14136ixm(state)) {
                break;
            }
            layoutChunkResult.m14133zyhKqkFVOX();
            mo13980Cixm(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.f14157EcrQTnpuWeUzy) {
                layoutState.f14161EcrQTnpuWeUzy += layoutChunkResult.f14160zyhKqkFVOX * layoutState.f14171jtfZsNJMlC;
                if (!layoutChunkResult.f14159ixm || layoutState.f14162DjtfZs != null || !state.m14581oBRSAaY()) {
                    int i4 = layoutState.f14167ixm;
                    int i5 = layoutChunkResult.f14160zyhKqkFVOX;
                    layoutState.f14167ixm = i4 - i5;
                    i3 -= i5;
                }
                int i6 = layoutState.f14172qkFVOXoBRSAaY;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + layoutChunkResult.f14160zyhKqkFVOX;
                    layoutState.f14172qkFVOXoBRSAaY = i7;
                    int i8 = layoutState.f14167ixm;
                    if (i8 < 0) {
                        layoutState.f14172qkFVOXoBRSAaY = i7 + i8;
                    }
                    m14108xd714511d(recycler, layoutState);
                }
                if (z && layoutChunkResult.f14158RSAaYb) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - layoutState.f14167ixm;
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public int m14100puWeUzyhKqkFVO() {
        View viewM14078oBRSAaYb = m14078oBRSAaYb(0, m14473VOXoBRSAaYb(), false, true);
        if (viewM14078oBRSAaYb == null) {
            return -1;
        }
        return m14484jtfZsNJMl(viewM14078oBRSAaYb);
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public final View m14101oBRS() {
        return this.f14148AaYbLdHgwGPDjtfZ ? m14084x28790d1() : m14091gwGPDjtfZsNJM();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public View mo13970EcrQTnpuWeUzy(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM14072oBRSAaYbL;
        m14070x2c73e2ee();
        if (m14473VOXoBRSAaYb() == 0 || (iM14072oBRSAaYbL = m14072oBRSAaYbL(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m14079xe272e21e();
        m14097ixm(iM14072oBRSAaYbL, (int) (this.f14141lCixm.mo14205zyhKq() * 0.33333334f), false, state);
        LayoutState layoutState = this.f14145ixm;
        layoutState.f14172qkFVOXoBRSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        layoutState.f14169zyhKqkFVOX = false;
        m14099RSAaYbLdHgwGP(recycler, layoutState, state, true);
        View viewM14101oBRS = iM14072oBRSAaYbL == -1 ? m14101oBRS() : m14068TnpuWeUzyh();
        View viewM14066QTnpuWeUzyhK = iM14072oBRSAaYbL == -1 ? m14066QTnpuWeUzyhK() : m14067HgwGPDjtfZsNJM();
        if (!viewM14066QTnpuWeUzyhK.hasFocusable()) {
            return viewM14101oBRS;
        }
        if (viewM14101oBRS == null) {
            return null;
        }
        return viewM14066QTnpuWeUzyhK;
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public boolean m14102GPDjtfZsNJ() {
        return this.f14146EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public final void m14103XoB(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                m14480hKqkFVOX(i, recycler);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                m14480hKqkFVOX(i3, recycler);
            }
        }
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public LayoutState m14104zyh() {
        return new LayoutState();
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public final int m14105xd142c30e(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0) {
            return 0;
        }
        m14079xe272e21e();
        return ScrollbarHelper.m14596zyhKqkFVOX(state, this.f14141lCixm, m14126XoB(!this.f14146EcrQTnpuWeUz, true), m14074YbLdHgwGPDjtfZ(!this.f14146EcrQTnpuWeUz, true), this, this.f14146EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public boolean m14106puWeUzyhKqkFV() {
        return this.f14141lCixm.mo14204YbLdHgwGPDjtfZsN() == 0 && this.f14141lCixm.mo14203puWeUzyhK() == 0;
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public int m14107ixm(RecyclerView.State state) {
        if (state.m14576RSAaYb()) {
            return this.f14141lCixm.mo14205zyhKq();
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public final void m14108xd714511d(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.f14169zyhKqkFVOX || layoutState.f14166qkFVOXoB) {
            return;
        }
        int i = layoutState.f14172qkFVOXoBRSAaY;
        int i2 = layoutState.f14165lCixm;
        if (layoutState.f14171jtfZsNJMlC == -1) {
            m14117(recycler, i, i2);
        } else {
            m14075VOXoBRSAa(recycler, i, i2);
        }
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public int m14109m(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0 || i == 0) {
            return 0;
        }
        m14079xe272e21e();
        this.f14145ixm.f14169zyhKqkFVOX = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        m14097ixm(i2, iAbs, true, state);
        LayoutState layoutState = this.f14145ixm;
        int iM14099RSAaYbLdHgwGP = layoutState.f14172qkFVOXoBRSAaY + m14099RSAaYbLdHgwGP(recycler, layoutState, state, false);
        if (iM14099RSAaYbLdHgwGP < 0) {
            return 0;
        }
        if (iAbs > iM14099RSAaYbLdHgwGP) {
            i = i2 * iM14099RSAaYbLdHgwGP;
        }
        this.f14141lCixm.mo14208OXoBRSAaYbL(-i);
        this.f14145ixm.f14170YbLdHgwGPDjtfZsN = i;
        return i;
    }

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    public final void m14110wGPDjtf(int i, int i2) {
        this.f14145ixm.f14167ixm = this.f14141lCixm.mo14199lCixm() - i2;
        LayoutState layoutState = this.f14145ixm;
        layoutState.f14173oBRSAaY = this.f14148AaYbLdHgwGPDjtfZ ? -1 : 1;
        layoutState.f14163RSAaYb = i;
        layoutState.f14171jtfZsNJMlC = 1;
        layoutState.f14161EcrQTnpuWeUzy = i2;
        layoutState.f14172qkFVOXoBRSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public final int m14111npuWeUzy(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iMo14199lCixm;
        int iMo14199lCixm2 = this.f14141lCixm.mo14199lCixm() - i;
        if (iMo14199lCixm2 <= 0) {
            return 0;
        }
        int i2 = -m14109m(-iMo14199lCixm2, recycler, state);
        int i3 = i + i2;
        if (!z || (iMo14199lCixm = this.f14141lCixm.mo14199lCixm() - i3) <= 0) {
            return i2;
        }
        this.f14141lCixm.mo14208OXoBRSAaYbL(iMo14199lCixm);
        return iMo14199lCixm + i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public int mo13971AaYbLdHgwGPDjtfZ(RecyclerView.State state) {
        return m14081npuWeUzy(state);
    }

    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ, reason: contains not printable characters */
    public void m14112fZsNJMl(boolean z) {
        mo14093qkFVOXoB(null);
        if (z == this.f14143sNJMlCixm) {
            return;
        }
        this.f14143sNJMlCixm = z;
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo14113xm(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z;
        int i2;
        SavedState savedState = this.f14150jtfZsNJMlC;
        if (savedState == null || !savedState.m14141zyhKqkFVOX()) {
            m14070x2c73e2ee();
            z = this.f14148AaYbLdHgwGPDjtfZ;
            i2 = this.f14138VOXoBRSAa;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.f14150jtfZsNJMlC;
            z = savedState2.f14174VOXoBRSAa;
            i2 = savedState2.f14176hKqkFVOX;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.f14142ZsNJMlCixm && i2 >= 0 && i2 < i; i4++) {
            layoutPrefetchRegistry.mo13940zyhKqkFVOX(i2, 0);
            i2 += i3;
        }
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public final int m14114RSAaYbLdHgw(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iMo14202qkFVOXoB;
        int iMo14202qkFVOXoB2 = i - this.f14141lCixm.mo14202qkFVOXoB();
        if (iMo14202qkFVOXoB2 <= 0) {
            return 0;
        }
        int i2 = -m14109m(iMo14202qkFVOXoB2, recycler, state);
        int i3 = i + i2;
        if (!z || (iMo14202qkFVOXoB = i3 - this.f14141lCixm.mo14202qkFVOXoB()) <= 0) {
            return i2;
        }
        this.f14141lCixm.mo14208OXoBRSAaYbL(-iMo14202qkFVOXoB);
        return i2 - iMo14202qkFVOXoB;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean mo14115OXoBRSAaYbL() {
        return this.f14144DjtfZsNJMl == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷 */
    public int mo13976Cixm(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f14144DjtfZsNJMl == 1) {
            return 0;
        }
        return m14109m(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public boolean mo14116Cixm() {
        return true;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public final void m14117(RecyclerView.Recycler recycler, int i, int i2) {
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        if (i < 0) {
            return;
        }
        int iMo14203puWeUzyhK = (this.f14141lCixm.mo14203puWeUzyhK() - i) + i2;
        if (this.f14148AaYbLdHgwGPDjtfZ) {
            for (int i3 = 0; i3 < iM14473VOXoBRSAaYb; i3++) {
                View viewM14405xb13f1487 = m14405xb13f1487(i3);
                if (this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487) < iMo14203puWeUzyhK || this.f14141lCixm.mo14209zyhKqkFVOX(viewM14405xb13f1487) < iMo14203puWeUzyhK) {
                    m14103XoB(recycler, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iM14473VOXoBRSAaYb - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewM14405xb13f1488 = m14405xb13f1487(i5);
            if (this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1488) < iMo14203puWeUzyhK || this.f14141lCixm.mo14209zyhKqkFVOX(viewM14405xb13f1488) < iMo14203puWeUzyhK) {
                m14103XoB(recycler, i4, i5);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean mo14118zyhKqkFVOX() {
        return this.f14144DjtfZsNJMl == 0;
    }

    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S */
    public void mo13977XoBRS(boolean z) {
        mo14093qkFVOXoB(null);
        if (this.f14151hKqkFVOX == z) {
            return;
        }
        this.f14151hKqkFVOX = z;
        m14486ZsNJMlCi();
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ */
    public void mo13980Cixm(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int iMo14206jtfZsNJMlC;
        int i;
        int i2;
        int i3;
        int iM14469JMlC;
        int iMo14206jtfZsNJMlC2;
        int i4;
        int i5;
        View viewM14135RSAaYb = layoutState.m14135RSAaYb(recycler);
        if (viewM14135RSAaYb == null) {
            layoutChunkResult.f14157EcrQTnpuWeUzy = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewM14135RSAaYb.getLayoutParams();
        if (layoutState.f14162DjtfZs == null) {
            if (this.f14148AaYbLdHgwGPDjtfZ == (layoutState.f14171jtfZsNJMlC == -1)) {
                m14403fZsNJMl(viewM14135RSAaYb);
            } else {
                m14455YbLdHgwGPDjtfZsN(viewM14135RSAaYb, 0);
            }
        } else {
            if (this.f14148AaYbLdHgwGPDjtfZ == (layoutState.f14171jtfZsNJMlC == -1)) {
                m14452puWeUzyhK(viewM14135RSAaYb);
            } else {
                m14412lCixm(viewM14135RSAaYb, 0);
            }
        }
        mo14433hKqkFVO(viewM14135RSAaYb, 0, 0);
        layoutChunkResult.f14160zyhKqkFVOX = this.f14141lCixm.mo14210oBRSAaY(viewM14135RSAaYb);
        if (this.f14144DjtfZsNJMl == 1) {
            if (m14071xm()) {
                iMo14206jtfZsNJMlC2 = m14457sNJMlC() - m14400EcrQTnpuW();
                iM14469JMlC = iMo14206jtfZsNJMlC2 - this.f14141lCixm.mo14206jtfZsNJMlC(viewM14135RSAaYb);
            } else {
                iM14469JMlC = m14469JMlC();
                iMo14206jtfZsNJMlC2 = this.f14141lCixm.mo14206jtfZsNJMlC(viewM14135RSAaYb) + iM14469JMlC;
            }
            if (layoutState.f14171jtfZsNJMlC == -1) {
                i5 = layoutState.f14161EcrQTnpuWeUzy;
                i4 = i5 - layoutChunkResult.f14160zyhKqkFVOX;
            } else {
                i4 = layoutState.f14161EcrQTnpuWeUzy;
                i5 = layoutChunkResult.f14160zyhKqkFVOX + i4;
            }
            int i6 = iM14469JMlC;
            i3 = i4;
            i2 = i6;
            iMo14206jtfZsNJMlC = i5;
            i = iMo14206jtfZsNJMlC2;
        } else {
            int iM14397hKqkFVOXoB = m14397hKqkFVOXoB();
            iMo14206jtfZsNJMlC = this.f14141lCixm.mo14206jtfZsNJMlC(viewM14135RSAaYb) + iM14397hKqkFVOXoB;
            if (layoutState.f14171jtfZsNJMlC == -1) {
                int i7 = layoutState.f14161EcrQTnpuWeUzy;
                i2 = i7 - layoutChunkResult.f14160zyhKqkFVOX;
                i = i7;
            } else {
                int i8 = layoutState.f14161EcrQTnpuWeUzy;
                i = layoutChunkResult.f14160zyhKqkFVOX + i8;
                i2 = i8;
            }
            i3 = iM14397hKqkFVOXoB;
        }
        m14416fZsNJMlCix(viewM14135RSAaYb, i2, i3, i, iMo14206jtfZsNJMlC);
        if (layoutParams.m14495ixm() || layoutParams.m14493EcrQTnpuWeUzy()) {
            layoutChunkResult.f14159ixm = true;
        }
        layoutChunkResult.f14158RSAaYb = viewM14135RSAaYb.hasFocusable();
    }

    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR, reason: contains not printable characters */
    public final void m14119oBR(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        if (m14088zyhKqkFV(state, anchorInfo) || m14076hKqkFV(recycler, state, anchorInfo)) {
            return;
        }
        anchorInfo.m14131zyhKqkFVOX();
        anchorInfo.f14152EcrQTnpuWeUzy = this.f14151hKqkFVOX ? state.m14575EcrQTnpuWeUzy() - 1 : 0;
    }

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
    public void m14120YbLdHgwGPDjtfZsN(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo14093qkFVOXoB(null);
        if (i != this.f14144DjtfZsNJMl || this.f14141lCixm == null) {
            OrientationHelper orientationHelperM14192EcrQTnpuWeUzy = OrientationHelper.m14192EcrQTnpuWeUzy(this, i);
            this.f14141lCixm = orientationHelperM14192EcrQTnpuWeUzy;
            this.f14140zyhKqkFVO.f14155zyhKqkFVOX = orientationHelperM14192EcrQTnpuWeUzy;
            this.f14144DjtfZsNJMl = i;
            m14486ZsNJMlCi();
        }
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public final void m14121NJMlCixm(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        if (!state.m14580qkFVOXoBRSAaY() || m14473VOXoBRSAaYb() == 0 || state.m14581oBRSAaY() || !mo13946GPDjtfZsN()) {
            return;
        }
        List listM14538YbLdHgwGPDjtfZsN = recycler.m14538YbLdHgwGPDjtfZsN();
        int size = listM14538YbLdHgwGPDjtfZsN.size();
        int iM14484jtfZsNJMl = m14484jtfZsNJMl(m14405xb13f1487(0));
        int iMo14210oBRSAaY = 0;
        int iMo14210oBRSAaY2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) listM14538YbLdHgwGPDjtfZsN.get(i3);
            if (!viewHolder.isRemoved()) {
                if ((viewHolder.getLayoutPosition() < iM14484jtfZsNJMl) != this.f14148AaYbLdHgwGPDjtfZ) {
                    iMo14210oBRSAaY += this.f14141lCixm.mo14210oBRSAaY(viewHolder.itemView);
                } else {
                    iMo14210oBRSAaY2 += this.f14141lCixm.mo14210oBRSAaY(viewHolder.itemView);
                }
            }
        }
        this.f14145ixm.f14162DjtfZs = listM14538YbLdHgwGPDjtfZsN;
        if (iMo14210oBRSAaY > 0) {
            m14127ixm(m14484jtfZsNJMl(m14066QTnpuWeUzyhK()), i);
            LayoutState layoutState = this.f14145ixm;
            layoutState.f14168puWeUzyhK = iMo14210oBRSAaY;
            layoutState.f14167ixm = 0;
            layoutState.m14137zyhKqkFVOX();
            m14099RSAaYbLdHgwGP(recycler, this.f14145ixm, state, false);
        }
        if (iMo14210oBRSAaY2 > 0) {
            m14110wGPDjtf(m14484jtfZsNJMl(m14067HgwGPDjtfZsNJM()), i2);
            LayoutState layoutState2 = this.f14145ixm;
            layoutState2.f14168puWeUzyhK = iMo14210oBRSAaY2;
            layoutState2.f14167ixm = 0;
            layoutState2.m14137zyhKqkFVOX();
            m14099RSAaYbLdHgwGP(recycler, this.f14145ixm, state, false);
        }
        this.f14145ixm.f14162DjtfZs = null;
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public void mo14122xm(RecyclerView.State state, int[] iArr) {
        int i;
        int iM14107ixm = m14107ixm(state);
        if (this.f14145ixm.f14171jtfZsNJMlC == -1) {
            i = 0;
        } else {
            i = iM14107ixm;
            iM14107ixm = 0;
        }
        iArr[0] = iM14107ixm;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void mo14123fZsNJMl(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.mo14123fZsNJMl(recyclerView, recycler);
        if (this.f14147LdHgwGPDjtfZsNJM) {
            m14409xa7fb02d5(recycler);
            recycler.m14533ixm();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public void mo14124hKqkFVOX(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.m14559EcrQTnpuWeU(i);
        m14477ZsNJMlCi(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public void mo14125qkFVOXoBRS(int i) {
        this.f14138VOXoBRSAa = i;
        this.f14139RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        SavedState savedState = this.f14150jtfZsNJMlC;
        if (savedState != null) {
            savedState.m14140EcrQTnpuWeUzy();
        }
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g */
    public void mo13982OXoBRSAaYbLdHg(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM14111npuWeUzy;
        int i5;
        View viewMo14094Cixm;
        int iMo14207qkFVOXoBRSAaY;
        int iMo14199lCixm;
        int i6 = -1;
        if (!(this.f14150jtfZsNJMlC == null && this.f14138VOXoBRSAa == -1) && state.m14575EcrQTnpuWeUzy() == 0) {
            m14409xa7fb02d5(recycler);
            return;
        }
        SavedState savedState = this.f14150jtfZsNJMlC;
        if (savedState != null && savedState.m14141zyhKqkFVOX()) {
            this.f14138VOXoBRSAa = this.f14150jtfZsNJMlC.f14176hKqkFVOX;
        }
        m14079xe272e21e();
        this.f14145ixm.f14169zyhKqkFVOX = false;
        m14070x2c73e2ee();
        View viewM14401 = m14401();
        AnchorInfo anchorInfo = this.f14140zyhKqkFVO;
        if (!anchorInfo.f14156oBRSAaY || this.f14138VOXoBRSAa != -1 || this.f14150jtfZsNJMlC != null) {
            anchorInfo.m14132oBRSAaY();
            AnchorInfo anchorInfo2 = this.f14140zyhKqkFVO;
            anchorInfo2.f14153RSAaYb = this.f14148AaYbLdHgwGPDjtfZ ^ this.f14151hKqkFVOX;
            m14119oBR(recycler, state, anchorInfo2);
            this.f14140zyhKqkFVO.f14156oBRSAaY = true;
        } else if (viewM14401 != null && (this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14401) >= this.f14141lCixm.mo14199lCixm() || this.f14141lCixm.mo14196RSAaYb(viewM14401) <= this.f14141lCixm.mo14202qkFVOXoB())) {
            this.f14140zyhKqkFVO.m14130ixm(viewM14401, m14484jtfZsNJMl(viewM14401));
        }
        LayoutState layoutState = this.f14145ixm;
        layoutState.f14171jtfZsNJMlC = layoutState.f14170YbLdHgwGPDjtfZsN >= 0 ? 1 : -1;
        int[] iArr = this.f14137EcrQTnpuWeU;
        iArr[0] = 0;
        iArr[1] = 0;
        mo14122xm(state, iArr);
        int iMax = Math.max(0, this.f14137EcrQTnpuWeU[0]) + this.f14141lCixm.mo14202qkFVOXoB();
        int iMax2 = Math.max(0, this.f14137EcrQTnpuWeU[1]) + this.f14141lCixm.mo14197fZsNJMl();
        if (state.m14581oBRSAaY() && (i5 = this.f14138VOXoBRSAa) != -1 && this.f14139RSAaY != Integer.MIN_VALUE && (viewMo14094Cixm = mo14094Cixm(i5)) != null) {
            if (this.f14148AaYbLdHgwGPDjtfZ) {
                iMo14199lCixm = this.f14141lCixm.mo14199lCixm() - this.f14141lCixm.mo14196RSAaYb(viewMo14094Cixm);
                iMo14207qkFVOXoBRSAaY = this.f14139RSAaY;
            } else {
                iMo14207qkFVOXoBRSAaY = this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewMo14094Cixm) - this.f14141lCixm.mo14202qkFVOXoB();
                iMo14199lCixm = this.f14139RSAaY;
            }
            int i7 = iMo14199lCixm - iMo14207qkFVOXoBRSAaY;
            if (i7 > 0) {
                iMax += i7;
            } else {
                iMax2 -= i7;
            }
        }
        AnchorInfo anchorInfo3 = this.f14140zyhKqkFVO;
        if (!anchorInfo3.f14153RSAaYb ? !this.f14148AaYbLdHgwGPDjtfZ : this.f14148AaYbLdHgwGPDjtfZ) {
            i6 = 1;
        }
        mo13986x6fab2f24(recycler, state, anchorInfo3, i6);
        m14458LdHgwGPDjtfZsNJM(recycler);
        this.f14145ixm.f14166qkFVOXoB = m14106puWeUzyhKqkFV();
        this.f14145ixm.f14164fZsNJMl = state.m14581oBRSAaY();
        this.f14145ixm.f14165lCixm = 0;
        AnchorInfo anchorInfo4 = this.f14140zyhKqkFVO;
        if (anchorInfo4.f14153RSAaYb) {
            m14085oBRSAa(anchorInfo4);
            LayoutState layoutState2 = this.f14145ixm;
            layoutState2.f14168puWeUzyhK = iMax;
            m14099RSAaYbLdHgwGP(recycler, layoutState2, state, false);
            LayoutState layoutState3 = this.f14145ixm;
            i2 = layoutState3.f14161EcrQTnpuWeUzy;
            int i8 = layoutState3.f14163RSAaYb;
            int i9 = layoutState3.f14167ixm;
            if (i9 > 0) {
                iMax2 += i9;
            }
            m14073QTnpuWeUzyhKqkF(this.f14140zyhKqkFVO);
            LayoutState layoutState4 = this.f14145ixm;
            layoutState4.f14168puWeUzyhK = iMax2;
            layoutState4.f14163RSAaYb += layoutState4.f14173oBRSAaY;
            m14099RSAaYbLdHgwGP(recycler, layoutState4, state, false);
            LayoutState layoutState5 = this.f14145ixm;
            i = layoutState5.f14161EcrQTnpuWeUzy;
            int i10 = layoutState5.f14167ixm;
            if (i10 > 0) {
                m14127ixm(i8, i2);
                LayoutState layoutState6 = this.f14145ixm;
                layoutState6.f14168puWeUzyhK = i10;
                m14099RSAaYbLdHgwGP(recycler, layoutState6, state, false);
                i2 = this.f14145ixm.f14161EcrQTnpuWeUzy;
            }
        } else {
            m14073QTnpuWeUzyhKqkF(anchorInfo4);
            LayoutState layoutState7 = this.f14145ixm;
            layoutState7.f14168puWeUzyhK = iMax2;
            m14099RSAaYbLdHgwGP(recycler, layoutState7, state, false);
            LayoutState layoutState8 = this.f14145ixm;
            i = layoutState8.f14161EcrQTnpuWeUzy;
            int i11 = layoutState8.f14163RSAaYb;
            int i12 = layoutState8.f14167ixm;
            if (i12 > 0) {
                iMax += i12;
            }
            m14085oBRSAa(this.f14140zyhKqkFVO);
            LayoutState layoutState9 = this.f14145ixm;
            layoutState9.f14168puWeUzyhK = iMax;
            layoutState9.f14163RSAaYb += layoutState9.f14173oBRSAaY;
            m14099RSAaYbLdHgwGP(recycler, layoutState9, state, false);
            LayoutState layoutState10 = this.f14145ixm;
            i2 = layoutState10.f14161EcrQTnpuWeUzy;
            int i13 = layoutState10.f14167ixm;
            if (i13 > 0) {
                m14110wGPDjtf(i11, i);
                LayoutState layoutState11 = this.f14145ixm;
                layoutState11.f14168puWeUzyhK = i13;
                m14099RSAaYbLdHgwGP(recycler, layoutState11, state, false);
                i = this.f14145ixm.f14161EcrQTnpuWeUzy;
            }
        }
        if (m14473VOXoBRSAaYb() > 0) {
            if (this.f14148AaYbLdHgwGPDjtfZ ^ this.f14151hKqkFVOX) {
                int iM14111npuWeUzy2 = m14111npuWeUzy(i, recycler, state, true);
                i3 = i2 + iM14111npuWeUzy2;
                i4 = i + iM14111npuWeUzy2;
                iM14111npuWeUzy = m14114RSAaYbLdHgw(i3, recycler, state, false);
            } else {
                int iM14114RSAaYbLdHgw = m14114RSAaYbLdHgw(i2, recycler, state, true);
                i3 = i2 + iM14114RSAaYbLdHgw;
                i4 = i + iM14114RSAaYbLdHgw;
                iM14111npuWeUzy = m14111npuWeUzy(i4, recycler, state, false);
            }
            i2 = i3 + iM14111npuWeUzy;
            i = i4 + iM14111npuWeUzy;
        }
        m14121NJMlCixm(recycler, state, i2, i);
        if (state.m14581oBRSAaY()) {
            this.f14140zyhKqkFVO.m14132oBRSAaY();
        } else {
            this.f14141lCixm.m14200DjtfZsNJMl();
        }
        this.f14149xm = this.f14151hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public View m14126XoB(boolean z, boolean z2) {
        return this.f14148AaYbLdHgwGPDjtfZ ? m14078oBRSAaYb(m14473VOXoBRSAaYb() - 1, -1, z, z2) : m14078oBRSAaYb(0, m14473VOXoBRSAaYb(), z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ */
    public View mo13984Cixm(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
        int i;
        int iM14473VOXoBRSAaYb;
        int i2;
        m14079xe272e21e();
        int iM14473VOXoBRSAaYb2 = m14473VOXoBRSAaYb();
        if (z2) {
            iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iM14473VOXoBRSAaYb2;
            iM14473VOXoBRSAaYb = 0;
            i2 = 1;
        }
        int iM14575EcrQTnpuWeUzy = state.m14575EcrQTnpuWeUzy();
        int iMo14202qkFVOXoB = this.f14141lCixm.mo14202qkFVOXoB();
        int iMo14199lCixm = this.f14141lCixm.mo14199lCixm();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iM14473VOXoBRSAaYb != i) {
            View viewM14405xb13f1487 = m14405xb13f1487(iM14473VOXoBRSAaYb);
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(viewM14405xb13f1487);
            int iMo14207qkFVOXoBRSAaY = this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487);
            int iMo14196RSAaYb = this.f14141lCixm.mo14196RSAaYb(viewM14405xb13f1487);
            if (iM14484jtfZsNJMl >= 0 && iM14484jtfZsNJMl < iM14575EcrQTnpuWeUzy) {
                if (!((RecyclerView.LayoutParams) viewM14405xb13f1487.getLayoutParams()).m14495ixm()) {
                    boolean z3 = iMo14196RSAaYb <= iMo14202qkFVOXoB && iMo14207qkFVOXoBRSAaY < iMo14202qkFVOXoB;
                    boolean z4 = iMo14207qkFVOXoBRSAaY >= iMo14199lCixm && iMo14196RSAaYb > iMo14199lCixm;
                    if (!z3 && !z4) {
                        return viewM14405xb13f1487;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewM14405xb13f1487;
                        } else if (view == null) {
                            view = viewM14405xb13f1487;
                        }
                    } else if (z3) {
                        view2 = viewM14405xb13f1487;
                    } else if (view == null) {
                        view = viewM14405xb13f1487;
                    }
                } else if (view3 == null) {
                    view3 = viewM14405xb13f1487;
                }
            }
            iM14473VOXoBRSAaYb += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ */
    public void mo13986x6fab2f24(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù */
    public int mo13987gwGPDjtfZ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f14144DjtfZsNJMl == 0) {
            return 0;
        }
        return m14109m(i, recycler, state);
    }

    /* JADX INFO: renamed from: 㾓ñ㗕åᦸiቫx㖪m㗽Ëᅽëⳇၜᰙ㭥ᡠ㤥ᬘㄻ㗠ዣᲯいᑹ㞃Ẉ㯆ⴁ, reason: contains not printable characters */
    public final void m14127ixm(int i, int i2) {
        this.f14145ixm.f14167ixm = i2 - this.f14141lCixm.mo14202qkFVOXoB();
        LayoutState layoutState = this.f14145ixm;
        layoutState.f14163RSAaYb = i;
        layoutState.f14173oBRSAaY = this.f14148AaYbLdHgwGPDjtfZ ? 1 : -1;
        layoutState.f14171jtfZsNJMlC = -1;
        layoutState.f14161EcrQTnpuWeUzy = i2;
        layoutState.f14172qkFVOXoBRSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public int mo13988hKqkFVOX(RecyclerView.State state) {
        return m14087Cixm(state);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f14144DjtfZsNJMl = 1;
        this.f14143sNJMlCixm = false;
        this.f14148AaYbLdHgwGPDjtfZ = false;
        this.f14151hKqkFVOX = false;
        this.f14146EcrQTnpuWeUz = true;
        this.f14138VOXoBRSAa = -1;
        this.f14139RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f14150jtfZsNJMlC = null;
        this.f14140zyhKqkFVO = new AnchorInfo();
        this.f14136lCixm = new LayoutChunkResult();
        this.f14142ZsNJMlCixm = 2;
        this.f14137EcrQTnpuWeU = new int[2];
        RecyclerView.LayoutManager.Properties propertiesM14386x30d4d93a = RecyclerView.LayoutManager.m14386x30d4d93a(context, attributeSet, i, i2);
        m14120YbLdHgwGPDjtfZsN(propertiesM14386x30d4d93a.f14354zyhKqkFVOX);
        m14112fZsNJMl(propertiesM14386x30d4d93a.f14353ixm);
        mo13977XoBRS(propertiesM14386x30d4d93a.f14352RSAaYb);
    }
}
