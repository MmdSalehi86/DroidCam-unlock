package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
abstract class zad extends zac {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TaskCompletionSource f25538EcrQTnpuWeUzy;

    public zad(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.f25538EcrQTnpuWeUzy = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo28280EcrQTnpuWeUzy(Exception exc) {
        this.f25538EcrQTnpuWeUzy.trySetException(exc);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo28281RSAaYb(zaad zaadVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo28282ixm(zabq zabqVar) throws DeadObjectException {
        try {
            mo28283puWeUzyhK(zabqVar);
        } catch (DeadObjectException e) {
            mo28284zyhKqkFVOX(zai.m28301oBRSAaY(e));
            throw e;
        } catch (RemoteException e2) {
            mo28284zyhKqkFVOX(zai.m28301oBRSAaY(e2));
        } catch (RuntimeException e3) {
            this.f25538EcrQTnpuWeUzy.trySetException(e3);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract void mo28283puWeUzyhK(zabq zabqVar);

    @Override // com.google.android.gms.common.api.internal.zai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28284zyhKqkFVOX(Status status) {
        this.f25538EcrQTnpuWeUzy.trySetException(new ApiException(status));
    }
}
