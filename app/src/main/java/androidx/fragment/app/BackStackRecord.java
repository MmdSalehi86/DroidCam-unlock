package androidx.fragment.app;

import android.util.Log;
import androidx.p002lifecycle.Lifecycle;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f6314lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f6315sNJMlCixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final FragmentManager f6316ixm;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f6317xm;

    public BackStackRecord(FragmentManager fragmentManager) {
        super(fragmentManager.m6787Cixm(), fragmentManager.m6707LdHgwGPDj() != null ? fragmentManager.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP().getClassLoader() : null);
        this.f6317xm = -1;
        this.f6315sNJMlCixm = false;
        this.f6316ixm = fragmentManager;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f6317xm >= 0) {
            sb.append(" #");
            sb.append(this.f6317xm);
        }
        if (this.f6676YbLdHgwGPDjtfZsN != null) {
            sb.append(" ");
            sb.append(this.f6676YbLdHgwGPDjtfZsN);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public FragmentTransaction mo6396DjtfZs(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f6417zyhKq;
        if (fragmentManager == null || fragmentManager == this.f6316ixm) {
            return super.mo6396DjtfZs(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void mo6397fZsNJMl() {
        m6918qkFVOXoB();
        this.f6316ixm.m6731SAaYbLdH(this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public FragmentTransaction mo6398EcrQTnpuWeU(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f6417zyhKq;
        if (fragmentManager == null || fragmentManager == this.f6316ixm) {
            return super.mo6398EcrQTnpuWeU(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo6399lCixm() {
        return m6404sNJMlCixm(true);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m6400VOXoBRSAa() {
        for (int size = this.f6673ixm.size() - 1; size >= 0; size--) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(size);
            Fragment fragment = op.f6683EcrQTnpuWeUzy;
            if (fragment != null) {
                fragment.f6429OXoBRSAa = this.f6315sNJMlCixm;
                fragment.m6511YbLdHgwGPDjtf(true);
                fragment.m6535EcrQTnpuWeU(FragmentManager.m6687ixm(this.f6674puWeUzyhK));
                fragment.m6510xm(this.f6681zyhKqkFVOX, this.f6668EcrQTnpuWeU);
            }
            switch (op.f6688zyhKqkFVOX) {
                case 1:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, true);
                    this.f6316ixm.m6759hKqkFVOXoB(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + op.f6688zyhKqkFVOX);
                case 3:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6704fZsNJMl(fragment);
                    break;
                case 4:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6753MlCixm(fragment);
                    break;
                case 5:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, true);
                    this.f6316ixm.m6768qkFVOXoBRSAaY(fragment);
                    break;
                case 6:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6748RSAaYbLdHgwGP(fragment);
                    break;
                case 7:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, true);
                    this.f6316ixm.m6758EcrQTnpuWeUz(fragment);
                    break;
                case 8:
                    this.f6316ixm.m6771Cixm(null);
                    break;
                case 9:
                    this.f6316ixm.m6771Cixm(fragment);
                    break;
                case 10:
                    this.f6316ixm.m6772fZsNJMlCixm(fragment, op.f6687puWeUzyhK);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Fragment m6401RSAaY(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f6673ixm.size()) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(i);
            int i2 = op.f6688zyhKqkFVOX;
            if (i2 == 1) {
                arrayList.add(op.f6683EcrQTnpuWeUzy);
            } else if (i2 == 2) {
                Fragment fragment3 = op.f6683EcrQTnpuWeUzy;
                int i3 = fragment3.f6450Cixm;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.f6450Cixm == i3) {
                        if (fragment4 == fragment3) {
                            z = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f6673ixm.add(i, new FragmentTransaction.Op(9, fragment4, true));
                                i++;
                                fragment2 = null;
                            }
                            FragmentTransaction.Op op2 = new FragmentTransaction.Op(3, fragment4, true);
                            op2.f6684RSAaYb = op.f6684RSAaYb;
                            op2.f6689jtfZsNJMlC = op.f6689jtfZsNJMlC;
                            op2.f6691oBRSAaY = op.f6691oBRSAaY;
                            op2.f6690qkFVOXoBRSAaY = op.f6690qkFVOXoBRSAaY;
                            this.f6673ixm.add(i, op2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.f6673ixm.remove(i);
                    i--;
                } else {
                    op.f6688zyhKqkFVOX = 1;
                    op.f6686ixm = true;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(op.f6683EcrQTnpuWeUzy);
                Fragment fragment5 = op.f6683EcrQTnpuWeUzy;
                if (fragment5 == fragment2) {
                    this.f6673ixm.add(i, new FragmentTransaction.Op(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(op.f6683EcrQTnpuWeUzy);
            } else if (i2 == 8) {
                this.f6673ixm.add(i, new FragmentTransaction.Op(9, fragment2, true));
                op.f6686ixm = true;
                i++;
                fragment2 = op.f6683EcrQTnpuWeUzy;
            }
            i++;
        }
        return fragment2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Fragment m6402zyhKqkFVO(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f6673ixm.size() - 1; size >= 0; size--) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(size);
            int i = op.f6688zyhKqkFVOX;
            if (i == 1) {
                arrayList.remove(op.f6683EcrQTnpuWeUzy);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(op.f6683EcrQTnpuWeUzy);
                        break;
                    case 7:
                        arrayList.remove(op.f6683EcrQTnpuWeUzy);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = op.f6683EcrQTnpuWeUzy;
                        break;
                    case 10:
                        op.f6685lCixm = op.f6687puWeUzyhK;
                        break;
                }
            } else {
                arrayList.add(op.f6683EcrQTnpuWeUzy);
            }
        }
        return fragment;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m6403lCixm(int i) {
        if (this.f6669lCixm) {
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f6673ixm.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(i2);
                Fragment fragment = op.f6683EcrQTnpuWeUzy;
                if (fragment != null) {
                    fragment.f6433sNJMlCixm += i;
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + op.f6683EcrQTnpuWeUzy + " to " + op.f6683EcrQTnpuWeUzy.f6433sNJMlCixm);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m6404sNJMlCixm(boolean z) {
        if (this.f6314lCixm) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
            m6413AaYbLdHgwGPDjtfZ("  ", printWriter);
            printWriter.close();
        }
        this.f6314lCixm = true;
        if (this.f6669lCixm) {
            this.f6317xm = this.f6316ixm.m6750qkFVOXoB();
        } else {
            this.f6317xm = -1;
        }
        this.f6316ixm.m6702(this, z);
        return this.f6317xm;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public FragmentTransaction mo6405DjtfZsNJMl(Fragment fragment, Lifecycle.State state) {
        if (fragment.f6417zyhKq != this.f6316ixm) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f6316ixm);
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.f6455hKqkFVOX > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        }
        if (state != Lifecycle.State.DESTROYED) {
            return super.mo6405DjtfZsNJMl(fragment, state);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean mo6406RSAaYbLdHgwGP() {
        return this.f6673ixm.isEmpty();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m6407EcrQTnpuWeUz() {
        int size = this.f6673ixm.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(i);
            Fragment fragment = op.f6683EcrQTnpuWeUzy;
            if (fragment != null) {
                fragment.f6429OXoBRSAa = this.f6315sNJMlCixm;
                fragment.m6511YbLdHgwGPDjtf(false);
                fragment.m6535EcrQTnpuWeU(this.f6674puWeUzyhK);
                fragment.m6510xm(this.f6668EcrQTnpuWeU, this.f6681zyhKqkFVOX);
            }
            switch (op.f6688zyhKqkFVOX) {
                case 1:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, false);
                    this.f6316ixm.m6704fZsNJMl(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + op.f6688zyhKqkFVOX);
                case 3:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6759hKqkFVOXoB(fragment);
                    break;
                case 4:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6768qkFVOXoBRSAaY(fragment);
                    break;
                case 5:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, false);
                    this.f6316ixm.m6753MlCixm(fragment);
                    break;
                case 6:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6758EcrQTnpuWeUz(fragment);
                    break;
                case 7:
                    fragment.m6524Cixm(op.f6684RSAaYb, op.f6691oBRSAaY, op.f6689jtfZsNJMlC, op.f6690qkFVOXoBRSAaY);
                    this.f6316ixm.m6797hKqkFVOX(fragment, false);
                    this.f6316ixm.m6748RSAaYbLdHgwGP(fragment);
                    break;
                case 8:
                    this.f6316ixm.m6771Cixm(fragment);
                    break;
                case 9:
                    this.f6316ixm.m6771Cixm(null);
                    break;
                case 10:
                    this.f6316ixm.m6772fZsNJMlCixm(fragment, op.f6685lCixm);
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int mo6408puWeUzyhK() {
        return m6404sNJMlCixm(false);
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", heJnkK.pwHZugVuKfIgF + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f6669lCixm) {
            return true;
        }
        this.f6316ixm.m6713lCixm(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo6410YbLdHgwGPDjtfZsN() {
        m6918qkFVOXoB();
        this.f6316ixm.m6731SAaYbLdH(this, true);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String m6411LdHgwGPDjtfZsNJM() {
        return this.f6676YbLdHgwGPDjtfZsN;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo6412zyhKq(int i, Fragment fragment, String str, int i2) {
        super.mo6412zyhKq(i, fragment, str, i2);
        fragment.f6417zyhKq = this.f6316ixm;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m6413AaYbLdHgwGPDjtfZ(String str, PrintWriter printWriter) {
        m6416hKqkFVOX(str, printWriter, true);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m6414xm() {
        int size = this.f6673ixm.size() - 1;
        while (size >= 0) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(size);
            if (op.f6686ixm) {
                if (op.f6688zyhKqkFVOX == 8) {
                    op.f6686ixm = false;
                    this.f6673ixm.remove(size - 1);
                    size--;
                } else {
                    int i = op.f6683EcrQTnpuWeUzy.f6450Cixm;
                    op.f6688zyhKqkFVOX = 2;
                    op.f6686ixm = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        FragmentTransaction.Op op2 = (FragmentTransaction.Op) this.f6673ixm.get(i2);
                        if (op2.f6686ixm && op2.f6683EcrQTnpuWeUzy.f6450Cixm == i) {
                            this.f6673ixm.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m6415jtfZsNJMlC() {
        if (this.f6670DjtfZsNJMl != null) {
            for (int i = 0; i < this.f6670DjtfZsNJMl.size(); i++) {
                ((Runnable) this.f6670DjtfZsNJMl.get(i)).run();
            }
            this.f6670DjtfZsNJMl = null;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m6416hKqkFVOX(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f6676YbLdHgwGPDjtfZsN);
            printWriter.print(" mIndex=");
            printWriter.print(this.f6317xm);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f6314lCixm);
            if (this.f6674puWeUzyhK != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f6674puWeUzyhK));
            }
            if (this.f6666RSAaYb != 0 || this.f6682oBRSAaY != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6666RSAaYb));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6682oBRSAaY));
            }
            if (this.f6678jtfZsNJMlC != 0 || this.f6679qkFVOXoBRSAaY != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6678jtfZsNJMlC));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6679qkFVOXoBRSAaY));
            }
            if (this.f6665DjtfZs != 0 || this.f6672qkFVOXoB != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6665DjtfZs));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f6672qkFVOXoB);
            }
            if (this.f6677zyhKq != 0 || this.f6671RSAaYbLdHgwGP != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6677zyhKq));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f6671RSAaYbLdHgwGP);
            }
        }
        if (this.f6673ixm.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f6673ixm.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) this.f6673ixm.get(i);
            switch (op.f6688zyhKqkFVOX) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + op.f6688zyhKqkFVOX;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(op.f6683EcrQTnpuWeUzy);
            if (z) {
                if (op.f6684RSAaYb != 0 || op.f6691oBRSAaY != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(op.f6684RSAaYb));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(op.f6691oBRSAaY));
                }
                if (op.f6689jtfZsNJMlC != 0 || op.f6690qkFVOXoBRSAaY != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(op.f6689jtfZsNJMlC));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(op.f6690qkFVOXoBRSAaY));
                }
            }
        }
    }

    public BackStackRecord(BackStackRecord backStackRecord) {
        super(backStackRecord.f6316ixm.m6787Cixm(), backStackRecord.f6316ixm.m6707LdHgwGPDj() != null ? backStackRecord.f6316ixm.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP().getClassLoader() : null, backStackRecord);
        this.f6317xm = -1;
        this.f6315sNJMlCixm = false;
        this.f6316ixm = backStackRecord.f6316ixm;
        this.f6314lCixm = backStackRecord.f6314lCixm;
        this.f6317xm = backStackRecord.f6317xm;
        this.f6315sNJMlCixm = backStackRecord.f6315sNJMlCixm;
    }
}
