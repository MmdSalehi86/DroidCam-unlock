package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.p002lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f6640RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f6641lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final FragmentManager f6642ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Fragment f6643puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ArrayList f6644jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ArrayList f6645qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FragmentTransaction f6646oBRSAaY;

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo6847EcrQTnpuWeUzy(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f6646oBRSAaY == null) {
            this.f6646oBRSAaY = this.f6642ixm.m6706EcrQTnpuWeU();
        }
        while (this.f6644jtfZsNJMlC.size() <= i) {
            this.f6644jtfZsNJMlC.add(null);
        }
        this.f6644jtfZsNJMlC.set(i, fragment.m6493Cixm() ? this.f6642ixm.m6734fZsNJMlCixm(fragment) : null);
        this.f6645qkFVOXoBRSAaY.set(i, null);
        this.f6646oBRSAaY.mo6398EcrQTnpuWeU(fragment);
        if (fragment.equals(this.f6643puWeUzyhK)) {
            this.f6643puWeUzyhK = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo6848RSAaYb(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f6646oBRSAaY;
        if (fragmentTransaction != null) {
            if (!this.f6641lCixm) {
                try {
                    this.f6641lCixm = true;
                    fragmentTransaction.mo6410YbLdHgwGPDjtfZsN();
                    this.f6641lCixm = false;
                } catch (Throwable th) {
                    this.f6641lCixm = false;
                    throw th;
                }
            }
            this.f6646oBRSAaY = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public Object mo6849fZsNJMl(ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f6645qkFVOXoBRSAaY.size() > i && (fragment = (Fragment) this.f6645qkFVOXoBRSAaY.get(i)) != null) {
            return fragment;
        }
        if (this.f6646oBRSAaY == null) {
            this.f6646oBRSAaY = this.f6642ixm.m6706EcrQTnpuWeU();
        }
        Fragment fragmentM6883lCixm = m6883lCixm(i);
        if (this.f6644jtfZsNJMlC.size() > i && (savedState = (Fragment.SavedState) this.f6644jtfZsNJMlC.get(i)) != null) {
            fragmentM6883lCixm.m6593hKqkFVOXo(savedState);
        }
        while (this.f6645qkFVOXoBRSAaY.size() <= i) {
            this.f6645qkFVOXoBRSAaY.add(null);
        }
        fragmentM6883lCixm.m6589oBRSAaYbLdHgw(false);
        if (this.f6640RSAaYb == 0) {
            fragmentM6883lCixm.m6474GPDjtfZsN(false);
        }
        this.f6645qkFVOXoBRSAaY.set(i, fragmentM6883lCixm);
        this.f6646oBRSAaY.m6916EcrQTnpuWeUzy(viewGroup.getId(), fragmentM6883lCixm);
        if (this.f6640RSAaYb == 1) {
            this.f6646oBRSAaY.mo6405DjtfZsNJMl(fragmentM6883lCixm, Lifecycle.State.STARTED);
        }
        return fragmentM6883lCixm;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo6850EcrQTnpuWeU(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f6643puWeUzyhK;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.m6589oBRSAaYbLdHgw(false);
                if (this.f6640RSAaYb == 1) {
                    if (this.f6646oBRSAaY == null) {
                        this.f6646oBRSAaY = this.f6642ixm.m6706EcrQTnpuWeU();
                    }
                    this.f6646oBRSAaY.mo6405DjtfZsNJMl(this.f6643puWeUzyhK, Lifecycle.State.STARTED);
                } else {
                    this.f6643puWeUzyhK.m6474GPDjtfZsN(false);
                }
            }
            fragment.m6589oBRSAaYbLdHgw(true);
            if (this.f6640RSAaYb == 1) {
                if (this.f6646oBRSAaY == null) {
                    this.f6646oBRSAaY = this.f6642ixm.m6706EcrQTnpuWeU();
                }
                this.f6646oBRSAaY.mo6405DjtfZsNJMl(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.m6474GPDjtfZsN(true);
            }
            this.f6643puWeUzyhK = fragment;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public abstract Fragment m6883lCixm(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo6852DjtfZsNJMl(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo6854YbLdHgwGPDjtfZsN(View view, Object obj) {
        return ((Fragment) obj).m6485() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public Parcelable mo6855zyhKq() {
        Bundle bundle;
        if (this.f6644jtfZsNJMlC.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f6644jtfZsNJMlC.size()];
            this.f6644jtfZsNJMlC.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.f6645qkFVOXoBRSAaY.size(); i++) {
            Fragment fragment = (Fragment) this.f6645qkFVOXoBRSAaY.get(i);
            if (fragment != null && fragment.m6493Cixm()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f6642ixm.m6743xb182ba07(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo6853qkFVOXoB(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f6644jtfZsNJMlC.clear();
            this.f6645qkFVOXoBRSAaY.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f6644jtfZsNJMlC.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    Fragment fragmentM6800oBRSAaYbLdHgwGPD = this.f6642ixm.m6800oBRSAaYbLdHgwGPD(bundle, str);
                    if (fragmentM6800oBRSAaYbLdHgwGPD != null) {
                        while (this.f6645qkFVOXoBRSAaY.size() <= i) {
                            this.f6645qkFVOXoBRSAaY.add(null);
                        }
                        fragmentM6800oBRSAaYbLdHgwGPD.m6589oBRSAaYbLdHgw(false);
                        this.f6645qkFVOXoBRSAaY.set(i, fragmentM6800oBRSAaYbLdHgwGPD);
                    } else {
                        Log.w("FragmentStatePagerAdapt", MQgzfL.iTEbrTHx + str);
                    }
                }
            }
        }
    }
}
