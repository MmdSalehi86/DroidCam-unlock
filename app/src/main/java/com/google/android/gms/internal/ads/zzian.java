package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes2.dex */
final class zzian extends ThreadLocal {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zziao f43206zyhKqkFVOX;

    public zzian(zziao zziaoVar) {
        Objects.requireNonNull(zziaoVar);
        this.f43206zyhKqkFVOX = zziaoVar;
    }

    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            zzhzz zzhzzVar = zzhzz.f43172ixm;
            zziao zziaoVar = this.f43206zyhKqkFVOX;
            Mac mac = (Mac) zzhzzVar.m39144EcrQTnpuWeUzy(zziaoVar.m39162EcrQTnpuWeUzy());
            mac.init(zziaoVar.m39163ixm());
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
