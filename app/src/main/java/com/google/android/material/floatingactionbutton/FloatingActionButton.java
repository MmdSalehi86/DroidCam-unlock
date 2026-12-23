package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.Hq;
import com.dev47apps.obsdroidcam.InterfaceC1163ri;
import com.dev47apps.obsdroidcam.UzyhKq;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FloatingActionButton extends Hq implements TintableBackgroundView, TintableImageSourceView, UzyhKq, InterfaceC1163ri, CoordinatorLayout.AttachedBehavior {

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
        public /* bridge */ /* synthetic */ boolean mo46301XoBRSAaYbLdHgw(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo46301XoBRSAaYbLdHgw(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
        public /* bridge */ /* synthetic */ boolean mo46302zyhKqkFVO(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo46302zyhKqkFVO(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
        public /* bridge */ /* synthetic */ boolean mo46304Cixm(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo46304Cixm(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public /* bridge */ /* synthetic */ void mo3472qkFVOXoBRSAaY(CoordinatorLayout.LayoutParams layoutParams) {
            super.mo3472qkFVOXoBRSAaY(layoutParams);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f49446zyhKqkFVOX;

        public BaseBehavior() {
            this.f49446zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        private static boolean m46298ZsNJMlCixm(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).m3496oBRSAaY() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public /* bridge */ /* synthetic */ boolean mo3448EcrQTnpuWeUzy(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo46302zyhKqkFVO(coordinatorLayout, null, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public /* bridge */ /* synthetic */ boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo46301XoBRSAaYbLdHgw(coordinatorLayout, null, i);
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final boolean m46299lCixm(View view, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final void m46300EcrQTnpuWeU(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public boolean mo46301XoBRSAaYbLdHgw(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List listM3442zyhKqkFVOX = coordinatorLayout.m3442zyhKqkFVOX(floatingActionButton);
            int size = listM3442zyhKqkFVOX.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = (View) listM3442zyhKqkFVOX.get(i2);
                if (m46298ZsNJMlCixm(view) && m46303eUzyhK(view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m3426ZsNJMlCixm(floatingActionButton, i);
            m46300EcrQTnpuWeU(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean mo46302zyhKqkFVO(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            throw null;
        }

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final boolean m46303eUzyhK(View view, FloatingActionButton floatingActionButton) {
            if (m46299lCixm(view, floatingActionButton)) {
                return false;
            }
            throw null;
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public boolean mo46304Cixm(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (!m46298ZsNJMlCixm(view)) {
                return false;
            }
            m46303eUzyhK(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public /* bridge */ /* synthetic */ boolean mo3464puWeUzyhK(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC2092ixm.m24710zyhKqkFVOX(view);
            return mo46304Cixm(coordinatorLayout, null, view2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo3472qkFVOXoBRSAaY(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.f4483puWeUzyhK == 0) {
                layoutParams.f4483puWeUzyhK = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.FloatingActionButton_Behavior_Layout);
            this.f49446zyhKqkFVOX = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
