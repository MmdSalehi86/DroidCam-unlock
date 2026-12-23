package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final View.AccessibilityDelegate f5321ixm = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final View.AccessibilityDelegate f5322EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final View.AccessibilityDelegate f5323zyhKqkFVOX;

    public static final class AccessibilityDelegateAdapter extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AccessibilityDelegateCompat f5324zyhKqkFVOX;

        public AccessibilityDelegateAdapter(AccessibilityDelegateCompat accessibilityDelegateCompat) {
            this.f5324zyhKqkFVOX = accessibilityDelegateCompat;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f5324zyhKqkFVOX.mo4775zyhKqkFVOX(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            AccessibilityNodeProviderCompat accessibilityNodeProviderCompatMo4768EcrQTnpuWeUzy = this.f5324zyhKqkFVOX.mo4768EcrQTnpuWeUzy(view);
            if (accessibilityNodeProviderCompatMo4768EcrQTnpuWeUzy != null) {
                return (AccessibilityNodeProvider) accessibilityNodeProviderCompatMo4768EcrQTnpuWeUzy.m5450oBRSAaY();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5324zyhKqkFVOX.mo4777jtfZsNJMlC(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5319TnpuWeUzyhK = AccessibilityNodeInfoCompat.m5319TnpuWeUzyhK(accessibilityNodeInfo);
            accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5359hKqkFVO(ViewCompat.m4969sNJMlCixm(view));
            accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5326yhKqkFVOXoB(ViewCompat.m4945OXoBRS(view));
            accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5392HgwGPDjtfZsNJMl(ViewCompat.m4965RSAaYbLdHgwGP(view));
            accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5353tfZsNJ(ViewCompat.m4935lCixm(view));
            this.f5324zyhKqkFVOX.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompatM5319TnpuWeUzyhK);
            accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5393jtfZsNJMlC(accessibilityNodeInfo.getText(), view);
            List listM4767ixm = AccessibilityDelegateCompat.m4767ixm(view);
            for (int i = 0; i < listM4767ixm.size(); i++) {
                accessibilityNodeInfoCompatM5319TnpuWeUzyhK.m5323EcrQTnpuWeUzy((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM4767ixm.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5324zyhKqkFVOX.mo4774puWeUzyhK(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f5324zyhKqkFVOX.mo4772lCixm(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f5324zyhKqkFVOX.mo4771fZsNJMl(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f5324zyhKqkFVOX.mo4769DjtfZs(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f5324zyhKqkFVOX.mo4773qkFVOXoB(view, accessibilityEvent);
        }
    }

    public AccessibilityDelegateCompat() {
        this(f5321ixm);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m4767ixm(View view) {
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AccessibilityNodeProviderCompat mo4768EcrQTnpuWeUzy(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f5323zyhKqkFVOX.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo4769DjtfZs(View view, int i) {
        this.f5323zyhKqkFVOX.sendAccessibilityEvent(view, i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public View.AccessibilityDelegate m4770RSAaYb() {
        return this.f5322EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
        List listM4767ixm = m4767ixm(view);
        boolean zPerformAccessibilityAction = false;
        for (int i2 = 0; i2 < listM4767ixm.size(); i2++) {
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = (AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM4767ixm.get(i2);
            if (accessibilityActionCompat.m5412EcrQTnpuWeUzy() == i) {
                zPerformAccessibilityAction = accessibilityActionCompat.m5413RSAaYb(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f5323zyhKqkFVOX.performAccessibilityAction(view, i, bundle);
        }
        return (zPerformAccessibilityAction || i != R.id.accessibility_action_clickable_span || bundle == null) ? zPerformAccessibilityAction : m4776YbLdHgwGPDjtfZsN(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean mo4772lCixm(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5323zyhKqkFVOX.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo4773qkFVOXoB(View view, AccessibilityEvent accessibilityEvent) {
        this.f5323zyhKqkFVOX.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void mo4774puWeUzyhK(View view, AccessibilityEvent accessibilityEvent) {
        this.f5323zyhKqkFVOX.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo4775zyhKqkFVOX(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5323zyhKqkFVOX.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m4776YbLdHgwGPDjtfZsN(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m4779oBRSAaY(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
        this.f5323zyhKqkFVOX.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.f5323zyhKqkFVOX.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.m5340kFVOXoB());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m4779oBRSAaY(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM5322OXoBRSAaYbL = AccessibilityNodeInfoCompat.m5322OXoBRSAaYbL(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; clickableSpanArrM5322OXoBRSAaYbL != null && i < clickableSpanArrM5322OXoBRSAaYbL.length; i++) {
                if (clickableSpan.equals(clickableSpanArrM5322OXoBRSAaYbL[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate accessibilityDelegate) {
        this.f5323zyhKqkFVOX = accessibilityDelegate;
        this.f5322EcrQTnpuWeUzy = new AccessibilityDelegateAdapter(this);
    }
}
