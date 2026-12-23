package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzot extends zzok {
    public zzot(zzpf zzpfVar) {
        super(zzpfVar);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final boolean m45425DjtfZs(String str) {
        String str2 = (String) zzfx.f47956ixm.m44837EcrQTnpuWeUzy(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    private final String m45426YbLdHgwGPDjtfZsN(String str) {
        String strM45087AaYbLdHgwGPDjtfZ = this.f48736EcrQTnpuWeUzy.m45471puWeUzyh().m45087AaYbLdHgwGPDjtfZ(str);
        if (TextUtils.isEmpty(strM45087AaYbLdHgwGPDjtfZ)) {
            return (String) zzfx.f47986OXoBRSAaYbL.m44837EcrQTnpuWeUzy(null);
        }
        Uri uri = Uri.parse((String) zzfx.f47986OXoBRSAaYbL.m44837EcrQTnpuWeUzy(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(strM45087AaYbLdHgwGPDjtfZ).length() + 1 + String.valueOf(authority).length());
        sb.append(strM45087AaYbLdHgwGPDjtfZ);
        sb.append(".");
        sb.append(authority);
        builderBuildUpon.authority(sb.toString());
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m45427fZsNJMl(String str, com.google.android.gms.internal.measurement.zzin zzinVar) {
        com.google.android.gms.internal.measurement.zzgl zzglVarM45074sNJMlCixm;
        mo44836puWeUzyhK();
        return (zzinVar != com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE || m45425DjtfZs(str) || (zzglVarM45074sNJMlCixm = this.f48736EcrQTnpuWeUzy.m45471puWeUzyh().m45074sNJMlCixm(str)) == null || !zzglVarM45074sNJMlCixm.m42553ixm() || zzglVarM45074sNJMlCixm.m42556Cixm().m42567XoBRSAaYbLdHgw().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzos m45428lCixm(String str) {
        zzh zzhVarM44737tfZsNJ;
        zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
        zzh zzhVarM44737tfZsNJ2 = zzpfVar.m45481hKqkFVO().m44737tfZsNJ(str);
        zzos zzosVar = null;
        if (zzhVarM44737tfZsNJ2 == null || !zzhVarM44737tfZsNJ2.m45004ixm()) {
            return new zzos(m45426YbLdHgwGPDjtfZsN(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, null);
        }
        com.google.android.gms.internal.measurement.zzil zzilVarM43118EcrQTnpuWeU = com.google.android.gms.internal.measurement.zzis.m43118EcrQTnpuWeU();
        zzilVarM43118EcrQTnpuWeU.m43112AaYbLdHgwGPDjtfZ(2);
        zzilVarM43118EcrQTnpuWeU.m43111sNJMlCixm((com.google.android.gms.internal.measurement.zzin) Preconditions.m28484qkFVOXoB(com.google.android.gms.internal.measurement.zzin.m43114RSAaYb(zzhVarM44737tfZsNJ2.m44994YbLdHgw())));
        String strM45024oBRSAaYb = zzhVarM44737tfZsNJ2.m45024oBRSAaYb();
        com.google.android.gms.internal.measurement.zzgl zzglVarM45074sNJMlCixm = zzpfVar.m45471puWeUzyh().m45074sNJMlCixm(str);
        if (zzglVarM45074sNJMlCixm == null || (zzhVarM44737tfZsNJ = zzpfVar.m45481hKqkFVO().m44737tfZsNJ(str)) == null || ((!zzglVarM45074sNJMlCixm.m42553ixm() || zzglVarM45074sNJMlCixm.m42556Cixm().m42568Cixm() != 100) && !this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45650VOXoBRSAaYb(str, zzhVarM44737tfZsNJ.m44944hKqkFVOXoB()) && (TextUtils.isEmpty(strM45024oBRSAaYb) || Math.abs(strM45024oBRSAaYb.hashCode() % 100) >= zzglVarM45074sNJMlCixm.m42556Cixm().m42568Cixm()))) {
            zzilVarM43118EcrQTnpuWeU.m43113hKqkFVOX(3);
            return new zzos(m45426YbLdHgwGPDjtfZsN(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, (com.google.android.gms.internal.measurement.zzis) zzilVarM43118EcrQTnpuWeU.m43395ixm());
        }
        String strM44958AaYbLdH = zzhVarM44737tfZsNJ2.m44958AaYbLdH();
        zzilVarM43118EcrQTnpuWeU.m43112AaYbLdHgwGPDjtfZ(2);
        com.google.android.gms.internal.measurement.zzgl zzglVarM45074sNJMlCixm2 = zzpfVar.m45471puWeUzyh().m45074sNJMlCixm(zzhVarM44737tfZsNJ2.m44958AaYbLdH());
        if (zzglVarM45074sNJMlCixm2 == null || !zzglVarM45074sNJMlCixm2.m42553ixm()) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Missing sgtm_setting in remote config. appId", strM44958AaYbLdH);
            zzilVarM43118EcrQTnpuWeU.m43113hKqkFVOX(4);
        } else {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(zzhVarM44737tfZsNJ2.m44944hKqkFVOXoB())) {
                map.put("x-gtm-server-preview", zzhVarM44737tfZsNJ2.m44944hKqkFVOXoB());
            }
            String strM42567XoBRSAaYbLdHgw = zzglVarM45074sNJMlCixm2.m42556Cixm().m42567XoBRSAaYbLdHgw();
            com.google.android.gms.internal.measurement.zzin zzinVarM43114RSAaYb = com.google.android.gms.internal.measurement.zzin.m43114RSAaYb(zzhVarM44737tfZsNJ2.m44994YbLdHgw());
            if (zzinVarM43114RSAaYb != null && zzinVarM43114RSAaYb != com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE) {
                zzilVarM43118EcrQTnpuWeU.m43111sNJMlCixm(zzinVarM43114RSAaYb);
            } else if (m45425DjtfZs(zzhVarM44737tfZsNJ2.m44958AaYbLdH())) {
                zzilVarM43118EcrQTnpuWeU.m43111sNJMlCixm(com.google.android.gms.internal.measurement.zzin.PINNED_TO_SERVICE_UPLOAD);
            } else if (TextUtils.isEmpty(strM42567XoBRSAaYbLdHgw)) {
                zzilVarM43118EcrQTnpuWeU.m43111sNJMlCixm(com.google.android.gms.internal.measurement.zzin.MISSING_SGTM_SERVER_URL);
            } else {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Eligible for client side upload. appId", strM44958AaYbLdH);
                zzilVarM43118EcrQTnpuWeU.m43112AaYbLdHgwGPDjtfZ(3);
                zzilVarM43118EcrQTnpuWeU.m43111sNJMlCixm(com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE);
                zzosVar = new zzos(strM42567XoBRSAaYbLdHgw, map, zzlr.SGTM_CLIENT, (com.google.android.gms.internal.measurement.zzis) zzilVarM43118EcrQTnpuWeU.m43395ixm());
            }
            zzglVarM45074sNJMlCixm2.m42556Cixm().m42565lCixm();
            zzglVarM45074sNJMlCixm2.m42556Cixm().m42566EcrQTnpuWeU();
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45146ixm();
            if (TextUtils.isEmpty(strM42567XoBRSAaYbLdHgw)) {
                zzilVarM43118EcrQTnpuWeU.m43113hKqkFVOX(6);
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Local service, missing sgtm_server_url", zzhVarM44737tfZsNJ2.m44958AaYbLdH());
            } else {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Eligible for local service direct upload. appId", strM44958AaYbLdH);
                zzilVarM43118EcrQTnpuWeU.m43112AaYbLdHgwGPDjtfZ(5);
                zzilVarM43118EcrQTnpuWeU.m43113hKqkFVOX(2);
                zzosVar = new zzos(strM42567XoBRSAaYbLdHgw, map, zzlr.SGTM, (com.google.android.gms.internal.measurement.zzis) zzilVarM43118EcrQTnpuWeU.m43395ixm());
            }
        }
        return zzosVar != null ? zzosVar : new zzos(m45426YbLdHgwGPDjtfZsN(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, (com.google.android.gms.internal.measurement.zzis) zzilVarM43118EcrQTnpuWeU.m43395ixm());
    }
}
