package com.dev47apps.obsdroidcam;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⱧÖₐßⷛv㥊I㚌óᤐÊⶣÜῸÆ㗒ªⵂº㢎E㟤c㮵rⵣî㦽QủøᖂTᆠnኝÌᯍpᱫu㧇W㫿õᵯe㶏UᖫÈ㽁ÉḋÚᴊzᅐûᙝyᩇÅ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1964vIEcrQTnpuWeUzy implements Jj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Jj f22074EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zyhKqkFVOX f22075zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⱧÖₐßⷛv㥊I㚌óᤐÊⶣÜῸÆ㗒ªⵂº㢎E㟤c㮵rⵣî㦽QủøᖂTᆠnኝÌᯍpᱫu㧇W㫿õᵯe㶏UᖫÈ㽁ÉḋÚᴊzᅐûᙝyᩇÅ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public interface zyhKqkFVOX {
        Jj create(SSLSocket sSLSocket);

        boolean matchesSocket(SSLSocket sSLSocket);
    }

    public C1964vIEcrQTnpuWeUzy(zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(zyhkqkfvox, "socketAdapterFactory");
        this.f22075zyhKqkFVOX = zyhkqkfvox;
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        Jj jjM24256zyhKqkFVOX = m24256zyhKqkFVOX(sSLSocket);
        if (jjM24256zyhKqkFVOX == null) {
            return;
        }
        jjM24256zyhKqkFVOX.configureTlsExtensions(sSLSocket, str, list);
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        Jj jjM24256zyhKqkFVOX = m24256zyhKqkFVOX(sSLSocket);
        if (jjM24256zyhKqkFVOX == null) {
            return null;
        }
        return jjM24256zyhKqkFVOX.getSelectedProtocol(sSLSocket);
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean isSupported() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean matchesSocket(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return this.f22075zyhKqkFVOX.matchesSocket(sSLSocket);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized Jj m24256zyhKqkFVOX(SSLSocket sSLSocket) {
        try {
            if (this.f22074EcrQTnpuWeUzy == null && this.f22075zyhKqkFVOX.matchesSocket(sSLSocket)) {
                this.f22074EcrQTnpuWeUzy = this.f22075zyhKqkFVOX.create(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f22074EcrQTnpuWeUzy;
    }
}
