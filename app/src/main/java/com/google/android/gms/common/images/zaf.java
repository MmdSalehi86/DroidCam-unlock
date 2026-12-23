package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import com.google.android.gms.common.internal.Objects;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends zag {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WeakReference f25664ixm;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zaf)) {
            return false;
        }
        zaf zafVar = (zaf) obj;
        ImageManager.OnImageLoadedListener onImageLoadedListener = (ImageManager.OnImageLoadedListener) this.f25664ixm.get();
        ImageManager.OnImageLoadedListener onImageLoadedListener2 = (ImageManager.OnImageLoadedListener) zafVar.f25664ixm.get();
        return onImageLoadedListener2 != null && onImageLoadedListener != null && Objects.m28473zyhKqkFVOX(onImageLoadedListener2, onImageLoadedListener) && Objects.m28473zyhKqkFVOX(zafVar.f25666zyhKqkFVOX, this.f25666zyhKqkFVOX);
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f25666zyhKqkFVOX);
    }

    @Override // com.google.android.gms.common.images.zag
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28366zyhKqkFVOX(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageManager.OnImageLoadedListener onImageLoadedListener;
        if (z2 || (onImageLoadedListener = (ImageManager.OnImageLoadedListener) this.f25664ixm.get()) == null) {
            return;
        }
        onImageLoadedListener.m28362zyhKqkFVOX(this.f25666zyhKqkFVOX.f25662zyhKqkFVOX, drawable, z3);
    }
}
