package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.p000activity.ComponentDialog;
import androidx.p002lifecycle.C0149ViewTreeViewModelStoreOwner;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.Observer;

/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public boolean f6380lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public Handler f6381LdHgwGPDj;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public boolean f6384JMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public Dialog f6386tfZsNJ;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public boolean f6390EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public boolean f6394fZsNJMl;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public Runnable f6393HgwGPDjtfZsNJMl = new Runnable() { // from class: androidx.fragment.app.DialogFragment.1
        @Override // java.lang.Runnable
        public void run() {
            DialogFragment.this.f6385puWeUzyh.onDismiss(DialogFragment.this.f6386tfZsNJ);
        }
    };

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public DialogInterface.OnCancelListener f6392Cixm = new DialogInterface.OnCancelListener() { // from class: androidx.fragment.app.DialogFragment.2
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogFragment.this.f6386tfZsNJ != null) {
                DialogFragment dialogFragment = DialogFragment.this;
                dialogFragment.onCancel(dialogFragment.f6386tfZsNJ);
            }
        }
    };

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public DialogInterface.OnDismissListener f6385puWeUzyh = new DialogInterface.OnDismissListener() { // from class: androidx.fragment.app.DialogFragment.3
        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogFragment.this.f6386tfZsNJ != null) {
                DialogFragment dialogFragment = DialogFragment.this;
                dialogFragment.onDismiss(dialogFragment.f6386tfZsNJ);
            }
        }
    };

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public int f6383fZsNJMlCix = 0;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public int f6387hKqkFVO = 0;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public boolean f6389EcrQTnpuWeUzyhK = true;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public boolean f6395x9b5a29ab = true;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public int f6388zyhKq = -1;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public Observer f6391qkFVOXoBRSAaY = new Observer<LifecycleOwner>() { // from class: androidx.fragment.app.DialogFragment.4
        @Override // androidx.p002lifecycle.Observer
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6468EcrQTnpuWeUzy(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner == null || !DialogFragment.this.f6395x9b5a29ab) {
                return;
            }
            View viewM6574Cixm = DialogFragment.this.m6574Cixm();
            if (viewM6574Cixm.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogFragment.this.f6386tfZsNJ != null) {
                if (FragmentManager.m6685fZsNJMl(3)) {
                    Log.d("FragmentManager", JmghxPSwNM.WBCScyYXBKMM + this + " setting the content view on " + DialogFragment.this.f6386tfZsNJ);
                }
                DialogFragment.this.f6386tfZsNJ.setContentView(viewM6574Cixm);
            }
        }
    };

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public boolean f6382kFVOXoB = false;

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh */
    public void mo470TnpuWeUzyh(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void mo6447GPDjtfZsNJMl() {
        super.mo6447GPDjtfZsNJMl();
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void mo6448yhKqkFVOX(Bundle bundle) {
        super.mo6448yhKqkFVOX(bundle);
        this.f6381LdHgwGPDj = new Handler();
        this.f6395x9b5a29ab = this.f6450Cixm == 0;
        if (bundle != null) {
            this.f6383fZsNJMlCix = bundle.getInt("android:style", 0);
            this.f6387hKqkFVO = bundle.getInt("android:theme", 0);
            this.f6389EcrQTnpuWeUzyhK = bundle.getBoolean("android:cancelable", true);
            this.f6395x9b5a29ab = bundle.getBoolean("android:showsDialog", this.f6395x9b5a29ab);
            this.f6388zyhKq = bundle.getInt("android:backStackId", -1);
        }
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public int m6449YbLdHgwGPDjtfZ() {
        return this.f6387hKqkFVO;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void mo6450fZsNJMlCixm(Bundle bundle) {
        super.mo6450fZsNJMlCixm(bundle);
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public void m6451oBRSAaYb(boolean z) {
        this.f6395x9b5a29ab = z;
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public final void m6452tfZsNJM(Bundle bundle) {
        if (this.f6395x9b5a29ab && !this.f6382kFVOXoB) {
            try {
                this.f6384JMlC = true;
                Dialog dialogMo471XoB = mo471XoB(bundle);
                this.f6386tfZsNJ = dialogMo471XoB;
                if (this.f6395x9b5a29ab) {
                    mo470TnpuWeUzyh(dialogMo471XoB, this.f6383fZsNJMlCix);
                    Context contextM6518lCixm = m6518lCixm();
                    if (contextM6518lCixm instanceof Activity) {
                        this.f6386tfZsNJ.setOwnerActivity((Activity) contextM6518lCixm);
                    }
                    this.f6386tfZsNJ.setCancelable(this.f6389EcrQTnpuWeUzyhK);
                    this.f6386tfZsNJ.setOnCancelListener(this.f6392Cixm);
                    this.f6386tfZsNJ.setOnDismissListener(this.f6385puWeUzyh);
                    this.f6382kFVOXoB = true;
                } else {
                    this.f6386tfZsNJ = null;
                }
            } finally {
                this.f6384JMlC = false;
            }
        }
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public boolean m6453x28790d1() {
        return this.f6382kFVOXoB;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public void mo6454NJMlC(Bundle bundle) {
        Bundle bundle2;
        super.mo6454NJMlC(bundle);
        if (this.f6386tfZsNJ == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f6386tfZsNJ.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public final Dialog m6455Cixm() {
        Dialog dialogM6458gwGPDjtfZsNJM = m6458gwGPDjtfZsNJM();
        if (dialogM6458gwGPDjtfZsNJM != null) {
            return dialogM6458gwGPDjtfZsNJM;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void mo6456hKqkFVO() {
        super.mo6456hKqkFVO();
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            this.f6380lCixm = true;
            dialog.setOnDismissListener(null);
            this.f6386tfZsNJ.dismiss();
            if (!this.f6394fZsNJMl) {
                onDismiss(this.f6386tfZsNJ);
            }
            this.f6386tfZsNJ = null;
            this.f6382kFVOXoB = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public void mo6457xb182ba07(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo6457xb182ba07(layoutInflater, viewGroup, bundle);
        if (this.f6414Cixm != null || this.f6386tfZsNJ == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f6386tfZsNJ.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public Dialog m6458gwGPDjtfZsNJM() {
        return this.f6386tfZsNJ;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
        super.mo6459RSAaYbLdHgwGPDjt(bundle);
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f6383fZsNJMlCix;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f6387hKqkFVO;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f6389EcrQTnpuWeUzyhK;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f6395x9b5a29ab;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f6388zyhKq;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public final void m6460RSAaYbLdHgwGP(boolean z, boolean z2, boolean z3) {
        if (this.f6394fZsNJMl) {
            return;
        }
        this.f6394fZsNJMl = true;
        this.f6390EcrQTnpuWeUzy = false;
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f6386tfZsNJ.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.f6381LdHgwGPDj.getLooper()) {
                    onDismiss(this.f6386tfZsNJ);
                } else {
                    this.f6381LdHgwGPDj.post(this.f6393HgwGPDjtfZsNJMl);
                }
            }
        }
        this.f6380lCixm = true;
        if (this.f6388zyhKq >= 0) {
            if (z3) {
                m6542Cixm().m6799OXoBRSAaYbLdHg(this.f6388zyhKq, 1);
            } else {
                m6542Cixm().m6788DjtfZsNJ(this.f6388zyhKq, 1, z);
            }
            this.f6388zyhKq = -1;
            return;
        }
        FragmentTransaction fragmentTransactionM6706EcrQTnpuWeU = m6542Cixm().m6706EcrQTnpuWeU();
        fragmentTransactionM6706EcrQTnpuWeU.m6919ixm(true);
        fragmentTransactionM6706EcrQTnpuWeU.mo6398EcrQTnpuWeU(this);
        if (z3) {
            fragmentTransactionM6706EcrQTnpuWeU.mo6397fZsNJMl();
        } else if (z) {
            fragmentTransactionM6706EcrQTnpuWeU.mo6399lCixm();
        } else {
            fragmentTransactionM6706EcrQTnpuWeU.mo6408puWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public View m6461puWeUzyhKqkFVO(int i) {
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void mo6462EcrQTnpuWeUzyhK() {
        super.mo6462EcrQTnpuWeUzyhK();
        if (!this.f6390EcrQTnpuWeUzy && !this.f6394fZsNJMl) {
            this.f6394fZsNJMl = true;
        }
        m6537Cixm().mo7128zyhKq(this.f6391qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public void mo6463oBRS(FragmentManager fragmentManager, String str) {
        this.f6394fZsNJMl = false;
        this.f6390EcrQTnpuWeUzy = true;
        FragmentTransaction fragmentTransactionM6706EcrQTnpuWeU = fragmentManager.m6706EcrQTnpuWeU();
        fragmentTransactionM6706EcrQTnpuWeU.m6919ixm(true);
        fragmentTransactionM6706EcrQTnpuWeU.m6925oBRSAaY(this, str);
        fragmentTransactionM6706EcrQTnpuWeU.mo6408puWeUzyhK();
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public void mo6464() {
        super.mo6464();
        Dialog dialog = this.f6386tfZsNJ;
        if (dialog != null) {
            this.f6380lCixm = false;
            dialog.show();
            View decorView = this.f6386tfZsNJ.getWindow().getDecorView();
            androidx.p002lifecycle.View.m7230zyhKqkFVOX(decorView, this);
            C0149ViewTreeViewModelStoreOwner.m7233zyhKqkFVOX(decorView, this);
            androidx.p003savedstate.View.m14921zyhKqkFVOX(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public FragmentContainer mo6465qkFVOXoBRSAaY() {
        final FragmentContainer fragmentContainerMo6465qkFVOXoBRSAaY = super.mo6465qkFVOXoBRSAaY();
        return new FragmentContainer() { // from class: androidx.fragment.app.DialogFragment.5
            @Override // androidx.fragment.app.FragmentContainer
            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public boolean mo6470fZsNJMl() {
                return fragmentContainerMo6465qkFVOXoBRSAaY.mo6470fZsNJMl() || DialogFragment.this.m6453x28790d1();
            }

            @Override // androidx.fragment.app.FragmentContainer
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public View mo6471qkFVOXoBRSAaY(int i) {
                return fragmentContainerMo6465qkFVOXoBRSAaY.mo6470fZsNJMl() ? fragmentContainerMo6465qkFVOXoBRSAaY.mo6471qkFVOXoBRSAaY(i) : DialogFragment.this.m6461puWeUzyhKqkFVO(i);
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public void mo6466oBRSAaYbLdHgwGPD(Context context) {
        super.mo6466oBRSAaYbLdHgwGPD(context);
        m6537Cixm().m7122fZsNJMl(this.f6391qkFVOXoBRSAaY);
        if (this.f6390EcrQTnpuWeUzy) {
            return;
        }
        this.f6394fZsNJMl = false;
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ */
    public Dialog mo471XoB(Bundle bundle) {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new ComponentDialog(m6505gwGPDjtfZsNJ(), m6449YbLdHgwGPDjtfZ());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public LayoutInflater mo6467x9b5a29ab(Bundle bundle) {
        LayoutInflater layoutInflaterMo6467x9b5a29ab = super.mo6467x9b5a29ab(bundle);
        if (this.f6395x9b5a29ab && !this.f6384JMlC) {
            m6452tfZsNJM(bundle);
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f6386tfZsNJ;
            if (dialog != null) {
                return layoutInflaterMo6467x9b5a29ab.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.m6685fZsNJMl(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f6395x9b5a29ab) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterMo6467x9b5a29ab;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterMo6467x9b5a29ab;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f6380lCixm) {
            return;
        }
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d(JmghxPSwNM.bHiwOhAvWiDd, "onDismiss called for DialogFragment " + this);
        }
        m6460RSAaYbLdHgwGP(true, true, false);
    }
}
