package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleEventObserver;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final FragmentManager f15326EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final LongSparseArray f15327RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final LongSparseArray f15328ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f15329puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Lifecycle f15330zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public FragmentMaxLifecycleEnforcer f15331jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f15332qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final LongSparseArray f15333oBRSAaY;

    public static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }
    }

    public class FragmentMaxLifecycleEnforcer {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView.AdapterDataObserver f15346EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ViewPager2 f15347RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public LifecycleEventObserver f15348ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ViewPager2.OnPageChangeCallback f15349zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f15351oBRSAaY = -1;

        public FragmentMaxLifecycleEnforcer() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m15436EcrQTnpuWeUzy(RecyclerView recyclerView) {
            this.f15347RSAaYb = m15439zyhKqkFVOX(recyclerView);
            ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
                public void mo15440ixm(int i) {
                    FragmentMaxLifecycleEnforcer.this.m15437RSAaYb(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public void mo15441zyhKqkFVOX(int i) {
                    FragmentMaxLifecycleEnforcer.this.m15437RSAaYb(false);
                }
            };
            this.f15349zyhKqkFVOX = onPageChangeCallback;
            this.f15347RSAaYb.m15484oBRSAaY(onPageChangeCallback);
            DataSetChangeObserver dataSetChangeObserver = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public void onChanged() {
                    FragmentMaxLifecycleEnforcer.this.m15437RSAaYb(true);
                }
            };
            this.f15346EcrQTnpuWeUzy = dataSetChangeObserver;
            FragmentStateAdapter.this.registerAdapterDataObserver(dataSetChangeObserver);
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.p002lifecycle.LifecycleEventObserver
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.m15437RSAaYb(false);
                }
            };
            this.f15348ixm = lifecycleEventObserver;
            FragmentStateAdapter.this.f15330zyhKqkFVOX.mo7081zyhKqkFVOX(lifecycleEventObserver);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m15437RSAaYb(boolean z) {
            int currentItem;
            Fragment fragment;
            if (FragmentStateAdapter.this.m15432xm() || this.f15347RSAaYb.getScrollState() != 0 || FragmentStateAdapter.this.f15328ixm.m2013lCixm() || FragmentStateAdapter.this.getItemCount() == 0 || (currentItem = this.f15347RSAaYb.getCurrentItem()) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(currentItem);
            if ((itemId != this.f15351oBRSAaY || z) && (fragment = (Fragment) FragmentStateAdapter.this.f15328ixm.m2020jtfZsNJMlC(itemId)) != null && fragment.m6493Cixm()) {
                this.f15351oBRSAaY = itemId;
                FragmentTransaction fragmentTransactionM6706EcrQTnpuWeU = FragmentStateAdapter.this.f15326EcrQTnpuWeUzy.m6706EcrQTnpuWeU();
                Fragment fragment2 = null;
                for (int i = 0; i < FragmentStateAdapter.this.f15328ixm.m2012EcrQTnpuWeU(); i++) {
                    long jM2010DjtfZs = FragmentStateAdapter.this.f15328ixm.m2010DjtfZs(i);
                    Fragment fragment3 = (Fragment) FragmentStateAdapter.this.f15328ixm.m2022zyhKqkFVOX(i);
                    if (fragment3.m6493Cixm()) {
                        if (jM2010DjtfZs != this.f15351oBRSAaY) {
                            fragmentTransactionM6706EcrQTnpuWeU.mo6405DjtfZsNJMl(fragment3, Lifecycle.State.STARTED);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.m6589oBRSAaYbLdHgw(jM2010DjtfZs == this.f15351oBRSAaY);
                    }
                }
                if (fragment2 != null) {
                    fragmentTransactionM6706EcrQTnpuWeU.mo6405DjtfZsNJMl(fragment2, Lifecycle.State.RESUMED);
                }
                if (fragmentTransactionM6706EcrQTnpuWeU.mo6406RSAaYbLdHgwGP()) {
                    return;
                }
                fragmentTransactionM6706EcrQTnpuWeU.mo6397fZsNJMl();
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m15438ixm(RecyclerView recyclerView) {
            m15439zyhKqkFVOX(recyclerView).m15481YbLdHgwGPDjtfZsN(this.f15349zyhKqkFVOX);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.f15346EcrQTnpuWeUzy);
            FragmentStateAdapter.this.f15330zyhKqkFVOX.mo7080ixm(this.f15348ixm);
            this.f15347RSAaYb = null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ViewPager2 m15439zyhKqkFVOX(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m15414fZsNJMl(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m15415jtfZsNJMlC(String str, long j) {
        return str + j;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static long m15416zyhKqkFVOX(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Preconditions.m4748zyhKqkFVOX(this.f15331jtfZsNJMlC == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f15331jtfZsNJMlC = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.m15436EcrQTnpuWeUzy(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f15331jtfZsNJMlC.m15438ixm(recyclerView);
        this.f15331jtfZsNJMlC = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo15417EcrQTnpuWeUzy(Parcelable parcelable) {
        if (!this.f15327RSAaYb.m2013lCixm() || !this.f15328ixm.m2013lCixm()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (m15414fZsNJMl(str, "f#")) {
                this.f15328ixm.m2015qkFVOXoB(m15416zyhKqkFVOX(str, "f#"), this.f15326EcrQTnpuWeUzy.m6800oBRSAaYbLdHgwGPD(bundle, str));
            } else {
                if (!m15414fZsNJMl(str, "s#")) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long jM15416zyhKqkFVOX = m15416zyhKqkFVOX(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (m15419RSAaYb(jM15416zyhKqkFVOX)) {
                    this.f15327RSAaYb.m2015qkFVOXoB(jM15416zyhKqkFVOX, savedState);
                }
            }
        }
        if (this.f15328ixm.m2013lCixm()) {
            return;
        }
        this.f15329puWeUzyhK = true;
        this.f15332qkFVOXoBRSAaY = true;
        m15428puWeUzyhK();
        m15426ixm();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final FragmentViewHolder fragmentViewHolder, int i) {
        long itemId = fragmentViewHolder.getItemId();
        int id = fragmentViewHolder.m15443ixm().getId();
        Long lM15430YbLdHgwGPDjtfZsN = m15430YbLdHgwGPDjtfZsN(id);
        if (lM15430YbLdHgwGPDjtfZsN != null && lM15430YbLdHgwGPDjtfZsN.longValue() != itemId) {
            m15423DjtfZsNJMl(lM15430YbLdHgwGPDjtfZsN.longValue());
            this.f15333oBRSAaY.m2019zyhKq(lM15430YbLdHgwGPDjtfZsN.longValue());
        }
        this.f15333oBRSAaY.m2015qkFVOXoB(itemId, Integer.valueOf(id));
        m15433qkFVOXoBRSAaY(i);
        final FrameLayout frameLayoutM15443ixm = fragmentViewHolder.m15443ixm();
        if (ViewCompat.m4941xb13f1487(frameLayoutM15443ixm)) {
            if (frameLayoutM15443ixm.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayoutM15443ixm.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (frameLayoutM15443ixm.getParent() != null) {
                        frameLayoutM15443ixm.removeOnLayoutChangeListener(this);
                        FragmentStateAdapter.this.m15434OXoBRSAaYbL(fragmentViewHolder);
                    }
                }
            });
        }
        m15428puWeUzyhK();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m15419RSAaYb(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void onViewRecycled(FragmentViewHolder fragmentViewHolder) {
        Long lM15430YbLdHgwGPDjtfZsN = m15430YbLdHgwGPDjtfZsN(fragmentViewHolder.m15443ixm().getId());
        if (lM15430YbLdHgwGPDjtfZsN != null) {
            m15423DjtfZsNJMl(lM15430YbLdHgwGPDjtfZsN.longValue());
            this.f15333oBRSAaY.m2019zyhKq(lM15430YbLdHgwGPDjtfZsN.longValue());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m15421lCixm(long j) {
        View viewM6485;
        if (this.f15333oBRSAaY.m2011RSAaYb(j)) {
            return true;
        }
        Fragment fragment = (Fragment) this.f15328ixm.m2020jtfZsNJMlC(j);
        return (fragment == null || (viewM6485 = fragment.m6485()) == null || viewM6485.getParent() == null) ? false : true;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m15422lCixm(final Fragment fragment, final FrameLayout frameLayout) {
        this.f15326EcrQTnpuWeUzy.m6728vIEcrQTnpuWeUz(new FragmentManager.FragmentLifecycleCallbacks() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
            public void mo6816qkFVOXoB(FragmentManager fragmentManager, Fragment fragment2, View view, Bundle bundle) {
                if (fragment2 == fragment) {
                    fragmentManager.m6777vIEcr(this);
                    FragmentStateAdapter.this.m15427ixm(view, frameLayout);
                }
            }
        }, false);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m15423DjtfZsNJMl(long j) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.f15328ixm.m2020jtfZsNJMlC(j);
        if (fragment == null) {
            return;
        }
        if (fragment.m6485() != null && (parent = fragment.m6485().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!m15419RSAaYb(j)) {
            this.f15327RSAaYb.m2019zyhKq(j);
        }
        if (!fragment.m6493Cixm()) {
            this.f15328ixm.m2019zyhKq(j);
            return;
        }
        if (m15432xm()) {
            this.f15329puWeUzyhK = true;
            return;
        }
        if (fragment.m6493Cixm() && m15419RSAaYb(j)) {
            this.f15327RSAaYb.m2015qkFVOXoB(j, this.f15326EcrQTnpuWeUzy.m6734fZsNJMlCixm(fragment));
        }
        this.f15326EcrQTnpuWeUzy.m6706EcrQTnpuWeU().mo6398EcrQTnpuWeU(fragment).mo6397fZsNJMl();
        this.f15328ixm.m2019zyhKq(j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(FragmentViewHolder fragmentViewHolder) {
        m15434OXoBRSAaYbL(fragmentViewHolder);
        m15428puWeUzyhK();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final FragmentViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return FragmentViewHolder.m15442EcrQTnpuWeUzy(viewGroup);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m15426ixm() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                fragmentStateAdapter.f15332qkFVOXoBRSAaY = false;
                fragmentStateAdapter.m15428puWeUzyhK();
            }
        };
        this.f15330zyhKqkFVOX.mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    lifecycleOwner.mo30zyhKqkFVOX().mo7080ixm(this);
                }
            }
        });
        handler.postDelayed(runnable, 10000L);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m15427ixm(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m15428puWeUzyhK() {
        if (!this.f15329puWeUzyhK || m15432xm()) {
            return;
        }
        ArraySet arraySet = new ArraySet();
        for (int i = 0; i < this.f15328ixm.m2012EcrQTnpuWeU(); i++) {
            long jM2010DjtfZs = this.f15328ixm.m2010DjtfZs(i);
            if (!m15419RSAaYb(jM2010DjtfZs)) {
                arraySet.add(Long.valueOf(jM2010DjtfZs));
                this.f15333oBRSAaY.m2019zyhKq(jM2010DjtfZs);
            }
        }
        if (!this.f15332qkFVOXoBRSAaY) {
            this.f15329puWeUzyhK = false;
            for (int i2 = 0; i2 < this.f15328ixm.m2012EcrQTnpuWeU(); i2++) {
                long jM2010DjtfZs2 = this.f15328ixm.m2010DjtfZs(i2);
                if (!m15421lCixm(jM2010DjtfZs2)) {
                    arraySet.add(Long.valueOf(jM2010DjtfZs2));
                }
            }
        }
        Iterator<E> it = arraySet.iterator();
        while (it.hasNext()) {
            m15423DjtfZsNJMl(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Parcelable mo15429zyhKqkFVOX() {
        Bundle bundle = new Bundle(this.f15328ixm.m2012EcrQTnpuWeU() + this.f15327RSAaYb.m2012EcrQTnpuWeU());
        for (int i = 0; i < this.f15328ixm.m2012EcrQTnpuWeU(); i++) {
            long jM2010DjtfZs = this.f15328ixm.m2010DjtfZs(i);
            Fragment fragment = (Fragment) this.f15328ixm.m2020jtfZsNJMlC(jM2010DjtfZs);
            if (fragment != null && fragment.m6493Cixm()) {
                this.f15326EcrQTnpuWeUzy.m6743xb182ba07(bundle, m15415jtfZsNJMlC("f#", jM2010DjtfZs), fragment);
            }
        }
        for (int i2 = 0; i2 < this.f15327RSAaYb.m2012EcrQTnpuWeU(); i2++) {
            long jM2010DjtfZs2 = this.f15327RSAaYb.m2010DjtfZs(i2);
            if (m15419RSAaYb(jM2010DjtfZs2)) {
                bundle.putParcelable(m15415jtfZsNJMlC("s#", jM2010DjtfZs2), (Parcelable) this.f15327RSAaYb.m2020jtfZsNJMlC(jM2010DjtfZs2));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Long m15430YbLdHgwGPDjtfZsN(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.f15333oBRSAaY.m2012EcrQTnpuWeU(); i2++) {
            if (((Integer) this.f15333oBRSAaY.m2022zyhKqkFVOX(i2)).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.f15333oBRSAaY.m2010DjtfZs(i2));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(FragmentViewHolder fragmentViewHolder) {
        return true;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m15432xm() {
        return this.f15326EcrQTnpuWeUzy.m6747RSAaYbLdHgwGPDjt();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15433qkFVOXoBRSAaY(int i) {
        long itemId = getItemId(i);
        if (this.f15328ixm.m2011RSAaYb(itemId)) {
            return;
        }
        Fragment fragmentM15435oBRSAaY = m15435oBRSAaY(i);
        fragmentM15435oBRSAaY.m6593hKqkFVOXo((Fragment.SavedState) this.f15327RSAaYb.m2020jtfZsNJMlC(itemId));
        this.f15328ixm.m2015qkFVOXoB(itemId, fragmentM15435oBRSAaY);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m15434OXoBRSAaYbL(final FragmentViewHolder fragmentViewHolder) {
        Fragment fragment = (Fragment) this.f15328ixm.m2020jtfZsNJMlC(fragmentViewHolder.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutM15443ixm = fragmentViewHolder.m15443ixm();
        View viewM6485 = fragment.m6485();
        if (!fragment.m6493Cixm() && viewM6485 != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.m6493Cixm() && viewM6485 == null) {
            m15422lCixm(fragment, frameLayoutM15443ixm);
            return;
        }
        if (fragment.m6493Cixm() && viewM6485.getParent() != null) {
            if (viewM6485.getParent() != frameLayoutM15443ixm) {
                m15427ixm(viewM6485, frameLayoutM15443ixm);
                return;
            }
            return;
        }
        if (fragment.m6493Cixm()) {
            m15427ixm(viewM6485, frameLayoutM15443ixm);
            return;
        }
        if (m15432xm()) {
            if (this.f15326EcrQTnpuWeUzy.m6703lCixm()) {
                return;
            }
            this.f15330zyhKqkFVOX.mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                @Override // androidx.p002lifecycle.LifecycleEventObserver
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (FragmentStateAdapter.this.m15432xm()) {
                        return;
                    }
                    lifecycleOwner.mo30zyhKqkFVOX().mo7080ixm(this);
                    if (ViewCompat.m4941xb13f1487(fragmentViewHolder.m15443ixm())) {
                        FragmentStateAdapter.this.m15434OXoBRSAaYbL(fragmentViewHolder);
                    }
                }
            });
            return;
        }
        m15422lCixm(fragment, frameLayoutM15443ixm);
        this.f15326EcrQTnpuWeUzy.m6706EcrQTnpuWeU().m6925oBRSAaY(fragment, "f" + fragmentViewHolder.getItemId()).mo6405DjtfZsNJMl(fragment, Lifecycle.State.STARTED).mo6397fZsNJMl();
        this.f15331jtfZsNJMlC.m15437RSAaYb(false);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract Fragment m15435oBRSAaY(int i);
}
