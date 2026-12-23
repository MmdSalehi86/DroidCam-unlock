package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ViewGroup f6738zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f6735EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f6737ixm = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f6736RSAaYb = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f6739oBRSAaY = false;

    /* JADX INFO: renamed from: androidx.fragment.app.SpecialEffectsController$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final /* synthetic */ int[] f6744EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f6745zyhKqkFVOX;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            f6744EcrQTnpuWeUzy = iArr;
            try {
                iArr[Operation.LifecycleImpact.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6744EcrQTnpuWeUzy[Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6744EcrQTnpuWeUzy[Operation.LifecycleImpact.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Operation.State.values().length];
            f6745zyhKqkFVOX = iArr2;
            try {
                iArr2[Operation.State.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6745zyhKqkFVOX[Operation.State.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6745zyhKqkFVOX[Operation.State.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6745zyhKqkFVOX[Operation.State.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static class FragmentStateManagerOperation extends Operation {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final FragmentStateManager f6746puWeUzyhK;

        public FragmentStateManagerOperation(Operation.State state, Operation.LifecycleImpact lifecycleImpact, FragmentStateManager fragmentStateManager, CancellationSignal cancellationSignal) {
            super(state, lifecycleImpact, fragmentStateManager.m6875YbLdHgwGPDjtfZsN(), cancellationSignal);
            this.f6746puWeUzyhK = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void mo6984DjtfZs() {
            if (m6994qkFVOXoBRSAaY() != Operation.LifecycleImpact.ADDING) {
                if (m6994qkFVOXoBRSAaY() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentM6875YbLdHgwGPDjtfZsN = this.f6746puWeUzyhK.m6875YbLdHgwGPDjtfZsN();
                    View viewM6574Cixm = fragmentM6875YbLdHgwGPDjtfZsN.m6574Cixm();
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewM6574Cixm.findFocus() + " on view " + viewM6574Cixm + " for Fragment " + fragmentM6875YbLdHgwGPDjtfZsN);
                    }
                    viewM6574Cixm.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentM6875YbLdHgwGPDjtfZsN2 = this.f6746puWeUzyhK.m6875YbLdHgwGPDjtfZsN();
            View viewFindFocus = fragmentM6875YbLdHgwGPDjtfZsN2.f6414Cixm.findFocus();
            if (viewFindFocus != null) {
                fragmentM6875YbLdHgwGPDjtfZsN2.m6586bLdHgwGPDj(viewFindFocus);
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentM6875YbLdHgwGPDjtfZsN2);
                }
            }
            View viewM6574Cixm2 = m6993jtfZsNJMlC().m6574Cixm();
            if (viewM6574Cixm2.getParent() == null) {
                this.f6746puWeUzyhK.m6860EcrQTnpuWeUzy();
                viewM6574Cixm2.setAlpha(0.0f);
            }
            if (viewM6574Cixm2.getAlpha() == 0.0f && viewM6574Cixm2.getVisibility() == 0) {
                viewM6574Cixm2.setVisibility(4);
            }
            viewM6574Cixm2.setAlpha(fragmentM6875YbLdHgwGPDjtfZsN2.m6551YbLdHgw());
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo6985ixm() {
            super.mo6985ixm();
            this.f6746puWeUzyhK.m6870qkFVOXoB();
        }
    }

    public static class Operation {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public LifecycleImpact f6747EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Fragment f6749ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public State f6750zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final List f6748RSAaYb = new ArrayList();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final HashSet f6753oBRSAaY = new HashSet();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f6751jtfZsNJMlC = false;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f6752qkFVOXoBRSAaY = false;

        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public static State m6996puWeUzyhK(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : m6997oBRSAaY(view.getVisibility());
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public static State m6997oBRSAaY(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public void m6998RSAaYb(View view) {
                int i = AnonymousClass3.f6745zyhKqkFVOX[ordinal()];
                if (i == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.m6685fZsNJMl(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        public Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment, CancellationSignal cancellationSignal) {
            this.f6750zyhKqkFVOX = state;
            this.f6747EcrQTnpuWeUzy = lifecycleImpact;
            this.f6749ixm = fragment;
            cancellationSignal.m4541ixm(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.SpecialEffectsController.Operation.1
                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    Operation.this.m6986EcrQTnpuWeUzy();
                }
            });
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f6750zyhKqkFVOX + "} {mLifecycleImpact = " + this.f6747EcrQTnpuWeUzy + "} {mFragment = " + this.f6749ixm + "}";
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m6986EcrQTnpuWeUzy() {
            if (m6990puWeUzyhK()) {
                return;
            }
            this.f6751jtfZsNJMlC = true;
            if (this.f6753oBRSAaY.isEmpty()) {
                mo6985ixm();
                return;
            }
            ArrayList arrayList = new ArrayList(this.f6753oBRSAaY);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((CancellationSignal) obj).m4542zyhKqkFVOX();
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo6984DjtfZs() {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m6987RSAaYb(CancellationSignal cancellationSignal) {
            if (this.f6753oBRSAaY.remove(cancellationSignal) && this.f6753oBRSAaY.isEmpty()) {
                mo6985ixm();
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m6988fZsNJMl(CancellationSignal cancellationSignal) {
            mo6984DjtfZs();
            this.f6753oBRSAaY.add(cancellationSignal);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m6989lCixm() {
            return this.f6752qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo6985ixm() {
            if (this.f6752qkFVOXoBRSAaY) {
                return;
            }
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f6752qkFVOXoBRSAaY = true;
            Iterator it = this.f6748RSAaYb.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean m6990puWeUzyhK() {
            return this.f6751jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m6991zyhKqkFVOX(Runnable runnable) {
            this.f6748RSAaYb.add(runnable);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m6992YbLdHgwGPDjtfZsN(State state, LifecycleImpact lifecycleImpact) {
            int i = AnonymousClass3.f6744EcrQTnpuWeUzy[lifecycleImpact.ordinal()];
            if (i == 1) {
                if (this.f6750zyhKqkFVOX == State.REMOVED) {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6749ixm + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f6747EcrQTnpuWeUzy + " to ADDING.");
                    }
                    this.f6750zyhKqkFVOX = State.VISIBLE;
                    this.f6747EcrQTnpuWeUzy = LifecycleImpact.ADDING;
                    return;
                }
                return;
            }
            if (i == 2) {
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6749ixm + " mFinalState = " + this.f6750zyhKqkFVOX + " -> REMOVED. mLifecycleImpact  = " + this.f6747EcrQTnpuWeUzy + " to REMOVING.");
                }
                this.f6750zyhKqkFVOX = State.REMOVED;
                this.f6747EcrQTnpuWeUzy = LifecycleImpact.REMOVING;
                return;
            }
            if (i == 3 && this.f6750zyhKqkFVOX != State.REMOVED) {
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6749ixm + " mFinalState = " + this.f6750zyhKqkFVOX + " -> " + state + ". ");
                }
                this.f6750zyhKqkFVOX = state;
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Fragment m6993jtfZsNJMlC() {
            return this.f6749ixm;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public LifecycleImpact m6994qkFVOXoBRSAaY() {
            return this.f6747EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public State m6995oBRSAaY() {
            return this.f6750zyhKqkFVOX;
        }
    }

    public SpecialEffectsController(ViewGroup viewGroup) {
        this.f6738zyhKqkFVOX = viewGroup;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static SpecialEffectsController m6967RSAaYbLdHgwGP(ViewGroup viewGroup, SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        int i = R.id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController specialEffectsControllerMo6806zyhKqkFVOX = specialEffectsControllerFactory.mo6806zyhKqkFVOX(viewGroup);
        viewGroup.setTag(i, specialEffectsControllerMo6806zyhKqkFVOX);
        return specialEffectsControllerMo6806zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static SpecialEffectsController m6968zyhKq(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return m6967RSAaYbLdHgwGP(viewGroup, fragmentManager.m6736hKqkFVO());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m6969EcrQTnpuWeUzy(Operation.State state, FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        }
        m6978zyhKqkFVOX(state, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Operation.LifecycleImpact m6970DjtfZs(FragmentStateManager fragmentStateManager) {
        Operation operationM6977puWeUzyhK = m6977puWeUzyhK(fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        Operation.LifecycleImpact lifecycleImpactM6994qkFVOXoBRSAaY = operationM6977puWeUzyhK != null ? operationM6977puWeUzyhK.m6994qkFVOXoBRSAaY() : null;
        Operation operationM6974lCixm = m6974lCixm(fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        return (operationM6974lCixm == null || !(lifecycleImpactM6994qkFVOXoBRSAaY == null || lifecycleImpactM6994qkFVOXoBRSAaY == Operation.LifecycleImpact.NONE)) ? lifecycleImpactM6994qkFVOXoBRSAaY : operationM6974lCixm.m6994qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6971RSAaYb(FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        }
        m6978zyhKqkFVOX(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m6972fZsNJMl() {
        String str;
        String str2;
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zM4941xb13f1487 = ViewCompat.m4941xb13f1487(this.f6738zyhKqkFVOX);
        synchronized (this.f6735EcrQTnpuWeUzy) {
            try {
                m6982zyhKqkFVOX();
                ArrayList arrayList = this.f6735EcrQTnpuWeUzy;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((Operation) obj).mo6984DjtfZs();
                }
                ArrayList arrayList2 = new ArrayList(this.f6737ixm);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    Operation operation = (Operation) obj2;
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zM4941xb13f1487) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f6738zyhKqkFVOX + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(operation);
                        Log.v("FragmentManager", sb.toString());
                    }
                    operation.m6986EcrQTnpuWeUzy();
                }
                ArrayList arrayList3 = new ArrayList(this.f6735EcrQTnpuWeUzy);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    Operation operation2 = (Operation) obj3;
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zM4941xb13f1487) {
                            str = "";
                        } else {
                            str = "Container " + this.f6738zyhKqkFVOX + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(operation2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    operation2.m6986EcrQTnpuWeUzy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m6973EcrQTnpuWeU() {
        synchronized (this.f6735EcrQTnpuWeUzy) {
            try {
                m6982zyhKqkFVOX();
                this.f6739oBRSAaY = false;
                for (int size = this.f6735EcrQTnpuWeUzy.size() - 1; size >= 0; size--) {
                    Operation operation = (Operation) this.f6735EcrQTnpuWeUzy.get(size);
                    Operation.State stateM6996puWeUzyhK = Operation.State.m6996puWeUzyhK(operation.m6993jtfZsNJMlC().f6414Cixm);
                    Operation.State stateM6995oBRSAaY = operation.m6995oBRSAaY();
                    Operation.State state = Operation.State.VISIBLE;
                    if (stateM6995oBRSAaY == state && stateM6996puWeUzyhK != state) {
                        this.f6739oBRSAaY = operation.m6993jtfZsNJMlC().m6599jtfZsNJMl();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Operation m6974lCixm(Fragment fragment) {
        ArrayList arrayList = this.f6737ixm;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (operation.m6993jtfZsNJMlC().equals(fragment) && !operation.m6990puWeUzyhK()) {
                return operation;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ViewGroup m6975qkFVOXoB() {
        return this.f6738zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m6976ixm(FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        }
        m6978zyhKqkFVOX(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Operation m6977puWeUzyhK(Fragment fragment) {
        ArrayList arrayList = this.f6735EcrQTnpuWeUzy;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (operation.m6993jtfZsNJMlC().equals(fragment) && !operation.m6990puWeUzyhK()) {
                return operation;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m6978zyhKqkFVOX(Operation.State state, Operation.LifecycleImpact lifecycleImpact, FragmentStateManager fragmentStateManager) {
        synchronized (this.f6735EcrQTnpuWeUzy) {
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                Operation operationM6977puWeUzyhK = m6977puWeUzyhK(fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
                if (operationM6977puWeUzyhK != null) {
                    operationM6977puWeUzyhK.m6992YbLdHgwGPDjtfZsN(state, lifecycleImpact);
                    return;
                }
                final FragmentStateManagerOperation fragmentStateManagerOperation = new FragmentStateManagerOperation(state, lifecycleImpact, fragmentStateManager, cancellationSignal);
                this.f6735EcrQTnpuWeUzy.add(fragmentStateManagerOperation);
                fragmentStateManagerOperation.m6991zyhKqkFVOX(new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (SpecialEffectsController.this.f6735EcrQTnpuWeUzy.contains(fragmentStateManagerOperation)) {
                            fragmentStateManagerOperation.m6995oBRSAaY().m6998RSAaYb(fragmentStateManagerOperation.m6993jtfZsNJMlC().f6414Cixm);
                        }
                    }
                });
                fragmentStateManagerOperation.m6991zyhKqkFVOX(new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SpecialEffectsController.this.f6735EcrQTnpuWeUzy.remove(fragmentStateManagerOperation);
                        SpecialEffectsController.this.f6737ixm.remove(fragmentStateManagerOperation);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m6979YbLdHgwGPDjtfZsN() {
        if (this.f6739oBRSAaY) {
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f6739oBRSAaY = false;
            m6980qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract void mo6430jtfZsNJMlC(List list, boolean z);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m6980qkFVOXoBRSAaY() {
        if (this.f6739oBRSAaY) {
            return;
        }
        if (!ViewCompat.m4941xb13f1487(this.f6738zyhKqkFVOX)) {
            m6972fZsNJMl();
            this.f6736RSAaYb = false;
            return;
        }
        synchronized (this.f6735EcrQTnpuWeUzy) {
            try {
                if (!this.f6735EcrQTnpuWeUzy.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f6737ixm);
                    this.f6737ixm.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Operation operation = (Operation) obj;
                        if (FragmentManager.m6685fZsNJMl(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation);
                        }
                        operation.m6986EcrQTnpuWeUzy();
                        if (!operation.m6989lCixm()) {
                            this.f6737ixm.add(operation);
                        }
                    }
                    m6982zyhKqkFVOX();
                    ArrayList arrayList2 = new ArrayList(this.f6735EcrQTnpuWeUzy);
                    this.f6735EcrQTnpuWeUzy.clear();
                    this.f6737ixm.addAll(arrayList2);
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((Operation) obj2).mo6984DjtfZs();
                    }
                    mo6430jtfZsNJMlC(arrayList2, this.f6736RSAaYb);
                    this.f6736RSAaYb = false;
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m6981OXoBRSAaYbL(boolean z) {
        this.f6736RSAaYb = z;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m6982zyhKqkFVOX() {
        ArrayList arrayList = this.f6735EcrQTnpuWeUzy;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (operation.m6994qkFVOXoBRSAaY() == Operation.LifecycleImpact.ADDING) {
                operation.m6992YbLdHgwGPDjtfZsN(Operation.State.m6997oBRSAaY(operation.m6993jtfZsNJMlC().m6574Cixm().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6983oBRSAaY(FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
        }
        m6978zyhKqkFVOX(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }
}
