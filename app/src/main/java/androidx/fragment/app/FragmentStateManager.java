package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.ViewModelStoreOwner;
import com.applovin.sdk.AppLovinMediationProvider;
import com.inmobi.ads.core.JI.hMPwF;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final FragmentStore f6632EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Fragment f6634ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FragmentLifecycleCallbacksDispatcher f6635zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f6633RSAaYb = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f6636oBRSAaY = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f6639zyhKqkFVOX;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f6639zyhKqkFVOX = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6639zyhKqkFVOX[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6639zyhKqkFVOX[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6639zyhKqkFVOX[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment) {
        this.f6635zyhKqkFVOX = fragmentLifecycleCallbacksDispatcher;
        this.f6632EcrQTnpuWeUzy = fragmentStore;
        this.f6634ixm = fragment;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m6860EcrQTnpuWeUzy() {
        int iM6887fZsNJMl = this.f6632EcrQTnpuWeUzy.m6887fZsNJMl(this.f6634ixm);
        Fragment fragment = this.f6634ixm;
        fragment.f6440zyhK.addView(fragment.f6414Cixm, iM6887fZsNJMl);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m6861DjtfZs(View view) {
        if (view == this.f6634ixm.f6414Cixm) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f6634ixm.f6414Cixm) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m6862RSAaYb() {
        Fragment fragment = this.f6634ixm;
        if (fragment.f6417zyhKq == null) {
            return fragment.f6455hKqkFVOX;
        }
        int iMin = this.f6636oBRSAaY;
        int i = AnonymousClass2.f6639zyhKqkFVOX[fragment.f6453oBRSAaYb.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i != 3) {
                iMin = i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f6634ixm;
        if (fragment2.f6439YbLdHgw) {
            if (fragment2.f6415OXoBRS) {
                iMin = Math.max(this.f6636oBRSAaY, 2);
                View view = this.f6634ixm.f6414Cixm;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f6636oBRSAaY < 4 ? Math.min(iMin, fragment2.f6455hKqkFVOX) : Math.min(iMin, 1);
            }
        }
        if (!this.f6634ixm.f6422XoBRSAaYbLdHgw) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f6634ixm;
        ViewGroup viewGroup = fragment3.f6440zyhK;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpactM6970DjtfZs = viewGroup != null ? SpecialEffectsController.m6968zyhKq(viewGroup, fragment3.m6542Cixm()).m6970DjtfZs(this) : null;
        if (lifecycleImpactM6970DjtfZs == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpactM6970DjtfZs == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f6634ixm;
            if (fragment4.f6425eUzyhK) {
                iMin = fragment4.m6575JMlC() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f6634ixm;
        if (fragment5.f6405RSAaYbLdHg && fragment5.f6455hKqkFVOX < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f6634ixm);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m6863fZsNJMl() {
        Fragment fragment = this.f6634ixm;
        if (fragment.f6439YbLdHgw && fragment.f6415OXoBRS && !fragment.f6447VOXoBRSAaYb) {
            if (FragmentManager.m6685fZsNJMl(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f6634ixm);
            }
            Fragment fragment2 = this.f6634ixm;
            fragment2.mo6457xb182ba07(fragment2.m6582bLdHgwGPDjt(fragment2.f6436EcrQTnpuWeUz), null, this.f6634ixm.f6436EcrQTnpuWeUz);
            View view = this.f6634ixm.f6414Cixm;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f6634ixm;
                fragment3.f6414Cixm.setTag(R.id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f6634ixm;
                if (fragment4.f6451tfZsNJMlCixm) {
                    fragment4.f6414Cixm.setVisibility(8);
                }
                this.f6634ixm.m6541MlCixm();
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f6635zyhKqkFVOX;
                Fragment fragment5 = this.f6634ixm;
                fragmentLifecycleCallbacksDispatcher.m6665qkFVOXoB(fragment5, fragment5.f6414Cixm, fragment5.f6436EcrQTnpuWeUz, false);
                this.f6634ixm.f6455hKqkFVOX = 2;
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m6864EcrQTnpuWeU() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f6634ixm);
        }
        View viewM6509RSAaY = this.f6634ixm.m6509RSAaY();
        if (viewM6509RSAaY != null && m6861DjtfZs(viewM6509RSAaY)) {
            boolean zRequestFocus = viewM6509RSAaY.requestFocus();
            if (FragmentManager.m6685fZsNJMl(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewM6509RSAaY);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f6634ixm);
                sb.append(" resulting in focused view ");
                sb.append(this.f6634ixm.f6414Cixm.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f6634ixm.m6586bLdHgwGPDj(null);
        this.f6634ixm.m6591hKqkFVOX();
        this.f6635zyhKqkFVOX.m6663lCixm(this.f6634ixm, false);
        Fragment fragment = this.f6634ixm;
        fragment.f6436EcrQTnpuWeUz = null;
        fragment.f6419VOXoBRSAa = null;
        fragment.f6421RSAaY = null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m6865lCixm() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f6634ixm);
        }
        this.f6634ixm.m6494xb6ca75cb();
        this.f6635zyhKqkFVOX.m6673oBRSAaY(this.f6634ixm, false);
        Fragment fragment = this.f6634ixm;
        fragment.f6455hKqkFVOX = -1;
        fragment.f6430YbLdHgwGPDjtfZsN = null;
        fragment.f6428x6428a58a = null;
        fragment.f6417zyhKq = null;
        if ((!fragment.f6425eUzyhK || fragment.m6575JMlC()) && !this.f6632EcrQTnpuWeUzy.m6888EcrQTnpuWeU().m6842OXoBRSAaYbL(this.f6634ixm)) {
            return;
        }
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f6634ixm);
        }
        this.f6634ixm.m6521SAaYbLdH();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m6866lCixm(int i) {
        this.f6636oBRSAaY = i;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m6867sNJMlCixm() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f6634ixm);
        }
        this.f6634ixm.m6534sNJMlCixm();
        this.f6635zyhKqkFVOX.m6659DjtfZs(this.f6634ixm, false);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m6868DjtfZsNJMl() {
        FragmentState fragmentState = new FragmentState(this.f6634ixm);
        Fragment fragment = this.f6634ixm;
        if (fragment.f6455hKqkFVOX <= -1 || fragmentState.f6625eUzyhK != null) {
            fragmentState.f6625eUzyhK = fragment.f6436EcrQTnpuWeUz;
        } else {
            Bundle bundleM6881zyhKqkFVOX = m6881zyhKqkFVOX();
            fragmentState.f6625eUzyhK = bundleM6881zyhKqkFVOX;
            if (this.f6634ixm.f6427ZsNJMlCixm != null) {
                if (bundleM6881zyhKqkFVOX == null) {
                    fragmentState.f6625eUzyhK = new Bundle();
                }
                fragmentState.f6625eUzyhK.putString("android:target_state", this.f6634ixm.f6427ZsNJMlCixm);
                int i = this.f6634ixm.f6418EcrQTnpuWeU;
                if (i != 0) {
                    fragmentState.f6625eUzyhK.putInt("android:target_req_state", i);
                }
            }
        }
        this.f6632EcrQTnpuWeUzy.m6891RSAaY(this.f6634ixm.f6449jtfZsNJMlC, fragmentState);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m6869RSAaYbLdHgwGP(ClassLoader classLoader) {
        Bundle bundle = this.f6634ixm.f6436EcrQTnpuWeUz;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f6634ixm;
        fragment.f6419VOXoBRSAa = fragment.f6436EcrQTnpuWeUz.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f6634ixm;
        fragment2.f6421RSAaY = fragment2.f6436EcrQTnpuWeUz.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f6634ixm;
        fragment3.f6427ZsNJMlCixm = fragment3.f6436EcrQTnpuWeUz.getString("android:target_state");
        Fragment fragment4 = this.f6634ixm;
        if (fragment4.f6427ZsNJMlCixm != null) {
            fragment4.f6418EcrQTnpuWeU = fragment4.f6436EcrQTnpuWeUz.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f6634ixm;
        Boolean bool = fragment5.f6442LdHgwGPDjtfZsNJM;
        if (bool != null) {
            fragment5.f6424kFVOXoBRSAaY = bool.booleanValue();
            this.f6634ixm.f6442LdHgwGPDjtfZsNJM = null;
        } else {
            fragment5.f6424kFVOXoBRSAaY = fragment5.f6436EcrQTnpuWeUz.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f6634ixm;
        if (fragment6.f6424kFVOXoBRSAaY) {
            return;
        }
        fragment6.f6405RSAaYbLdHg = true;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m6870qkFVOXoB() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f6633RSAaYb) {
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m6875YbLdHgwGPDjtfZsN());
                return;
            }
            return;
        }
        try {
            this.f6633RSAaYb = true;
            boolean z = false;
            while (true) {
                int iM6862RSAaYb = m6862RSAaYb();
                Fragment fragment = this.f6634ixm;
                int i = fragment.f6455hKqkFVOX;
                if (iM6862RSAaYb == i) {
                    if (!z && i == -1 && fragment.f6425eUzyhK && !fragment.m6575JMlC() && !this.f6634ixm.f6429OXoBRSAa) {
                        if (FragmentManager.m6685fZsNJMl(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f6634ixm);
                        }
                        this.f6632EcrQTnpuWeUzy.m6888EcrQTnpuWeU().m6841qkFVOXoBRSAaY(this.f6634ixm);
                        this.f6632EcrQTnpuWeUzy.m6894DjtfZsNJMl(this);
                        if (FragmentManager.m6685fZsNJMl(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f6634ixm);
                        }
                        this.f6634ixm.m6521SAaYbLdH();
                    }
                    Fragment fragment2 = this.f6634ixm;
                    if (fragment2.f6407hKqkFVOXoB) {
                        if (fragment2.f6414Cixm != null && (viewGroup = fragment2.f6440zyhK) != null) {
                            SpecialEffectsController specialEffectsControllerM6968zyhKq = SpecialEffectsController.m6968zyhKq(viewGroup, fragment2.m6542Cixm());
                            if (this.f6634ixm.f6451tfZsNJMlCixm) {
                                specialEffectsControllerM6968zyhKq.m6976ixm(this);
                            } else {
                                specialEffectsControllerM6968zyhKq.m6983oBRSAaY(this);
                            }
                        }
                        Fragment fragment3 = this.f6634ixm;
                        FragmentManager fragmentManager = fragment3.f6417zyhKq;
                        if (fragmentManager != null) {
                            fragmentManager.m6726tfZsNJ(fragment3);
                        }
                        Fragment fragment4 = this.f6634ixm;
                        fragment4.f6407hKqkFVOXoB = false;
                        fragment4.m6530zyhKq(fragment4.f6451tfZsNJMlCixm);
                        this.f6634ixm.f6448Cixm.m6744OXoBRSAa();
                    }
                    return;
                }
                if (iM6862RSAaYb <= i) {
                    switch (i - 1) {
                        case -1:
                            m6865lCixm();
                            break;
                        case 0:
                            if (fragment.f6429OXoBRSAa && this.f6632EcrQTnpuWeUzy.m6909zyhKqkFVOX(fragment.f6449jtfZsNJMlC) == null) {
                                m6868DjtfZsNJMl();
                            }
                            m6879qkFVOXoBRSAaY();
                            break;
                        case 1:
                            m6873puWeUzyhK();
                            this.f6634ixm.f6455hKqkFVOX = 1;
                            break;
                        case 2:
                            fragment.f6415OXoBRS = false;
                            fragment.f6455hKqkFVOX = 2;
                            break;
                        case 3:
                            if (FragmentManager.m6685fZsNJMl(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f6634ixm);
                            }
                            Fragment fragment5 = this.f6634ixm;
                            if (fragment5.f6429OXoBRSAa) {
                                m6868DjtfZsNJMl();
                            } else if (fragment5.f6414Cixm != null && fragment5.f6419VOXoBRSAa == null) {
                                m6871ixm();
                            }
                            Fragment fragment6 = this.f6634ixm;
                            if (fragment6.f6414Cixm != null && (viewGroup2 = fragment6.f6440zyhK) != null) {
                                SpecialEffectsController.m6968zyhKq(viewGroup2, fragment6.m6542Cixm()).m6971RSAaYb(this);
                            }
                            this.f6634ixm.f6455hKqkFVOX = 3;
                            break;
                        case 4:
                            m6867sNJMlCixm();
                            break;
                        case 5:
                            fragment.f6455hKqkFVOX = 5;
                            break;
                        case 6:
                            m6876zyhKq();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m6872ixm();
                            break;
                        case 1:
                            m6882oBRSAaY();
                            break;
                        case 2:
                            m6863fZsNJMl();
                            m6877jtfZsNJMlC();
                            break;
                        case 3:
                            m6874zyhKqkFVOX();
                            break;
                        case 4:
                            if (fragment.f6414Cixm != null && (viewGroup3 = fragment.f6440zyhK) != null) {
                                SpecialEffectsController.m6968zyhKq(viewGroup3, fragment.m6542Cixm()).m6969EcrQTnpuWeUzy(SpecialEffectsController.Operation.State.m6997oBRSAaY(this.f6634ixm.f6414Cixm.getVisibility()), this);
                            }
                            this.f6634ixm.f6455hKqkFVOX = 4;
                            break;
                        case 5:
                            m6878xm();
                            break;
                        case 6:
                            fragment.f6455hKqkFVOX = 6;
                            break;
                        case 7:
                            m6864EcrQTnpuWeU();
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.f6633RSAaYb = false;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m6871ixm() {
        if (this.f6634ixm.f6414Cixm == null) {
            return;
        }
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f6634ixm + " with view " + this.f6634ixm.f6414Cixm);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f6634ixm.f6414Cixm.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f6634ixm.f6419VOXoBRSAa = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f6634ixm.f6438qkFVOXoB.m6960qkFVOXoBRSAaY(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f6634ixm.f6421RSAaY = bundle;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m6872ixm() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        Fragment fragment2 = fragment.f6409lCixm;
        FragmentStateManager fragmentStateManagerM6903zyhKq = null;
        if (fragment2 != null) {
            FragmentStateManager fragmentStateManagerM6903zyhKq2 = this.f6632EcrQTnpuWeUzy.m6903zyhKq(fragment2.f6449jtfZsNJMlC);
            if (fragmentStateManagerM6903zyhKq2 == null) {
                throw new IllegalStateException("Fragment " + this.f6634ixm + " declared target fragment " + this.f6634ixm.f6409lCixm + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f6634ixm;
            fragment3.f6427ZsNJMlCixm = fragment3.f6409lCixm.f6449jtfZsNJMlC;
            fragment3.f6409lCixm = null;
            fragmentStateManagerM6903zyhKq = fragmentStateManagerM6903zyhKq2;
        } else {
            String str = fragment.f6427ZsNJMlCixm;
            if (str != null && (fragmentStateManagerM6903zyhKq = this.f6632EcrQTnpuWeUzy.m6903zyhKq(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f6634ixm + " declared target fragment " + this.f6634ixm.f6427ZsNJMlCixm + " that does not belong to this FragmentManager!");
            }
        }
        if (fragmentStateManagerM6903zyhKq != null) {
            fragmentStateManagerM6903zyhKq.m6870qkFVOXoB();
        }
        Fragment fragment4 = this.f6634ixm;
        fragment4.f6430YbLdHgwGPDjtfZsN = fragment4.f6417zyhKq.m6707LdHgwGPDj();
        Fragment fragment5 = this.f6634ixm;
        fragment5.f6428x6428a58a = fragment5.f6417zyhKq.m6721puWeUzyh();
        this.f6635zyhKqkFVOX.m6672qkFVOXoBRSAaY(this.f6634ixm, false);
        this.f6634ixm.m6578DjtfZsNJ();
        this.f6635zyhKqkFVOX.m6658EcrQTnpuWeUzy(this.f6634ixm, false);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6873puWeUzyhK() {
        View view;
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        ViewGroup viewGroup = fragment.f6440zyhK;
        if (viewGroup != null && (view = fragment.f6414Cixm) != null) {
            viewGroup.removeView(view);
        }
        this.f6634ixm.m6547hKqkFVOXoB();
        this.f6635zyhKqkFVOX.m6670zyhKq(this.f6634ixm, false);
        Fragment fragment2 = this.f6634ixm;
        fragment2.f6440zyhK = null;
        fragment2.f6414Cixm = null;
        fragment2.f6438qkFVOXoB = null;
        fragment2.f6408fZsNJMlCixm.mo7124RSAaYbLdHgwGP(null);
        this.f6634ixm.f6415OXoBRS = false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m6874zyhKqkFVOX() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d(hMPwF.JIAyXWTk, "moveto ACTIVITY_CREATED: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        fragment.m6569sNJMlCixm(fragment.f6436EcrQTnpuWeUz);
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f6635zyhKqkFVOX;
        Fragment fragment2 = this.f6634ixm;
        fragmentLifecycleCallbacksDispatcher.m6668zyhKqkFVOX(fragment2, fragment2.f6436EcrQTnpuWeUz, false);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Fragment m6875YbLdHgwGPDjtfZsN() {
        return this.f6634ixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m6876zyhKq() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f6634ixm);
        }
        this.f6634ixm.m6576oBRSAaYbLdHgwGPDj();
        this.f6635zyhKqkFVOX.m6671jtfZsNJMlC(this.f6634ixm, false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6877jtfZsNJMlC() {
        String resourceName;
        if (this.f6634ixm.f6439YbLdHgw) {
            return;
        }
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        LayoutInflater layoutInflaterM6582bLdHgwGPDjt = fragment.m6582bLdHgwGPDjt(fragment.f6436EcrQTnpuWeUz);
        Fragment fragment2 = this.f6634ixm;
        ViewGroup viewGroup = fragment2.f6440zyhK;
        if (viewGroup == null) {
            int i = fragment2.f6450Cixm;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f6634ixm + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.f6417zyhKq.m6751HgwGPDjtf().mo6471qkFVOXoBRSAaY(this.f6634ixm.f6450Cixm);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f6634ixm;
                    if (!fragment3.f6413xb13f1487) {
                        try {
                            resourceName = fragment3.m6490xb13f1487().getResourceName(this.f6634ixm.f6450Cixm);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = AppLovinMediationProvider.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f6634ixm.f6450Cixm) + " (" + resourceName + ") for fragment " + this.f6634ixm);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.m7003RSAaYbLdHgwGP(this.f6634ixm, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f6634ixm;
        fragment4.f6440zyhK = viewGroup;
        fragment4.mo6457xb182ba07(layoutInflaterM6582bLdHgwGPDjt, viewGroup, fragment4.f6436EcrQTnpuWeUz);
        View view = this.f6634ixm.f6414Cixm;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f6634ixm;
            fragment5.f6414Cixm.setTag(R.id.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                m6860EcrQTnpuWeUzy();
            }
            Fragment fragment6 = this.f6634ixm;
            if (fragment6.f6451tfZsNJMlCixm) {
                fragment6.f6414Cixm.setVisibility(8);
            }
            if (ViewCompat.m4941xb13f1487(this.f6634ixm.f6414Cixm)) {
                ViewCompat.m4980zyhK(this.f6634ixm.f6414Cixm);
            } else {
                final View view2 = this.f6634ixm.f6414Cixm;
                view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentStateManager.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view3) {
                        view2.removeOnAttachStateChangeListener(this);
                        ViewCompat.m4980zyhK(view2);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view3) {
                    }
                });
            }
            this.f6634ixm.m6541MlCixm();
            FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f6635zyhKqkFVOX;
            Fragment fragment7 = this.f6634ixm;
            fragmentLifecycleCallbacksDispatcher.m6665qkFVOXoB(fragment7, fragment7.f6414Cixm, fragment7.f6436EcrQTnpuWeUz, false);
            int visibility = this.f6634ixm.f6414Cixm.getVisibility();
            this.f6634ixm.m6595hKqkFVOX(this.f6634ixm.f6414Cixm.getAlpha());
            Fragment fragment8 = this.f6634ixm;
            if (fragment8.f6440zyhK != null && visibility == 0) {
                View viewFindFocus = fragment8.f6414Cixm.findFocus();
                if (viewFindFocus != null) {
                    this.f6634ixm.m6586bLdHgwGPDj(viewFindFocus);
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f6634ixm);
                    }
                }
                this.f6634ixm.f6414Cixm.setAlpha(0.0f);
            }
        }
        this.f6634ixm.f6455hKqkFVOX = 2;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m6878xm() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f6634ixm);
        }
        this.f6634ixm.m6560Cixm();
        this.f6635zyhKqkFVOX.m6669YbLdHgwGPDjtfZsN(this.f6634ixm, false);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m6879qkFVOXoBRSAaY() {
        Fragment fragmentM6905jtfZsNJMlC;
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.f6425eUzyhK && !fragment.m6575JMlC();
        if (z) {
            Fragment fragment2 = this.f6634ixm;
            if (!fragment2.f6429OXoBRSAa) {
                this.f6632EcrQTnpuWeUzy.m6891RSAaY(fragment2.f6449jtfZsNJMlC, null);
            }
        }
        if (!z && !this.f6632EcrQTnpuWeUzy.m6888EcrQTnpuWeU().m6842OXoBRSAaYbL(this.f6634ixm)) {
            String str = this.f6634ixm.f6427ZsNJMlCixm;
            if (str != null && (fragmentM6905jtfZsNJMlC = this.f6632EcrQTnpuWeUzy.m6905jtfZsNJMlC(str)) != null && fragmentM6905jtfZsNJMlC.f6403vIEcrQTnpuWeU) {
                this.f6634ixm.f6409lCixm = fragmentM6905jtfZsNJMlC;
            }
            this.f6634ixm.f6455hKqkFVOX = 0;
            return;
        }
        FragmentHostCallback fragmentHostCallback = this.f6634ixm.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = this.f6632EcrQTnpuWeUzy.m6888EcrQTnpuWeU().m6835RSAaYbLdHgwGP();
        } else if (fragmentHostCallback.m6654RSAaYbLdHgwGP() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) fragmentHostCallback.m6654RSAaYbLdHgwGP()).isChangingConfigurations();
        }
        if ((z && !this.f6634ixm.f6429OXoBRSAa) || zIsChangingConfigurations) {
            this.f6632EcrQTnpuWeUzy.m6888EcrQTnpuWeU().m6841qkFVOXoBRSAaY(this.f6634ixm);
        }
        this.f6634ixm.m6517vIEcrQTnpuWeUz();
        this.f6635zyhKqkFVOX.m6660RSAaYb(this.f6634ixm, false);
        for (FragmentStateManager fragmentStateManager : this.f6632EcrQTnpuWeUzy.m6902YbLdHgwGPDjtfZsN()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                if (this.f6634ixm.f6449jtfZsNJMlC.equals(fragmentM6875YbLdHgwGPDjtfZsN.f6427ZsNJMlCixm)) {
                    fragmentM6875YbLdHgwGPDjtfZsN.f6409lCixm = this.f6634ixm;
                    fragmentM6875YbLdHgwGPDjtfZsN.f6427ZsNJMlCixm = null;
                }
            }
        }
        Fragment fragment3 = this.f6634ixm;
        String str2 = fragment3.f6427ZsNJMlCixm;
        if (str2 != null) {
            fragment3.f6409lCixm = this.f6632EcrQTnpuWeUzy.m6905jtfZsNJMlC(str2);
        }
        this.f6632EcrQTnpuWeUzy.m6894DjtfZsNJMl(this);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public Fragment.SavedState m6880OXoBRSAaYbL() {
        Bundle bundleM6881zyhKqkFVOX;
        if (this.f6634ixm.f6455hKqkFVOX <= -1 || (bundleM6881zyhKqkFVOX = m6881zyhKqkFVOX()) == null) {
            return null;
        }
        return new Fragment.SavedState(bundleM6881zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Bundle m6881zyhKqkFVOX() {
        Bundle bundle = new Bundle();
        this.f6634ixm.m6561fZsNJMlCixm(bundle);
        this.f6635zyhKqkFVOX.m6661fZsNJMl(this.f6634ixm, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f6634ixm.f6414Cixm != null) {
            m6871ixm();
        }
        if (this.f6634ixm.f6419VOXoBRSAa != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f6634ixm.f6419VOXoBRSAa);
        }
        if (this.f6634ixm.f6421RSAaY != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f6634ixm.f6421RSAaY);
        }
        if (!this.f6634ixm.f6424kFVOXoBRSAaY) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f6634ixm.f6424kFVOXoBRSAaY);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6882oBRSAaY() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f6634ixm);
        }
        Fragment fragment = this.f6634ixm;
        if (fragment.f6412x30d4d93a) {
            fragment.m6596qkFVOXoBRS(fragment.f6436EcrQTnpuWeUz);
            this.f6634ixm.f6455hKqkFVOX = 1;
            return;
        }
        this.f6635zyhKqkFVOX.m6667puWeUzyhK(fragment, fragment.f6436EcrQTnpuWeUz, false);
        Fragment fragment2 = this.f6634ixm;
        fragment2.m6482lCixm(fragment2.f6436EcrQTnpuWeUz);
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f6635zyhKqkFVOX;
        Fragment fragment3 = this.f6634ixm;
        fragmentLifecycleCallbacksDispatcher.m6666ixm(fragment3, fragment3.f6436EcrQTnpuWeUz, false);
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, ClassLoader classLoader, FragmentFactory fragmentFactory, FragmentState fragmentState) {
        this.f6635zyhKqkFVOX = fragmentLifecycleCallbacksDispatcher;
        this.f6632EcrQTnpuWeUzy = fragmentStore;
        Fragment fragmentM6857zyhKqkFVOX = fragmentState.m6857zyhKqkFVOX(fragmentFactory, classLoader);
        this.f6634ixm = fragmentM6857zyhKqkFVOX;
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM6857zyhKqkFVOX);
        }
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment, FragmentState fragmentState) {
        this.f6635zyhKqkFVOX = fragmentLifecycleCallbacksDispatcher;
        this.f6632EcrQTnpuWeUzy = fragmentStore;
        this.f6634ixm = fragment;
        fragment.f6419VOXoBRSAa = null;
        fragment.f6421RSAaY = null;
        fragment.f6433sNJMlCixm = 0;
        fragment.f6415OXoBRS = false;
        fragment.f6422XoBRSAaYbLdHgw = false;
        Fragment fragment2 = fragment.f6409lCixm;
        fragment.f6427ZsNJMlCixm = fragment2 != null ? fragment2.f6449jtfZsNJMlC : null;
        fragment.f6409lCixm = null;
        Bundle bundle = fragmentState.f6625eUzyhK;
        if (bundle != null) {
            fragment.f6436EcrQTnpuWeUz = bundle;
        } else {
            fragment.f6436EcrQTnpuWeUz = new Bundle();
        }
    }
}
