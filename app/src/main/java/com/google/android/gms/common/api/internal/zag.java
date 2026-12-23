package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zag extends zac {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TaskApiCall f25554EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final StatusExceptionMapper f25555RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TaskCompletionSource f25556ixm;

    public zag(int i, TaskApiCall taskApiCall, TaskCompletionSource taskCompletionSource, StatusExceptionMapper statusExceptionMapper) {
        super(i);
        this.f25556ixm = taskCompletionSource;
        this.f25554EcrQTnpuWeUzy = taskApiCall;
        this.f25555RSAaYb = statusExceptionMapper;
        if (i == 2 && taskApiCall.m28095ixm()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28280EcrQTnpuWeUzy(Exception exc) {
        this.f25556ixm.trySetException(exc);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo28281RSAaYb(zaad zaadVar, boolean z) {
        zaadVar.m28135RSAaYb(this.f25556ixm, z);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo28282ixm(zabq zabqVar) throws DeadObjectException {
        try {
            this.f25554EcrQTnpuWeUzy.mo28093EcrQTnpuWeUzy(zabqVar.m28244ixm(), this.f25556ixm);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            mo28284zyhKqkFVOX(zai.m28301oBRSAaY(e2));
        } catch (RuntimeException e3) {
            this.f25556ixm.trySetException(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28284zyhKqkFVOX(Status status) {
        this.f25556ixm.trySetException(this.f25555RSAaYb.mo27992zyhKqkFVOX(status));
    }

    @Override // com.google.android.gms.common.api.internal.zac
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo28270jtfZsNJMlC(zabq zabqVar) {
        return this.f25554EcrQTnpuWeUzy.m28095ixm();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Feature[] mo28271qkFVOXoBRSAaY(zabq zabqVar) {
        return this.f25554EcrQTnpuWeUzy.m28096oBRSAaY();
    }
}
