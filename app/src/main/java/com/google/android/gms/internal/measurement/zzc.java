package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzg f46236EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzz f46237RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzab f46238ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzf f46239zyhKqkFVOX;

    public zzc() {
        zzf zzfVar = new zzf();
        this.f46239zyhKqkFVOX = zzfVar;
        this.f46236EcrQTnpuWeUzy = zzfVar.f46377EcrQTnpuWeUzy.m42490ixm();
        this.f46238ixm = new zzab();
        this.f46237RSAaYb = new zzz();
        zzfVar.f46378RSAaYb.m43163zyhKqkFVOX("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.zzb
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f46149zyhKqkFVOX.m42342qkFVOXoBRSAaY();
            }
        });
        zzfVar.f46378RSAaYb.m43163zyhKqkFVOX("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.zza
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzk(this.f46104zyhKqkFVOX.f46238ixm);
            }
        });
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m42337EcrQTnpuWeUzy(zzaa zzaaVar) throws zzd {
        try {
            zzab zzabVar = this.f46238ixm;
            zzabVar.m42262EcrQTnpuWeUzy(zzaaVar);
            this.f46239zyhKqkFVOX.f46379ixm.m42495oBRSAaY("runtime.counter", new zzah(Double.valueOf(0.0d)));
            this.f46237RSAaYb.m43902EcrQTnpuWeUzy(this.f46236EcrQTnpuWeUzy.m42490ixm(), zzabVar);
            return m42339ixm() || m42338RSAaYb();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m42338RSAaYb() {
        return !this.f46238ixm.m42266jtfZsNJMlC().isEmpty();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m42339ixm() {
        zzab zzabVar = this.f46238ixm;
        return !zzabVar.m42264ixm().equals(zzabVar.m42265zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m42340zyhKqkFVOX(String str, Callable callable) {
        this.f46239zyhKqkFVOX.f46378RSAaYb.m43163zyhKqkFVOX(str, callable);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m42341jtfZsNJMlC(zzja zzjaVar) throws zzd {
        zzai zzaiVar;
        try {
            zzf zzfVar = this.f46239zyhKqkFVOX;
            this.f46236EcrQTnpuWeUzy = zzfVar.f46377EcrQTnpuWeUzy.m42490ixm();
            if (zzfVar.m42362zyhKqkFVOX(this.f46236EcrQTnpuWeUzy, (zzje[]) zzjaVar.m43165lCixm().toArray(new zzje[0])) instanceof zzag) {
                throw new IllegalStateException("Program loading failed");
            }
            for (zziy zziyVar : zzjaVar.m43166EcrQTnpuWeU().m43158lCixm()) {
                List listM43162EcrQTnpuWeU = zziyVar.m43162EcrQTnpuWeU();
                String strM43161lCixm = zziyVar.m43161lCixm();
                Iterator it = listM43162EcrQTnpuWeU.iterator();
                while (it.hasNext()) {
                    zzao zzaoVarM42362zyhKqkFVOX = zzfVar.m42362zyhKqkFVOX(this.f46236EcrQTnpuWeUzy, (zzje) it.next());
                    if (!(zzaoVarM42362zyhKqkFVOX instanceof zzal)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    zzg zzgVar = this.f46236EcrQTnpuWeUzy;
                    if (zzgVar.m42489RSAaYb(strM43161lCixm)) {
                        zzao zzaoVarM42491puWeUzyhK = zzgVar.m42491puWeUzyhK(strM43161lCixm);
                        if (!(zzaoVarM42491puWeUzyhK instanceof zzai)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strM43161lCixm)));
                        }
                        zzaiVar = (zzai) zzaoVarM42491puWeUzyhK;
                    } else {
                        zzaiVar = null;
                    }
                    if (zzaiVar == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strM43161lCixm)));
                    }
                    zzaiVar.mo42290zyhKqkFVOX(this.f46236EcrQTnpuWeUzy, Collections.singletonList(zzaoVarM42362zyhKqkFVOX));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ zzai m42342qkFVOXoBRSAaY() {
        return new zzv(this.f46237RSAaYb);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzab m42343oBRSAaY() {
        return this.f46238ixm;
    }
}
