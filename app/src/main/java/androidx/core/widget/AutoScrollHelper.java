package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final int f5590VOXoBRSAaYb = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f5591lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f5592xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f5593OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final View f5595VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Runnable f5596RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f5597XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f5598zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f5599eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f5601OXoBRSAa;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f5604YbLdHgw;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ClampedScroller f5607hKqkFVOX = new ClampedScroller();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Interpolator f5603EcrQTnpuWeUz = new AccelerateInterpolator();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float[] f5605LdHgwGPDjtfZsNJM = {0.0f, 0.0f};

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float[] f5606jtfZsNJMlC = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float[] f5600ZsNJMlCixm = {0.0f, 0.0f};

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float[] f5594EcrQTnpuWeU = {0.0f, 0.0f};

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float[] f5602Cixm = {Float.MAX_VALUE, Float.MAX_VALUE};

    public static class ClampedScroller {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f5608EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f5609RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f5610fZsNJMl;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f5612ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f5614zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f5615YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f5618oBRSAaY = Long.MIN_VALUE;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public long f5611lCixm = -1;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long f5616jtfZsNJMlC = 0;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f5617qkFVOXoBRSAaY = 0;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f5613puWeUzyhK = 0;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m5551EcrQTnpuWeUzy() {
            return this.f5617qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m5552DjtfZs(float f, float f2) {
            this.f5612ixm = f;
            this.f5609RSAaYb = f2;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m5553RSAaYb() {
            float f = this.f5612ixm;
            return (int) (f / Math.abs(f));
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m5554fZsNJMl(int i) {
            this.f5608EcrQTnpuWeUzy = i;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m5555lCixm() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f5615YbLdHgwGPDjtfZsN = AutoScrollHelper.m5530qkFVOXoBRSAaY((int) (jCurrentAnimationTimeMillis - this.f5618oBRSAaY), 0, this.f5608EcrQTnpuWeUzy);
            this.f5610fZsNJMl = m5563oBRSAaY(jCurrentAnimationTimeMillis);
            this.f5611lCixm = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m5556qkFVOXoB() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f5618oBRSAaY = jCurrentAnimationTimeMillis;
            this.f5611lCixm = -1L;
            this.f5616jtfZsNJMlC = jCurrentAnimationTimeMillis;
            this.f5610fZsNJMl = 0.5f;
            this.f5617qkFVOXoBRSAaY = 0;
            this.f5613puWeUzyhK = 0;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m5557ixm() {
            return this.f5613puWeUzyhK;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m5558puWeUzyhK() {
            return this.f5611lCixm > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f5611lCixm + ((long) this.f5615YbLdHgwGPDjtfZsN);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m5559zyhKqkFVOX() {
            if (this.f5616jtfZsNJMlC == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM5562qkFVOXoBRSAaY = m5562qkFVOXoBRSAaY(m5563oBRSAaY(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.f5616jtfZsNJMlC;
            this.f5616jtfZsNJMlC = jCurrentAnimationTimeMillis;
            float f = j * fM5562qkFVOXoBRSAaY;
            this.f5617qkFVOXoBRSAaY = (int) (this.f5612ixm * f);
            this.f5613puWeUzyhK = (int) (f * this.f5609RSAaYb);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m5560YbLdHgwGPDjtfZsN(int i) {
            this.f5614zyhKqkFVOX = i;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m5561jtfZsNJMlC() {
            float f = this.f5609RSAaYb;
            return (int) (f / Math.abs(f));
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final float m5562qkFVOXoBRSAaY(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final float m5563oBRSAaY(long j) {
            long j2 = this.f5618oBRSAaY;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.f5611lCixm;
            if (j3 < 0 || j < j3) {
                return AutoScrollHelper.m5529jtfZsNJMlC((j - j2) / this.f5614zyhKqkFVOX, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f5610fZsNJMl;
            return (1.0f - f) + (f * AutoScrollHelper.m5529jtfZsNJMlC((j - j3) / this.f5615YbLdHgwGPDjtfZsN, 0.0f, 1.0f));
        }
    }

    public class ScrollAnimationRunnable implements Runnable {
        public ScrollAnimationRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoScrollHelper autoScrollHelper = AutoScrollHelper.this;
            if (autoScrollHelper.f5604YbLdHgw) {
                if (autoScrollHelper.f5599eUzyhK) {
                    autoScrollHelper.f5599eUzyhK = false;
                    autoScrollHelper.f5607hKqkFVOX.m5556qkFVOXoB();
                }
                ClampedScroller clampedScroller = AutoScrollHelper.this.f5607hKqkFVOX;
                if (clampedScroller.m5558puWeUzyhK() || !AutoScrollHelper.this.m5545LdHgwGPDjtfZsNJM()) {
                    AutoScrollHelper.this.f5604YbLdHgw = false;
                    return;
                }
                AutoScrollHelper autoScrollHelper2 = AutoScrollHelper.this;
                if (autoScrollHelper2.f5601OXoBRSAa) {
                    autoScrollHelper2.f5601OXoBRSAa = false;
                    autoScrollHelper2.m5542ixm();
                }
                clampedScroller.m5559zyhKqkFVOX();
                AutoScrollHelper.this.mo5548zyhKqkFVOX(clampedScroller.m5551EcrQTnpuWeUzy(), clampedScroller.m5557ixm());
                ViewCompat.m4928vIEcrQTnpuWeU(AutoScrollHelper.this.f5595VOXoBRSAa, this);
            }
        }
    }

    public AutoScrollHelper(View view) {
        this.f5595VOXoBRSAa = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        m5538sNJMlCixm(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        m5546AaYbLdHgwGPDjtfZ(f3, f3);
        m5541ixm(1);
        m5547xm(Float.MAX_VALUE, Float.MAX_VALUE);
        m5535VOXoBRSAa(0.2f, 0.2f);
        m5536RSAaY(1.0f, 1.0f);
        m5539DjtfZsNJMl(f5590VOXoBRSAaYb);
        m5543EcrQTnpuWeUz(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);
        m5550hKqkFVOX(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static float m5529jtfZsNJMlC(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m5530qkFVOXoBRSAaY(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f5593OXoBRS) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m5540RSAaYbLdHgwGP();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m5540RSAaYbLdHgwGP();
                }
            }
            return !this.f5592xb13f1487 && this.f5604YbLdHgw;
        }
        this.f5601OXoBRSAa = true;
        this.f5597XoBRSAaYbLdHgw = false;
        this.f5607hKqkFVOX.m5552DjtfZs(m5533RSAaYb(0, motionEvent.getX(), view.getWidth(), this.f5595VOXoBRSAa.getWidth()), m5533RSAaYb(1, motionEvent.getY(), view.getHeight(), this.f5595VOXoBRSAa.getHeight()));
        if (!this.f5604YbLdHgw && m5545LdHgwGPDjtfZsNJM()) {
            m5549jtfZsNJMlC();
        }
        if (this.f5592xb13f1487) {
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract boolean mo5531EcrQTnpuWeUzy(int i);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final float m5532DjtfZs(float f, float f2, float f3, float f4) {
        float interpolation;
        float fM5529jtfZsNJMlC = m5529jtfZsNJMlC(f * f2, 0.0f, f3);
        float fM5534lCixm = m5534lCixm(f2 - f4, fM5529jtfZsNJMlC) - m5534lCixm(f4, fM5529jtfZsNJMlC);
        if (fM5534lCixm < 0.0f) {
            interpolation = -this.f5603EcrQTnpuWeUz.getInterpolation(-fM5534lCixm);
        } else {
            if (fM5534lCixm <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f5603EcrQTnpuWeUz.getInterpolation(fM5534lCixm);
        }
        return m5529jtfZsNJMlC(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float m5533RSAaYb(int i, float f, float f2, float f3) {
        float fM5532DjtfZs = m5532DjtfZs(this.f5605LdHgwGPDjtfZsNJM[i], f2, this.f5606jtfZsNJMlC[i], f);
        if (fM5532DjtfZs == 0.0f) {
            return 0.0f;
        }
        float f4 = this.f5600ZsNJMlCixm[i];
        float f5 = this.f5594EcrQTnpuWeU[i];
        float f6 = this.f5602Cixm[i];
        float f7 = f4 * f3;
        return fM5532DjtfZs > 0.0f ? m5529jtfZsNJMlC(fM5532DjtfZs * f7, f5, f6) : -m5529jtfZsNJMlC((-fM5532DjtfZs) * f7, f5, f6);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final float m5534lCixm(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f5598zyhKqkFVO;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.f5604YbLdHgw && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public AutoScrollHelper m5535VOXoBRSAa(float f, float f2) {
        float[] fArr = this.f5605LdHgwGPDjtfZsNJM;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AutoScrollHelper m5536RSAaY(float f, float f2) {
        float[] fArr = this.f5600ZsNJMlCixm;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public AutoScrollHelper m5537lCixm(boolean z) {
        if (this.f5593OXoBRS && !z) {
            m5540RSAaYbLdHgwGP();
        }
        this.f5593OXoBRS = z;
        return this;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public AutoScrollHelper m5538sNJMlCixm(float f, float f2) {
        float[] fArr = this.f5602Cixm;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public AutoScrollHelper m5539DjtfZsNJMl(int i) {
        this.f5591lCixm = i;
        return this;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m5540RSAaYbLdHgwGP() {
        if (this.f5599eUzyhK) {
            this.f5604YbLdHgw = false;
        } else {
            this.f5607hKqkFVOX.m5555lCixm();
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public AutoScrollHelper m5541ixm(int i) {
        this.f5598zyhKqkFVO = i;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m5542ixm() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f5595VOXoBRSAa.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AutoScrollHelper m5543EcrQTnpuWeUz(int i) {
        this.f5607hKqkFVOX.m5560YbLdHgwGPDjtfZsN(i);
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract boolean mo5544zyhKqkFVOX(int i);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m5545LdHgwGPDjtfZsNJM() {
        ClampedScroller clampedScroller = this.f5607hKqkFVOX;
        int iM5561jtfZsNJMlC = clampedScroller.m5561jtfZsNJMlC();
        int iM5553RSAaYb = clampedScroller.m5553RSAaYb();
        if (iM5561jtfZsNJMlC == 0 || !mo5531EcrQTnpuWeUzy(iM5561jtfZsNJMlC)) {
            return iM5553RSAaYb != 0 && mo5544zyhKqkFVOX(iM5553RSAaYb);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public AutoScrollHelper m5546AaYbLdHgwGPDjtfZ(float f, float f2) {
        float[] fArr = this.f5594EcrQTnpuWeU;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public AutoScrollHelper m5547xm(float f, float f2) {
        float[] fArr = this.f5606jtfZsNJMlC;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public abstract void mo5548zyhKqkFVOX(int i, int i2);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m5549jtfZsNJMlC() {
        int i;
        if (this.f5596RSAaY == null) {
            this.f5596RSAaY = new ScrollAnimationRunnable();
        }
        this.f5604YbLdHgw = true;
        this.f5599eUzyhK = true;
        if (this.f5597XoBRSAaYbLdHgw || (i = this.f5591lCixm) <= 0) {
            this.f5596RSAaY.run();
        } else {
            ViewCompat.m4938(this.f5595VOXoBRSAa, this.f5596RSAaY, i);
        }
        this.f5597XoBRSAaYbLdHgw = true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public AutoScrollHelper m5550hKqkFVOX(int i) {
        this.f5607hKqkFVOX.m5554fZsNJMl(i);
        return this;
    }
}
