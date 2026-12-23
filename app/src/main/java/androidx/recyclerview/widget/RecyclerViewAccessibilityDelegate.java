package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final RecyclerView f14415RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ItemDelegate f14416oBRSAaY;

    public static class ItemDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final RecyclerViewAccessibilityDelegate f14417RSAaYb;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Map f14418oBRSAaY = new WeakHashMap();

        public ItemDelegate(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
            this.f14417RSAaYb = recyclerViewAccessibilityDelegate;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public AccessibilityNodeProviderCompat mo4768EcrQTnpuWeUzy(View view) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo4768EcrQTnpuWeUzy(view) : super.mo4768EcrQTnpuWeUzy(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo4769DjtfZs(View view, int i) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo4769DjtfZs(view, i);
            } else {
                super.mo4769DjtfZs(view, i);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
            if (this.f14417RSAaYb.m14590RSAaYbLdHgwGP() || this.f14417RSAaYb.f14415RSAaYb.getLayoutManager() == null) {
                return super.mo4771fZsNJMl(view, i, bundle);
            }
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                if (accessibilityDelegateCompat.mo4771fZsNJMl(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo4771fZsNJMl(view, i, bundle)) {
                return true;
            }
            return this.f14417RSAaYb.f14415RSAaYb.getLayoutManager().m14487ixm(view, i, bundle);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo4772lCixm(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(viewGroup);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo4772lCixm(viewGroup, view, accessibilityEvent) : super.mo4772lCixm(viewGroup, view, accessibilityEvent);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m14592RSAaYbLdHgwGP(View view) {
            AccessibilityDelegateCompat accessibilityDelegateCompatM4932DjtfZs = ViewCompat.m4932DjtfZs(view);
            if (accessibilityDelegateCompatM4932DjtfZs == null || accessibilityDelegateCompatM4932DjtfZs == this) {
                return;
            }
            this.f14418oBRSAaY.put(view, accessibilityDelegateCompatM4932DjtfZs);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo4773qkFVOXoB(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo4773qkFVOXoB(view, accessibilityEvent);
            } else {
                super.mo4773qkFVOXoB(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo4774puWeUzyhK(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo4774puWeUzyhK(view, accessibilityEvent);
            } else {
                super.mo4774puWeUzyhK(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo4775zyhKqkFVOX(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo4775zyhKqkFVOX(view, accessibilityEvent) : super.mo4775zyhKqkFVOX(view, accessibilityEvent);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public AccessibilityDelegateCompat m14593zyhKq(View view) {
            return (AccessibilityDelegateCompat) this.f14418oBRSAaY.remove(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo4777jtfZsNJMlC(view, accessibilityEvent);
            } else {
                super.mo4777jtfZsNJMlC(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f14417RSAaYb.m14590RSAaYbLdHgwGP() || this.f14417RSAaYb.f14415RSAaYb.getLayoutManager() == null) {
                super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
                return;
            }
            this.f14417RSAaYb.f14415RSAaYb.getLayoutManager().m14446qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f14418oBRSAaY.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            } else {
                super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            }
        }
    }

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        this.f14415RSAaYb = recyclerView;
        AccessibilityDelegateCompat accessibilityDelegateCompatM14591zyhKq = m14591zyhKq();
        if (accessibilityDelegateCompatM14591zyhKq == null || !(accessibilityDelegateCompatM14591zyhKq instanceof ItemDelegate)) {
            this.f14416oBRSAaY = new ItemDelegate(this);
        } else {
            this.f14416oBRSAaY = (ItemDelegate) accessibilityDelegateCompatM14591zyhKq;
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
        if (super.mo4771fZsNJMl(view, i, bundle)) {
            return true;
        }
        if (m14590RSAaYbLdHgwGP() || this.f14415RSAaYb.getLayoutManager() == null) {
            return false;
        }
        return this.f14415RSAaYb.getLayoutManager().m14447ZsNJMlCixm(i, bundle);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m14590RSAaYbLdHgwGP() {
        return this.f14415RSAaYb.m14242x30d4d93a();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public AccessibilityDelegateCompat m14591zyhKq() {
        return this.f14416oBRSAaY;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
        super.mo4777jtfZsNJMlC(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m14590RSAaYbLdHgwGP()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo14083kFVOXoB(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
        if (m14590RSAaYbLdHgwGP() || this.f14415RSAaYb.getLayoutManager() == null) {
            return;
        }
        this.f14415RSAaYb.getLayoutManager().m14454npuWeUzy(accessibilityNodeInfoCompat);
    }
}
