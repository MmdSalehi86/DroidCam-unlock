package androidx.recyclerview.widget;

import androidx.core.os.TraceCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class GapWorker implements Runnable {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final ThreadLocal f14037LdHgwGPDjtfZsNJM = new ThreadLocal();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static Comparator f14038jtfZsNJMlC = new Comparator<Task>() { // from class: androidx.recyclerview.widget.GapWorker.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Task task, Task task2) {
            RecyclerView recyclerView = task.f14048RSAaYb;
            if ((recyclerView == null) != (task2.f14048RSAaYb == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = task.f14050zyhKqkFVOX;
            if (z != task2.f14050zyhKqkFVOX) {
                return z ? -1 : 1;
            }
            int i = task2.f14047EcrQTnpuWeUzy - task.f14047EcrQTnpuWeUzy;
            if (i != 0) {
                return i;
            }
            int i2 = task.f14049ixm - task2.f14049ixm;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f14039VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f14041EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ArrayList f14042hKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ArrayList f14040RSAaY = new ArrayList();

    public static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14043EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14044RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int[] f14045ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14046zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m13937EcrQTnpuWeUzy() {
            int[] iArr = this.f14045ixm;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f14044RSAaYb = 0;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m13938RSAaYb(int i) {
            if (this.f14045ixm != null) {
                int i2 = this.f14044RSAaYb * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f14045ixm[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13939ixm(RecyclerView recyclerView, boolean z) {
            this.f14044RSAaYb = 0;
            int[] iArr = this.f14045ixm;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f14263eUzyhK;
            if (recyclerView.f14259XoBRSAaYbLdHgw == null || layoutManager == null || !layoutManager.m14472bLdHgwGPDjtfZs()) {
                return;
            }
            if (z) {
                if (!recyclerView.f14258RSAaY.m13716EcrQTnpuWeU()) {
                    layoutManager.mo14113xm(recyclerView.f14259XoBRSAaYbLdHgw.getItemCount(), this);
                }
            } else if (!recyclerView.m14242x30d4d93a()) {
                layoutManager.mo14086lCixm(this.f14046zyhKqkFVOX, this.f14043EcrQTnpuWeUzy, recyclerView.f14257puWeUzyh, this);
            }
            int i = this.f14044RSAaYb;
            if (i > layoutManager.f14338qkFVOXoB) {
                layoutManager.f14338qkFVOXoB = i;
                layoutManager.f14343zyhKq = z;
                recyclerView.f14280EcrQTnpuWeUz.m14524eUzyhK();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo13940zyhKqkFVOX(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f14044RSAaYb;
            int i4 = i3 * 2;
            int[] iArr = this.f14045ixm;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f14045ixm = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.f14045ixm = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f14045ixm;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.f14044RSAaYb++;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m13941oBRSAaY(int i, int i2) {
            this.f14046zyhKqkFVOX = i;
            this.f14043EcrQTnpuWeUzy = i2;
        }
    }

    public static class Task {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14047EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public RecyclerView f14048RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14049ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f14050zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14051oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13942zyhKqkFVOX() {
            this.f14050zyhKqkFVOX = false;
            this.f14047EcrQTnpuWeUzy = 0;
            this.f14049ixm = 0;
            this.f14048RSAaYb = null;
            this.f14051oBRSAaY = 0;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m13926oBRSAaY(RecyclerView recyclerView, int i) {
        int iM13790fZsNJMl = recyclerView.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i2 = 0; i2 < iM13790fZsNJMl; i2++) {
            RecyclerView.ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(recyclerView.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i2));
            if (viewHolderM14220Cixm.mPosition == i && !viewHolderM14220Cixm.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m4590zyhKqkFVOX("RV Prefetch");
            if (!this.f14042hKqkFVOX.isEmpty()) {
                int size = this.f14042hKqkFVOX.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = (RecyclerView) this.f14042hKqkFVOX.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m13935qkFVOXoBRSAaY(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f14039VOXoBRSAa);
                }
            }
        } finally {
            this.f14041EcrQTnpuWeUz = 0L;
            TraceCompat.m4589EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m13927EcrQTnpuWeUzy() {
        Task task;
        int size = this.f14042hKqkFVOX.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = (RecyclerView) this.f14042hKqkFVOX.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f14293Cixm.m13939ixm(recyclerView, false);
                i += recyclerView.f14293Cixm.f14044RSAaYb;
            }
        }
        this.f14040RSAaY.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f14042hKqkFVOX.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView2.f14293Cixm;
                int iAbs = Math.abs(layoutPrefetchRegistryImpl.f14046zyhKqkFVOX) + Math.abs(layoutPrefetchRegistryImpl.f14043EcrQTnpuWeUzy);
                for (int i5 = 0; i5 < layoutPrefetchRegistryImpl.f14044RSAaYb * 2; i5 += 2) {
                    if (i3 >= this.f14040RSAaY.size()) {
                        task = new Task();
                        this.f14040RSAaY.add(task);
                    } else {
                        task = (Task) this.f14040RSAaY.get(i3);
                    }
                    int[] iArr = layoutPrefetchRegistryImpl.f14045ixm;
                    int i6 = iArr[i5 + 1];
                    task.f14050zyhKqkFVOX = i6 <= iAbs;
                    task.f14047EcrQTnpuWeUzy = iAbs;
                    task.f14049ixm = i6;
                    task.f14048RSAaYb = recyclerView2;
                    task.f14051oBRSAaY = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f14040RSAaY, f14038jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m13928RSAaYb(long j) {
        for (int i = 0; i < this.f14040RSAaY.size(); i++) {
            Task task = (Task) this.f14040RSAaY.get(i);
            if (task.f14048RSAaYb == null) {
                return;
            }
            m13931ixm(task, j);
            task.m13942zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m13929fZsNJMl(RecyclerView recyclerView) {
        this.f14042hKqkFVOX.remove(recyclerView);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final RecyclerView.ViewHolder m13930lCixm(RecyclerView recyclerView, int i, long j) {
        if (m13926oBRSAaY(recyclerView, i)) {
            return null;
        }
        RecyclerView.Recycler recycler = recyclerView.f14280EcrQTnpuWeUz;
        try {
            recyclerView.m14278zyhKq();
            RecyclerView.ViewHolder viewHolderM14531Cixm = recycler.m14531Cixm(i, false, j);
            if (viewHolderM14531Cixm != null) {
                if (!viewHolderM14531Cixm.isBound() || viewHolderM14531Cixm.isInvalid()) {
                    recycler.m14537zyhKqkFVOX(viewHolderM14531Cixm, false);
                } else {
                    recycler.m14520RSAaY(viewHolderM14531Cixm.itemView);
                }
            }
            return viewHolderM14531Cixm;
        } finally {
            recyclerView.m14309qkFVOXoBRSAaY(false);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m13931ixm(Task task, long j) {
        RecyclerView.ViewHolder viewHolderM13930lCixm = m13930lCixm(task.f14048RSAaYb, task.f14051oBRSAaY, task.f14050zyhKqkFVOX ? Long.MAX_VALUE : j);
        if (viewHolderM13930lCixm == null || viewHolderM13930lCixm.mNestedRecyclerView == null || !viewHolderM13930lCixm.isBound() || viewHolderM13930lCixm.isInvalid()) {
            return;
        }
        m13932puWeUzyhK(viewHolderM13930lCixm.mNestedRecyclerView.get(), j);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13932puWeUzyhK(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f14274Cixm && recyclerView.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl() != 0) {
            recyclerView.m14227GPDjtfZsNJMl();
        }
        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.f14293Cixm;
        layoutPrefetchRegistryImpl.m13939ixm(recyclerView, true);
        if (layoutPrefetchRegistryImpl.f14044RSAaYb != 0) {
            try {
                TraceCompat.m4590zyhKqkFVOX("RV Nested Prefetch");
                recyclerView.f14257puWeUzyh.m14579jtfZsNJMlC(recyclerView.f14259XoBRSAaYbLdHgw);
                for (int i = 0; i < layoutPrefetchRegistryImpl.f14044RSAaYb * 2; i += 2) {
                    m13930lCixm(recyclerView, layoutPrefetchRegistryImpl.f14045ixm[i], j);
                }
                TraceCompat.m4589EcrQTnpuWeUzy();
            } catch (Throwable th) {
                TraceCompat.m4589EcrQTnpuWeUzy();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13933zyhKqkFVOX(RecyclerView recyclerView) {
        this.f14042hKqkFVOX.add(recyclerView);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m13934jtfZsNJMlC(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f14041EcrQTnpuWeUz == 0) {
            this.f14041EcrQTnpuWeUz = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f14293Cixm.m13941oBRSAaY(i, i2);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m13935qkFVOXoBRSAaY(long j) {
        m13927EcrQTnpuWeUzy();
        m13928RSAaYb(j);
    }
}
