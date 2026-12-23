package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbto extends zzcgd {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbtt f30893RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f30894ixm = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f30895oBRSAaY;

    public zzbto(zzbtt zzbttVar) {
        this.f30893RSAaYb = zzbttVar;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzbtt m31730puWeUzyhK() {
        return this.f30893RSAaYb;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m31731qkFVOXoBRSAaY() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("release: Trying to acquire lock");
        synchronized (this.f30894ixm) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("release: Lock acquired");
                if (this.f30895oBRSAaY) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("release: Lock already released");
                    return;
                }
                this.f30895oBRSAaY = true;
                m32330zyhKqkFVOX(new zzbtl(this), new zzcfz());
                m32330zyhKqkFVOX(new zzbtm(this), new zzbtn(this));
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("release: Lock released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
