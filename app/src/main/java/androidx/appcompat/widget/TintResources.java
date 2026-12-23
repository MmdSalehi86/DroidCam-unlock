package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class TintResources extends ResourcesWrapper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final WeakReference f1689EcrQTnpuWeUzy;

    public TintResources(Context context, Resources resources) {
        super(resources);
        this.f1689EcrQTnpuWeUzy = new WeakReference(context);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable drawableM1393zyhKqkFVOX = m1393zyhKqkFVOX(i);
        Context context = (Context) this.f1689EcrQTnpuWeUzy.get();
        if (drawableM1393zyhKqkFVOX != null && context != null) {
            ResourceManagerInternal.m1368puWeUzyhK().m1385AaYbLdHgwGPDjtfZ(context, i, drawableM1393zyhKqkFVOX);
        }
        return drawableM1393zyhKqkFVOX;
    }
}
