package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1940fZsNJMlC;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC2572hKqkFVOXoB {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f48965DjtfZs;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public EcrQTnpuWeUzy f48966qkFVOXoB;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f48967YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public WeakReference f48968zyhKq;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
        public static class EcrQTnpuWeUzy extends AbsSavedState {
            public static final Parcelable.Creator<EcrQTnpuWeUzy> CREATOR = new zyhKqkFVOX();

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public boolean f48969VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public boolean f48970RSAaY;

            /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
            public boolean f48971zyhKqkFVO;

            /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
            public int f48972LdHgwGPDjtfZsNJM;

            /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
            public float f48973jtfZsNJMlC;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
            public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public EcrQTnpuWeUzy createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new EcrQTnpuWeUzy(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public EcrQTnpuWeUzy[] newArray(int i) {
                    return new EcrQTnpuWeUzy[i];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public EcrQTnpuWeUzy createFromParcel(Parcel parcel) {
                    return new EcrQTnpuWeUzy(parcel, null);
                }
            }

            public EcrQTnpuWeUzy(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f48969VOXoBRSAa = parcel.readByte() != 0;
                this.f48970RSAaY = parcel.readByte() != 0;
                this.f48972LdHgwGPDjtfZsNJM = parcel.readInt();
                this.f48973jtfZsNJMlC = parcel.readFloat();
                this.f48971zyhKqkFVO = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeByte(this.f48969VOXoBRSAa ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f48970RSAaY ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f48972LdHgwGPDjtfZsNJM);
                parcel.writeFloat(this.f48973jtfZsNJMlC);
                parcel.writeByte(this.f48971zyhKqkFVO ? (byte) 1 : (byte) 0);
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends AccessibilityDelegateCompat {

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final /* synthetic */ CoordinatorLayout f48974RSAaYb;

            public zyhKqkFVOX(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f48974RSAaYb = coordinatorLayout;
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
            public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
                if (i == 4096) {
                    throw null;
                }
                if (i != 8192) {
                    return super.mo4771fZsNJMl(view, i, bundle);
                }
                if (BaseBehavior.this.mo26046OXoBRSAa() == 0) {
                    return false;
                }
                if (BaseBehavior.this.m45695x6428a58a(this.f48974RSAaYb).canScrollVertically(-1)) {
                    throw null;
                }
                throw null;
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
            public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m5333x30d4d93a(ScrollView.class.getName());
                throw null;
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public void mo45688vIEcrQTnpuWeU(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            if (i2 != 0 && i2 >= 0) {
                throw null;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
        public EcrQTnpuWeUzy m45689RSAaYbLdHg(Parcelable parcelable, AppBarLayout appBarLayout) {
            mo21620zyhKqkFVO();
            throw null;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1306uq, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public /* bridge */ /* synthetic */ boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo45705tfZsNJMlCixm(coordinatorLayout, null, i);
        }

        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
        public void mo45690(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                throw null;
            }
            if (i4 == 0) {
                m45696YbLdHgwGPDjtfZsN(coordinatorLayout, appBarLayout);
            }
        }

        /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
        public void m45691Cixm(EcrQTnpuWeUzy ecrQTnpuWeUzy, boolean z) {
            if (this.f48966qkFVOXoB == null || z) {
                this.f48966qkFVOXoB = ecrQTnpuWeUzy;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        public /* bridge */ /* synthetic */ boolean mo3454VOXoBRSAa(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo45694SAaYbLdH(coordinatorLayout, null, view2, view3, i, i2);
        }

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public void m45692LdHgwGPDjtfZ(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m45702JMlC(coordinatorLayout, appBarLayout);
            throw null;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
        public /* bridge */ /* synthetic */ int mo26043XoBRSAaYbLdHgw(View view) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45701ixm(null);
        }

        /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
        public int m45693kFVOXoBRSAaY(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3) {
            int iMo26046OXoBRSAa = mo26046OXoBRSAa();
            if (i2 == 0 || iMo26046OXoBRSAa < i2 || iMo26046OXoBRSAa > i3) {
                this.f48967YbLdHgwGPDjtfZsN = 0;
            } else if (iMo26046OXoBRSAa != MathUtils.m4519EcrQTnpuWeUzy(i, i2, i3)) {
                throw null;
            }
            m45696YbLdHgwGPDjtfZsN(coordinatorLayout, appBarLayout);
            return 0;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
        public /* bridge */ /* synthetic */ int mo26044eUzyhK(View view) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45704Cixm(null);
        }

        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
        public boolean mo45694SAaYbLdH(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            if ((i & 2) != 0) {
                throw null;
            }
            this.f48968zyhKq = null;
            this.f48965DjtfZs = i2;
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
        public /* bridge */ /* synthetic */ boolean mo26045ZsNJMlCixm(View view) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45703Cixm(null);
        }

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public final View m45695x6428a58a(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).m3496oBRSAaY() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
        public int mo26046OXoBRSAa() {
            return mo21620zyhKqkFVO() + this.f48967YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public final void m45696YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            if (ViewCompat.m4963OXoBRSAa(coordinatorLayout)) {
                return;
            }
            ViewCompat.m4955kFVOXoBRSAaY(coordinatorLayout, new zyhKqkFVOX(appBarLayout, coordinatorLayout));
        }

        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public void mo45697Cixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof EcrQTnpuWeUzy) {
                m45691Cixm((EcrQTnpuWeUzy) parcelable, true);
                super.mo3469AaYbLdHgwGPDjtfZ(coordinatorLayout, appBarLayout, this.f48966qkFVOXoB.m5711zyhKqkFVOX());
            } else {
                super.mo3469AaYbLdHgwGPDjtfZ(coordinatorLayout, appBarLayout, parcelable);
                this.f48966qkFVOXoB = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public /* bridge */ /* synthetic */ boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo45698YbLdHgwG(coordinatorLayout, null, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public /* bridge */ /* synthetic */ void mo3461ixm(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            mo45690(coordinatorLayout, null, view2, i, i2, i3, i4, i5, iArr);
        }

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public boolean mo45698YbLdHgwG(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            throw null;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
        public /* bridge */ /* synthetic */ void mo26048YbLdHgw(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            m45692LdHgwGPDjtfZ(coordinatorLayout, null);
        }

        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
        public void mo45699zyhK(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            if (this.f48965DjtfZs == 0 || i == 1) {
                m45702JMlC(coordinatorLayout, appBarLayout);
                throw null;
            }
            this.f48968zyhKq = new WeakReference(view);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
        public /* bridge */ /* synthetic */ void mo3467LdHgwGPDjtfZsNJM(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            mo45699zyhK(coordinatorLayout, null, view2, i);
        }

        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
        public Parcelable mo45700MlCixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableMo3477hKqkFVOX = super.mo3477hKqkFVOX(coordinatorLayout, appBarLayout);
            EcrQTnpuWeUzy ecrQTnpuWeUzyM45689RSAaYbLdHg = m45689RSAaYbLdHg(parcelableMo3477hKqkFVOX, appBarLayout);
            return ecrQTnpuWeUzyM45689RSAaYbLdHg == null ? parcelableMo3477hKqkFVOX : ecrQTnpuWeUzyM45689RSAaYbLdHg;
        }

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public int m45701ixm(AppBarLayout appBarLayout) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
        public /* bridge */ /* synthetic */ void mo3469AaYbLdHgwGPDjtfZ(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            mo45697Cixm(coordinatorLayout, null, parcelable);
        }

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public final void m45702JMlC(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public /* bridge */ /* synthetic */ void mo3474zyhKqkFVOX(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            mo45688vIEcrQTnpuWeU(coordinatorLayout, null, view2, i, i2, iArr, i3);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB
        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
        public /* bridge */ /* synthetic */ int mo26049VOXoBRSAaYb(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45693kFVOXoBRSAaY(coordinatorLayout, null, i, i2, i3);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public boolean m45703Cixm(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f48968zyhKq;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public int m45704Cixm(AppBarLayout appBarLayout) {
            throw null;
        }

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public boolean mo45705tfZsNJMlCixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            super.mo3449DjtfZs(coordinatorLayout, appBarLayout, i);
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
        public /* bridge */ /* synthetic */ Parcelable mo3477hKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo45700MlCixm(coordinatorLayout, null);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
        public /* bridge */ /* synthetic */ void mo45688vIEcrQTnpuWeU(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo45688vIEcrQTnpuWeU(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
        public /* bridge */ /* synthetic */ void mo45690(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.mo45690(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1306uq
        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
        public /* bridge */ /* synthetic */ int mo21620zyhKqkFVO() {
            return super.mo21620zyhKqkFVO();
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
        public /* bridge */ /* synthetic */ boolean mo45694SAaYbLdH(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo45694SAaYbLdH(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
        public /* bridge */ /* synthetic */ void mo45697Cixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo45697Cixm(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
        public /* bridge */ /* synthetic */ boolean mo45698YbLdHgwG(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo45698YbLdHgwG(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
        public /* bridge */ /* synthetic */ void mo45699zyhK(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo45699zyhK(coordinatorLayout, appBarLayout, view, i);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public /* bridge */ /* synthetic */ boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo3466YbLdHgwGPDjtfZsN(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
        public /* bridge */ /* synthetic */ Parcelable mo45700MlCixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo45700MlCixm(coordinatorLayout, appBarLayout);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2572hKqkFVOXoB, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
        public /* bridge */ /* synthetic */ boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo3476jtfZsNJMlC(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
        public /* bridge */ /* synthetic */ boolean mo45705tfZsNJMlCixm(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo45705tfZsNJMlCixm(coordinatorLayout, appBarLayout, i);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC1940fZsNJMlC {
        public ScrollingViewBehavior() {
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1306uq, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public /* bridge */ /* synthetic */ boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo3449DjtfZs(coordinatorLayout, view, i);
        }

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public AppBarLayout m45709xb13f1487(List list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo3453lCixm(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1940fZsNJMlC
        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
        public int mo24187XoBRSAaYbLdHgw(View view) {
            return super.mo24187XoBRSAaYbLdHgw(view);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1940fZsNJMlC
        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
        public /* bridge */ /* synthetic */ View mo24189ZsNJMlCixm(List list) {
            m45709xb13f1487(list);
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
        public boolean mo3457sNJMlCixm(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            m45709xb13f1487(coordinatorLayout.m3442zyhKqkFVOX(view));
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1940fZsNJMlC, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public /* bridge */ /* synthetic */ boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo3460qkFVOXoB(coordinatorLayout, view, i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public final void m45710sNJMlCixm(View view, View view2) {
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1940fZsNJMlC
        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
        public float mo24190Cixm(View view) {
            return 0.0f;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public boolean mo3464puWeUzyhK(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m45711VOXoBRSAaYb(view, view2);
            m45710sNJMlCixm(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo3475oBRSAaY(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public final void m45711VOXoBRSAaYb(View view, View view2) {
            CoordinatorLayout.Behavior behaviorM3496oBRSAaY = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).m3496oBRSAaY();
            if (behaviorM3496oBRSAaY instanceof BaseBehavior) {
                ViewCompat.m4998Cixm(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) behaviorM3496oBRSAaY).f48967YbLdHgwGPDjtfZsN) + m24188eUzyhK()) - m24186EcrQTnpuWeU(view2));
            }
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.ScrollingViewBehavior_Layout);
            m24191YbLdHgw(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
