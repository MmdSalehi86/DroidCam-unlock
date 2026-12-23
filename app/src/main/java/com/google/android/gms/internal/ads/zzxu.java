package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzxk f45096EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CopyOnWriteArrayList f45097ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f45098zyhKqkFVOX;

    public zzxu(CopyOnWriteArrayList copyOnWriteArrayList, int i, zzxk zzxkVar) {
        this.f45097ixm = copyOnWriteArrayList;
        this.f45098zyhKqkFVOX = 0;
        this.f45096EcrQTnpuWeUzy = zzxkVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41255EcrQTnpuWeUzy(Handler handler, zzxv zzxvVar) {
        this.f45097ixm.add(new zzxn(handler, zzxvVar));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41256RSAaYb(final zzxb zzxbVar, final zzxg zzxgVar, final int i) {
        m41257lCixm(new zzdt() { // from class: com.google.android.gms.internal.ads.zzxt
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                ((zzxv) obj).mo40416zyhKqkFVO(0, this.f45095zyhKqkFVOX.f45096EcrQTnpuWeUzy, zzxbVar, zzxgVar, i);
            }
        });
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m41257lCixm(final zzdt zzdtVar) {
        for (zzxn zzxnVar : this.f45097ixm) {
            final zzxv zzxvVar = zzxnVar.f45075EcrQTnpuWeUzy;
            zzfl.m35717jtfZsNJMlC(zzxnVar.f45076zyhKqkFVOX, new Runnable() { // from class: com.google.android.gms.internal.ads.zzxs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdtVar.mo29002RSAaYb(zzxvVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41258ixm(zzxv zzxvVar) {
        CopyOnWriteArrayList<zzxn> copyOnWriteArrayList = this.f45097ixm;
        for (zzxn zzxnVar : copyOnWriteArrayList) {
            if (zzxnVar.f45075EcrQTnpuWeUzy == zzxvVar) {
                copyOnWriteArrayList.remove(zzxnVar);
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m41259puWeUzyhK(final zzxg zzxgVar) {
        m41257lCixm(new zzdt() { // from class: com.google.android.gms.internal.ads.zzxr
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                ((zzxv) obj).mo40418jtfZsNJMlC(0, this.f45089zyhKqkFVOX.f45096EcrQTnpuWeUzy, zzxgVar);
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzxu m41260zyhKqkFVOX(int i, zzxk zzxkVar) {
        return new zzxu(this.f45097ixm, 0, zzxkVar);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m41261jtfZsNJMlC(final zzxb zzxbVar, final zzxg zzxgVar) {
        m41257lCixm(new zzdt() { // from class: com.google.android.gms.internal.ads.zzxp
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                ((zzxv) obj).mo40414lCixm(0, this.f45082zyhKqkFVOX.f45096EcrQTnpuWeUzy, zzxbVar, zzxgVar);
            }
        });
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m41262qkFVOXoBRSAaY(final zzxb zzxbVar, final zzxg zzxgVar, final IOException iOException, final boolean z) {
        m41257lCixm(new zzdt() { // from class: com.google.android.gms.internal.ads.zzxq
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                ((zzxv) obj).mo40417YbLdHgwGPDjtfZsN(0, this.f45086zyhKqkFVOX.f45096EcrQTnpuWeUzy, zzxbVar, zzxgVar, iOException, z);
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m41263oBRSAaY(final zzxb zzxbVar, final zzxg zzxgVar) {
        m41257lCixm(new zzdt() { // from class: com.google.android.gms.internal.ads.zzxo
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                ((zzxv) obj).mo40415VOXoBRSAa(0, this.f45079zyhKqkFVOX.f45096EcrQTnpuWeUzy, zzxbVar, zzxgVar);
            }
        });
    }

    public zzxu() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
