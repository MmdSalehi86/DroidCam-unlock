package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzqu;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzis implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ String f48306EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48307ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbg f48308zyhKqkFVOX;

    public zzis(zzjc zzjcVar, zzbg zzbgVar, String str) {
        this.f48308zyhKqkFVOX = zzbgVar;
        this.f48306EcrQTnpuWeUzy = str;
        Objects.requireNonNull(zzjcVar);
        this.f48307ixm = zzjcVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Throwable {
        zzlo zzloVar;
        byte[] bArr;
        zzpf zzpfVar;
        zzpm zzpmVar;
        zzpf zzpfVar2;
        Bundle bundle;
        String str;
        boolean z;
        Object obj;
        com.google.android.gms.internal.measurement.zzhz zzhzVar;
        zzbc zzbcVarM44813zyhKqkFVOX;
        long j;
        byte[] bArr2;
        zzjc zzjcVar = this.f48307ixm;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzlo zzloVarM45470JMlC = zzjcVar.m45170zyhKqkFV().m45470JMlC();
        zzloVarM45470JMlC.mo44836puWeUzyhK();
        zzib zzibVar = zzloVarM45470JMlC.f48345zyhKqkFVOX;
        zzib.m45125zyhKqkFVOX();
        zzbg zzbgVar = this.f48308zyhKqkFVOX;
        Preconditions.m28484qkFVOXoB(zzbgVar);
        String str2 = this.f48306EcrQTnpuWeUzy;
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        String str3 = zzbgVar.f47760hKqkFVOX;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44910ixm("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        zzpf zzpfVar3 = zzloVarM45470JMlC.f48736EcrQTnpuWeUzy;
        com.google.android.gms.internal.measurement.zzhz zzhzVarM42799xb13f1487 = com.google.android.gms.internal.measurement.zzib.m42799xb13f1487();
        zzpfVar3.m45481hKqkFVO().m44766sNJMlC();
        try {
            zzh zzhVarM44737tfZsNJ = zzpfVar3.m45481hKqkFVO().m44737tfZsNJ(str2);
            if (zzhVarM44737tfZsNJ != null) {
                if (zzhVarM44737tfZsNJ.m44948RSAaYb()) {
                    com.google.android.gms.internal.measurement.zzic zzicVarM42913jtfZsNJMl = com.google.android.gms.internal.measurement.zzid.m42913jtfZsNJMl();
                    zzicVarM42913jtfZsNJMl.m42817vIEcrQTnpuWeU(1);
                    zzicVarM42913jtfZsNJMl.m42910hKqkFVOX("android");
                    if (!TextUtils.isEmpty(zzhVarM44737tfZsNJ.m44958AaYbLdH())) {
                        zzicVarM42913jtfZsNJMl.m42851eUzyhK(zzhVarM44737tfZsNJ.m44958AaYbLdH());
                    }
                    if (!TextUtils.isEmpty(zzhVarM44737tfZsNJ.m45026x9b5a29ab())) {
                        zzicVarM42913jtfZsNJMl.m42868Cixm((String) Preconditions.m28484qkFVOXoB(zzhVarM44737tfZsNJ.m45026x9b5a29ab()));
                    }
                    if (!TextUtils.isEmpty(zzhVarM44737tfZsNJ.m44965puWeUzyh())) {
                        zzicVarM42913jtfZsNJMl.m42875YbLdHgw((String) Preconditions.m28484qkFVOXoB(zzhVarM44737tfZsNJ.m44965puWeUzyh()));
                    }
                    if (zzhVarM44737tfZsNJ.m44975hKqkFVO() != -2147483648L) {
                        zzicVarM42913jtfZsNJMl.m42888HgwGPDjtfZsNJMl((int) zzhVarM44737tfZsNJ.m44975hKqkFVO());
                    }
                    zzicVarM42913jtfZsNJMl.m42835OXoBRS(zzhVarM44737tfZsNJ.m44963JMlC());
                    zzicVarM42913jtfZsNJMl.m42842JMlC(zzhVarM44737tfZsNJ.m44938EcrQTnpuWeUzy());
                    String strM44993qkFVOXoB = zzhVarM44737tfZsNJ.m44993qkFVOXoB();
                    if (!TextUtils.isEmpty(strM44993qkFVOXoB)) {
                        zzicVarM42913jtfZsNJMl.m42905oBRSAaYbLdHgwGPD(strM44993qkFVOXoB);
                    }
                    zzicVarM42913jtfZsNJMl.m42854TnpuWeUzyhK(zzhVarM44737tfZsNJ.m44964LdHgwGPDjtfZ());
                    zzjk zzjkVarM45516qkFVOXoBRSAaY = zzloVarM45470JMlC.f48736EcrQTnpuWeUzy.m45516qkFVOXoBRSAaY(str2);
                    zzicVarM42913jtfZsNJMl.m42901tfZsNJMlCixm(zzhVarM44737tfZsNJ.m44969tfZsNJ());
                    if (zzibVar.m45157qkFVOXoBRSAaY() && zzloVarM45470JMlC.f48345zyhKqkFVOX.m45141sNJMlCixm().m44690YbLdHgwGPDjtfZsN(zzicVarM42913jtfZsNJMl.m42845XoBRSAaYbLdHgw()) && zzjkVarM45516qkFVOXoBRSAaY.m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        zzicVarM42913jtfZsNJMl.m42841fZsNJMlCix(null);
                    }
                    zzicVarM42913jtfZsNJMl.m42848tfZsNJ(zzjkVarM45516qkFVOXoBRSAaY.m45201YbLdHgwGPDjtfZsN());
                    if (zzjkVarM45516qkFVOXoBRSAaY.m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE) && zzhVarM44737tfZsNJ.m45018VOXoBRSAaYb()) {
                        Pair pairM45363qkFVOXoB = zzpfVar3.m45475tfZsNJ().m45363qkFVOXoB(zzhVarM44737tfZsNJ.m44958AaYbLdH(), zzjkVarM45516qkFVOXoBRSAaY);
                        if (zzhVarM44737tfZsNJ.m45018VOXoBRSAaYb() && !TextUtils.isEmpty((CharSequence) pairM45363qkFVOXoB.first)) {
                            try {
                                zzicVarM42913jtfZsNJMl.m42867sNJMlCixm(zzlo.m45279qkFVOXoB((String) pairM45363qkFVOXoB.first, Long.toString(zzbgVar.f47758RSAaY)));
                                Object obj2 = pairM45363qkFVOXoB.second;
                                if (obj2 != null) {
                                    zzicVarM42913jtfZsNJMl.m42898Cixm(((Boolean) obj2).booleanValue());
                                }
                            } catch (SecurityException e) {
                                zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Resettable device id encryption failed", e.getMessage());
                                bArr = new byte[0];
                                zzpfVar = zzloVarM45470JMlC.f48736EcrQTnpuWeUzy;
                                zzpfVar.m45481hKqkFVO().m44784oBRSAaYbLdHgwGPD();
                                return bArr;
                            }
                        }
                    }
                    zzib zzibVar2 = zzloVarM45470JMlC.f48345zyhKqkFVOX;
                    zzibVar2.m45139eUzyhK().m45176DjtfZs();
                    zzicVarM42913jtfZsNJMl.m42899jtfZsNJMlC(Build.MODEL);
                    zzibVar2.m45139eUzyhK().m45176DjtfZs();
                    zzicVarM42913jtfZsNJMl.m42882LdHgwGPDjtfZsNJM(Build.VERSION.RELEASE);
                    zzicVarM42913jtfZsNJMl.m42839EcrQTnpuWeU((int) zzibVar2.m45139eUzyhK().m44809RSAaYbLdHgwGP());
                    zzicVarM42913jtfZsNJMl.m42825lCixm(zzibVar2.m45139eUzyhK().m44807EcrQTnpuWeU());
                    try {
                        if (zzjkVarM45516qkFVOXoBRSAaY.m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE) && zzhVarM44737tfZsNJ.m45024oBRSAaYb() != null) {
                            zzicVarM42913jtfZsNJMl.m42900Cixm(zzlo.m45279qkFVOXoB((String) Preconditions.m28484qkFVOXoB(zzhVarM44737tfZsNJ.m45024oBRSAaYb()), Long.toString(zzbgVar.f47758RSAaY)));
                        }
                        if (!TextUtils.isEmpty(zzhVarM44737tfZsNJ.m45014Cixm())) {
                            zzicVarM42913jtfZsNJMl.m42895bLdHgwGPDjtfZs((String) Preconditions.m28484qkFVOXoB(zzhVarM44737tfZsNJ.m45014Cixm()));
                        }
                        String strM44958AaYbLdH = zzhVarM44737tfZsNJ.m44958AaYbLdH();
                        zzpf zzpfVar4 = zzloVarM45470JMlC.f48736EcrQTnpuWeUzy;
                        List listM44730fZsNJMlCix = zzpfVar4.m45481hKqkFVO().m44730fZsNJMlCix(strM44958AaYbLdH);
                        Iterator it = listM44730fZsNJMlCix.iterator();
                        do {
                            if (!it.hasNext()) {
                                zzpmVar = null;
                                break;
                            }
                            zzpmVar = (zzpm) it.next();
                        } while (!"_lte".equals(zzpmVar.f48845ixm));
                        if (zzpmVar == null || zzpmVar.f48847oBRSAaY == null) {
                            zzpm zzpmVar2 = new zzpm(strM44958AaYbLdH, "auto", "_lte", zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), 0L);
                            listM44730fZsNJMlCix.add(zzpmVar2);
                            zzpfVar4.m45481hKqkFVO().m44770Cixm(zzpmVar2);
                        }
                        com.google.android.gms.internal.measurement.zziu[] zziuVarArr = new com.google.android.gms.internal.measurement.zziu[listM44730fZsNJMlCix.size()];
                        for (int i = 0; i < listM44730fZsNJMlCix.size(); i++) {
                            com.google.android.gms.internal.measurement.zzit zzitVarM43136YbLdHgwGPDjtfZsN = com.google.android.gms.internal.measurement.zziu.m43136YbLdHgwGPDjtfZsN();
                            zzitVarM43136YbLdHgwGPDjtfZsN.m43132AaYbLdHgwGPDjtfZ(((zzpm) listM44730fZsNJMlCix.get(i)).f48845ixm);
                            zzitVarM43136YbLdHgwGPDjtfZsN.m43130sNJMlCixm(((zzpm) listM44730fZsNJMlCix.get(i)).f48844RSAaYb);
                            zzpfVar4.m45507qkFVOXoBRSAaY().m45574ZsNJMlCixm(zzitVarM43136YbLdHgwGPDjtfZsN, ((zzpm) listM44730fZsNJMlCix.get(i)).f48847oBRSAaY);
                            zziuVarArr[i] = (com.google.android.gms.internal.measurement.zziu) zzitVarM43136YbLdHgwGPDjtfZsN.m43395ixm();
                        }
                        zzicVarM42913jtfZsNJMl.m42871hKqkFVOXoB(Arrays.asList(zziuVarArr));
                        zzpf zzpfVar5 = zzloVarM45470JMlC.f48736EcrQTnpuWeUzy;
                        zzpfVar5.m45511zyhKq(zzhVarM44737tfZsNJ, zzicVarM42913jtfZsNJMl);
                        zzpfVar5.m45489RSAaYbLdHgwGP(zzhVarM44737tfZsNJ, zzicVarM42913jtfZsNJMl);
                        zzgu zzguVarM44932zyhKqkFVOX = zzgu.m44932zyhKqkFVOX(zzbgVar);
                        zzib zzibVar3 = zzloVarM45470JMlC.f48345zyhKqkFVOX;
                        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar3.m45152LdHgwGPDjtfZsNJM();
                        Bundle bundle2 = zzguVarM44932zyhKqkFVOX.f48063RSAaYb;
                        zzpoVarM45152LdHgwGPDjtfZsNJM.m45624sNJMlCixm(bundle2, zzpfVar4.m45481hKqkFVO().m44755Cixm(str2));
                        zzibVar3.m45152LdHgwGPDjtfZsNJM().m45620lCixm(zzguVarM44932zyhKqkFVOX, zzibVar3.m45141sNJMlCixm().m44681sNJMlCixm(str2));
                        bundle2.putLong("_c", 1L);
                        zzibVar3.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Marking in-app purchase as real-time");
                        bundle2.putLong("_r", 1L);
                        String str4 = zzbgVar.f47757VOXoBRSAa;
                        bundle2.putString("_o", str4);
                        if (zzibVar3.m45152LdHgwGPDjtfZsNJM().m45650VOXoBRSAaYb(zzicVarM42913jtfZsNJMl.m42845XoBRSAaYbLdHgw(), zzhVarM44737tfZsNJ.m44944hKqkFVOXoB())) {
                            zzibVar3.m45152LdHgwGPDjtfZsNJM().m45614VOXoBRSAa(bundle2, "_dbg", 1L);
                            zzibVar3.m45152LdHgwGPDjtfZsNJM().m45614VOXoBRSAa(bundle2, "_r", 1L);
                        }
                        zzav zzavVarM45481hKqkFVO = zzpfVar4.m45481hKqkFVO();
                        String str5 = zzbgVar.f47760hKqkFVOX;
                        zzbc zzbcVarM44775Cixm = zzavVarM45481hKqkFVO.m44775Cixm(str2, str5);
                        if (zzbcVarM44775Cixm == null) {
                            zzpfVar2 = zzpfVar5;
                            obj = null;
                            bundle = bundle2;
                            str = str4;
                            zzbcVarM44813zyhKqkFVOX = new zzbc(str2, str5, 0L, 0L, 0L, zzbgVar.f47758RSAaY, 0L, null, null, null, null);
                            z = true;
                            j = 0;
                            zzhzVar = zzhzVarM42799xb13f1487;
                        } else {
                            zzpfVar2 = zzpfVar5;
                            bundle = bundle2;
                            str = str4;
                            z = true;
                            obj = null;
                            zzhzVar = zzhzVarM42799xb13f1487;
                            long j2 = zzbcVarM44775Cixm.f47751jtfZsNJMlC;
                            zzbcVarM44813zyhKqkFVOX = zzbcVarM44775Cixm.m44813zyhKqkFVOX(zzbgVar.f47758RSAaY);
                            j = j2;
                        }
                        zzbc zzbcVar = zzbcVarM44813zyhKqkFVOX;
                        zzpfVar4.m45481hKqkFVO().m44717yhKqkFVOX(zzbcVar);
                        zzib zzibVar4 = zzloVarM45470JMlC.f48345zyhKqkFVOX;
                        boolean z2 = z;
                        zzpf zzpfVar6 = zzpfVar2;
                        try {
                            zzbb zzbbVar = new zzbb(zzibVar4, str, str2, str5, zzbgVar.f47758RSAaY, j, bundle);
                            com.google.android.gms.internal.measurement.zzhr zzhrVarM42723zyhKq = com.google.android.gms.internal.measurement.zzhs.m42723zyhKq();
                            zzhrVarM42723zyhKq.m42705xb13f1487(zzbbVar.f47738RSAaYb);
                            zzhrVarM42723zyhKq.m42711eUzyhK(zzbbVar.f47737EcrQTnpuWeUzy);
                            zzhrVarM42723zyhKq.m42713sNJMlCixm(zzbbVar.f47742oBRSAaY);
                            zzbe zzbeVar = zzbbVar.f47741jtfZsNJMlC;
                            zzbd zzbdVar = new zzbd(zzbeVar);
                            while (zzbdVar.hasNext()) {
                                String next = zzbdVar.next();
                                com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
                                zzhvVarM42762Cixm.m42758AaYbLdHgwGPDjtfZ(next);
                                Object objM44815x30d4d93a = zzbeVar.m44815x30d4d93a(next);
                                if (objM44815x30d4d93a != null) {
                                    zzpfVar4.m45507qkFVOXoBRSAaY().m45571EcrQTnpuWeU(zzhvVarM42762Cixm, objM44815x30d4d93a);
                                    zzhrVarM42723zyhKq.m42710zyhKqkFVO(zzhvVarM42762Cixm);
                                }
                            }
                            zzicVarM42913jtfZsNJMl.m42821sNJMl(zzhrVarM42723zyhKq);
                            com.google.android.gms.internal.measurement.zzie zzieVarM43070lCixm = com.google.android.gms.internal.measurement.zzig.m43070lCixm();
                            com.google.android.gms.internal.measurement.zzht zzhtVarM42744lCixm = com.google.android.gms.internal.measurement.zzhu.m42744lCixm();
                            zzhtVarM42744lCixm.m42743AaYbLdHgwGPDjtfZ(zzbcVar.f47747ixm);
                            zzhtVarM42744lCixm.m42742sNJMlCixm(str5);
                            zzieVarM43070lCixm.m43069sNJMlCixm(zzhtVarM42744lCixm);
                            zzicVarM42913jtfZsNJMl.m42908x9b5a29ab(zzieVarM43070lCixm);
                            zzicVarM42913jtfZsNJMl.m42893Cixm(zzpfVar4.m45484zyhKq().m44657qkFVOXoB(zzhVarM44737tfZsNJ.m44958AaYbLdH(), Collections.EMPTY_LIST, zzicVarM42913jtfZsNJMl.m42890sNJMlCi(), Long.valueOf(zzhrVarM42723zyhKq.m42706OXoBRS()), Long.valueOf(zzhrVarM42723zyhKq.m42706OXoBRS()), false));
                            if (zzhrVarM42723zyhKq.m42715YbLdHgw()) {
                                zzicVarM42913jtfZsNJMl.m42902VOXoBRSAa(zzhrVarM42723zyhKq.m42706OXoBRS());
                                zzicVarM42913jtfZsNJMl.m42892oBRSAaYbLdHgwGPDj(zzhrVarM42723zyhKq.m42706OXoBRS());
                            }
                            long jM45008HgwGPDjtfZsNJMl = zzhVarM44737tfZsNJ.m45008HgwGPDjtfZsNJMl();
                            if (jM45008HgwGPDjtfZsNJMl != 0) {
                                zzicVarM42913jtfZsNJMl.m42859sNJMlCixm(jM45008HgwGPDjtfZsNJMl);
                            }
                            long jM45015bLdHgwGPDjtfZs = zzhVarM44737tfZsNJ.m45015bLdHgwGPDjtfZs();
                            if (jM45015bLdHgwGPDjtfZs != 0) {
                                zzicVarM42913jtfZsNJMl.m42834xa7fb02d5(jM45015bLdHgwGPDjtfZs);
                            } else if (jM45008HgwGPDjtfZsNJMl != 0) {
                                zzicVarM42913jtfZsNJMl.m42834xa7fb02d5(jM45008HgwGPDjtfZsNJMl);
                            }
                            String strM45001sNJMlC = zzhVarM44737tfZsNJ.m45001sNJMlC();
                            zzqu.m43876zyhKqkFVOX();
                            if (zzibVar3.m45141sNJMlCixm().m44673EcrQTnpuWeU(str2, zzfx.f47999fZsNJMl) && strM45001sNJMlC != null) {
                                zzicVarM42913jtfZsNJMl.m42829lCixm(strM45001sNJMlC);
                            }
                            zzhVarM44737tfZsNJ.m44943DjtfZs();
                            zzicVarM42913jtfZsNJMl.m42873YbLdHgwG((int) zzhVarM44737tfZsNJ.m45011qkFVOXoBRSAaY());
                            zzibVar3.m45141sNJMlCixm().m44674VOXoBRSAa();
                            zzicVarM42913jtfZsNJMl.m42830xb13f1487(130000L);
                            zzicVarM42913jtfZsNJMl.m42897bLdHgwGPDjt(zzibVar3.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                            zzicVarM42913jtfZsNJMl.m42820yhKqkFVOXoB(z2);
                            zzpfVar6.m45513AaYbLdHgwGPDjtfZ(zzicVarM42913jtfZsNJMl.m42845XoBRSAaYbLdHgw(), zzicVarM42913jtfZsNJMl);
                            zzhzVar.m42793LdHgwGPDjtfZsNJM(zzicVarM42913jtfZsNJMl);
                            zzhVarM44737tfZsNJ.m44954LdHgwGPDj(zzicVarM42913jtfZsNJMl.m42872ZsNJMlCixm());
                            zzhVarM44737tfZsNJ.m45006Cixm(zzicVarM42913jtfZsNJMl.m42909ixm());
                            zzpfVar4.m45481hKqkFVO().m44721lCixm(zzhVarM44737tfZsNJ, false, false);
                            zzpfVar4.m45481hKqkFVO().m44753HgwGPDjtf();
                            zzpfVar4.m45481hKqkFVO().m44784oBRSAaYbLdHgwGPD();
                            try {
                                return zzpfVar4.m45507qkFVOXoBRSAaY().m45583ixm(((com.google.android.gms.internal.measurement.zzib) zzhzVar.m43395ixm()).m43228oBRSAaY());
                            } catch (IOException e2) {
                                zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Failed to bundle and serialize. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), e2);
                                return obj;
                            }
                        } catch (Throwable th) {
                            th = th;
                            zzloVar = zzloVarM45470JMlC;
                        }
                    } catch (SecurityException e3) {
                        zzloVar = zzloVarM45470JMlC;
                        try {
                            zzloVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("app instance id encryption failed", e3.getMessage());
                            bArr = new byte[0];
                            zzpfVar = zzloVar.f48736EcrQTnpuWeUzy;
                            zzpfVar.m45481hKqkFVO().m44784oBRSAaYbLdHgwGPD();
                            return bArr;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } else {
                    zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Log and bundle disabled. package_name", str2);
                    bArr2 = new byte[0];
                }
                zzloVar.f48736EcrQTnpuWeUzy.m45481hKqkFVO().m44784oBRSAaYbLdHgwGPD();
                throw th;
            }
            zzloVarM45470JMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Log and bundle not available. package_name", str2);
            bArr2 = new byte[0];
            zzpfVar3.m45481hKqkFVO().m44784oBRSAaYbLdHgwGPD();
            return bArr2;
        } catch (Throwable th3) {
            th = th3;
            zzloVar = zzloVarM45470JMlC;
        }
    }
}
