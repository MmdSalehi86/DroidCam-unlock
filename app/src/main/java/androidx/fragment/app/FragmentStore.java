package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class FragmentStore {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public FragmentManagerViewModel f6648RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f6650zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HashMap f6647EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final HashMap f6649ixm = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m6884EcrQTnpuWeUzy() {
        this.f6647EcrQTnpuWeUzy.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public List m6885DjtfZs() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.m6875YbLdHgwGPDjtfZsN());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6886RSAaYb(int i) {
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                fragmentStateManager.m6866lCixm(i);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m6887fZsNJMl(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f6440zyhK;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f6650zyhKqkFVOX.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = (Fragment) this.f6650zyhKqkFVOX.get(i);
            if (fragment2.f6440zyhK == viewGroup && (view2 = fragment2.f6414Cixm) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f6650zyhKqkFVOX.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f6650zyhKqkFVOX.get(iIndexOf);
            if (fragment3.f6440zyhK == viewGroup && (view = fragment3.f6414Cixm) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public FragmentManagerViewModel m6888EcrQTnpuWeU() {
        return this.f6648RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Fragment m6889lCixm(String str) {
        Fragment fragmentM6488fZsNJMl;
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null && (fragmentM6488fZsNJMl = fragmentStateManager.m6875YbLdHgwGPDjtfZsN().m6488fZsNJMl(str)) != null) {
                return fragmentM6488fZsNJMl;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m6890VOXoBRSAa(FragmentManagerViewModel fragmentManagerViewModel) {
        this.f6648RSAaYb = fragmentManagerViewModel;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public FragmentState m6891RSAaY(String str, FragmentState fragmentState) {
        return fragmentState != null ? (FragmentState) this.f6649ixm.put(str, fragmentState) : (FragmentState) this.f6649ixm.remove(str);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m6892lCixm(Fragment fragment) {
        synchronized (this.f6650zyhKqkFVOX) {
            this.f6650zyhKqkFVOX.remove(fragment);
        }
        fragment.f6422XoBRSAaYbLdHgw = false;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m6893sNJMlCixm(List list) {
        this.f6650zyhKqkFVOX.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentM6905jtfZsNJMlC = m6905jtfZsNJMlC(str);
                if (fragmentM6905jtfZsNJMlC == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM6905jtfZsNJMlC);
                }
                m6901zyhKqkFVOX(fragmentM6905jtfZsNJMlC);
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m6894DjtfZsNJMl(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
        if (fragmentM6875YbLdHgwGPDjtfZsN.f6403vIEcrQTnpuWeU) {
            this.f6648RSAaYb.m6833EcrQTnpuWeU(fragmentM6875YbLdHgwGPDjtfZsN);
        }
        if (((FragmentStateManager) this.f6647EcrQTnpuWeUzy.put(fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC, null)) != null && FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM6875YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public List m6895RSAaYbLdHgwGP() {
        ArrayList arrayList;
        if (this.f6650zyhKqkFVOX.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f6650zyhKqkFVOX) {
            arrayList = new ArrayList(this.f6650zyhKqkFVOX);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ArrayList m6896qkFVOXoB() {
        return new ArrayList(this.f6649ixm.values());
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m6897ixm() {
        ArrayList arrayList = this.f6650zyhKqkFVOX;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            FragmentStateManager fragmentStateManager = (FragmentStateManager) this.f6647EcrQTnpuWeUzy.get(((Fragment) obj).f6449jtfZsNJMlC);
            if (fragmentStateManager != null) {
                fragmentStateManager.m6870qkFVOXoB();
            }
        }
        for (FragmentStateManager fragmentStateManager2 : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager2 != null) {
                fragmentStateManager2.m6870qkFVOXoB();
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager2.m6875YbLdHgwGPDjtfZsN();
                if (fragmentM6875YbLdHgwGPDjtfZsN.f6425eUzyhK && !fragmentM6875YbLdHgwGPDjtfZsN.m6575JMlC()) {
                    if (fragmentM6875YbLdHgwGPDjtfZsN.f6429OXoBRSAa && !this.f6649ixm.containsKey(fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC)) {
                        fragmentStateManager2.m6868DjtfZsNJMl();
                    }
                    m6894DjtfZsNJMl(fragmentStateManager2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m6898ixm(String str) {
        return this.f6647EcrQTnpuWeUzy.get(str) != null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Fragment m6900puWeUzyhK(String str) {
        if (str != null) {
            for (int size = this.f6650zyhKqkFVOX.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f6650zyhKqkFVOX.get(size);
                if (fragment != null && str.equals(fragment.f6420LdHgwGPDjtfZ)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                if (str.equals(fragmentM6875YbLdHgwGPDjtfZsN.f6420LdHgwGPDjtfZ)) {
                    return fragmentM6875YbLdHgwGPDjtfZsN;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m6901zyhKqkFVOX(Fragment fragment) {
        if (this.f6650zyhKqkFVOX.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f6650zyhKqkFVOX) {
            this.f6650zyhKqkFVOX.add(fragment);
        }
        fragment.f6422XoBRSAaYbLdHgw = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public List m6902YbLdHgwGPDjtfZsN() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public FragmentStateManager m6903zyhKq(String str) {
        return (FragmentStateManager) this.f6647EcrQTnpuWeUzy.get(str);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m6904AaYbLdHgwGPDjtfZ(ArrayList arrayList) {
        this.f6649ixm.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            FragmentState fragmentState = (FragmentState) obj;
            this.f6649ixm.put(fragmentState.f6628EcrQTnpuWeUz, fragmentState);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Fragment m6905jtfZsNJMlC(String str) {
        FragmentStateManager fragmentStateManager = (FragmentStateManager) this.f6647EcrQTnpuWeUzy.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m6906xm() {
        this.f6647EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Fragment m6907qkFVOXoBRSAaY(int i) {
        for (int size = this.f6650zyhKqkFVOX.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f6650zyhKqkFVOX.get(size);
            if (fragment != null && fragment.f6444ixm == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                if (fragmentM6875YbLdHgwGPDjtfZsN.f6444ixm == i) {
                    return fragmentM6875YbLdHgwGPDjtfZsN;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m6908OXoBRSAaYbL(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
        if (m6898ixm(fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC)) {
            return;
        }
        this.f6647EcrQTnpuWeUzy.put(fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC, fragmentStateManager);
        if (fragmentM6875YbLdHgwGPDjtfZsN.f6411) {
            if (fragmentM6875YbLdHgwGPDjtfZsN.f6403vIEcrQTnpuWeU) {
                this.f6648RSAaYb.m6840jtfZsNJMlC(fragmentM6875YbLdHgwGPDjtfZsN);
            } else {
                this.f6648RSAaYb.m6833EcrQTnpuWeU(fragmentM6875YbLdHgwGPDjtfZsN);
            }
            fragmentM6875YbLdHgwGPDjtfZsN.f6411 = false;
        }
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM6875YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public FragmentState m6909zyhKqkFVOX(String str) {
        return (FragmentState) this.f6649ixm.get(str);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ArrayList m6911hKqkFVOX() {
        ArrayList arrayList = new ArrayList(this.f6647EcrQTnpuWeUzy.size());
        for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                fragmentStateManager.m6868DjtfZsNJMl();
                arrayList.add(fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC);
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM6875YbLdHgwGPDjtfZsN + ": " + fragmentM6875YbLdHgwGPDjtfZsN.f6436EcrQTnpuWeUz);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ArrayList m6899EcrQTnpuWeUz() {
        synchronized (this.f6650zyhKqkFVOX) {
            try {
                if (this.f6650zyhKqkFVOX.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f6650zyhKqkFVOX.size());
                ArrayList arrayList2 = this.f6650zyhKqkFVOX;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.f6449jtfZsNJMlC);
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", DkmxfR.BWrekCNXbS + fragment.f6449jtfZsNJMlC + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6910oBRSAaY(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f6647EcrQTnpuWeUzy.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : this.f6647EcrQTnpuWeUzy.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                    printWriter.println(fragmentM6875YbLdHgwGPDjtfZsN);
                    fragmentM6875YbLdHgwGPDjtfZsN.mo6552puWeUzyhK(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f6650zyhKqkFVOX.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = (Fragment) this.f6650zyhKqkFVOX.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(SpZuYIVeht.NoJdDfavdTFg);
                printWriter.println(fragment.toString());
            }
        }
    }
}
