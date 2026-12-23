package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.SparseArrayCompat;
import androidx.core.util.DebugUtils;
import androidx.loader.content.Loader;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.MutableLiveData;
import androidx.p002lifecycle.Observer;
import androidx.p002lifecycle.ViewModel;
import androidx.p002lifecycle.ViewModelProvider;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.viewmodel.CreationExtras;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC1261tq;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
class LoaderManagerImpl extends LoaderManager {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean f7033ixm = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LoaderViewModel f7034EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LifecycleOwner f7035zyhKqkFVOX;

    public static class LoaderInfo<D> extends MutableLiveData<D> implements Loader.OnLoadCompleteListener<D> {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final int f7036DjtfZs;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public LoaderObserver f7037EcrQTnpuWeU;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public LifecycleOwner f7038RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final Bundle f7039qkFVOXoB;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final Loader f7040zyhKq;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public Loader f7041zyhKqkFVOX;

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f7036DjtfZs);
            sb.append(" : ");
            DebugUtils.m4729zyhKqkFVOX(this.f7040zyhKq, sb);
            sb.append("}}");
            return sb.toString();
        }

        @Override // androidx.p002lifecycle.LiveData
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo7120DjtfZs() {
            if (LoaderManagerImpl.f7033ixm) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f7040zyhKq.m7287sNJMlCixm();
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Loader m7248EcrQTnpuWeU(boolean z) {
            if (LoaderManagerImpl.f7033ixm) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f7040zyhKq.m7281EcrQTnpuWeUzy();
            this.f7040zyhKq.m7293zyhKqkFVOX();
            LoaderObserver loaderObserver = this.f7037EcrQTnpuWeU;
            if (loaderObserver != null) {
                mo7128zyhKq(loaderObserver);
                if (z) {
                    loaderObserver.m7253RSAaYb();
                }
            }
            this.f7040zyhKq.m7298hKqkFVOX(this);
            if ((loaderObserver == null || loaderObserver.m7254ixm()) && !z) {
                return this.f7040zyhKq;
            }
            this.f7040zyhKq.m7290ixm();
            return this.f7041zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m7249DjtfZsNJMl() {
            LifecycleOwner lifecycleOwner = this.f7038RSAaYbLdHgwGP;
            LoaderObserver loaderObserver = this.f7037EcrQTnpuWeU;
            if (lifecycleOwner == null || loaderObserver == null) {
                return;
            }
            super.mo7128zyhKq(loaderObserver);
            m7123lCixm(lifecycleOwner, loaderObserver);
        }

        @Override // androidx.p002lifecycle.MutableLiveData, androidx.p002lifecycle.LiveData
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo7124RSAaYbLdHgwGP(Object obj) {
            super.mo7124RSAaYbLdHgwGP(obj);
            Loader loader = this.f7041zyhKqkFVOX;
            if (loader != null) {
                loader.m7290ixm();
                this.f7041zyhKqkFVOX = null;
            }
        }

        @Override // androidx.loader.content.Loader.OnLoadCompleteListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo7250zyhKqkFVOX(Loader loader, Object obj) {
            if (LoaderManagerImpl.f7033ixm) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo7124RSAaYbLdHgwGP(obj);
                return;
            }
            if (LoaderManagerImpl.f7033ixm) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo7125qkFVOXoB(obj);
        }

        @Override // androidx.p002lifecycle.LiveData
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo7064YbLdHgwGPDjtfZsN() {
            if (LoaderManagerImpl.f7033ixm) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f7040zyhKq.m7296xm();
        }

        @Override // androidx.p002lifecycle.LiveData
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo7128zyhKq(Observer observer) {
            super.mo7128zyhKq(observer);
            this.f7038RSAaYbLdHgwGP = null;
            this.f7037EcrQTnpuWeU = null;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Loader m7251OXoBRSAaYbL() {
            return this.f7040zyhKq;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m7252zyhKqkFVOX(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f7036DjtfZs);
            printWriter.print(" mArgs=");
            printWriter.println(this.f7039qkFVOXoB);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f7040zyhKq);
            this.f7040zyhKq.mo7268qkFVOXoBRSAaY(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f7037EcrQTnpuWeU != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f7037EcrQTnpuWeU);
                this.f7037EcrQTnpuWeU.m7255zyhKqkFVOX(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m7251OXoBRSAaYbL().m7283RSAaYb(m7129jtfZsNJMlC()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m7127puWeUzyhK());
        }
    }

    public static class LoaderObserver<D> implements Observer<D> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final LoaderManager.LoaderCallbacks f7042EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f7043ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Loader f7044zyhKqkFVOX;

        public String toString() {
            return this.f7042EcrQTnpuWeUzy.toString();
        }

        @Override // androidx.p002lifecycle.Observer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo6468EcrQTnpuWeUzy(Object obj) {
            if (LoaderManagerImpl.f7033ixm) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f7044zyhKqkFVOX + ": " + this.f7044zyhKqkFVOX.m7283RSAaYb(obj));
            }
            this.f7042EcrQTnpuWeUzy.m7247zyhKqkFVOX(this.f7044zyhKqkFVOX, obj);
            this.f7043ixm = true;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m7253RSAaYb() {
            if (this.f7043ixm) {
                if (LoaderManagerImpl.f7033ixm) {
                    Log.v("LoaderManager", "  Resetting: " + this.f7044zyhKqkFVOX);
                }
                this.f7042EcrQTnpuWeUzy.m7246EcrQTnpuWeUzy(this.f7044zyhKqkFVOX);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m7254ixm() {
            return this.f7043ixm;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m7255zyhKqkFVOX(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f7043ixm);
        }
    }

    public static class LoaderViewModel extends ViewModel {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final ViewModelProvider.Factory f7045jtfZsNJMlC = new ViewModelProvider.Factory() { // from class: androidx.loader.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public /* synthetic */ ViewModel mo6844EcrQTnpuWeUzy(Class cls, CreationExtras creationExtras) {
                return AbstractC1261tq.m21547EcrQTnpuWeUzy(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public ViewModel mo6845zyhKqkFVOX(Class cls) {
                return new LoaderViewModel();
            }
        };

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public SparseArrayCompat f7046RSAaYb = new SparseArrayCompat();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f7047oBRSAaY = false;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static LoaderViewModel m7256qkFVOXoBRSAaY(ViewModelStore viewModelStore) {
            return (LoaderViewModel) new ViewModelProvider(viewModelStore, f7045jtfZsNJMlC).m7220zyhKqkFVOX(LoaderViewModel.class);
        }

        @Override // androidx.p002lifecycle.ViewModel
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo6831RSAaYb() {
            super.mo6831RSAaYb();
            int iM2213DjtfZs = this.f7046RSAaYb.m2213DjtfZs();
            for (int i = 0; i < iM2213DjtfZs; i++) {
                ((LoaderInfo) this.f7046RSAaYb.m2216qkFVOXoB(i)).m7248EcrQTnpuWeU(true);
            }
            this.f7046RSAaYb.m2212EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m7257puWeUzyhK() {
            int iM2213DjtfZs = this.f7046RSAaYb.m2213DjtfZs();
            for (int i = 0; i < iM2213DjtfZs; i++) {
                ((LoaderInfo) this.f7046RSAaYb.m2216qkFVOXoB(i)).m7249DjtfZsNJMl();
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m7258jtfZsNJMlC(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f7046RSAaYb.m2213DjtfZs() > 0) {
                printWriter.print(str);
                printWriter.println(FVRkcAUBdBL.INUtUUsBQrXqqP);
                String str2 = str + "    ";
                for (int i = 0; i < this.f7046RSAaYb.m2213DjtfZs(); i++) {
                    LoaderInfo loaderInfo = (LoaderInfo) this.f7046RSAaYb.m2216qkFVOXoB(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f7046RSAaYb.m2218puWeUzyhK(i));
                    printWriter.print(": ");
                    printWriter.println(loaderInfo.toString());
                    loaderInfo.m7252zyhKqkFVOX(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    public LoaderManagerImpl(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.f7035zyhKqkFVOX = lifecycleOwner;
        this.f7034EcrQTnpuWeUzy = LoaderViewModel.m7256qkFVOXoBRSAaY(viewModelStore);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.m4729zyhKqkFVOX(this.f7035zyhKqkFVOX, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.loader.app.LoaderManager
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo7244ixm() {
        this.f7034EcrQTnpuWeUzy.m7257puWeUzyhK();
    }

    @Override // androidx.loader.app.LoaderManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo7245zyhKqkFVOX(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f7034EcrQTnpuWeUzy.m7258jtfZsNJMlC(str, fileDescriptor, printWriter, strArr);
    }
}
