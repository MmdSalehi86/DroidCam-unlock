package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbht {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f29369EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbhu f29370ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f29371zyhKqkFVOX;

    public /* synthetic */ zzbht(zzbhu zzbhuVar, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(zzbhuVar);
        this.f29370ixm = zzbhuVar;
        this.f29371zyhKqkFVOX = bArr;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbht m31081EcrQTnpuWeUzy(int i) {
        this.f29369EcrQTnpuWeUzy = i;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m31083ixm() {
        try {
            zzbhu zzbhuVar = this.f29370ixm;
            if (zzbhuVar.f29372EcrQTnpuWeUzy) {
                zzbhuVar.f29374zyhKqkFVOX.mo30917zyhKq(this.f29371zyhKqkFVOX);
                zzbhuVar.f29374zyhKqkFVOX.mo30918LdHgwGPDjtfZ(0);
                zzbhuVar.f29374zyhKqkFVOX.mo30920jtfZsNJMl(this.f29369EcrQTnpuWeUzy);
                zzbhuVar.f29374zyhKqkFVOX.mo30921bLdHgwGPD(null);
                zzbhuVar.f29374zyhKqkFVOX.mo30916RSAaYb();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Clearcut log failed", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m31084zyhKqkFVOX() {
        this.f29370ixm.m31085zyhKqkFVOX().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbhs
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f29368hKqkFVOX.m31083ixm();
            }
        });
    }
}
