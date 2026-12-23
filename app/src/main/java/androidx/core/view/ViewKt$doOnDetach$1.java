package androidx.core.view;

import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/core/view/ViewKt$doOnDetach$1", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "Lcom/dev47apps/obsdroidcam/Ho;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class ViewKt$doOnDetach$1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1907DjtfZs f5422EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ View f5423hKqkFVOX;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f5423hKqkFVOX.removeOnAttachStateChangeListener(this);
        this.f5422EcrQTnpuWeUz.invoke(view);
    }
}
