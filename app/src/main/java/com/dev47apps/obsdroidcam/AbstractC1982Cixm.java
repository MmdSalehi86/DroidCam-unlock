package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⳙùᘹòᘦÿめC㓱µᓟñᦛå㮾i㱃x㽰mდËᗹëኗᏀ㛮, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1982Cixm {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m24360zyhKqkFVOX(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Throwable th) {
        if (th instanceof vIEcrQTnpuWeUz) {
            th = ((vIEcrQTnpuWeUz) th).getCause();
        }
        try {
            InterfaceC2598aYbLdHgwGPDj interfaceC2598aYbLdHgwGPDj = (InterfaceC2598aYbLdHgwGPDj) interfaceC2263LdHgwGPDjt.get(InterfaceC2598aYbLdHgwGPDj.f23654jtfZsNJMlC);
            if (interfaceC2598aYbLdHgwGPDj != null) {
                interfaceC2598aYbLdHgwGPDj.handleException(interfaceC2263LdHgwGPDjt, th);
            } else {
                AbstractC1634MlCixm.m22737zyhKqkFVOX(interfaceC2263LdHgwGPDjt, th);
            }
        } catch (Throwable th2) {
            AbstractC1634MlCixm.m22737zyhKqkFVOX(interfaceC2263LdHgwGPDjt, m24359EcrQTnpuWeUzy(th, th2));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Throwable m24359EcrQTnpuWeUzy(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException(SpZuYIVeht.gMgPCGHYJpgzadm, th2);
        AbstractC2015x88314b18.m24459zyhKqkFVOX(runtimeException, th);
        return runtimeException;
    }
}
