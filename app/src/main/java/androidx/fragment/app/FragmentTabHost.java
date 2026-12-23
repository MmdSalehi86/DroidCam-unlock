package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.TabHost;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public FragmentManager f6651VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f6652RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f6653zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Context f6654EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public TabHost.OnTabChangeListener f6655LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public TabInfo f6656jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayList f6657hKqkFVOX;

    public static class DummyTabFactory implements TabHost.TabContentFactory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f6658zyhKqkFVOX;

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f6658zyhKqkFVOX);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.fragment.app.FragmentTabHost.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public String f6659hKqkFVOX;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f6659hKqkFVOX + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f6659hKqkFVOX);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f6659hKqkFVOX = parcel.readString();
        }
    }

    public static final class TabInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Class f6660EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Fragment f6661RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Bundle f6662ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f6663zyhKqkFVOX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f6657hKqkFVOX.size();
        FragmentTransaction fragmentTransactionM6706EcrQTnpuWeU = null;
        for (int i = 0; i < size; i++) {
            TabInfo tabInfo = (TabInfo) this.f6657hKqkFVOX.get(i);
            Fragment fragmentM6697hKqkFVOXoB = this.f6651VOXoBRSAa.m6697hKqkFVOXoB(tabInfo.f6663zyhKqkFVOX);
            tabInfo.f6661RSAaYb = fragmentM6697hKqkFVOXoB;
            if (fragmentM6697hKqkFVOXoB != null && !fragmentM6697hKqkFVOXoB.m6475RSAaYbLdHg()) {
                if (tabInfo.f6663zyhKqkFVOX.equals(currentTabTag)) {
                    this.f6656jtfZsNJMlC = tabInfo;
                } else {
                    if (fragmentTransactionM6706EcrQTnpuWeU == null) {
                        fragmentTransactionM6706EcrQTnpuWeU = this.f6651VOXoBRSAa.m6706EcrQTnpuWeU();
                    }
                    fragmentTransactionM6706EcrQTnpuWeU.mo6396DjtfZs(tabInfo.f6661RSAaYb);
                }
            }
        }
        this.f6653zyhKqkFVO = true;
        FragmentTransaction fragmentTransactionM6913zyhKqkFVOX = m6913zyhKqkFVOX(currentTabTag, fragmentTransactionM6706EcrQTnpuWeU);
        if (fragmentTransactionM6913zyhKqkFVOX != null) {
            fragmentTransactionM6913zyhKqkFVOX.mo6408puWeUzyhK();
            this.f6651VOXoBRSAa.m6691RSAaYbLdHg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6653zyhKqkFVO = false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f6659hKqkFVOX);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6659hKqkFVOX = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        FragmentTransaction fragmentTransactionM6913zyhKqkFVOX;
        if (this.f6653zyhKqkFVO && (fragmentTransactionM6913zyhKqkFVOX = m6913zyhKqkFVOX(str, null)) != null) {
            fragmentTransactionM6913zyhKqkFVOX.mo6408puWeUzyhK();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f6655LdHgwGPDjtfZsNJM;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f6655LdHgwGPDjtfZsNJM = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TabInfo m6912EcrQTnpuWeUzy(String str) {
        int size = this.f6657hKqkFVOX.size();
        for (int i = 0; i < size; i++) {
            TabInfo tabInfo = (TabInfo) this.f6657hKqkFVOX.get(i);
            if (tabInfo.f6663zyhKqkFVOX.equals(str)) {
                return tabInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FragmentTransaction m6913zyhKqkFVOX(String str, FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        TabInfo tabInfoM6912EcrQTnpuWeUzy = m6912EcrQTnpuWeUzy(str);
        if (this.f6656jtfZsNJMlC != tabInfoM6912EcrQTnpuWeUzy) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f6651VOXoBRSAa.m6706EcrQTnpuWeU();
            }
            TabInfo tabInfo = this.f6656jtfZsNJMlC;
            if (tabInfo != null && (fragment = tabInfo.f6661RSAaYb) != null) {
                fragmentTransaction.mo6396DjtfZs(fragment);
            }
            if (tabInfoM6912EcrQTnpuWeUzy != null) {
                Fragment fragment2 = tabInfoM6912EcrQTnpuWeUzy.f6661RSAaYb;
                if (fragment2 == null) {
                    Fragment fragmentMo6653zyhKqkFVOX = this.f6651VOXoBRSAa.m6787Cixm().mo6653zyhKqkFVOX(this.f6654EcrQTnpuWeUz.getClassLoader(), tabInfoM6912EcrQTnpuWeUzy.f6660EcrQTnpuWeUzy.getName());
                    tabInfoM6912EcrQTnpuWeUzy.f6661RSAaYb = fragmentMo6653zyhKqkFVOX;
                    fragmentMo6653zyhKqkFVOX.m6489x6321fc81(tabInfoM6912EcrQTnpuWeUzy.f6662ixm);
                    fragmentTransaction.m6920ixm(this.f6652RSAaY, tabInfoM6912EcrQTnpuWeUzy.f6661RSAaYb, tabInfoM6912EcrQTnpuWeUzy.f6663zyhKqkFVOX);
                } else {
                    fragmentTransaction.m6922qkFVOXoBRSAaY(fragment2);
                }
            }
            this.f6656jtfZsNJMlC = tabInfoM6912EcrQTnpuWeUzy;
        }
        return fragmentTransaction;
    }
}
