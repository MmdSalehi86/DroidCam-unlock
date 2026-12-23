package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final int f49036fZsNJMlCixm = AbstractC1249te.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static final int f49038sNJMlC = AbstractC0844ke.motionDurationLong2;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static final int f49037HgwGPDjtf = AbstractC0844ke.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static /* synthetic */ void m45762ixm(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static /* synthetic */ View m45763Cixm(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static void m45764tfZsNJMlCixm(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).f4476RSAaYb = 17;
        throw null;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final Rect f49039EcrQTnpuWeU;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final View.OnLayoutChangeListener f49040DjtfZsNJMl;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f49041OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public WeakReference f49042zyhKqkFVOX;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements View.OnLayoutChangeListener {
            public zyhKqkFVOX() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                AbstractC2092ixm.m24710zyhKqkFVOX(Behavior.this.f49042zyhKqkFVOX.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f49040DjtfZsNJMl = new zyhKqkFVOX();
            this.f49039EcrQTnpuWeU = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public /* bridge */ /* synthetic */ boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45767Cixm(coordinatorLayout, null, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        public /* bridge */ /* synthetic */ boolean mo3454VOXoBRSAa(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return m45766x6428a58a(coordinatorLayout, null, view2, view3, i, i2);
        }

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public boolean m45766x6428a58a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            throw null;
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public boolean m45767Cixm(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f49042zyhKqkFVOX = new WeakReference(bottomAppBar);
            View viewM45763Cixm = BottomAppBar.m45763Cixm(bottomAppBar);
            if (viewM45763Cixm != null && !viewM45763Cixm.isLaidOut()) {
                BottomAppBar.m45764tfZsNJMlCixm(bottomAppBar, viewM45763Cixm);
                this.f49041OXoBRSAaYbL = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) viewM45763Cixm.getLayoutParams())).bottomMargin;
                viewM45763Cixm.addOnLayoutChangeListener(this.f49040DjtfZsNJMl);
                BottomAppBar.m45762ixm(bottomAppBar);
            }
            coordinatorLayout.m3426ZsNJMlCixm(bottomAppBar, i);
            return super.mo3449DjtfZs(coordinatorLayout, bottomAppBar, i);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f49040DjtfZsNJMl = new zyhKqkFVOX();
            this.f49039EcrQTnpuWeU = new Rect();
        }
    }
}
