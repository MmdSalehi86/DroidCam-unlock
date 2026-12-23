package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwm implements zzyd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzafy f45006EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzafz f45007ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzage f45008zyhKqkFVOX;

    public zzwm(zzage zzageVar) {
        this.f45008zyhKqkFVOX = zzageVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    public final void zzc() {
        zzafy zzafyVar = this.f45006EcrQTnpuWeUzy;
        if (zzafyVar != null && (zzafyVar instanceof zzakp)) {
            ((zzakp) zzafyVar).m29589zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo41194EcrQTnpuWeUzy() {
        zzafy zzafyVar = this.f45006EcrQTnpuWeUzy;
        if (zzafyVar != null) {
            zzafyVar.mo29404RSAaYb();
            this.f45006EcrQTnpuWeUzy = null;
        }
        this.f45007ixm = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzyd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo41195ixm(zzj zzjVar, Uri uri, Map map, long j, long j2, zzagb zzagbVar) throws zzzo {
        zzafp zzafpVar = new zzafp(zzjVar, j, j2);
        this.f45007ixm = zzafpVar;
        if (this.f45006EcrQTnpuWeUzy != null) {
            return;
        }
        zzafy[] zzafyVarArrMo29384EcrQTnpuWeUzy = this.f45008zyhKqkFVOX.mo29384EcrQTnpuWeUzy(uri, map);
        int length = zzafyVarArrMo29384EcrQTnpuWeUzy.length;
        zzgwj zzgwjVarM37554zyhKqkFVO = zzgwm.m37554zyhKqkFVO(length);
        if (length == 1) {
            this.f45006EcrQTnpuWeUzy = zzafyVarArrMo29384EcrQTnpuWeUzy[0];
        } else {
            for (zzafy zzafyVar : zzafyVarArrMo29384EcrQTnpuWeUzy) {
                try {
                    if (zzafyVar.mo29408qkFVOXoBRSAaY(zzafpVar)) {
                        this.f45006EcrQTnpuWeUzy = zzafyVar;
                        zzgtj.m37382lCixm(true);
                        zzafpVar.mo29367lCixm();
                        break;
                    } else {
                        zzgwjVarM37554zyhKqkFVO.m37548lCixm(zzafyVar.mo29403EcrQTnpuWeUzy());
                        boolean z = this.f45006EcrQTnpuWeUzy != null || zzafpVar.mo29377zyhKq() == j;
                        zzgtj.m37382lCixm(z);
                        zzafpVar.mo29367lCixm();
                    }
                } catch (EOFException unused) {
                    if (this.f45006EcrQTnpuWeUzy != null || zzafpVar.mo29377zyhKq() == j) {
                    }
                } catch (Throwable th) {
                    zzgtj.m37382lCixm(this.f45006EcrQTnpuWeUzy != null || zzafpVar.mo29377zyhKq() == j);
                    zzafpVar.mo29367lCixm();
                    throw th;
                }
                zzgtj.m37382lCixm(z);
                zzafpVar.mo29367lCixm();
            }
            if (this.f45006EcrQTnpuWeUzy == null) {
                String strM37368RSAaYb = zzgtd.m37368RSAaYb(zzgxm.m37615ixm(zzgwm.m37564hKqkFVOX(zzafyVarArrMo29384EcrQTnpuWeUzy), new zzgta() { // from class: com.google.android.gms.internal.ads.zzwl
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        zzafy zzafyVar2 = (zzafy) obj;
                        zzafyVar2.mo29409oBRSAaY();
                        return zzafyVar2.getClass().getSimpleName();
                    }
                }), ", ");
                StringBuilder sb = new StringBuilder(strM37368RSAaYb.length() + 58);
                sb.append("None of the available extractors (");
                sb.append(strM37368RSAaYb);
                sb.append(") could read the stream.");
                throw new zzzo(sb.toString(), uri, zzgwjVarM37554zyhKqkFVO.m37547fZsNJMl());
            }
        }
        this.f45006EcrQTnpuWeUzy.mo29406puWeUzyhK(zzagbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo41196zyhKqkFVOX(zzagy zzagyVar) {
        zzafz zzafzVar;
        zzafy zzafyVar = this.f45006EcrQTnpuWeUzy;
        if (zzafyVar == null || (zzafzVar = this.f45007ixm) == null) {
            throw null;
        }
        return zzafyVar.mo29405lCixm(zzafzVar, zzagyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo41197jtfZsNJMlC(long j, long j2) {
        zzafy zzafyVar = this.f45006EcrQTnpuWeUzy;
        zzafyVar.getClass();
        zzafyVar.mo29407jtfZsNJMlC(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long mo41198qkFVOXoBRSAaY() {
        zzafz zzafzVar = this.f45007ixm;
        if (zzafzVar != null) {
            return zzafzVar.mo29377zyhKq();
        }
        return -1L;
    }
}
