package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class zzaft {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicBoolean f26690EcrQTnpuWeUzy = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzafs f26691zyhKqkFVOX;

    public zzaft(zzafs zzafsVar) {
        this.f26691zyhKqkFVOX = zzafsVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzafy m29383zyhKqkFVOX(Object... objArr) {
        Constructor constructorMo29382zyhKqkFVOX;
        AtomicBoolean atomicBoolean = this.f26690EcrQTnpuWeUzy;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                try {
                    constructorMo29382zyhKqkFVOX = this.f26691zyhKqkFVOX.mo29382zyhKqkFVOX();
                } catch (ClassNotFoundException unused) {
                    this.f26690EcrQTnpuWeUzy.set(true);
                    constructorMo29382zyhKqkFVOX = null;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorMo29382zyhKqkFVOX = null;
        }
        if (constructorMo29382zyhKqkFVOX == null) {
            return null;
        }
        try {
            return (zzafy) constructorMo29382zyhKqkFVOX.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }
}
