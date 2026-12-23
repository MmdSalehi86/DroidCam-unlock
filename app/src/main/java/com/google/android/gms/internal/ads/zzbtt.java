package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtt extends zzcgd {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzbc f30901RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f30902ixm = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f30904oBRSAaY = false;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f30903jtfZsNJMlC = 0;

    public zzbtt(com.google.android.gms.ads.internal.util.zzbc zzbcVar) {
        this.f30901RSAaYb = zzbcVar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m31732fZsNJMl() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("maybeDestroy: Trying to acquire lock");
        synchronized (this.f30902ixm) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("maybeDestroy: Lock acquired");
                Preconditions.m28493zyhKqkFVOX(this.f30903jtfZsNJMlC >= 0);
                if (this.f30904oBRSAaY && this.f30903jtfZsNJMlC == 0) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("No reference is left (including root). Cleaning up engine.");
                    m32330zyhKqkFVOX(new zzbts(this), new zzcfz());
                } else {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("There are still references to the engine. Not destroying.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("maybeDestroy: Lock released");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m31733lCixm() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("markAsDestroyable: Trying to acquire lock");
        synchronized (this.f30902ixm) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("markAsDestroyable: Lock acquired");
            Preconditions.m28493zyhKqkFVOX(this.f30903jtfZsNJMlC >= 0);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f30904oBRSAaY = true;
            m31732fZsNJMl();
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("markAsDestroyable: Lock released");
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m31734puWeUzyhK() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("releaseOneReference: Trying to acquire lock");
        synchronized (this.f30902ixm) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("releaseOneReference: Lock acquired");
            Preconditions.m28493zyhKqkFVOX(this.f30903jtfZsNJMlC > 0);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Releasing 1 reference for JS Engine");
            this.f30903jtfZsNJMlC--;
            m31732fZsNJMl();
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("releaseOneReference: Lock released");
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzbto m31735qkFVOXoBRSAaY() {
        zzbto zzbtoVar = new zzbto(this);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("createNewReference: Trying to acquire lock");
        synchronized (this.f30902ixm) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("createNewReference: Lock acquired");
            m32330zyhKqkFVOX(new zzbtp(this, zzbtoVar), new zzbtq(this, zzbtoVar));
            Preconditions.m28493zyhKqkFVOX(this.f30903jtfZsNJMlC >= 0);
            this.f30903jtfZsNJMlC++;
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("createNewReference: Lock released");
        return zzbtoVar;
    }
}
