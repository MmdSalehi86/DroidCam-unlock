package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkj;
import com.google.android.gms.internal.ads.zzcej;
import com.google.android.gms.internal.ads.zzceq;
import com.google.android.gms.internal.ads.zzfpw;
import com.google.android.gms.internal.ads.zzfqg;
import com.google.android.gms.internal.ads.zzhbt;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzy implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzceq f25002EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzfpw f25003RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzcej f25004ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 f25005zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzap f25006oBRSAaY;

    public zzy(zzap zzapVar, InterfaceFutureC0647g3 interfaceFutureC0647g3, zzceq zzceqVar, zzcej zzcejVar, zzfpw zzfpwVar) {
        this.f25005zyhKqkFVOX = interfaceFutureC0647g3;
        this.f25002EcrQTnpuWeUzy = zzceqVar;
        this.f25004ixm = zzcejVar;
        this.f25003RSAaYb = zzfpwVar;
        Objects.requireNonNull(zzapVar);
        this.f25006oBRSAaY = zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f25005zyhKqkFVOX;
        AtomicBoolean atomicBooleanM27661RSAaY = this.f25006oBRSAaY.m27661RSAaY();
        zzbc zzbcVar = (zzbc) obj;
        zzfqg zzfqgVarM27624xd2622f69 = zzap.m27624xd2622f69(interfaceFutureC0647g3, this.f25002EcrQTnpuWeUzy);
        atomicBooleanM27661RSAaY.set(true);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30230oBRSAaYbLdH)).booleanValue()) {
            try {
                zzcej zzcejVar = this.f25004ixm;
                if (zzcejVar != null) {
                    zzcejVar.mo32023xm("QueryInfo generation has been disabled.");
                }
            } catch (RemoteException e) {
                String strConcat = "QueryInfo generation has been disabled.".concat(e.toString());
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(strConcat);
            }
            if (!((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() || zzfqgVarM27624xd2622f69 == null) {
                return;
            }
            zzfpw zzfpwVar = this.f25003RSAaYb;
            zzfpwVar.mo35930MlCixm("QueryInfo generation has been disabled.");
            zzfpwVar.mo35922vIEcrQTnpuWeU(false);
            zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(zzfpwVar);
            zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
            return;
        }
        try {
            if (zzbcVar == null) {
                zzcej zzcejVar2 = this.f25004ixm;
                if (zzcejVar2 != null) {
                    zzcejVar2.mo32022xd714511d(null, null, null);
                }
                zzfpw zzfpwVar2 = this.f25003RSAaYb;
                zzfpwVar2.mo35922vIEcrQTnpuWeU(true);
                if (!((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() || zzfqgVarM27624xd2622f69 == null) {
                    return;
                }
                zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(zzfpwVar2);
                zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
                return;
            }
            try {
                if (TextUtils.isEmpty(new JSONObject(zzbcVar.f24918EcrQTnpuWeUzy).optString("request_id", ""))) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The request ID is empty in request JSON.");
                    zzcej zzcejVar3 = this.f25004ixm;
                    if (zzcejVar3 != null) {
                        zzcejVar3.mo32023xm("Internal error: request ID is empty in request JSON.");
                    }
                    zzfpw zzfpwVar3 = this.f25003RSAaYb;
                    zzfpwVar3.mo35930MlCixm("Request ID empty");
                    zzfpwVar3.mo35922vIEcrQTnpuWeU(false);
                    if (!((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() || zzfqgVarM27624xd2622f69 == null) {
                        return;
                    }
                    zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(zzfpwVar3);
                    zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
                    return;
                }
                Bundle bundle = zzbcVar.f24919RSAaYb;
                zzap zzapVar = this.f25006oBRSAaY;
                if (zzapVar.m27657wGPDjtfZ() && bundle != null && bundle.getInt(zzapVar.m27649xdf894851(), -1) == -1) {
                    bundle.putInt(zzapVar.m27649xdf894851(), zzapVar.m27640xd324ba0f().get());
                }
                if (zzapVar.m27634EcrQTnpuWeUzy() && bundle != null && TextUtils.isEmpty(bundle.getString(zzapVar.m27668WeUzyhKqkFVO()))) {
                    if (TextUtils.isEmpty(zzapVar.m27627BRSAaYbL())) {
                        zzapVar.m27664ixm(com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(zzapVar.m27646oBR(), zzapVar.m27628aYbLdHgwGPDjtfZ().f24340hKqkFVOX));
                    }
                    bundle.putString(zzapVar.m27668WeUzyhKqkFVO(), zzapVar.m27627BRSAaYbL());
                }
                zzcej zzcejVar4 = this.f25004ixm;
                if (zzcejVar4 != null) {
                    zzcejVar4.mo32022xd714511d(zzbcVar.f24921zyhKqkFVOX, zzbcVar.f24918EcrQTnpuWeUzy, bundle);
                }
                this.f25003RSAaYb.mo35922vIEcrQTnpuWeU(true);
                if (!((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() || zzfqgVarM27624xd2622f69 == null) {
                    return;
                }
                zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(this.f25003RSAaYb);
                zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
            } catch (JSONException e2) {
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to create JSON object from the request string.");
                zzcej zzcejVar5 = this.f25004ixm;
                if (zzcejVar5 != null) {
                    String string = e2.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 33);
                    sb.append("Internal error for request JSON: ");
                    sb.append(string);
                    zzcejVar5.mo32023xm(sb.toString());
                }
                zzfpw zzfpwVar4 = this.f25003RSAaYb;
                zzfpwVar4.mo35927ixm(e2);
                zzfpwVar4.mo35922vIEcrQTnpuWeU(false);
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e2, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (!((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() || zzfqgVarM27624xd2622f69 == null) {
                    return;
                }
                zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(zzfpwVar4);
                zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
            }
        } catch (RemoteException e3) {
            zzfpw zzfpwVar5 = this.f25003RSAaYb;
            zzfpwVar5.mo35927ixm(e3);
            zzfpwVar5.mo35922vIEcrQTnpuWeU(false);
            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e3);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e3, "SignalGeneratorImpl.generateSignals.onSuccess");
        } finally {
            if (((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() && zzfqgVarM27624xd2622f69 != null) {
                zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(this.f25003RSAaYb);
                zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        String message = th.getMessage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29751fZsNJM)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "SignalGeneratorImpl.generateSignals");
        } else {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "SignalGeneratorImpl.generateSignals");
        }
        zzfqg zzfqgVarM27624xd2622f69 = zzap.m27624xd2622f69(this.f25005zyhKqkFVOX, this.f25002EcrQTnpuWeUzy);
        if (((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue() && zzfqgVarM27624xd2622f69 != null) {
            zzfpw zzfpwVar = this.f25003RSAaYb;
            zzfpwVar.mo35927ixm(th);
            zzfpwVar.mo35922vIEcrQTnpuWeU(false);
            zzfqgVarM27624xd2622f69.m35994zyhKqkFVOX(zzfpwVar);
            zzfqgVarM27624xd2622f69.m35993puWeUzyhK();
        }
        zzcej zzcejVar = this.f25004ixm;
        if (zzcejVar == null) {
            return;
        }
        try {
            if (!"Unknown format is no longer supported.".equals(message)) {
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 16);
                sb.append("Internal error. ");
                sb.append(message);
                message = sb.toString();
            }
            zzcejVar.mo32023xm(message);
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
    }
}
