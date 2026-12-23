package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TransitionManager {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Transition f15002ixm = new AutoTransition();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ThreadLocal f15001RSAaYb = new ThreadLocal();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static ArrayList f15003oBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ArrayMap f15005zyhKqkFVOX = new ArrayMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ArrayMap f15004EcrQTnpuWeUzy = new ArrayMap();

    public static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ViewGroup f15006EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Transition f15007hKqkFVOX;

        public MultiListener(Transition transition, ViewGroup viewGroup) {
            this.f15007hKqkFVOX = transition;
            this.f15006EcrQTnpuWeUz = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m15155zyhKqkFVOX();
            if (!TransitionManager.f15003oBRSAaY.remove(this.f15006EcrQTnpuWeUz)) {
                return true;
            }
            final ArrayMap arrayMapM15151EcrQTnpuWeUzy = TransitionManager.m15151EcrQTnpuWeUzy();
            ArrayList arrayList = (ArrayList) arrayMapM15151EcrQTnpuWeUzy.get(this.f15006EcrQTnpuWeUz);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                arrayMapM15151EcrQTnpuWeUzy.put(this.f15006EcrQTnpuWeUz, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f15007hKqkFVOX);
            this.f15007hKqkFVOX.mo15125zyhKqkFVOX(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public void mo14987RSAaYb(Transition transition) {
                    ((ArrayList) arrayMapM15151EcrQTnpuWeUzy.get(MultiListener.this.f15006EcrQTnpuWeUz)).remove(transition);
                    transition.mo15117Cixm(this);
                }
            });
            int i = 0;
            this.f15007hKqkFVOX.m15118qkFVOXoB(this.f15006EcrQTnpuWeUz, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ((Transition) obj).mo15111SAaYbLdH(this.f15006EcrQTnpuWeUz);
                }
            }
            this.f15007hKqkFVOX.m15091vIEcrQTnpuWeU(this.f15006EcrQTnpuWeUz);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m15155zyhKqkFVOX();
            TransitionManager.f15003oBRSAaY.remove(this.f15006EcrQTnpuWeUz);
            ArrayList arrayList = (ArrayList) TransitionManager.m15151EcrQTnpuWeUzy().get(this.f15006EcrQTnpuWeUz);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Transition) obj).mo15111SAaYbLdH(this.f15006EcrQTnpuWeUz);
                }
            }
            this.f15007hKqkFVOX.m15130zyhKq(true);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m15155zyhKqkFVOX() {
            this.f15006EcrQTnpuWeUz.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f15006EcrQTnpuWeUz.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ArrayMap m15151EcrQTnpuWeUzy() {
        ArrayMap arrayMap;
        WeakReference weakReference = (WeakReference) f15001RSAaYb.get();
        if (weakReference != null && (arrayMap = (ArrayMap) weakReference.get()) != null) {
            return arrayMap;
        }
        ArrayMap arrayMap2 = new ArrayMap();
        f15001RSAaYb.set(new WeakReference(arrayMap2));
        return arrayMap2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15152RSAaYb(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) m15151EcrQTnpuWeUzy().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Transition) obj).mo15123YbLdHgwG(viewGroup);
            }
        }
        if (transition != null) {
            transition.m15118qkFVOXoB(viewGroup, true);
        }
        Scene sceneM15077EcrQTnpuWeUzy = Scene.m15077EcrQTnpuWeUzy(viewGroup);
        if (sceneM15077EcrQTnpuWeUzy != null) {
            sceneM15077EcrQTnpuWeUzy.m15079zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m15153ixm(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        MultiListener multiListener = new MultiListener(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(multiListener);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m15154zyhKqkFVOX(ViewGroup viewGroup, Transition transition) {
        if (f15003oBRSAaY.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f15003oBRSAaY.add(viewGroup);
        if (transition == null) {
            transition = f15002ixm;
        }
        Transition transitionClone = transition.clone();
        m15152RSAaYb(viewGroup, transitionClone);
        Scene.m15078ixm(viewGroup, null);
        m15153ixm(viewGroup, transitionClone);
    }
}
