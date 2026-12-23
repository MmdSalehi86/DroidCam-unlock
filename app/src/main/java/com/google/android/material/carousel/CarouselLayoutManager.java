package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.util.Preconditions;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw;
import com.dev47apps.obsdroidcam.K8;
import com.dev47apps.obsdroidcam.TnpuWeUzy;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements InterfaceC1995aYbLdHgw, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f49182lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f49183VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Map f49184RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f49185zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f49186lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f49187ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final ixm f49188sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f49189DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f49190ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public com.google.android.material.carousel.ixm f49191EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public TnpuWeUzy f49192LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public com.google.android.material.carousel.zyhKqkFVOX f49193AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f49194xm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final View.OnLayoutChangeListener f49195jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public com.google.android.material.carousel.RSAaYb f49196hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final float f49197EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final RSAaYb f49198RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float f49199ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final View f49200zyhKqkFVOX;

        public EcrQTnpuWeUzy(View view, float f, float f2, RSAaYb rSAaYb) {
            this.f49200zyhKqkFVOX = view;
            this.f49197EcrQTnpuWeUzy = f;
            this.f49199ixm = f2;
            this.f49198RSAaYb = rSAaYb;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final com.google.android.material.carousel.ixm.C0117ixm f49201EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final com.google.android.material.carousel.ixm.C0117ixm f49202zyhKqkFVOX;

        public RSAaYb(com.google.android.material.carousel.ixm.C0117ixm c0117ixm, com.google.android.material.carousel.ixm.C0117ixm c0117ixm2) {
            Preconditions.m4748zyhKqkFVOX(c0117ixm.f49233zyhKqkFVOX <= c0117ixm2.f49233zyhKqkFVOX);
            this.f49202zyhKqkFVOX = c0117ixm;
            this.f49201EcrQTnpuWeUzy = c0117ixm2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public List f49203EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Paint f49204zyhKqkFVOX;

        public ixm() {
            Paint paint = new Paint();
            this.f49204zyhKqkFVOX = paint;
            this.f49203EcrQTnpuWeUzy = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m45967DjtfZs(List list) {
            this.f49203EcrQTnpuWeUzy = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo13915YbLdHgwGPDjtfZsN(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            super.mo13915YbLdHgwGPDjtfZsN(canvas, recyclerView, state);
            this.f49204zyhKqkFVOX.setStrokeWidth(recyclerView.getResources().getDimension(AbstractC0934me.m3_carousel_debug_keyline_width));
            for (com.google.android.material.carousel.ixm.C0117ixm c0117ixm : this.f49203EcrQTnpuWeUzy) {
                this.f49204zyhKqkFVOX.setColor(ColorUtils.m4231ixm(-65281, -16776961, c0117ixm.f49231ixm));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo24432qkFVOXoBRSAaY()) {
                    canvas.drawLine(c0117ixm.f49229EcrQTnpuWeUzy, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m45921x2c73e2ee(), c0117ixm.f49229EcrQTnpuWeUzy, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m45948XoB(), this.f49204zyhKqkFVOX);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m45956(), c0117ixm.f49229EcrQTnpuWeUzy, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m45925VOXoBRSAa(), c0117ixm.f49229EcrQTnpuWeUzy, this.f49204zyhKqkFVOX);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends LinearSmoothScroller {
        public zyhKqkFVOX(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public int mo14147lCixm(View view, int i) {
            if (CarouselLayoutManager.this.f49196hKqkFVOX == null || CarouselLayoutManager.this.mo24432qkFVOXoBRSAaY()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m45930oBRSAaYb(carouselLayoutManager.m14484jtfZsNJMl(view));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public int mo14152ixm(View view, int i) {
            if (CarouselLayoutManager.this.f49196hKqkFVOX == null || !CarouselLayoutManager.this.mo24432qkFVOXoBRSAaY()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m45930oBRSAaYb(carouselLayoutManager.m14484jtfZsNJMl(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public PointF mo14563zyhKqkFVOX(int i) {
            return CarouselLayoutManager.this.mo14095ixm(i);
        }
    }

    public CarouselLayoutManager() {
        this(new K8());
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public static int m45907TnpuWeUzyh(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        if (i5 < i3) {
            return i3 - i2;
        }
        return i5 > i4 ? i4 - i2 : i;
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public static /* synthetic */ void m45910zyhKqkFVO(final CarouselLayoutManager carouselLayoutManager, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        carouselLayoutManager.getClass();
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        view.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㲷ùῳòῠÿᆈCⷜµ㩕ñᝐåṏiឦx㿁m㲖Ë㕖ëᦊ〩㱵
            @Override // java.lang.Runnable
            public final void run() {
                this.f23339hKqkFVOX.m45966ixm();
            }
        });
    }

    /* JADX INFO: renamed from: ỾäᅫoᕅB㚸í㱛ü㙏ÎᦄÔ㲟ýᙩR㳶SṊAㆰÑᴷaむêⲭã㗛æ㰾YᲆÐ㝵bἓÓἚL㽝dᣢH㭓ì㮃gᑛw㝷á㛜G㲎P㼚D㠃j㫧Ç㚛tၹâ, reason: contains not printable characters */
    private int m45912x1804d471(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0 || i == 0) {
            return 0;
        }
        if (this.f49196hKqkFVOX == null) {
            m45923QTnpuWeUzyhKqkF(recycler);
        }
        if (m14468jtfZsNJMlC() <= m45922xm(this.f49196hKqkFVOX).m46014zyhKq()) {
            return 0;
        }
        int iM45907TnpuWeUzyh = m45907TnpuWeUzyh(i, this.f49189DjtfZsNJMl, this.f49190ixm, this.f49186lCixm);
        this.f49189DjtfZsNJMl += iM45907TnpuWeUzyh;
        m45933x1ca0eae6(this.f49196hKqkFVOX);
        float fM46016qkFVOXoBRSAaY = this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() / 2.0f;
        float fM45932tfZsNJM = m45932tfZsNJM(m14484jtfZsNJMl(m14405xb13f1487(0)));
        Rect rect = new Rect();
        float f = m45957XoBRS() ? this.f49191EcrQTnpuWeUz.m46008lCixm().f49229EcrQTnpuWeUzy : this.f49191EcrQTnpuWeUz.m46004EcrQTnpuWeUzy().f49229EcrQTnpuWeUzy;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < m14473VOXoBRSAaYb(); i2++) {
            View viewM14405xb13f1487 = m14405xb13f1487(i2);
            float fAbs = Math.abs(f - m45953wGPDjtf(viewM14405xb13f1487, fM45932tfZsNJM, fM46016qkFVOXoBRSAaY, rect));
            if (viewM14405xb13f1487 != null && fAbs < f2) {
                this.f49182lCixm = m14484jtfZsNJMl(viewM14405xb13f1487);
                f2 = fAbs;
            }
            fM45932tfZsNJM = m45944RSAaYbLdHgwGP(fM45932tfZsNJM, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY());
        }
        m45954npuWeUzy(recycler, state);
        return iM45907TnpuWeUzyh;
    }

    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ, reason: contains not printable characters */
    public static RSAaYb m45915fZsNJMl(List list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            com.google.android.material.carousel.ixm.C0117ixm c0117ixm = (com.google.android.material.carousel.ixm.C0117ixm) list.get(i5);
            float f6 = z ? c0117ixm.f49229EcrQTnpuWeUzy : c0117ixm.f49233zyhKqkFVOX;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i3 = i5;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                i2 = i5;
                f5 = f6;
            }
            if (f6 > f3) {
                i4 = i5;
                f3 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new RSAaYb((com.google.android.material.carousel.ixm.C0117ixm) list.get(i), (com.google.android.material.carousel.ixm.C0117ixm) list.get(i3));
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    private int m45917Cixm(int i) {
        int iM45951xd714511d = m45951xd714511d();
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 17) {
            if (iM45951xd714511d == 0) {
                return m45957XoBRS() ? 1 : -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 33) {
            if (iM45951xd714511d == 1) {
                return -1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 66) {
            if (iM45951xd714511d == 0) {
                return m45957XoBRS() ? -1 : 1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i == 130) {
            if (iM45951xd714511d == 1) {
                return 1;
            }
            return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
        return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public void mo13944GPDjtfZsNJMl(RecyclerView recyclerView, int i, int i2) {
        super.mo13944GPDjtfZsNJMl(recyclerView, i, i2);
        m45964tfZsNJMl();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo24429EcrQTnpuWeUzy() {
        return m14442Cixm();
    }

    /* JADX INFO: renamed from: ၕªᎉº㹺EὈcιr㕴î㾲Qᕮø㳜Tᵓn㻆Ì㜴p㽵uᕯWⵎõ㓦eႭU㴘È㲏É㵗ÚᘇzኌûᚮyဓÅᆎÃሴÄ㩢ï, reason: contains not printable characters */
    public void m45918EcrQTnpuWeUzy(com.google.android.material.carousel.zyhKqkFVOX zyhkqkfvox) {
        this.f49193AaYbLdHgwGPDjtfZ = zyhkqkfvox;
        m45966ixm();
    }

    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public final int m45919Cixm(int i, com.google.android.material.carousel.ixm ixmVar) {
        return m45957XoBRS() ? (int) (((m45937QTnpuWeUzyhK() - ixmVar.m46008lCixm().f49233zyhKqkFVOX) - (i * ixmVar.m46016qkFVOXoBRSAaY())) - (ixmVar.m46016qkFVOXoBRSAaY() / 2.0f)) : (int) (((i * ixmVar.m46016qkFVOXoBRSAaY()) - ixmVar.m46004EcrQTnpuWeUzy().f49233zyhKqkFVOX) + (ixmVar.m46016qkFVOXoBRSAaY() / 2.0f));
    }

    /* JADX INFO: renamed from: ჱy㨽Å㣞Ã㙐Ä㵡ï㚥Ýᶧhᨪô㭽KᐂÏ㒩ÂᇶqⴷÍ㬊k㲯F㖼VᙼçᡙOᑸÕᘒØㄤXⳚÞ㘙ö㽌Ò㲪ä㵶oⱻBᦷíᗁüᴴÎቨÔ, reason: contains not printable characters */
    public final void m45920yhKqkFVOXoB() {
        if (!this.f49194xm || m14473VOXoBRSAaYb() < 1) {
            return;
        }
        int i = 0;
        while (i < m14473VOXoBRSAaYb() - 1) {
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(m14405xb13f1487(i));
            int i2 = i + 1;
            int iM14484jtfZsNJMl2 = m14484jtfZsNJMl(m14405xb13f1487(i2));
            if (iM14484jtfZsNJMl > iM14484jtfZsNJMl2) {
                m45960oBR();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i + "] had adapter position [" + iM14484jtfZsNJMl + "] and child at index [" + i2 + "] had adapter position [" + iM14484jtfZsNJMl2 + "].");
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public final int m45921x2c73e2ee() {
        return this.f49192LdHgwGPDjtfZsNJM.mo23068puWeUzyhK();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public void mo13949sNJMl(RecyclerView recyclerView) {
        super.mo13949sNJMl(recyclerView);
        m45964tfZsNJMl();
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public final com.google.android.material.carousel.ixm m45922xm(com.google.android.material.carousel.RSAaYb rSAaYb) {
        return m45957XoBRS() ? rSAaYb.m45998puWeUzyhK() : rSAaYb.m45995DjtfZs();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g */
    public boolean mo14395RSAaYbLdHg(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iM45961YbLdHgwGPDjtfZsN;
        if (this.f49196hKqkFVOX == null || (iM45961YbLdHgwGPDjtfZsN = m45961YbLdHgwGPDjtfZsN(m14484jtfZsNJMl(view), m45947GPDjtfZsNJ(m14484jtfZsNJMl(view)))) == 0) {
            return false;
        }
        m45935TnpuWeUzyh(recyclerView, m45961YbLdHgwGPDjtfZsN(m14484jtfZsNJMl(view), this.f49196hKqkFVOX.m45996fZsNJMl(this.f49189DjtfZsNJMl + m45907TnpuWeUzyh(iM45961YbLdHgwGPDjtfZsN, this.f49189DjtfZsNJMl, this.f49190ixm, this.f49186lCixm), this.f49190ixm, this.f49186lCixm)));
        return true;
    }

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public final void m45923QTnpuWeUzyhKqkF(RecyclerView.Recycler recycler) {
        View viewM14529RSAaYbLdHgwGP = recycler.m14529RSAaYbLdHgwGP(0);
        mo14433hKqkFVO(viewM14529RSAaYbLdHgwGP, 0, 0);
        com.google.android.material.carousel.ixm ixmVarMo17889qkFVOXoBRSAaY = this.f49193AaYbLdHgwGPDjtfZ.mo17889qkFVOXoBRSAaY(this, viewM14529RSAaYbLdHgwGP);
        if (m45957XoBRS()) {
            ixmVarMo17889qkFVOXoBRSAaY = com.google.android.material.carousel.ixm.m46002EcrQTnpuWeU(ixmVarMo17889qkFVOXoBRSAaY, m45937QTnpuWeUzyhK());
        }
        this.f49196hKqkFVOX = com.google.android.material.carousel.RSAaYb.m45990jtfZsNJMlC(this, ixmVarMo17889qkFVOXoBRSAaY, m45928ZsNJMl(), m45959Cixm(), m45952m(), this.f49193AaYbLdHgwGPDjtfZ.m46034oBRSAaY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
    public void mo13951lCixm(RecyclerView.State state) {
        super.mo13951lCixm(state);
        if (m14473VOXoBRSAaYb() == 0) {
            this.f49183VOXoBRSAa = 0;
        } else {
            this.f49183VOXoBRSAa = m14484jtfZsNJMl(m14405xb13f1487(0));
        }
        m45920yhKqkFVOXoB();
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public final void m45924YbLdHgwGPDjtfZ(RecyclerView.Recycler recycler, int i, int i2) {
        if (i < 0 || i >= m14468jtfZsNJMlC()) {
            return;
        }
        EcrQTnpuWeUzy ecrQTnpuWeUzyM45943ixm = m45943ixm(recycler, m45932tfZsNJM(i), i);
        m45931xe272e21e(ecrQTnpuWeUzyM45943ixm.f49200zyhKqkFVOX, i2, ecrQTnpuWeUzyM45943ixm);
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public final int m45925VOXoBRSAa() {
        return this.f49192LdHgwGPDjtfZsNJM.mo23069jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç, reason: contains not printable characters */
    public final boolean m45926hKqkFV(float f, RSAaYb rSAaYb) {
        float fM45941gwGPDjtfZsNJM = m45941gwGPDjtfZsNJM(f, m45962NJMlCixm(f, rSAaYb) / 2.0f);
        if (m45957XoBRS()) {
            return fM45941gwGPDjtfZsNJM < 0.0f;
        }
        return fM45941gwGPDjtfZsNJM > ((float) m45937QTnpuWeUzyhK());
    }

    /* JADX INFO: renamed from: ᐉÿ㼑C㲅µᾞñᬰåᇵiΩxᒾm㹵Ëⲗëᡚ㣷ႨႯ, reason: contains not printable characters */
    public final void m45927Cixm(View view, float f, RSAaYb rSAaYb) {
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public final int m45928ZsNJMl() {
        int i;
        int i2;
        if (m14473VOXoBRSAaYb() <= 0) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) m14405xb13f1487(0).getLayoutParams();
        if (this.f49192LdHgwGPDjtfZsNJM.f21183zyhKqkFVOX == 0) {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i + i2;
    }

    /* JADX INFO: renamed from: ᓤêႥã㬜æᘸYኳÐ㻯bᇷÓ㽜LᡵdⳁHㇶìᏉg㟘w㯀áⰨGㄐP㭺Dㅇj㘆Ç㢠tᬙâ, reason: contains not printable characters */
    public final void m45929YbLdHgwGPDjt(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.Carousel);
            m45958xfc7664fc(typedArrayObtainStyledAttributes.getInt(AbstractC1294ue.Carousel_carousel_alignment, 0));
            m45940YbLdHgwGPDjtfZsNJM(typedArrayObtainStyledAttributes.getInt(R.styleable.RecyclerView_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public int m45930oBRSAaYb(int i) {
        return (int) (this.f49189DjtfZsNJMl - m45919Cixm(i, m45947GPDjtfZsNJ(i)));
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public final void m45931xe272e21e(View view, int i, EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        float fM46016qkFVOXoBRSAaY = this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() / 2.0f;
        m14455YbLdHgwGPDjtfZsN(view, i);
        mo14433hKqkFVO(view, 0, 0);
        float f = ecrQTnpuWeUzy.f49199ixm;
        this.f49192LdHgwGPDjtfZsNJM.mo23067lCixm(view, (int) (f - fM46016qkFVOXoBRSAaY), (int) (f + fM46016qkFVOXoBRSAaY));
        m45927Cixm(view, ecrQTnpuWeUzy.f49197EcrQTnpuWeUzy, ecrQTnpuWeUzy.f49198RSAaYb);
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public final float m45932tfZsNJM(int i) {
        return m45944RSAaYbLdHgwGP(m45949puWeUzyhKqkFV() - this.f49189DjtfZsNJMl, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() * i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public void mo14083kFVOXoB(AccessibilityEvent accessibilityEvent) {
        super.mo14083kFVOXoB(accessibilityEvent);
        if (m14473VOXoBRSAaYb() > 0) {
            accessibilityEvent.setFromIndex(m14484jtfZsNJMl(m14405xb13f1487(0)));
            accessibilityEvent.setToIndex(m14484jtfZsNJMl(m14405xb13f1487(m14473VOXoBRSAaYb() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo13955VOXoBRSAa(RecyclerView.State state) {
        return this.f49189DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N, reason: contains not printable characters */
    public final void m45933x1ca0eae6(com.google.android.material.carousel.RSAaYb rSAaYb) {
        int i = this.f49186lCixm;
        int i2 = this.f49190ixm;
        if (i <= i2) {
            this.f49191EcrQTnpuWeUz = m45922xm(rSAaYb);
        } else {
            this.f49191EcrQTnpuWeUz = rSAaYb.m45996fZsNJMl(this.f49189DjtfZsNJMl, i2, i);
        }
        this.f49188sNJMlCixm.m45967DjtfZs(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK());
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public final float m45934x28790d1(float f, RSAaYb rSAaYb) {
        com.google.android.material.carousel.ixm.C0117ixm c0117ixm = rSAaYb.f49202zyhKqkFVOX;
        float f2 = c0117ixm.f49229EcrQTnpuWeUzy;
        com.google.android.material.carousel.ixm.C0117ixm c0117ixm2 = rSAaYb.f49201EcrQTnpuWeUzy;
        float fM25377EcrQTnpuWeUzy = AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(f2, c0117ixm2.f49229EcrQTnpuWeUzy, c0117ixm.f49233zyhKqkFVOX, c0117ixm2.f49233zyhKqkFVOX, f);
        if (rSAaYb.f49201EcrQTnpuWeUzy != this.f49191EcrQTnpuWeUz.m46006RSAaYb() && rSAaYb.f49202zyhKqkFVOX != this.f49191EcrQTnpuWeUz.m46013YbLdHgwGPDjtfZsN()) {
            return fM25377EcrQTnpuWeUzy;
        }
        com.google.android.material.carousel.ixm.C0117ixm c0117ixm3 = rSAaYb.f49201EcrQTnpuWeUzy;
        return fM25377EcrQTnpuWeUzy + ((f - c0117ixm3.f49233zyhKqkFVOX) * (1.0f - c0117ixm3.f49231ixm));
    }

    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô, reason: contains not printable characters */
    public final void m45935TnpuWeUzyh(RecyclerView recyclerView, int i) {
        if (mo24432qkFVOXoBRSAaY()) {
            recyclerView.scrollBy(i, 0);
        } else {
            recyclerView.scrollBy(0, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public int mo13958RSAaY(RecyclerView.State state) {
        return this.f49186lCixm - this.f49190ixm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public RecyclerView.LayoutParams mo13959XoBRSAaYbLdHgw() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
    public void mo14424tfZsNJ(RecyclerView recyclerView) {
        super.mo14424tfZsNJ(recyclerView);
        this.f49193AaYbLdHgwGPDjtfZ.m46033jtfZsNJMlC(recyclerView.getContext());
        m45966ixm();
        recyclerView.addOnLayoutChangeListener(this.f49195jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᥬäⱚo㒅B㢒íዎüⰔÎᗑÔゟý㭼R㶍SဿA㑺Ñ㭞aᦀê, reason: contains not printable characters */
    public final void m45936oBRSAa(RecyclerView.Recycler recycler) {
        while (m14473VOXoBRSAaYb() > 0) {
            View viewM14405xb13f1487 = m14405xb13f1487(0);
            float fM45950ixm = m45950ixm(viewM14405xb13f1487);
            if (!m45938zyhKqkFV(fM45950ixm, m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45950ixm, true))) {
                break;
            } else {
                m14396GPDjtfZsNJ(viewM14405xb13f1487, recycler);
            }
        }
        while (m14473VOXoBRSAaYb() - 1 >= 0) {
            View viewM14405xb13f1488 = m14405xb13f1487(m14473VOXoBRSAaYb() - 1);
            float fM45950ixm2 = m45950ixm(viewM14405xb13f1488);
            if (!m45926hKqkFV(fM45950ixm2, m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45950ixm2, true))) {
                return;
            } else {
                m14396GPDjtfZsNJ(viewM14405xb13f1488, recycler);
            }
        }
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public final int m45937QTnpuWeUzyhK() {
        return mo24432qkFVOXoBRSAaY() ? mo24430zyhKqkFVOX() : mo24429EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public final boolean m45938zyhKqkFV(float f, RSAaYb rSAaYb) {
        float fM45944RSAaYbLdHgwGP = m45944RSAaYbLdHgwGP(f, m45962NJMlCixm(f, rSAaYb) / 2.0f);
        if (m45957XoBRS()) {
            return fM45944RSAaYbLdHgwGP > ((float) m45937QTnpuWeUzyhK());
        }
        return fM45944RSAaYbLdHgwGP < 0.0f;
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public final int m45939Cixm(RecyclerView.State state, com.google.android.material.carousel.RSAaYb rSAaYb) {
        boolean zM45957XoBRS = m45957XoBRS();
        com.google.android.material.carousel.ixm ixmVarM45995DjtfZs = zM45957XoBRS ? rSAaYb.m45995DjtfZs() : rSAaYb.m45998puWeUzyhK();
        com.google.android.material.carousel.ixm.C0117ixm c0117ixmM46004EcrQTnpuWeUzy = zM45957XoBRS ? ixmVarM45995DjtfZs.m46004EcrQTnpuWeUzy() : ixmVarM45995DjtfZs.m46008lCixm();
        int iM14575EcrQTnpuWeUzy = (int) (((((state.m14575EcrQTnpuWeUzy() - 1) * ixmVarM45995DjtfZs.m46016qkFVOXoBRSAaY()) * (zM45957XoBRS ? -1.0f : 1.0f)) - (c0117ixmM46004EcrQTnpuWeUzy.f49233zyhKqkFVOX - m45949puWeUzyhKqkFV())) + (((zM45957XoBRS ? -1 : 1) * c0117ixmM46004EcrQTnpuWeUzy.f49230RSAaYb) / 2.0f));
        return zM45957XoBRS ? Math.min(0, iM14575EcrQTnpuWeUzy) : Math.max(0, iM14575EcrQTnpuWeUzy);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo14433hKqkFVO(View view, int i, int i2) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public int mo14090sNJMlCixm(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0 || this.f49196hKqkFVOX == null || m14468jtfZsNJMlC() <= 1) {
            return 0;
        }
        return (int) (m14457sNJMlC() * (this.f49196hKqkFVOX.m46001qkFVOXoBRSAaY().m46016qkFVOXoBRSAaY() / mo13988hKqkFVOX(state)));
    }

    /* JADX INFO: renamed from: ỔYᣭÐ㘍b㝾ÓḞLẸdអHጿì㥂gᅲw㴵á㳫G㝕PᱷD㩏jሖÇᕓtሹâᢇÛ㣈fឍÁᔝà㜄Zᎄè㻦ÙⶻsỶN㵈J㬋À㫪ð㛓M, reason: contains not printable characters */
    public void m45940YbLdHgwGPDjtfZsNJM(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo14093qkFVOXoB(null);
        TnpuWeUzy tnpuWeUzy = this.f49192LdHgwGPDjtfZsNJM;
        if (tnpuWeUzy == null || i != tnpuWeUzy.f21183zyhKqkFVOX) {
            this.f49192LdHgwGPDjtfZsNJM = TnpuWeUzy.m23062EcrQTnpuWeUzy(this, i);
            m45966ixm();
        }
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public final float m45941gwGPDjtfZsNJM(float f, float f2) {
        return m45957XoBRS() ? f + f2 : f - f2;
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public final View m45942HgwGPDjtfZsNJM() {
        return m14405xb13f1487(m45957XoBRS() ? m14473VOXoBRSAaYb() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public PointF mo14095ixm(int i) {
        if (this.f49196hKqkFVOX == null) {
            return null;
        }
        int iM45965x6fab2f24 = m45965x6fab2f24(i, m45947GPDjtfZsNJ(i));
        return mo24432qkFVOXoBRSAaY() ? new PointF(iM45965x6fab2f24, 0.0f) : new PointF(0.0f, iM45965x6fab2f24);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public int mo14096EcrQTnpuWeUz(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() == 0 || this.f49196hKqkFVOX == null || m14468jtfZsNJMlC() <= 1) {
            return 0;
        }
        return (int) (m14442Cixm() * (this.f49196hKqkFVOX.m46001qkFVOXoBRSAaY().m46016qkFVOXoBRSAaY() / mo13958RSAaY(state)));
    }

    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰, reason: contains not printable characters */
    public final EcrQTnpuWeUzy m45943ixm(RecyclerView.Recycler recycler, float f, int i) {
        View viewM14529RSAaYbLdHgwGP = recycler.m14529RSAaYbLdHgwGP(i);
        mo14433hKqkFVO(viewM14529RSAaYbLdHgwGP, 0, 0);
        float fM45944RSAaYbLdHgwGP = m45944RSAaYbLdHgwGP(f, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() / 2.0f);
        RSAaYb rSAaYbM45915fZsNJMl = m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45944RSAaYbLdHgwGP, false);
        return new EcrQTnpuWeUzy(viewM14529RSAaYbLdHgwGP, fM45944RSAaYbLdHgwGP, m45934x28790d1(fM45944RSAaYbLdHgwGP, rSAaYbM45915fZsNJMl), rSAaYbM45915fZsNJMl);
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public final float m45944RSAaYbLdHgwGP(float f, float f2) {
        return m45957XoBRS() ? f - f2 : f + f2;
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public final void m45945puWeUzyhKqkFVO(RecyclerView.Recycler recycler, int i) {
        float fM45932tfZsNJM = m45932tfZsNJM(i);
        while (i >= 0) {
            float fM45944RSAaYbLdHgwGP = m45944RSAaYbLdHgwGP(fM45932tfZsNJM, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() / 2.0f);
            RSAaYb rSAaYbM45915fZsNJMl = m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45944RSAaYbLdHgwGP, false);
            float fM45934x28790d1 = m45934x28790d1(fM45944RSAaYbLdHgwGP, rSAaYbM45915fZsNJMl);
            if (m45938zyhKqkFV(fM45934x28790d1, rSAaYbM45915fZsNJMl)) {
                return;
            }
            fM45932tfZsNJM = m45941gwGPDjtfZsNJM(fM45932tfZsNJM, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY());
            if (!m45926hKqkFV(fM45934x28790d1, rSAaYbM45915fZsNJMl)) {
                View viewM14529RSAaYbLdHgwGP = recycler.m14529RSAaYbLdHgwGP(i);
                m45931xe272e21e(viewM14529RSAaYbLdHgwGP, 0, new EcrQTnpuWeUzy(viewM14529RSAaYbLdHgwGP, fM45944RSAaYbLdHgwGP, fM45934x28790d1, rSAaYbM45915fZsNJMl));
            }
            i--;
        }
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public final int m45946oBRS(com.google.android.material.carousel.RSAaYb rSAaYb) {
        boolean zM45957XoBRS = m45957XoBRS();
        com.google.android.material.carousel.ixm ixmVarM45998puWeUzyhK = zM45957XoBRS ? rSAaYb.m45998puWeUzyhK() : rSAaYb.m45995DjtfZs();
        return (int) (m45949puWeUzyhKqkFV() - m45941gwGPDjtfZsNJM((zM45957XoBRS ? ixmVarM45998puWeUzyhK.m46008lCixm() : ixmVarM45998puWeUzyhK.m46004EcrQTnpuWeUzy()).f49233zyhKqkFVOX, ixmVarM45998puWeUzyhK.m46016qkFVOXoBRSAaY() / 2.0f));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo24430zyhKqkFVOX() {
        return m14457sNJMlC();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public View mo13970EcrQTnpuWeUzy(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM45917Cixm;
        if (m14473VOXoBRSAaYb() == 0 || (iM45917Cixm = m45917Cixm(i)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iM45917Cixm == -1) {
            if (m14484jtfZsNJMl(view) == 0) {
                return null;
            }
            m45924YbLdHgwGPDjtfZ(recycler, m14484jtfZsNJMl(m14405xb13f1487(0)) - 1, 0);
            return m45942HgwGPDjtfZsNJM();
        }
        if (m14484jtfZsNJMl(view) == m14468jtfZsNJMlC() - 1) {
            return null;
        }
        m45924YbLdHgwGPDjtfZ(recycler, m14484jtfZsNJMl(m14405xb13f1487(m14473VOXoBRSAaYb() - 1)) + 1, -1);
        return m45955RSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public final com.google.android.material.carousel.ixm m45947GPDjtfZsNJ(int i) {
        com.google.android.material.carousel.ixm ixmVar;
        Map map = this.f49184RSAaY;
        return (map == null || (ixmVar = (com.google.android.material.carousel.ixm) map.get(Integer.valueOf(MathUtils.m4519EcrQTnpuWeUzy(i, 0, Math.max(0, m14468jtfZsNJMlC() + (-1)))))) == null) ? this.f49196hKqkFVOX.m46001qkFVOXoBRSAaY() : ixmVar;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public final int m45948XoB() {
        return this.f49192LdHgwGPDjtfZsNJM.mo23065RSAaYb();
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public final int m45949puWeUzyhKqkFV() {
        return this.f49192LdHgwGPDjtfZsNJM.mo23070qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public final float m45950ixm(View view) {
        Rect rect = new Rect();
        super.mo14463ixm(view, rect);
        return mo24432qkFVOXoBRSAaY() ? rect.centerX() : rect.centerY();
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public int m45951xd714511d() {
        return this.f49192LdHgwGPDjtfZsNJM.f21183zyhKqkFVOX;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public void mo14463ixm(View view, Rect rect) {
        super.mo14463ixm(view, rect);
        float fCenterY = rect.centerY();
        if (mo24432qkFVOXoBRSAaY()) {
            fCenterY = rect.centerX();
        }
        float fM45962NJMlCixm = m45962NJMlCixm(fCenterY, m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fCenterY, true));
        float fWidth = mo24432qkFVOXoBRSAaY() ? (rect.width() - fM45962NJMlCixm) / 2.0f : 0.0f;
        float fHeight = mo24432qkFVOXoBRSAaY() ? 0.0f : (rect.height() - fM45962NJMlCixm) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public final int m45952m() {
        if (m14439YbLdHgwGPDjtfZsN()) {
            return 0;
        }
        return m45951xd714511d() == 1 ? m14425kFVOXoBRSAaY() : m14400EcrQTnpuW();
    }

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    public final float m45953wGPDjtf(View view, float f, float f2, Rect rect) {
        float fM45944RSAaYbLdHgwGP = m45944RSAaYbLdHgwGP(f, f2);
        RSAaYb rSAaYbM45915fZsNJMl = m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45944RSAaYbLdHgwGP, false);
        float fM45934x28790d1 = m45934x28790d1(fM45944RSAaYbLdHgwGP, rSAaYbM45915fZsNJMl);
        super.mo14463ixm(view, rect);
        m45927Cixm(view, fM45944RSAaYbLdHgwGP, rSAaYbM45915fZsNJMl);
        this.f49192LdHgwGPDjtfZsNJM.mo23066fZsNJMl(view, rect, f2, fM45934x28790d1);
        return fM45934x28790d1;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public final void m45954npuWeUzy(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m45936oBRSAa(recycler);
        if (m14473VOXoBRSAaYb() == 0) {
            m45945puWeUzyhKqkFVO(recycler, this.f49183VOXoBRSAa - 1);
            m45963XoB(recycler, state, this.f49183VOXoBRSAa);
        } else {
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(m14405xb13f1487(0));
            int iM14484jtfZsNJMl2 = m14484jtfZsNJMl(m14405xb13f1487(m14473VOXoBRSAaYb() - 1));
            m45945puWeUzyhKqkFVO(recycler, iM14484jtfZsNJMl - 1);
            m45963XoB(recycler, state, iM14484jtfZsNJMl2 + 1);
        }
        m45920yhKqkFVOXoB();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public int mo13971AaYbLdHgwGPDjtfZ(RecyclerView.State state) {
        return this.f49189DjtfZsNJMl;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public void mo13972sNJMlCixm(RecyclerView recyclerView, int i, int i2) {
        super.mo13972sNJMlCixm(recyclerView, i, i2);
        m45964tfZsNJMl();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo24432qkFVOXoBRSAaY() {
        return this.f49192LdHgwGPDjtfZsNJM.f21183zyhKqkFVOX == 0;
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public final View m45955RSAaYbLdHgw() {
        return m14405xb13f1487(m45957XoBRS() ? 0 : m14473VOXoBRSAaYb() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public boolean mo14115OXoBRSAaYbL() {
        return !mo24432qkFVOXoBRSAaY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷 */
    public int mo13976Cixm(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo14118zyhKqkFVOX()) {
            return m45912x1804d471(i, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public boolean mo14116Cixm() {
        return true;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public final int m45956() {
        return this.f49192LdHgwGPDjtfZsNJM.mo23071oBRSAaY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public boolean mo14118zyhKqkFVOX() {
        return mo24432qkFVOXoBRSAaY();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public int mo24433oBRSAaY() {
        return this.f49187ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S, reason: contains not printable characters */
    public boolean m45957XoBRS() {
        return mo24432qkFVOXoBRSAaY() && m14427SAaYbLdH() == 1;
    }

    /* JADX INFO: renamed from: 㲡í㹱üᝫÎ㨒ÔᴏýᝈR㣎SⰛA㬭Ñᕈaၮêᡋã㗈æሼY㺭ÐუbḉÓၺLጡdፇHᤃìបgဟw㷩áᰇGᨿP㫬DᲛjᐃÇᬒt㺼âᐸÛ㶪f, reason: contains not printable characters */
    public void m45958xfc7664fc(int i) {
        this.f49187ZsNJMlCixm = i;
        m45966ixm();
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public final int m45959Cixm() {
        if (m14439YbLdHgwGPDjtfZsN()) {
            return 0;
        }
        return m45951xd714511d() == 1 ? m14397hKqkFVOXoB() : m14469JMlC();
    }

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
    public final int m45961YbLdHgwGPDjtfZsN(int i, com.google.android.material.carousel.ixm ixmVar) {
        int i2 = Integer.MAX_VALUE;
        for (com.google.android.material.carousel.ixm.C0117ixm c0117ixm : ixmVar.m46015jtfZsNJMlC()) {
            float fM46016qkFVOXoBRSAaY = (i * ixmVar.m46016qkFVOXoBRSAaY()) + (ixmVar.m46016qkFVOXoBRSAaY() / 2.0f);
            int iM45937QTnpuWeUzyhK = (m45957XoBRS() ? (int) ((m45937QTnpuWeUzyhK() - c0117ixm.f49233zyhKqkFVOX) - fM46016qkFVOXoBRSAaY) : (int) (fM46016qkFVOXoBRSAaY - c0117ixm.f49233zyhKqkFVOX)) - this.f49189DjtfZsNJMl;
            if (Math.abs(i2) > Math.abs(iM45937QTnpuWeUzyhK)) {
                i2 = iM45937QTnpuWeUzyhK;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public final float m45962NJMlCixm(float f, RSAaYb rSAaYb) {
        com.google.android.material.carousel.ixm.C0117ixm c0117ixm = rSAaYb.f49202zyhKqkFVOX;
        float f2 = c0117ixm.f49230RSAaYb;
        com.google.android.material.carousel.ixm.C0117ixm c0117ixm2 = rSAaYb.f49201EcrQTnpuWeUzy;
        return AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(f2, c0117ixm2.f49230RSAaYb, c0117ixm.f49229EcrQTnpuWeUzy, c0117ixm2.f49229EcrQTnpuWeUzy, f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public void mo14123fZsNJMl(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.mo14123fZsNJMl(recyclerView, recycler);
        recyclerView.removeOnLayoutChangeListener(this.f49195jtfZsNJMlC);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ */
    public void mo14124hKqkFVOX(RecyclerView recyclerView, RecyclerView.State state, int i) {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(recyclerView.getContext());
        zyhkqkfvox.m14559EcrQTnpuWeU(i);
        m14477ZsNJMlCi(zyhkqkfvox);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S */
    public void mo14125qkFVOXoBRS(int i) {
        this.f49182lCixm = i;
        if (this.f49196hKqkFVOX == null) {
            return;
        }
        this.f49189DjtfZsNJMl = m45919Cixm(i, m45947GPDjtfZsNJ(i));
        this.f49183VOXoBRSAa = MathUtils.m4519EcrQTnpuWeUzy(i, 0, Math.max(0, m14468jtfZsNJMlC() - 1));
        m45933x1ca0eae6(this.f49196hKqkFVOX);
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g */
    public void mo13982OXoBRSAaYbLdHg(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.m14575EcrQTnpuWeUzy() <= 0 || m45937QTnpuWeUzyhK() <= 0.0f) {
            m14409xa7fb02d5(recycler);
            this.f49183VOXoBRSAa = 0;
            return;
        }
        boolean zM45957XoBRS = m45957XoBRS();
        com.google.android.material.carousel.RSAaYb rSAaYb = this.f49196hKqkFVOX;
        boolean z = rSAaYb == null;
        if (z || rSAaYb.m46001qkFVOXoBRSAaY().m46012zyhKqkFVOX() != m45937QTnpuWeUzyhK()) {
            m45923QTnpuWeUzyhKqkF(recycler);
        }
        int iM45946oBRS = m45946oBRS(this.f49196hKqkFVOX);
        int iM45939Cixm = m45939Cixm(state, this.f49196hKqkFVOX);
        this.f49190ixm = zM45957XoBRS ? iM45939Cixm : iM45946oBRS;
        if (zM45957XoBRS) {
            iM45939Cixm = iM45946oBRS;
        }
        this.f49186lCixm = iM45939Cixm;
        if (z) {
            this.f49189DjtfZsNJMl = iM45946oBRS;
            this.f49184RSAaY = this.f49196hKqkFVOX.m45997lCixm(m14468jtfZsNJMlC(), this.f49190ixm, this.f49186lCixm, m45957XoBRS());
            int i = this.f49182lCixm;
            if (i != -1) {
                this.f49189DjtfZsNJMl = m45919Cixm(i, m45947GPDjtfZsNJ(i));
            }
        }
        int i2 = this.f49189DjtfZsNJMl;
        this.f49189DjtfZsNJMl = i2 + m45907TnpuWeUzyh(0, i2, this.f49190ixm, this.f49186lCixm);
        this.f49183VOXoBRSAa = MathUtils.m4519EcrQTnpuWeUzy(this.f49183VOXoBRSAa, 0, state.m14575EcrQTnpuWeUzy());
        m45933x1ca0eae6(this.f49196hKqkFVOX);
        m14458LdHgwGPDjtfZsNJM(recycler);
        m45954npuWeUzy(recycler, state);
        this.f49185zyhKqkFVO = m14468jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final void m45963XoB(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        float fM45932tfZsNJM = m45932tfZsNJM(i);
        while (i < state.m14575EcrQTnpuWeUzy()) {
            float fM45944RSAaYbLdHgwGP = m45944RSAaYbLdHgwGP(fM45932tfZsNJM, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY() / 2.0f);
            RSAaYb rSAaYbM45915fZsNJMl = m45915fZsNJMl(this.f49191EcrQTnpuWeUz.m46011puWeUzyhK(), fM45944RSAaYbLdHgwGP, false);
            float fM45934x28790d1 = m45934x28790d1(fM45944RSAaYbLdHgwGP, rSAaYbM45915fZsNJMl);
            if (m45926hKqkFV(fM45934x28790d1, rSAaYbM45915fZsNJMl)) {
                return;
            }
            fM45932tfZsNJM = m45944RSAaYbLdHgwGP(fM45932tfZsNJM, this.f49191EcrQTnpuWeUz.m46016qkFVOXoBRSAaY());
            if (!m45938zyhKqkFV(fM45934x28790d1, rSAaYbM45915fZsNJMl)) {
                View viewM14529RSAaYbLdHgwGP = recycler.m14529RSAaYbLdHgwGP(i);
                m45931xe272e21e(viewM14529RSAaYbLdHgwGP, -1, new EcrQTnpuWeUzy(viewM14529RSAaYbLdHgwGP, fM45944RSAaYbLdHgwGP, fM45934x28790d1, rSAaYbM45915fZsNJMl));
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㼞Ç㡟t㹈â㥤ÛァfᅛÁ㵉àᒝZᵩè㺫Ùᢸs㗏NᗩJ㺪ÀᄈðᩁMᎴéⱞúጸl㛟þṈù㖨òハÿ, reason: contains not printable characters */
    public final void m45964tfZsNJMl() {
        int iM14468jtfZsNJMlC = m14468jtfZsNJMlC();
        int i = this.f49185zyhKqkFVO;
        if (iM14468jtfZsNJMlC == i || this.f49196hKqkFVOX == null) {
            return;
        }
        if (this.f49193AaYbLdHgwGPDjtfZ.mo17888puWeUzyhK(this, i)) {
            m45966ixm();
        }
        this.f49185zyhKqkFVO = iM14468jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public int m45965x6fab2f24(int i, com.google.android.material.carousel.ixm ixmVar) {
        return m45919Cixm(i, ixmVar) - this.f49189DjtfZsNJMl;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù */
    public int mo13987gwGPDjtfZ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo14115OXoBRSAaYbL()) {
            return m45912x1804d471(i, recycler, state);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㾓ñ㗕åᦸiቫx㖪m㗽Ëᅽëⳇၜᰙ㭥ᡠ㤥ᬘㄻ㗠ዣᲯいᑹ㞃Ẉ㯆ⴁ, reason: contains not printable characters */
    public final void m45966ixm() {
        this.f49196hKqkFVOX = null;
        m14486ZsNJMlCi();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public int mo13988hKqkFVOX(RecyclerView.State state) {
        return this.f49186lCixm - this.f49190ixm;
    }

    public CarouselLayoutManager(com.google.android.material.carousel.zyhKqkFVOX zyhkqkfvox) {
        this(zyhkqkfvox, 0);
    }

    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR, reason: contains not printable characters */
    public final void m45960oBR() {
        if (this.f49194xm && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i = 0; i < m14473VOXoBRSAaYb(); i++) {
                View viewM14405xb13f1487 = m14405xb13f1487(i);
                Log.d("CarouselLayoutManager", "item position " + m14484jtfZsNJMl(viewM14405xb13f1487) + ", center:" + m45950ixm(viewM14405xb13f1487) + pMSxj.qdFetsZaqrpQ + i);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    public CarouselLayoutManager(com.google.android.material.carousel.zyhKqkFVOX zyhkqkfvox, int i) {
        this.f49194xm = false;
        this.f49188sNJMlCixm = new ixm();
        this.f49183VOXoBRSAa = 0;
        this.f49195jtfZsNJMlC = new View.OnLayoutChangeListener() { // from class: com.dev47apps.obsdroidcam.㝊YሑÐᨹb㳕Ó㐾LⲁdနHᗿìᲦg㶙wᒤá㱨GᅆPⅇDᆷj㨎ÇၚtᤀâᶠÛ㼵fᨫÁᘃàㆣZ㕸è㮪Ù㵼sᶨNỚJ㴖À
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager.m45910zyhKqkFVO(this.f22924zyhKqkFVOX, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        this.f49182lCixm = -1;
        this.f49187ZsNJMlCixm = 0;
        m45918EcrQTnpuWeUzy(zyhkqkfvox);
        m45940YbLdHgwGPDjtfZsNJM(i);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f49194xm = false;
        this.f49188sNJMlCixm = new ixm();
        this.f49183VOXoBRSAa = 0;
        this.f49195jtfZsNJMlC = new View.OnLayoutChangeListener() { // from class: com.dev47apps.obsdroidcam.㝊YሑÐᨹb㳕Ó㐾LⲁdနHᗿìᲦg㶙wᒤá㱨GᅆPⅇDᆷj㨎ÇၚtᤀâᶠÛ㼵fᨫÁᘃàㆣZ㕸è㮪Ù㵼sᶨNỚJ㴖À
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                CarouselLayoutManager.m45910zyhKqkFVO(this.f22924zyhKqkFVOX, view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        this.f49182lCixm = -1;
        this.f49187ZsNJMlCixm = 0;
        m45918EcrQTnpuWeUzy(new K8());
        m45929YbLdHgwGPDjt(context, attributeSet);
    }
}
