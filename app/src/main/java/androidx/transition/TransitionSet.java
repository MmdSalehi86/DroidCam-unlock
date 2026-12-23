package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f15012xm;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public ArrayList f15011AaYbLdH = new ArrayList();

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f15014oBRSAaYb = true;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public boolean f15013qkFVOXoB = false;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f15010fZsNJMlCixm = 0;

    public static class TransitionSetListener extends TransitionListenerAdapter {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public TransitionSet f15018zyhKqkFVOX;

        public TransitionSetListener(TransitionSet transitionSet) {
            this.f15018zyhKqkFVOX = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
            TransitionSet transitionSet = this.f15018zyhKqkFVOX;
            int i = transitionSet.f15012xm - 1;
            transitionSet.f15012xm = i;
            if (i == 0) {
                transitionSet.f15013qkFVOXoB = false;
                transitionSet.m15134OXoBRSAaYbL();
            }
            transition.mo15117Cixm(this);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14990zyhKqkFVOX(Transition transition) {
            TransitionSet transitionSet = this.f15018zyhKqkFVOX;
            if (transitionSet.f15013qkFVOXoB) {
                return;
            }
            transitionSet.m15102AaYbLdH();
            this.f15018zyhKqkFVOX.f15013qkFVOXoB = true;
        }
    }

    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15128MlCixm(View view) {
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15128MlCixm(view);
        }
        return (TransitionSet) super.mo15128MlCixm(view);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo15092RSAaYbLdHg(long j, long j2) {
        long j3;
        long jM15110eUzyhK = m15110eUzyhK();
        long j4 = 0;
        if (this.f14972VOXoBRSAaYb != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > jM15110eUzyhK && j2 > jM15110eUzyhK) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= jM15110eUzyhK && j2 > jM15110eUzyhK)) {
            this.f14965YbLdHgwG = false;
            m15140tfZsNJMlCixm(Transition.TransitionNotification.f14997zyhKqkFVOX, z);
        }
        if (!this.f15014oBRSAaYb) {
            int iM15159yhKqkFVOXoB = m15159yhKqkFVOXoB(j2);
            if (j >= j2) {
                while (true) {
                    if (iM15159yhKqkFVOXoB < this.f15011AaYbLdH.size()) {
                        Transition transition = (Transition) this.f15011AaYbLdH.get(iM15159yhKqkFVOXoB);
                        long j5 = transition.f14971JMlC;
                        j3 = j4;
                        long j6 = j - j5;
                        if (j6 < j3) {
                            break;
                        }
                        transition.mo15092RSAaYbLdHg(j6, j2 - j5);
                        iM15159yhKqkFVOXoB++;
                        j4 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (iM15159yhKqkFVOXoB >= 0) {
                    Transition transition2 = (Transition) this.f15011AaYbLdH.get(iM15159yhKqkFVOXoB);
                    long j7 = transition2.f14971JMlC;
                    long j8 = j - j7;
                    transition2.mo15092RSAaYbLdHg(j8, j2 - j7);
                    if (j8 >= 0) {
                        break;
                    } else {
                        iM15159yhKqkFVOXoB--;
                    }
                }
            }
            if (this.f14972VOXoBRSAaYb != null) {
                if ((j > jM15110eUzyhK || j2 > jM15110eUzyhK) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > jM15110eUzyhK) {
                    this.f14965YbLdHgwG = true;
                }
                m15140tfZsNJMlCixm(Transition.TransitionNotification.f14994EcrQTnpuWeUzy, z);
            }
        }
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15092RSAaYbLdHg(j, j2);
        }
        j3 = j4;
        if (this.f14972VOXoBRSAaYb != null) {
            if (j > jM15110eUzyhK) {
                return;
            } else {
                return;
            }
            if (j > jM15110eUzyhK) {
                this.f14965YbLdHgwG = true;
            }
            m15140tfZsNJMlCixm(Transition.TransitionNotification.f14994EcrQTnpuWeUzy, z);
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final int m15159yhKqkFVOXoB(long j) {
        for (int i = 1; i < this.f15011AaYbLdH.size(); i++) {
            if (((Transition) this.f15011AaYbLdH.get(i)).f14971JMlC > j) {
                return i - 1;
            }
        }
        return this.f15011AaYbLdH.size() - 1;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        if (m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
            ArrayList arrayList = this.f15011AaYbLdH;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
                    transition.mo14971DjtfZs(transitionValues);
                    transitionValues.f15024ixm.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public void mo15093hKqkFVOXoB(PathMotion pathMotion) {
        super.mo15093hKqkFVOXoB(pathMotion);
        this.f15010fZsNJMlCixm |= 4;
        if (this.f15011AaYbLdH != null) {
            for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
                ((Transition) this.f15011AaYbLdH.get(i)).mo15093hKqkFVOXoB(pathMotion);
            }
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public TransitionSet m15160fZsNJMlCixm(Transition transition) {
        m15166sNJMlC(transition);
        long j = this.f14949VOXoBRSAa;
        if (j >= 0) {
            transition.mo15108kFVOXoBRSAaY(j);
        }
        if ((this.f15010fZsNJMlCixm & 1) != 0) {
            transition.mo15095EcrQTnpuW(m15133xm());
        }
        if ((this.f15010fZsNJMlCixm & 2) != 0) {
            transition.mo15142jtfZsNJMl(m15104VOXoBRSAa());
        }
        if ((this.f15010fZsNJMlCixm & 4) != 0) {
            transition.mo15093hKqkFVOXoB(m15143hKqkFVOX());
        }
        if ((this.f15010fZsNJMlCixm & 8) != 0) {
            transition.mo15135JMlC(m15109lCixm());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public void mo15096() {
        this.f14941RSAaYbLdHg = 0L;
        TransitionListenerAdapter transitionListenerAdapter = new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.2
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public void mo14991jtfZsNJMlC(Transition transition) {
                TransitionSet.this.f15011AaYbLdH.remove(transition);
                if (TransitionSet.this.mo15098xb13f1487()) {
                    return;
                }
                TransitionSet.this.m15140tfZsNJMlCixm(Transition.TransitionNotification.f14996ixm, false);
                TransitionSet transitionSet = TransitionSet.this;
                transitionSet.f14965YbLdHgwG = true;
                transitionSet.m15140tfZsNJMlCixm(Transition.TransitionNotification.f14994EcrQTnpuWeUzy, false);
            }
        };
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            Transition transition = (Transition) this.f15011AaYbLdH.get(i);
            transition.mo15125zyhKqkFVOX(transitionListenerAdapter);
            transition.mo15096();
            long jM15110eUzyhK = transition.m15110eUzyhK();
            if (this.f15014oBRSAaYb) {
                this.f14941RSAaYbLdHg = Math.max(this.f14941RSAaYbLdHg, jM15110eUzyhK);
            } else {
                long j = this.f14941RSAaYbLdHg;
                transition.f14971JMlC = j;
                this.f14941RSAaYbLdHg = j + jM15110eUzyhK;
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public boolean mo15098xb13f1487() {
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            if (((Transition) this.f15011AaYbLdH.get(i)).mo15098xb13f1487()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15095EcrQTnpuW(TimeInterpolator timeInterpolator) {
        this.f15010fZsNJMlCixm |= 1;
        ArrayList arrayList = this.f15011AaYbLdH;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.f15011AaYbLdH.get(i)).mo15095EcrQTnpuW(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo15095EcrQTnpuW(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public void mo15099Cixm() {
        if (this.f15011AaYbLdH.isEmpty()) {
            m15102AaYbLdH();
            m15134OXoBRSAaYbL();
            return;
        }
        m15162puWeUzyh();
        int i = 0;
        if (this.f15014oBRSAaYb) {
            ArrayList arrayList = this.f15011AaYbLdH;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Transition) obj).mo15099Cixm();
            }
            return;
        }
        for (int i2 = 1; i2 < this.f15011AaYbLdH.size(); i2++) {
            Transition transition = (Transition) this.f15011AaYbLdH.get(i2 - 1);
            final Transition transition2 = (Transition) this.f15011AaYbLdH.get(i2);
            transition.mo15125zyhKqkFVOX(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public void mo14987RSAaYb(Transition transition3) {
                    transition2.mo15099Cixm();
                    transition3.mo15117Cixm(this);
                }
            });
        }
        Transition transition3 = (Transition) this.f15011AaYbLdH.get(0);
        if (transition3 != null) {
            transition3.mo15099Cixm();
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo15101lCixm(TransitionValues transitionValues) {
        super.mo15101lCixm(transitionValues);
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15101lCixm(transitionValues);
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m15162puWeUzyh() {
        TransitionSetListener transitionSetListener = new TransitionSetListener(this);
        ArrayList arrayList = this.f15011AaYbLdH;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Transition) obj).mo15125zyhKqkFVOX(transitionSetListener);
        }
        this.f15012xm = this.f15011AaYbLdH.size();
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public void mo15111SAaYbLdH(View view) {
        super.mo15111SAaYbLdH(view);
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15111SAaYbLdH(view);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f15011AaYbLdH = new ArrayList();
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m15166sNJMlC(((Transition) this.f15011AaYbLdH.get(i)).clone());
        }
        return transitionSet;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public Transition m15163HgwGPDjtf(int i) {
        if (i < 0 || i >= this.f15011AaYbLdH.size()) {
            return null;
        }
        return (Transition) this.f15011AaYbLdH.get(i);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15125zyhKqkFVOX(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.mo15125zyhKqkFVOX(transitionListener);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo15123YbLdHgwG(View view) {
        super.mo15123YbLdHgwG(view);
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15123YbLdHgwG(view);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15090EcrQTnpuWeUzy(View view) {
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15090EcrQTnpuWeUzy(view);
        }
        return (TransitionSet) super.mo15090EcrQTnpuWeUzy(view);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m15166sNJMlC(Transition transition) {
        this.f15011AaYbLdH.add(transition);
        transition.f14972VOXoBRSAaYb = this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15097x30d4d93a(long j) {
        return (TransitionSet) super.mo15097x30d4d93a(j);
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public TransitionSet m15168HgwGPDjtfZsNJMl(int i) {
        if (i == 0) {
            this.f15014oBRSAaYb = true;
            return this;
        }
        if (i == 1) {
            this.f15014oBRSAaYb = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        if (m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
            ArrayList arrayList = this.f15011AaYbLdH;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
                    transition.mo14975qkFVOXoBRSAaY(transitionValues);
                    transitionValues.f15024ixm.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public void mo15135JMlC(Transition.EpicenterCallback epicenterCallback) {
        super.mo15135JMlC(epicenterCallback);
        this.f15010fZsNJMlCixm |= 8;
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15135JMlC(epicenterCallback);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15117Cixm(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.mo15117Cixm(transitionListener);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet mo15108kFVOXoBRSAaY(long j) {
        ArrayList arrayList;
        super.mo15108kFVOXoBRSAaY(j);
        if (this.f14949VOXoBRSAa >= 0 && (arrayList = this.f15011AaYbLdH) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.f15011AaYbLdH.get(i)).mo15108kFVOXoBRSAaY(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo15136zyhKqkFVOX(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList arrayList, ArrayList arrayList2) {
        long jM15107zyhKqkFVO = m15107zyhKqkFVO();
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) this.f15011AaYbLdH.get(i);
            if (jM15107zyhKqkFVO > 0 && (this.f15014oBRSAaYb || i == 0)) {
                long jM15107zyhKqkFVO2 = transition.m15107zyhKqkFVO();
                if (jM15107zyhKqkFVO2 > 0) {
                    transition.mo15097x30d4d93a(jM15107zyhKqkFVO2 + jM15107zyhKqkFVO);
                } else {
                    transition.mo15097x30d4d93a(jM15107zyhKqkFVO);
                }
            }
            transition.mo15136zyhKqkFVOX(viewGroup, transitionValuesMaps, transitionValuesMaps2, arrayList, arrayList2);
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public int m15171oBRSAaYbLdHgwGPD() {
        return this.f15011AaYbLdH.size();
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public String mo15141oBRSAaYb(String str) {
        String strMo15141oBRSAaYb = super.mo15141oBRSAaYb(str);
        for (int i = 0; i < this.f15011AaYbLdH.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMo15141oBRSAaYb);
            sb.append("\n");
            sb.append(((Transition) this.f15011AaYbLdH.get(i)).mo15141oBRSAaYb(str + "  "));
            strMo15141oBRSAaYb = sb.toString();
        }
        return strMo15141oBRSAaYb;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo15142jtfZsNJMl(TransitionPropagation transitionPropagation) {
        super.mo15142jtfZsNJMl(transitionPropagation);
        this.f15010fZsNJMlCixm |= 2;
        int size = this.f15011AaYbLdH.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.f15011AaYbLdH.get(i)).mo15142jtfZsNJMl(transitionPropagation);
        }
    }
}
