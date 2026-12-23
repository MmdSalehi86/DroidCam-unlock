package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public SpanSizeLookup f14052xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final SparseIntArray f14053OXoBRS;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f14054XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int[] f14055eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public View[] f14056OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f14057sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f14058Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final SparseIntArray f14059YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Rect f14060VOXoBRSAaYb;

    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int mo13989jtfZsNJMlC(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int mo13990oBRSAaY(int i, int i2) {
            return i % i2;
        }
    }

    public static abstract class SpanSizeLookup {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SparseIntArray f14066zyhKqkFVOX = new SparseIntArray();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SparseIntArray f14063EcrQTnpuWeUzy = new SparseIntArray();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f14065ixm = false;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14064RSAaYb = false;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m13993zyhKqkFVOX(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13994EcrQTnpuWeUzy(int i, int i2) {
            if (!this.f14064RSAaYb) {
                return m13995RSAaYb(i, i2);
            }
            int i3 = this.f14063EcrQTnpuWeUzy.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iM13995RSAaYb = m13995RSAaYb(i, i2);
            this.f14063EcrQTnpuWeUzy.put(i, iM13995RSAaYb);
            return iM13995RSAaYb;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m13995RSAaYb(int i, int i2) {
            int i3;
            int i4;
            int iM13996ixm;
            int iM13993zyhKqkFVOX;
            if (!this.f14064RSAaYb || (iM13993zyhKqkFVOX = m13993zyhKqkFVOX(this.f14063EcrQTnpuWeUzy, i)) == -1) {
                i3 = 0;
                i4 = 0;
                iM13996ixm = 0;
            } else {
                i3 = this.f14063EcrQTnpuWeUzy.get(iM13993zyhKqkFVOX);
                i4 = iM13993zyhKqkFVOX + 1;
                iM13996ixm = m13996ixm(iM13993zyhKqkFVOX, i2) + mo13989jtfZsNJMlC(iM13993zyhKqkFVOX);
                if (iM13996ixm == i2) {
                    i3++;
                    iM13996ixm = 0;
                }
            }
            int iMo13989jtfZsNJMlC = mo13989jtfZsNJMlC(i);
            while (i4 < i) {
                int iMo13989jtfZsNJMlC2 = mo13989jtfZsNJMlC(i4);
                iM13996ixm += iMo13989jtfZsNJMlC2;
                if (iM13996ixm == i2) {
                    i3++;
                    iM13996ixm = 0;
                } else if (iM13996ixm > i2) {
                    i3++;
                    iM13996ixm = iMo13989jtfZsNJMlC2;
                }
                i4++;
            }
            return iM13996ixm + iMo13989jtfZsNJMlC > i2 ? i3 + 1 : i3;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m13996ixm(int i, int i2) {
            if (!this.f14065ixm) {
                return mo13990oBRSAaY(i, i2);
            }
            int i3 = this.f14066zyhKqkFVOX.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iMo13990oBRSAaY = mo13990oBRSAaY(i, i2);
            this.f14066zyhKqkFVOX.put(i, iMo13990oBRSAaY);
            return iMo13990oBRSAaY;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m13997puWeUzyhK() {
            this.f14066zyhKqkFVOX.clear();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public abstract int mo13989jtfZsNJMlC(int i);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m13998qkFVOXoBRSAaY() {
            this.f14063EcrQTnpuWeUzy.clear();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo13990oBRSAaY(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.mo13989jtfZsNJMlC(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.f14065ixm
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.f14066zyhKqkFVOX
                int r2 = m13993zyhKqkFVOX(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.f14066zyhKqkFVOX
                int r3 = r3.get(r2)
                int r4 = r5.mo13989jtfZsNJMlC(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.mo13989jtfZsNJMlC(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.mo13990oBRSAaY(int, int):int");
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f14058Cixm = false;
        this.f14054XoBRSAaYbLdHgw = -1;
        this.f14059YbLdHgw = new SparseIntArray();
        this.f14053OXoBRS = new SparseIntArray();
        this.f14052xb13f1487 = new DefaultSpanSizeLookup();
        this.f14060VOXoBRSAaYb = new Rect();
        m13948kFVOXoBRSAa(RecyclerView.LayoutManager.m14386x30d4d93a(context, attributeSet, i, i2).f14351EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᓤêႥã㬜æᘸYኳÐ㻯bᇷÓ㽜LᡵdⳁHㇶìᏉg㟘w㯀áⰨGㄐP㭺Dㅇj㘆Ç㢠tᬙâ, reason: contains not printable characters */
    public static int[] m13943YbLdHgwGPDjt(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void mo13944GPDjtfZsNJMl(RecyclerView recyclerView, int i, int i2) {
        this.f14052xb13f1487.m13997puWeUzyhK();
        this.f14052xb13f1487.m13998qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ၕªᎉº㹺EὈcιr㕴î㾲Qᕮø㳜Tᵓn㻆Ì㜴p㽵uᕯWⵎõ㓦eႭU㴘È㲏É㵗ÚᘇzኌûᚮyဓÅᆎÃሴÄ㩢ï, reason: contains not printable characters */
    public final void m13945EcrQTnpuWeUzy() {
        this.f14059YbLdHgw.clear();
        this.f14053OXoBRS.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public boolean mo13946GPDjtfZsN() {
        return this.f14150jtfZsNJMlC == null && !this.f14058Cixm;
    }

    /* JADX INFO: renamed from: ჱy㨽Å㣞Ã㙐Ä㵡ï㚥Ýᶧhᨪô㭽KᐂÏ㒩ÂᇶqⴷÍ㬊k㲯F㖼VᙼçᡙOᑸÕᘒØㄤXⳚÞ㘙ö㽌Ò㲪ä㵶oⱻBᦷíᗁüᴴÎቨÔ, reason: contains not printable characters */
    public int m13947yhKqkFVOXoB(int i, int i2) {
        if (this.f14144DjtfZsNJMl != 1 || !m14071xm()) {
            int[] iArr = this.f14055eUzyhK;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f14055eUzyhK;
        int i3 = this.f14054XoBRSAaYbLdHgw;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* JADX INFO: renamed from: ᄩÍ㗮k㟭FᓛV㧻çὓO㫋ÕᣦØẾX㵢Þ㥪ö㖬ÒᦜäệoㅁBዮíᎲüẩÎ㳦Ô㞔ý㠲RẦS㶫AᮊÑṲaᯛêㆃã㧟æ, reason: contains not printable characters */
    public void m13948kFVOXoBRSAa(int i) {
        if (i == this.f14054XoBRSAaYbLdHgw) {
            return;
        }
        this.f14058Cixm = true;
        if (i >= 1) {
            this.f14054XoBRSAaYbLdHgw = i;
            this.f14052xb13f1487.m13997puWeUzyhK();
            m14486ZsNJMlCi();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public void mo13949sNJMl(RecyclerView recyclerView) {
        this.f14052xb13f1487.m13997puWeUzyhK();
        this.f14052xb13f1487.m13998qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᇻu㩎W㕁õ㼬e㣜UႦÈទÉュÚ㵺z㿸ûㆀy㝢ÅⴱÃ㢹Ä㻙ïᐏÝ㶖h㳈ô㖐K㫜ÏῩÂᖿqᖔÍᬪkℵFᚎV, reason: contains not printable characters */
    public final void m13950uWeUzyhKqkFV(View view, int i, boolean z) {
        int iM14387sNJMlCixm;
        int iM14387sNJMlCixm2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f14355EcrQTnpuWeUzy;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iM13947yhKqkFVOXoB = m13947yhKqkFVOXoB(layoutParams.f14062oBRSAaY, layoutParams.f14061jtfZsNJMlC);
        if (this.f14144DjtfZsNJMl == 1) {
            iM14387sNJMlCixm2 = RecyclerView.LayoutManager.m14387sNJMlCixm(iM13947yhKqkFVOXoB, i, i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            iM14387sNJMlCixm = RecyclerView.LayoutManager.m14387sNJMlCixm(this.f14141lCixm.mo14205zyhKq(), m14462MlCixm(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int iM14387sNJMlCixm3 = RecyclerView.LayoutManager.m14387sNJMlCixm(iM13947yhKqkFVOXoB, i, i2, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int iM14387sNJMlCixm4 = RecyclerView.LayoutManager.m14387sNJMlCixm(this.f14141lCixm.mo14205zyhKq(), m14443HgwGPDjtf(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            iM14387sNJMlCixm = iM14387sNJMlCixm3;
            iM14387sNJMlCixm2 = iM14387sNJMlCixm4;
        }
        m13954ZsNJMl(view, iM14387sNJMlCixm2, iM14387sNJMlCixm, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public void mo13951lCixm(RecyclerView.State state) {
        super.mo13951lCixm(state);
        this.f14058Cixm = false;
    }

    /* JADX INFO: renamed from: ᐉÿ㼑C㲅µᾞñᬰåᇵiΩxᒾm㹵Ëⲗëᡚ㣷ႨႯ, reason: contains not printable characters */
    public final int m13952Cixm(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() != 0 && state.m14575EcrQTnpuWeUzy() != 0) {
            m14079xe272e21e();
            View viewM14126XoB = m14126XoB(!m14102GPDjtfZsNJ(), true);
            View viewM14074YbLdHgwGPDjtfZ = m14074YbLdHgwGPDjtfZ(!m14102GPDjtfZsNJ(), true);
            if (viewM14126XoB != null && viewM14074YbLdHgwGPDjtfZ != null) {
                if (!m14102GPDjtfZsNJ()) {
                    return this.f14052xb13f1487.m13994EcrQTnpuWeUzy(state.m14575EcrQTnpuWeUzy() - 1, this.f14054XoBRSAaYbLdHgw) + 1;
                }
                return (int) (((this.f14141lCixm.mo14196RSAaYb(viewM14074YbLdHgwGPDjtfZ) - this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14126XoB)) / ((this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14074YbLdHgwGPDjtfZ), this.f14054XoBRSAaYbLdHgw) - this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14126XoB), this.f14054XoBRSAaYbLdHgw)) + 1)) * (this.f14052xb13f1487.m13994EcrQTnpuWeUzy(state.m14575EcrQTnpuWeUzy() - 1, this.f14054XoBRSAaYbLdHgw) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᔳgፕwᇏáᇇG㚄P㱏D㱮j㒾Ç㣱tⶍâ㩘Ûមf, reason: contains not printable characters */
    public final int m13953gwGPDjtf(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m14581oBRSAaY()) {
            return this.f14052xb13f1487.m13996ixm(i, this.f14054XoBRSAaYbLdHgw);
        }
        int i2 = this.f14053OXoBRS.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM14542jtfZsNJMlC = recycler.m14542jtfZsNJMlC(i);
        if (iM14542jtfZsNJMlC != -1) {
            return this.f14052xb13f1487.m13996ixm(iM14542jtfZsNJMlC, this.f14054XoBRSAaYbLdHgw);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* JADX INFO: renamed from: ᕯZⵎè㓦ÙႭs㴘N㲏J㵗ÀᘇðኌMᚮéဓúᆎlሴþ㩢ùᕏò, reason: contains not printable characters */
    public final void m13954ZsNJMl(View view, int i, int i2, boolean z) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z ? m14422YbLdHgwGPDjtf(view, i, i2, layoutParams) : m14478oBRSAaYbLdHgw(view, i, i2, layoutParams)) {
            view.measure(i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int mo13955VOXoBRSAa(RecyclerView.State state) {
        return this.f14057sNJMlCixm ? m13966YbLdHgwGPDjtfZsNJM(state) : super.mo13955VOXoBRSAa(state);
    }

    /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N, reason: contains not printable characters */
    public final void m13956x1ca0eae6(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        boolean z = i == 1;
        int iM13953gwGPDjtf = m13953gwGPDjtf(recycler, state, anchorInfo.f14152EcrQTnpuWeUzy);
        if (z) {
            while (iM13953gwGPDjtf > 0) {
                int i2 = anchorInfo.f14152EcrQTnpuWeUzy;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                anchorInfo.f14152EcrQTnpuWeUzy = i3;
                iM13953gwGPDjtf = m13953gwGPDjtf(recycler, state, i3);
            }
            return;
        }
        int iM14575EcrQTnpuWeUzy = state.m14575EcrQTnpuWeUzy() - 1;
        int i4 = anchorInfo.f14152EcrQTnpuWeUzy;
        while (i4 < iM14575EcrQTnpuWeUzy) {
            int i5 = i4 + 1;
            int iM13953gwGPDjtf2 = m13953gwGPDjtf(recycler, state, i5);
            if (iM13953gwGPDjtf2 <= iM13953gwGPDjtf) {
                break;
            }
            i4 = i5;
            iM13953gwGPDjtf = iM13953gwGPDjtf2;
        }
        anchorInfo.f14152EcrQTnpuWeUzy = i4;
    }

    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô, reason: contains not printable characters */
    public final void m13957TnpuWeUzyh() {
        int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
        for (int i = 0; i < iM14473VOXoBRSAaYb; i++) {
            LayoutParams layoutParams = (LayoutParams) m14405xb13f1487(i).getLayoutParams();
            int iM14496zyhKqkFVOX = layoutParams.m14496zyhKqkFVOX();
            this.f14059YbLdHgw.put(iM14496zyhKqkFVOX, layoutParams.m13991jtfZsNJMlC());
            this.f14053OXoBRS.put(iM14496zyhKqkFVOX, layoutParams.m13992oBRSAaY());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int mo13958RSAaY(RecyclerView.State state) {
        return this.f14057sNJMlCixm ? m13952Cixm(state) : super.mo13958RSAaY(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public RecyclerView.LayoutParams mo13959XoBRSAaYbLdHgw() {
        return this.f14144DjtfZsNJMl == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public void mo13960NJMlC(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f14052xb13f1487.m13997puWeUzyhK();
        this.f14052xb13f1487.m13998qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᦇÿⲷCᵫµᏮñ㸧å㭎iㆩxΉm㛑Ëყëᢄᵡ㦕ᑑ㓨ᑂᯏ㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋố㤈㧝, reason: contains not printable characters */
    public final void m13961Cixm(float f, int i) {
        m13978xfc7664fc(Math.max(Math.round(f * this.f14054XoBRSAaYbLdHgw), i));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public void mo13962zyhKqkFVO(RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iMo13989jtfZsNJMlC = this.f14054XoBRSAaYbLdHgw;
        for (int i = 0; i < this.f14054XoBRSAaYbLdHgw && layoutState.m14136ixm(state) && iMo13989jtfZsNJMlC > 0; i++) {
            int i2 = layoutState.f14163RSAaYb;
            layoutPrefetchRegistry.mo13940zyhKqkFVOX(i2, Math.max(0, layoutState.f14172qkFVOXoBRSAaY));
            iMo13989jtfZsNJMlC -= this.f14052xb13f1487.mo13989jtfZsNJMlC(i2);
            layoutState.f14163RSAaYb += layoutState.f14173oBRSAaY;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public RecyclerView.LayoutParams mo13963eUzyhK(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean mo13965DjtfZsNJMl(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: renamed from: ỔYᣭÐ㘍b㝾ÓḞLẸdអHጿì㥂gᅲw㴵á㳫G㝕PᱷD㩏jሖÇᕓtሹâᢇÛ㣈fឍÁᔝà㜄Zᎄè㻦ÙⶻsỶN㵈J㬋À㫪ð㛓M, reason: contains not printable characters */
    public final int m13966YbLdHgwGPDjtfZsNJM(RecyclerView.State state) {
        if (m14473VOXoBRSAaYb() != 0 && state.m14575EcrQTnpuWeUzy() != 0) {
            m14079xe272e21e();
            boolean zM14102GPDjtfZsNJ = m14102GPDjtfZsNJ();
            View viewM14126XoB = m14126XoB(!zM14102GPDjtfZsNJ, true);
            View viewM14074YbLdHgwGPDjtfZ = m14074YbLdHgwGPDjtfZ(!zM14102GPDjtfZsNJ, true);
            if (viewM14126XoB != null && viewM14074YbLdHgwGPDjtfZ != null) {
                int iM13994EcrQTnpuWeUzy = this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14126XoB), this.f14054XoBRSAaYbLdHgw);
                int iM13994EcrQTnpuWeUzy2 = this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14074YbLdHgwGPDjtfZ), this.f14054XoBRSAaYbLdHgw);
                int iMax = this.f14148AaYbLdHgwGPDjtfZ ? Math.max(0, ((this.f14052xb13f1487.m13994EcrQTnpuWeUzy(state.m14575EcrQTnpuWeUzy() - 1, this.f14054XoBRSAaYbLdHgw) + 1) - Math.max(iM13994EcrQTnpuWeUzy, iM13994EcrQTnpuWeUzy2)) - 1) : Math.max(0, Math.min(iM13994EcrQTnpuWeUzy, iM13994EcrQTnpuWeUzy2));
                if (zM14102GPDjtfZsNJ) {
                    return Math.round((iMax * (Math.abs(this.f14141lCixm.mo14196RSAaYb(viewM14074YbLdHgwGPDjtfZ) - this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14126XoB)) / ((this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14074YbLdHgwGPDjtfZ), this.f14054XoBRSAaYbLdHgw) - this.f14052xb13f1487.m13994EcrQTnpuWeUzy(m14484jtfZsNJMl(viewM14126XoB), this.f14054XoBRSAaYbLdHgw)) + 1))) + (this.f14141lCixm.mo14202qkFVOXoB() - this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14126XoB)));
                }
                return iMax;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public RecyclerView.LayoutParams mo13967OXoBRSAa(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: ỾäᅫoᕅB㚸í㱛ü㙏ÎᦄÔ㲟ýᙩR㳶SṊAㆰÑᴷaむêⲭã㗛æ㰾YᲆÐ㝵bἓÓἚL㽝dᣢH㭓ì㮃gᑛw㝷á㛜G㲎P㼚D㠃j㫧Ç㚛tၹâ, reason: contains not printable characters */
    public final void m13968x1804d471(RecyclerView.Recycler recycler, RecyclerView.State state, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.f14056OXoBRSAa[i2];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iM13974EcrQTnpuWeU = m13974EcrQTnpuWeU(recycler, state, m14484jtfZsNJMl(view));
            layoutParams.f14061jtfZsNJMlC = iM13974EcrQTnpuWeU;
            layoutParams.f14062oBRSAaY = i5;
            i5 += iM13974EcrQTnpuWeU;
            i2 += i4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public void mo13969RSAaYbLdHgwGPDjt(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m14446qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iM13964QTnpuWeUz = m13964QTnpuWeUz(recycler, state, layoutParams2.m14496zyhKqkFVOX());
        if (this.f14144DjtfZsNJMl == 0) {
            accessibilityNodeInfoCompat.m5372xm(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m5443zyhKqkFVOX(layoutParams2.m13992oBRSAaY(), layoutParams2.m13991jtfZsNJMlC(), iM13964QTnpuWeUz, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.m5372xm(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m5443zyhKqkFVOX(iM13964QTnpuWeUz, 1, layoutParams2.m13992oBRSAaY(), layoutParams2.m13991jtfZsNJMlC(), false, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View mo13970EcrQTnpuWeUzy(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM14473VOXoBRSAaYb;
        int i2;
        int iM14473VOXoBRSAaYb2;
        View view2;
        View view3;
        View view4;
        int i3;
        int i4;
        int i5;
        RecyclerView.Recycler recycler2 = recycler;
        RecyclerView.State state2 = state;
        View viewM14415EcrQTnpuWeU = m14415EcrQTnpuWeU(view);
        View view5 = null;
        if (viewM14415EcrQTnpuWeU == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewM14415EcrQTnpuWeU.getLayoutParams();
        int i6 = layoutParams.f14062oBRSAaY;
        int i7 = layoutParams.f14061jtfZsNJMlC + i6;
        if (super.mo13970EcrQTnpuWeUzy(view, i, recycler, state) == null) {
            return null;
        }
        if ((m14072oBRSAaYbL(i) == 1) != this.f14148AaYbLdHgwGPDjtfZ) {
            iM14473VOXoBRSAaYb2 = m14473VOXoBRSAaYb() - 1;
            iM14473VOXoBRSAaYb = -1;
            i2 = -1;
        } else {
            iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
            i2 = 1;
            iM14473VOXoBRSAaYb2 = 0;
        }
        boolean z = this.f14144DjtfZsNJMl == 1 && m14071xm();
        int iM13964QTnpuWeUz = m13964QTnpuWeUz(recycler2, state2, iM14473VOXoBRSAaYb2);
        int i8 = -1;
        int i9 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i10 = iM14473VOXoBRSAaYb2;
        View view6 = null;
        while (i10 != iM14473VOXoBRSAaYb) {
            int iM13964QTnpuWeUz2 = m13964QTnpuWeUz(recycler2, state2, i10);
            View viewM14405xb13f1487 = m14405xb13f1487(i10);
            if (viewM14405xb13f1487 == viewM14415EcrQTnpuWeU) {
                break;
            }
            if (!viewM14405xb13f1487.hasFocusable() || iM13964QTnpuWeUz2 == iM13964QTnpuWeUz) {
                LayoutParams layoutParams2 = (LayoutParams) viewM14405xb13f1487.getLayoutParams();
                int i11 = layoutParams2.f14062oBRSAaY;
                view2 = viewM14415EcrQTnpuWeU;
                int i12 = layoutParams2.f14061jtfZsNJMlC + i11;
                if (viewM14405xb13f1487.hasFocusable() && i11 == i6 && i12 == i7) {
                    return viewM14405xb13f1487;
                }
                if (!(viewM14405xb13f1487.hasFocusable() && view5 == null) && (viewM14405xb13f1487.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i12, i7) - Math.max(i11, i6);
                    if (!viewM14405xb13f1487.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i3 = iMin;
                            if (m14420puWeUzyh(viewM14405xb13f1487, false, true)) {
                                i4 = iMin2;
                                if (iMin3 > i4) {
                                    i5 = i9;
                                } else if (iMin3 == i4) {
                                    i5 = i9;
                                    if (z == (i11 > i5)) {
                                    }
                                    iMin = i3;
                                    view5 = view3;
                                    i10 += i2;
                                    recycler2 = recycler;
                                    state2 = state;
                                    viewM14415EcrQTnpuWeU = view2;
                                } else {
                                    i5 = i9;
                                }
                                if (viewM14405xb13f1487.hasFocusable()) {
                                    i9 = i5;
                                    iMin2 = i4;
                                    i8 = layoutParams2.f14062oBRSAaY;
                                    view6 = view4;
                                    view5 = viewM14405xb13f1487;
                                    iMin = Math.min(i12, i7) - Math.max(i11, i6);
                                } else {
                                    int i13 = layoutParams2.f14062oBRSAaY;
                                    iMin2 = Math.min(i12, i7) - Math.max(i11, i6);
                                    view6 = viewM14405xb13f1487;
                                    i9 = i13;
                                    iMin = i3;
                                    view5 = view3;
                                }
                                i10 += i2;
                                recycler2 = recycler;
                                state2 = state;
                                viewM14415EcrQTnpuWeU = view2;
                            }
                            i9 = i5;
                            iMin2 = i4;
                            view6 = view4;
                            iMin = i3;
                            view5 = view3;
                            i10 += i2;
                            recycler2 = recycler;
                            state2 = state;
                            viewM14415EcrQTnpuWeU = view2;
                        }
                        i5 = i9;
                        i4 = iMin2;
                        i9 = i5;
                        iMin2 = i4;
                        view6 = view4;
                        iMin = i3;
                        view5 = view3;
                        i10 += i2;
                        recycler2 = recycler;
                        state2 = state;
                        viewM14415EcrQTnpuWeU = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i3 = iMin;
                i5 = i9;
                i4 = iMin2;
                if (viewM14405xb13f1487.hasFocusable()) {
                    i9 = i5;
                    iMin2 = i4;
                    i8 = layoutParams2.f14062oBRSAaY;
                    view6 = view4;
                    view5 = viewM14405xb13f1487;
                    iMin = Math.min(i12, i7) - Math.max(i11, i6);
                } else {
                    int i14 = layoutParams2.f14062oBRSAaY;
                    iMin2 = Math.min(i12, i7) - Math.max(i11, i6);
                    view6 = viewM14405xb13f1487;
                    i9 = i14;
                    iMin = i3;
                    view5 = view3;
                }
                i10 += i2;
                recycler2 = recycler;
                state2 = state;
                viewM14415EcrQTnpuWeU = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewM14415EcrQTnpuWeU;
                view3 = view5;
            }
            view4 = view6;
            i3 = iMin;
            i5 = i9;
            i4 = iMin2;
            i9 = i5;
            iMin2 = i4;
            view6 = view4;
            iMin = i3;
            view5 = view3;
            i10 += i2;
            recycler2 = recycler;
            state2 = state;
            viewM14415EcrQTnpuWeU = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int mo13971AaYbLdHgwGPDjtfZ(RecyclerView.State state) {
        return this.f14057sNJMlCixm ? m13966YbLdHgwGPDjtfZsNJM(state) : super.mo13971AaYbLdHgwGPDjtfZ(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void mo13972sNJMlCixm(RecyclerView recyclerView, int i, int i2) {
        this.f14052xb13f1487.m13997puWeUzyhK();
        this.f14052xb13f1487.m13998qkFVOXoBRSAaY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public void mo13973sNJMlCi(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f14052xb13f1487.m13997puWeUzyhK();
        this.f14052xb13f1487.m13998qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ, reason: contains not printable characters */
    public final int m13974EcrQTnpuWeU(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m14581oBRSAaY()) {
            return this.f14052xb13f1487.mo13989jtfZsNJMlC(i);
        }
        int i2 = this.f14059YbLdHgw.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM14542jtfZsNJMlC = recycler.m14542jtfZsNJMlC(i);
        if (iM14542jtfZsNJMlC != -1) {
            return this.f14052xb13f1487.mo13989jtfZsNJMlC(iM14542jtfZsNJMlC);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* JADX INFO: renamed from: 㩺ÀᏱð㢛M㩽éⲕú㯷l㭅þ㥙ùḮòᖀÿᆬCㅒµᎷñ㾂åⰉi㩯x㸴m, reason: contains not printable characters */
    public final void m13975MlCixm() {
        int iM14442Cixm;
        int iM14397hKqkFVOXoB;
        if (m14077ZsNJMl() == 1) {
            iM14442Cixm = m14457sNJMlC() - m14400EcrQTnpuW();
            iM14397hKqkFVOXoB = m14469JMlC();
        } else {
            iM14442Cixm = m14442Cixm() - m14425kFVOXoBRSAaY();
            iM14397hKqkFVOXoB = m14397hKqkFVOXoB();
        }
        m13978xfc7664fc(iM14442Cixm - iM14397hKqkFVOXoB);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public int mo13976Cixm(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m13975MlCixm();
        m13985tfZsNJMl();
        return super.mo13976Cixm(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S, reason: contains not printable characters */
    public void mo13977XoBRS(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo13977XoBRS(false);
    }

    /* JADX INFO: renamed from: 㲡í㹱üᝫÎ㨒ÔᴏýᝈR㣎SⰛA㬭Ñᕈaၮêᡋã㗈æሼY㺭ÐუbḉÓၺLጡdፇHᤃìបgဟw㷩áᰇGᨿP㫬DᲛjᐃÇᬒt㺼âᐸÛ㶪f, reason: contains not printable characters */
    public final void m13978xfc7664fc(int i) {
        this.f14055eUzyhK = m13943YbLdHgwGPDjt(this.f14055eUzyhK, this.f14054XoBRSAaYbLdHgw, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int mo13979Cixm(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f14144DjtfZsNJMl == 1) {
            return this.f14054XoBRSAaYbLdHgw;
        }
        if (state.m14575EcrQTnpuWeUzy() < 1) {
            return 0;
        }
        return m13964QTnpuWeUz(recycler, state, state.m14575EcrQTnpuWeUzy() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public void mo13981bLdHgwGPDj(Rect rect, int i, int i2) {
        int iM14388ixm;
        int iM14388ixm2;
        if (this.f14055eUzyhK == null) {
            super.mo13981bLdHgwGPDj(rect, i, i2);
        }
        int iM14469JMlC = m14469JMlC() + m14400EcrQTnpuW();
        int iM14397hKqkFVOXoB = m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY();
        if (this.f14144DjtfZsNJMl == 1) {
            iM14388ixm2 = RecyclerView.LayoutManager.m14388ixm(i2, rect.height() + iM14397hKqkFVOXoB, m14408Cixm());
            int[] iArr = this.f14055eUzyhK;
            iM14388ixm = RecyclerView.LayoutManager.m14388ixm(i, iArr[iArr.length - 1] + iM14469JMlC, m14392RSAaYbLdHg());
        } else {
            iM14388ixm = RecyclerView.LayoutManager.m14388ixm(i, rect.width() + iM14469JMlC, m14392RSAaYbLdHg());
            int[] iArr2 = this.f14055eUzyhK;
            iM14388ixm2 = RecyclerView.LayoutManager.m14388ixm(i2, iArr2[iArr2.length - 1] + iM14397hKqkFVOXoB, m14408Cixm());
        }
        m14404x6321fc81(iM14388ixm, iM14388ixm2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public void mo13982OXoBRSAaYbLdHg(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.m14581oBRSAaY()) {
            m13957TnpuWeUzyh();
        }
        super.mo13982OXoBRSAaYbLdHg(recycler, state);
        m13945EcrQTnpuWeUzy();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int mo13983oBRSAaYb(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f14144DjtfZsNJMl == 0) {
            return this.f14054XoBRSAaYbLdHgw;
        }
        if (state.m14575EcrQTnpuWeUzy() < 1) {
            return 0;
        }
        return m13964QTnpuWeUz(recycler, state, state.m14575EcrQTnpuWeUzy() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public View mo13984Cixm(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
        int i;
        int iM14473VOXoBRSAaYb;
        int iM14473VOXoBRSAaYb2 = m14473VOXoBRSAaYb();
        int i2 = 1;
        if (z2) {
            iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iM14473VOXoBRSAaYb2;
            iM14473VOXoBRSAaYb = 0;
        }
        int iM14575EcrQTnpuWeUzy = state.m14575EcrQTnpuWeUzy();
        m14079xe272e21e();
        int iMo14202qkFVOXoB = this.f14141lCixm.mo14202qkFVOXoB();
        int iMo14199lCixm = this.f14141lCixm.mo14199lCixm();
        View view = null;
        View view2 = null;
        while (iM14473VOXoBRSAaYb != i) {
            View viewM14405xb13f1487 = m14405xb13f1487(iM14473VOXoBRSAaYb);
            int iM14484jtfZsNJMl = m14484jtfZsNJMl(viewM14405xb13f1487);
            if (iM14484jtfZsNJMl >= 0 && iM14484jtfZsNJMl < iM14575EcrQTnpuWeUzy && m13953gwGPDjtf(recycler, state, iM14484jtfZsNJMl) == 0) {
                if (((RecyclerView.LayoutParams) viewM14405xb13f1487.getLayoutParams()).m14495ixm()) {
                    if (view2 == null) {
                        view2 = viewM14405xb13f1487;
                    }
                } else {
                    if (this.f14141lCixm.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487) < iMo14199lCixm && this.f14141lCixm.mo14196RSAaYb(viewM14405xb13f1487) >= iMo14202qkFVOXoB) {
                        return viewM14405xb13f1487;
                    }
                    if (view == null) {
                        view = viewM14405xb13f1487;
                    }
                }
            }
            iM14473VOXoBRSAaYb += i2;
        }
        return view != null ? view : view2;
    }

    /* JADX INFO: renamed from: 㼞Ç㡟t㹈â㥤ÛァfᅛÁ㵉àᒝZᵩè㺫Ùᢸs㗏NᗩJ㺪ÀᄈðᩁMᎴéⱞúጸl㛟þṈù㖨òハÿ, reason: contains not printable characters */
    public final void m13985tfZsNJMl() {
        View[] viewArr = this.f14056OXoBRSAa;
        if (viewArr == null || viewArr.length != this.f14054XoBRSAaYbLdHgw) {
            this.f14056OXoBRSAa = new View[this.f14054XoBRSAaYbLdHgw];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public void mo13986x6fab2f24(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        super.mo13986x6fab2f24(recycler, state, anchorInfo, i);
        m13975MlCixm();
        if (state.m14575EcrQTnpuWeUzy() > 0 && !state.m14581oBRSAaY()) {
            m13956x1ca0eae6(recycler, state, anchorInfo, i);
        }
        m13985tfZsNJMl();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public int mo13987gwGPDjtfZ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m13975MlCixm();
        m13985tfZsNJMl();
        return super.mo13987gwGPDjtfZ(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int mo13988hKqkFVOX(RecyclerView.State state) {
        return this.f14057sNJMlCixm ? m13952Cixm(state) : super.mo13988hKqkFVOX(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public void mo13980Cixm(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
        int i;
        int i2;
        int iM14469JMlC;
        int iM14397hKqkFVOXoB;
        int iMo14206jtfZsNJMlC;
        int iMo14206jtfZsNJMlC2;
        int i3;
        int iM14387sNJMlCixm;
        int iM14387sNJMlCixm2;
        View viewM14135RSAaYb;
        int iMo14195DjtfZs = this.f14141lCixm.mo14195DjtfZs();
        boolean z = iMo14195DjtfZs != 1073741824;
        int i4 = m14473VOXoBRSAaYb() > 0 ? this.f14055eUzyhK[this.f14054XoBRSAaYbLdHgw] : 0;
        if (z) {
            m13975MlCixm();
        }
        boolean z2 = layoutState.f14173oBRSAaY == 1;
        int iM13953gwGPDjtf = this.f14054XoBRSAaYbLdHgw;
        if (!z2) {
            iM13953gwGPDjtf = m13953gwGPDjtf(recycler, state, layoutState.f14163RSAaYb) + m13974EcrQTnpuWeU(recycler, state, layoutState.f14163RSAaYb);
        }
        int i5 = 0;
        while (i5 < this.f14054XoBRSAaYbLdHgw && layoutState.m14136ixm(state) && iM13953gwGPDjtf > 0) {
            int i6 = layoutState.f14163RSAaYb;
            int iM13974EcrQTnpuWeU = m13974EcrQTnpuWeU(recycler, state, i6);
            if (iM13974EcrQTnpuWeU > this.f14054XoBRSAaYbLdHgw) {
                throw new IllegalArgumentException("Item at position " + i6 + IlwauBJaofeFM.IOZcyWX + iM13974EcrQTnpuWeU + " spans but GridLayoutManager has only " + this.f14054XoBRSAaYbLdHgw + " spans.");
            }
            iM13953gwGPDjtf -= iM13974EcrQTnpuWeU;
            if (iM13953gwGPDjtf < 0 || (viewM14135RSAaYb = layoutState.m14135RSAaYb(recycler)) == null) {
                break;
            }
            this.f14056OXoBRSAa[i5] = viewM14135RSAaYb;
            i5++;
        }
        if (i5 == 0) {
            layoutChunkResult.f14157EcrQTnpuWeUzy = true;
            return;
        }
        m13968x1804d471(recycler, state, i5, z2);
        float f = 0.0f;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            View view = this.f14056OXoBRSAa[i8];
            if (layoutState.f14162DjtfZs == null) {
                if (z2) {
                    m14403fZsNJMl(view);
                } else {
                    m14455YbLdHgwGPDjtfZsN(view, 0);
                }
            } else if (z2) {
                m14452puWeUzyhK(view);
            } else {
                m14412lCixm(view, 0);
            }
            m14406EcrQTnpuWeU(view, this.f14060VOXoBRSAaYb);
            m13950uWeUzyhKqkFV(view, iMo14195DjtfZs, false);
            int iMo14210oBRSAaY = this.f14141lCixm.mo14210oBRSAaY(view);
            if (iMo14210oBRSAaY > i7) {
                i7 = iMo14210oBRSAaY;
            }
            float fMo14206jtfZsNJMlC = (this.f14141lCixm.mo14206jtfZsNJMlC(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).f14061jtfZsNJMlC;
            if (fMo14206jtfZsNJMlC > f) {
                f = fMo14206jtfZsNJMlC;
            }
        }
        if (z) {
            m13961Cixm(f, i4);
            i7 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                View view2 = this.f14056OXoBRSAa[i9];
                m13950uWeUzyhKqkFV(view2, 1073741824, true);
                int iMo14210oBRSAaY2 = this.f14141lCixm.mo14210oBRSAaY(view2);
                if (iMo14210oBRSAaY2 > i7) {
                    i7 = iMo14210oBRSAaY2;
                }
            }
        }
        for (int i10 = 0; i10 < i5; i10++) {
            View view3 = this.f14056OXoBRSAa[i10];
            if (this.f14141lCixm.mo14210oBRSAaY(view3) != i7) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.f14355EcrQTnpuWeUzy;
                int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int iM13947yhKqkFVOXoB = m13947yhKqkFVOXoB(layoutParams.f14062oBRSAaY, layoutParams.f14061jtfZsNJMlC);
                if (this.f14144DjtfZsNJMl == 1) {
                    iM14387sNJMlCixm2 = RecyclerView.LayoutManager.m14387sNJMlCixm(iM13947yhKqkFVOXoB, 1073741824, i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    iM14387sNJMlCixm = View.MeasureSpec.makeMeasureSpec(i7 - i11, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - i12, 1073741824);
                    iM14387sNJMlCixm = RecyclerView.LayoutManager.m14387sNJMlCixm(iM13947yhKqkFVOXoB, 1073741824, i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
                    iM14387sNJMlCixm2 = iMakeMeasureSpec;
                }
                m13954ZsNJMl(view3, iM14387sNJMlCixm2, iM14387sNJMlCixm, true);
            }
        }
        layoutChunkResult.f14160zyhKqkFVOX = i7;
        if (this.f14144DjtfZsNJMl == 1) {
            if (layoutState.f14171jtfZsNJMlC == -1) {
                iMo14206jtfZsNJMlC2 = layoutState.f14161EcrQTnpuWeUzy;
                i3 = iMo14206jtfZsNJMlC2 - i7;
            } else {
                i3 = layoutState.f14161EcrQTnpuWeUzy;
                iMo14206jtfZsNJMlC2 = i3 + i7;
            }
            iM14397hKqkFVOXoB = i3;
            iMo14206jtfZsNJMlC = 0;
            iM14469JMlC = 0;
        } else {
            if (layoutState.f14171jtfZsNJMlC == -1) {
                i2 = layoutState.f14161EcrQTnpuWeUzy;
                i = i2 - i7;
            } else {
                i = layoutState.f14161EcrQTnpuWeUzy;
                i2 = i + i7;
            }
            iM14469JMlC = i;
            iM14397hKqkFVOXoB = 0;
            iMo14206jtfZsNJMlC = i2;
            iMo14206jtfZsNJMlC2 = 0;
        }
        for (int i13 = 0; i13 < i5; i13++) {
            View view4 = this.f14056OXoBRSAa[i13];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.f14144DjtfZsNJMl != 1) {
                iM14397hKqkFVOXoB = this.f14055eUzyhK[layoutParams2.f14062oBRSAaY] + m14397hKqkFVOXoB();
                iMo14206jtfZsNJMlC2 = this.f14141lCixm.mo14206jtfZsNJMlC(view4) + iM14397hKqkFVOXoB;
            } else if (m14071xm()) {
                iMo14206jtfZsNJMlC = m14469JMlC() + this.f14055eUzyhK[this.f14054XoBRSAaYbLdHgw - layoutParams2.f14062oBRSAaY];
                iM14469JMlC = iMo14206jtfZsNJMlC - this.f14141lCixm.mo14206jtfZsNJMlC(view4);
            } else {
                iM14469JMlC = this.f14055eUzyhK[layoutParams2.f14062oBRSAaY] + m14469JMlC();
                iMo14206jtfZsNJMlC = this.f14141lCixm.mo14206jtfZsNJMlC(view4) + iM14469JMlC;
            }
            int i14 = iMo14206jtfZsNJMlC2;
            int i15 = iM14397hKqkFVOXoB;
            int i16 = iMo14206jtfZsNJMlC;
            int i17 = iM14469JMlC;
            m14416fZsNJMlCix(view4, i17, i15, i16, i14);
            iMo14206jtfZsNJMlC2 = i14;
            iM14469JMlC = i17;
            iMo14206jtfZsNJMlC = i16;
            iM14397hKqkFVOXoB = i15;
            if (layoutParams2.m14495ixm() || layoutParams2.m14493EcrQTnpuWeUzy()) {
                layoutChunkResult.f14159ixm = true;
            }
            layoutChunkResult.f14158RSAaYb = view4.hasFocusable() | layoutChunkResult.f14158RSAaYb;
        }
        Arrays.fill(this.f14056OXoBRSAa, (Object) null);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f14061jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14062oBRSAaY;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14062oBRSAaY = -1;
            this.f14061jtfZsNJMlC = 0;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m13991jtfZsNJMlC() {
            return this.f14061jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m13992oBRSAaY() {
            return this.f14062oBRSAaY;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f14062oBRSAaY = -1;
            this.f14061jtfZsNJMlC = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14062oBRSAaY = -1;
            this.f14061jtfZsNJMlC = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14062oBRSAaY = -1;
            this.f14061jtfZsNJMlC = 0;
        }
    }

    /* JADX INFO: renamed from: ṚQ㜁ø㠦TおnⰀÌᵽp㒍uኪW㚏õ㶾eᗪU㓭ÈᄢÉᮿÚ㒝zᡔû, reason: contains not printable characters */
    public final int m13964QTnpuWeUz(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m14581oBRSAaY()) {
            return this.f14052xb13f1487.m13994EcrQTnpuWeUzy(i, this.f14054XoBRSAaYbLdHgw);
        }
        int iM14542jtfZsNJMlC = recycler.m14542jtfZsNJMlC(i);
        if (iM14542jtfZsNJMlC == -1) {
            Log.w("GridLayoutManager", bSkeQy.dxCg + i);
            return 0;
        }
        return this.f14052xb13f1487.m13994EcrQTnpuWeUzy(iM14542jtfZsNJMlC, this.f14054XoBRSAaYbLdHgw);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.f14058Cixm = false;
        this.f14054XoBRSAaYbLdHgw = -1;
        this.f14059YbLdHgw = new SparseIntArray();
        this.f14053OXoBRS = new SparseIntArray();
        this.f14052xb13f1487 = new DefaultSpanSizeLookup();
        this.f14060VOXoBRSAaYb = new Rect();
        m13948kFVOXoBRSAa(i);
    }
}
