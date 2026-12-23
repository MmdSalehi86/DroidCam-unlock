package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.p002lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FragmentPagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f6614RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final FragmentManager f6615ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Fragment f6616jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f6617qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FragmentTransaction f6618oBRSAaY;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m6846sNJMlCixm(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo6847EcrQTnpuWeUzy(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f6618oBRSAaY == null) {
            this.f6618oBRSAaY = this.f6615ixm.m6706EcrQTnpuWeU();
        }
        this.f6618oBRSAaY.mo6396DjtfZs(fragment);
        if (fragment.equals(this.f6616jtfZsNJMlC)) {
            this.f6616jtfZsNJMlC = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo6848RSAaYb(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f6618oBRSAaY;
        if (fragmentTransaction != null) {
            if (!this.f6617qkFVOXoBRSAaY) {
                try {
                    this.f6617qkFVOXoBRSAaY = true;
                    fragmentTransaction.mo6410YbLdHgwGPDjtfZsN();
                    this.f6617qkFVOXoBRSAaY = false;
                } catch (Throwable th) {
                    this.f6617qkFVOXoBRSAaY = false;
                    throw th;
                }
            }
            this.f6618oBRSAaY = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Object mo6849fZsNJMl(ViewGroup viewGroup, int i) {
        if (this.f6618oBRSAaY == null) {
            this.f6618oBRSAaY = this.f6615ixm.m6706EcrQTnpuWeU();
        }
        long jM6856xm = m6856xm(i);
        Fragment fragmentM6697hKqkFVOXoB = this.f6615ixm.m6697hKqkFVOXoB(m6846sNJMlCixm(viewGroup.getId(), jM6856xm));
        if (fragmentM6697hKqkFVOXoB != null) {
            this.f6618oBRSAaY.m6922qkFVOXoBRSAaY(fragmentM6697hKqkFVOXoB);
        } else {
            fragmentM6697hKqkFVOXoB = m6851lCixm(i);
            this.f6618oBRSAaY.m6920ixm(viewGroup.getId(), fragmentM6697hKqkFVOXoB, m6846sNJMlCixm(viewGroup.getId(), jM6856xm));
        }
        if (fragmentM6697hKqkFVOXoB != this.f6616jtfZsNJMlC) {
            fragmentM6697hKqkFVOXoB.m6589oBRSAaYbLdHgw(false);
            if (this.f6614RSAaYb == 1) {
                this.f6618oBRSAaY.mo6405DjtfZsNJMl(fragmentM6697hKqkFVOXoB, Lifecycle.State.STARTED);
                return fragmentM6697hKqkFVOXoB;
            }
            fragmentM6697hKqkFVOXoB.m6474GPDjtfZsN(false);
        }
        return fragmentM6697hKqkFVOXoB;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void mo6850EcrQTnpuWeU(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f6616jtfZsNJMlC;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.m6589oBRSAaYbLdHgw(false);
                if (this.f6614RSAaYb == 1) {
                    if (this.f6618oBRSAaY == null) {
                        this.f6618oBRSAaY = this.f6615ixm.m6706EcrQTnpuWeU();
                    }
                    this.f6618oBRSAaY.mo6405DjtfZsNJMl(this.f6616jtfZsNJMlC, Lifecycle.State.STARTED);
                } else {
                    this.f6616jtfZsNJMlC.m6474GPDjtfZsN(false);
                }
            }
            fragment.m6589oBRSAaYbLdHgw(true);
            if (this.f6614RSAaYb == 1) {
                if (this.f6618oBRSAaY == null) {
                    this.f6618oBRSAaY = this.f6615ixm.m6706EcrQTnpuWeU();
                }
                this.f6618oBRSAaY.mo6405DjtfZsNJMl(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.m6474GPDjtfZsN(true);
            }
            this.f6616jtfZsNJMlC = fragment;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public abstract Fragment m6851lCixm(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void mo6852DjtfZsNJMl(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo6853qkFVOXoB(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo6854YbLdHgwGPDjtfZsN(View view, Object obj) {
        return ((Fragment) obj).m6485() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public Parcelable mo6855zyhKq() {
        return null;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long m6856xm(int i) {
        return i;
    }
}
