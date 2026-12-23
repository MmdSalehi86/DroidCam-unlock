package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1412x5;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.F8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int f49675lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f49676xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public float f49677OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f49678zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final List f49679EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ValueAnimator f49680VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f49681RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final float f49682XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f49683zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Paint f49684eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f49685ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final RectF f49686OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f49687sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f49688Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final TimeInterpolator f49689EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int f49690YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f49691LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public double f49692VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f49693jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f49694hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public interface EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo46570zyhKqkFVOX(float f, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AnimatorListenerAdapter {
        public zyhKqkFVOX() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.materialClockStyle);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m46572zyhKqkFVOX(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m46577EcrQTnpuWeU(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m46575RSAaYb(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f49680VOXoBRSAa.isRunning()) {
            return;
        }
        m46584zyhKq(m46586qkFVOXoBRSAaY());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.f49691LdHgwGPDjtfZsNJM = x;
            this.f49693jtfZsNJMlC = y;
            this.f49683zyhKqkFVO = true;
            this.f49676xb13f1487 = false;
            z = true;
            z2 = false;
            z3 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.f49691LdHgwGPDjtfZsNJM);
            int i2 = (int) (y - this.f49693jtfZsNJMlC);
            this.f49683zyhKqkFVO = (i * i) + (i2 * i2) > this.f49675lCixm;
            z2 = this.f49676xb13f1487;
            boolean z4 = actionMasked == 1;
            if (this.f49685ZsNJMlCixm) {
                m46581ixm(x, y);
            }
            z3 = z4;
            z = false;
        } else {
            z2 = false;
            z = false;
            z3 = false;
        }
        this.f49676xb13f1487 |= m46583YbLdHgwGPDjtfZsN(x, y, z2, z, z3);
        return true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m46573EcrQTnpuWeUzy(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        this.f49679EcrQTnpuWeU.add(ecrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m46574DjtfZs() {
        this.f49680VOXoBRSAa.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.m46572zyhKqkFVOX(this.f49707zyhKqkFVOX, valueAnimator);
            }
        });
        this.f49680VOXoBRSAa.addListener(new zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m46575RSAaYb(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM46582puWeUzyhK = m46582puWeUzyhK(this.f49678zyhKq);
        float f = width;
        float f2 = iM46582puWeUzyhK;
        float fCos = (((float) Math.cos(this.f49692VOXoBRSAaYb)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.f49692VOXoBRSAaYb))) + f3;
        this.f49684eUzyhK.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f49688Cixm, this.f49684eUzyhK);
        double dSin = Math.sin(this.f49692VOXoBRSAaYb);
        double dCos = Math.cos(this.f49692VOXoBRSAaYb);
        double d = iM46582puWeUzyhK - this.f49688Cixm;
        this.f49684eUzyhK.setStrokeWidth(this.f49690YbLdHgw);
        canvas.drawLine(f, f3, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f49684eUzyhK);
        canvas.drawCircle(f, f3, this.f49682XoBRSAaYbLdHgw, this.f49684eUzyhK);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Pair m46576fZsNJMl(float f) {
        float fM46586qkFVOXoBRSAaY = m46586qkFVOXoBRSAaY();
        if (Math.abs(fM46586qkFVOXoBRSAaY - f) > 180.0f) {
            if (fM46586qkFVOXoBRSAaY > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (fM46586qkFVOXoBRSAaY < 180.0f && f > 180.0f) {
                fM46586qkFVOXoBRSAaY += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fM46586qkFVOXoBRSAaY), Float.valueOf(f));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m46577EcrQTnpuWeU(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f49677OXoBRS = f2;
        this.f49692VOXoBRSAaYb = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM46582puWeUzyhK = m46582puWeUzyhK(this.f49678zyhKq);
        float fCos = width + (((float) Math.cos(this.f49692VOXoBRSAaYb)) * fM46582puWeUzyhK);
        float fSin = height + (fM46582puWeUzyhK * ((float) Math.sin(this.f49692VOXoBRSAaYb)));
        RectF rectF = this.f49686OXoBRSAa;
        int i = this.f49688Cixm;
        rectF.set(fCos - i, fSin - i, fCos + i, fSin + i);
        Iterator it = this.f49679EcrQTnpuWeU.iterator();
        while (it.hasNext()) {
            ((EcrQTnpuWeUzy) it.next()).mo46570zyhKqkFVOX(f2, z);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m46578lCixm() {
        return this.f49688Cixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m46579RSAaYbLdHgwGP(float f, boolean z) {
        this.f49680VOXoBRSAa.cancel();
        if (!z) {
            m46577EcrQTnpuWeU(f, false);
            return;
        }
        Pair pairM46576fZsNJMl = m46576fZsNJMl(f);
        this.f49680VOXoBRSAa.setFloatValues(((Float) pairM46576fZsNJMl.first).floatValue(), ((Float) pairM46576fZsNJMl.second).floatValue());
        this.f49680VOXoBRSAa.setDuration(this.f49694hKqkFVOX);
        this.f49680VOXoBRSAa.setInterpolator(this.f49689EcrQTnpuWeUz);
        this.f49680VOXoBRSAa.start();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m46580qkFVOXoB(int i) {
        this.f49687sNJMlCixm = i;
        invalidate();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m46581ixm(float f, float f2) {
        this.f49678zyhKq = AbstractC1412x5.m21869EcrQTnpuWeUzy((float) (getWidth() / 2), (float) (getHeight() / 2), f, f2) > ((float) m46582puWeUzyhK(2)) + AbstractC1531zq.m22047ixm(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m46582puWeUzyhK(int i) {
        return i == 2 ? Math.round(this.f49687sNJMlCixm * 0.66f) : this.f49687sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m46583YbLdHgwGPDjtfZsN(float f, float f2, boolean z, boolean z2, boolean z3) {
        float fM46585jtfZsNJMlC = m46585jtfZsNJMlC(f, f2);
        boolean z4 = false;
        boolean z5 = m46586qkFVOXoBRSAaY() != fM46585jtfZsNJMlC;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.f49681RSAaY) {
            z4 = true;
        }
        m46579RSAaYbLdHgwGP(fM46585jtfZsNJMlC, z4);
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m46584zyhKq(float f) {
        m46579RSAaYbLdHgwGP(f, false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m46585jtfZsNJMlC(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float m46586qkFVOXoBRSAaY() {
        return this.f49677OXoBRS;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m46587zyhKqkFVOX(boolean z) {
        if (this.f49685ZsNJMlCixm && !z) {
            this.f49678zyhKq = 1;
        }
        this.f49685ZsNJMlCixm = z;
        invalidate();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public RectF m46588oBRSAaY() {
        return this.f49686OXoBRSAa;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f49680VOXoBRSAa = new ValueAnimator();
        this.f49679EcrQTnpuWeU = new ArrayList();
        Paint paint = new Paint();
        this.f49684eUzyhK = paint;
        this.f49686OXoBRSAa = new RectF();
        this.f49678zyhKq = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.ClockHandView, i, AbstractC1249te.Widget_MaterialComponents_TimePicker_Clock);
        this.f49694hKqkFVOX = F8.m17442jtfZsNJMlC(context, AbstractC0844ke.motionDurationLong2, 200);
        this.f49689EcrQTnpuWeUz = F8.m17443qkFVOXoBRSAaY(context, AbstractC0844ke.motionEasingEmphasizedInterpolator, AbstractC2237xd714511d.f22985EcrQTnpuWeUzy);
        this.f49687sNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.ClockHandView_materialCircleRadius, 0);
        this.f49688Cixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f49690YbLdHgw = resources.getDimensionPixelSize(AbstractC0934me.material_clock_hand_stroke_width);
        this.f49682XoBRSAaYbLdHgw = resources.getDimensionPixelSize(AbstractC0934me.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC1294ue.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m46584zyhKq(0.0f);
        this.f49675lCixm = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        m46574DjtfZs();
    }
}
