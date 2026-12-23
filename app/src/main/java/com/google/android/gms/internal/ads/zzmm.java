package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmm implements zzxv, zzuj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzmr f44151EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzmo f44152zyhKqkFVOX;

    public zzmm(zzmr zzmrVar, zzmo zzmoVar) {
        Objects.requireNonNull(zzmrVar);
        this.f44151EcrQTnpuWeUzy = zzmrVar;
        this.f44152zyhKqkFVOX = zzmoVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Pair m40413EcrQTnpuWeUzy(int i, zzxk zzxkVar) {
        zzxk zzxkVarM41253zyhKqkFVOX;
        zzxk zzxkVar2 = null;
        if (zzxkVar != null) {
            zzmo zzmoVar = this.f44152zyhKqkFVOX;
            int i2 = 0;
            while (true) {
                List list = zzmoVar.f44158ixm;
                if (i2 >= list.size()) {
                    zzxkVarM41253zyhKqkFVOX = null;
                    break;
                }
                if (((zzxk) list.get(i2)).f45071RSAaYb == zzxkVar.f45071RSAaYb) {
                    Object obj = zzxkVar.f45073zyhKqkFVOX;
                    Object obj2 = zzmoVar.f44156EcrQTnpuWeUzy;
                    int i3 = zzmy.f44209YbLdHgwGPDjtfZsN;
                    zzxkVarM41253zyhKqkFVOX = zzxkVar.m41253zyhKqkFVOX(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (zzxkVarM41253zyhKqkFVOX == null) {
                return null;
            }
            zzxkVar2 = zzxkVarM41253zyhKqkFVOX;
        }
        return Pair.create(Integer.valueOf(this.f44152zyhKqkFVOX.f44157RSAaYb), zzxkVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void mo40414lCixm(int i, zzxk zzxkVar, final zzxb zzxbVar, final zzxg zzxgVar) {
        final Pair pairM40413EcrQTnpuWeUzy = m40413EcrQTnpuWeUzy(0, zzxkVar);
        if (pairM40413EcrQTnpuWeUzy != null) {
            zzmr zzmrVar = this.f44151EcrQTnpuWeUzy;
            zzmrVar.m40436YbLdHgwGPDjtfZsN().mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmi
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM40413EcrQTnpuWeUzy;
                    this.f44136hKqkFVOX.f44151EcrQTnpuWeUzy.m40424fZsNJMl().mo40414lCixm(((Integer) pair.first).intValue(), (zzxk) pair.second, zzxbVar, zzxgVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo40415VOXoBRSAa(int i, zzxk zzxkVar, final zzxb zzxbVar, final zzxg zzxgVar) {
        final Pair pairM40413EcrQTnpuWeUzy = m40413EcrQTnpuWeUzy(0, zzxkVar);
        if (pairM40413EcrQTnpuWeUzy != null) {
            zzmr zzmrVar = this.f44151EcrQTnpuWeUzy;
            zzmrVar.m40436YbLdHgwGPDjtfZsN().mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM40413EcrQTnpuWeUzy;
                    this.f44132hKqkFVOX.f44151EcrQTnpuWeUzy.m40424fZsNJMl().mo40415VOXoBRSAa(((Integer) pair.first).intValue(), (zzxk) pair.second, zzxbVar, zzxgVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo40416zyhKqkFVO(int i, zzxk zzxkVar, final zzxb zzxbVar, final zzxg zzxgVar, final int i2) {
        final Pair pairM40413EcrQTnpuWeUzy = m40413EcrQTnpuWeUzy(0, zzxkVar);
        if (pairM40413EcrQTnpuWeUzy != null) {
            zzmr zzmrVar = this.f44151EcrQTnpuWeUzy;
            zzmrVar.m40436YbLdHgwGPDjtfZsN().mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzml
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM40413EcrQTnpuWeUzy;
                    this.f44150hKqkFVOX.f44151EcrQTnpuWeUzy.m40424fZsNJMl().mo40416zyhKqkFVO(((Integer) pair.first).intValue(), (zzxk) pair.second, zzxbVar, zzxgVar, i2);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo40417YbLdHgwGPDjtfZsN(int i, zzxk zzxkVar, final zzxb zzxbVar, final zzxg zzxgVar, final IOException iOException, final boolean z) {
        final Pair pairM40413EcrQTnpuWeUzy = m40413EcrQTnpuWeUzy(0, zzxkVar);
        if (pairM40413EcrQTnpuWeUzy != null) {
            zzmr zzmrVar = this.f44151EcrQTnpuWeUzy;
            zzmrVar.m40436YbLdHgwGPDjtfZsN().mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM40413EcrQTnpuWeUzy;
                    this.f44142hKqkFVOX.f44151EcrQTnpuWeUzy.m40424fZsNJMl().mo40417YbLdHgwGPDjtfZsN(((Integer) pair.first).intValue(), (zzxk) pair.second, zzxbVar, zzxgVar, iOException, z);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo40418jtfZsNJMlC(int i, zzxk zzxkVar, final zzxg zzxgVar) {
        final Pair pairM40413EcrQTnpuWeUzy = m40413EcrQTnpuWeUzy(0, zzxkVar);
        if (pairM40413EcrQTnpuWeUzy != null) {
            zzmr zzmrVar = this.f44151EcrQTnpuWeUzy;
            zzmrVar.m40436YbLdHgwGPDjtfZsN().mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM40413EcrQTnpuWeUzy;
                    this.f44145hKqkFVOX.f44151EcrQTnpuWeUzy.m40424fZsNJMl().mo40418jtfZsNJMlC(((Integer) pair.first).intValue(), (zzxk) pair.second, zzxgVar);
                }
            });
        }
    }
}
