package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ListFragment extends Fragment {

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public ListView f6721fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public CharSequence f6722JMlC;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public ListAdapter f6723puWeUzyh;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public View f6724hKqkFVO;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public View f6725zyhKq;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public TextView f6726EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public boolean f6727qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public View f6730x9b5a29ab;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final Handler f6720LdHgwGPDj = new Handler();

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final Runnable f6729HgwGPDjtfZsNJMl = new Runnable() { // from class: androidx.fragment.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListView listView = ListFragment.this.f6721fZsNJMlCix;
            listView.focusableViewAvailable(listView);
        }
    };

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final AdapterView.OnItemClickListener f6728Cixm = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.ListFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            ListFragment.this.m6965zyh((ListView) adapterView, view, i, j);
        }
    };

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public void mo6478sNJMl(View view, Bundle bundle) {
        super.mo6478sNJMl(view, bundle);
        m6962oBRSAaYbL();
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public final void m6962oBRSAaYbL() {
        if (this.f6721fZsNJMlCix != null) {
            return;
        }
        View viewM6485 = m6485();
        if (viewM6485 == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (viewM6485 instanceof ListView) {
            this.f6721fZsNJMlCix = (ListView) viewM6485;
        } else {
            TextView textView = (TextView) viewM6485.findViewById(16711681);
            this.f6726EcrQTnpuWeUzyhK = textView;
            if (textView == null) {
                this.f6724hKqkFVO = viewM6485.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.f6730x9b5a29ab = viewM6485.findViewById(16711682);
            this.f6725zyhKq = viewM6485.findViewById(16711683);
            View viewFindViewById = viewM6485.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.f6721fZsNJMlCix = listView;
            View view = this.f6724hKqkFVO;
            if (view != null) {
                listView.setEmptyView(view);
            } else {
                CharSequence charSequence = this.f6722JMlC;
                if (charSequence != null) {
                    this.f6726EcrQTnpuWeUzyhK.setText(charSequence);
                    this.f6721fZsNJMlCix.setEmptyView(this.f6726EcrQTnpuWeUzyhK);
                }
            }
        }
        this.f6727qkFVOXoBRSAaY = true;
        this.f6721fZsNJMlCix.setOnItemClickListener(this.f6728Cixm);
        ListAdapter listAdapter = this.f6723puWeUzyh;
        if (listAdapter != null) {
            this.f6723puWeUzyh = null;
            m6963xe272e21e(listAdapter);
        } else if (this.f6730x9b5a29ab != null) {
            m6964RSAaYbLdHgwGP(false, false);
        }
        this.f6720LdHgwGPDj.post(this.f6729HgwGPDjtfZsNJMl);
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public void m6963xe272e21e(ListAdapter listAdapter) {
        boolean z = this.f6723puWeUzyh != null;
        this.f6723puWeUzyh = listAdapter;
        ListView listView = this.f6721fZsNJMlCix;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f6727qkFVOXoBRSAaY || z) {
                return;
            }
            m6964RSAaYbLdHgwGP(true, m6574Cixm().getWindowToken() != null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo6456hKqkFVO() {
        this.f6720LdHgwGPDj.removeCallbacks(this.f6729HgwGPDjtfZsNJMl);
        this.f6721fZsNJMlCix = null;
        this.f6727qkFVOXoBRSAaY = false;
        this.f6725zyhKq = null;
        this.f6730x9b5a29ab = null;
        this.f6724hKqkFVO = null;
        this.f6726EcrQTnpuWeUzyhK = null;
        super.mo6456hKqkFVO();
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public final void m6964RSAaYbLdHgwGP(boolean z, boolean z2) {
        m6962oBRSAaYbL();
        View view = this.f6730x9b5a29ab;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f6727qkFVOXoBRSAaY == z) {
            return;
        }
        this.f6727qkFVOXoBRSAaY = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(m6518lCixm(), R.anim.fade_out));
                this.f6725zyhKq.startAnimation(AnimationUtils.loadAnimation(m6518lCixm(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.f6725zyhKq.clearAnimation();
            }
            this.f6730x9b5a29ab.setVisibility(8);
            this.f6725zyhKq.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(m6518lCixm(), R.anim.fade_in));
            this.f6725zyhKq.startAnimation(AnimationUtils.loadAnimation(m6518lCixm(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f6725zyhKq.clearAnimation();
        }
        this.f6730x9b5a29ab.setVisibility(0);
        this.f6725zyhKq.setVisibility(8);
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public void m6965zyh(ListView listView, View view, int i, long j) {
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public View mo6565Cixm(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextM6505gwGPDjtfZsNJ = m6505gwGPDjtfZsNJ();
        FrameLayout frameLayout = new FrameLayout(contextM6505gwGPDjtfZsNJ);
        LinearLayout linearLayout = new LinearLayout(contextM6505gwGPDjtfZsNJ);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextM6505gwGPDjtfZsNJ, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextM6505gwGPDjtfZsNJ);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextM6505gwGPDjtfZsNJ);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextM6505gwGPDjtfZsNJ);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }
}
