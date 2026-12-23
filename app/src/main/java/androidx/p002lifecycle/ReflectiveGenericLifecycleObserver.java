package androidx.p002lifecycle;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ClassesInfoCache.CallbackInfo f6945EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f6946hKqkFVOX;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f6946hKqkFVOX = obj;
        this.f6945EcrQTnpuWeUz = ClassesInfoCache.f6833ixm.m7051ixm(obj.getClass());
    }

    @Override // androidx.p002lifecycle.LifecycleEventObserver
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        this.f6945EcrQTnpuWeUz.m7055zyhKqkFVOX(lifecycleOwner, event, this.f6946hKqkFVOX);
    }
}
