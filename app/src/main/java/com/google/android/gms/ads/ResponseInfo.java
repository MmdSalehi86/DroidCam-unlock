package com.google.android.gms.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.ads.internal.util.client.zzo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ResponseInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f23905EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AdapterResponseInfo f23906ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdx f23907zyhKqkFVOX;

    public ResponseInfo(zzdx zzdxVar) {
        this.f23907zyhKqkFVOX = zzdxVar;
        if (zzdxVar != null) {
            try {
                List listMo26715oBRSAaY = zzdxVar.mo26715oBRSAaY();
                if (listMo26715oBRSAaY != null) {
                    Iterator it = listMo26715oBRSAaY.iterator();
                    while (it.hasNext()) {
                        AdapterResponseInfo adapterResponseInfoM26403oBRSAaY = AdapterResponseInfo.m26403oBRSAaY((zzv) it.next());
                        if (adapterResponseInfoM26403oBRSAaY != null) {
                            this.f23905EcrQTnpuWeUzy.add(adapterResponseInfoM26403oBRSAaY);
                        }
                    }
                }
            } catch (RemoteException e) {
                zzo.m27052RSAaYb("Could not forward getAdapterResponseInfo to ResponseInfo.", e);
            }
        }
        zzdx zzdxVar2 = this.f23907zyhKqkFVOX;
        if (zzdxVar2 == null) {
            return;
        }
        try {
            zzv zzvVarMo26714jtfZsNJMlC = zzdxVar2.mo26714jtfZsNJMlC();
            if (zzvVarMo26714jtfZsNJMlC != null) {
                this.f23906ixm = AdapterResponseInfo.m26403oBRSAaY(zzvVarMo26714jtfZsNJMlC);
            }
        } catch (RemoteException e2) {
            zzo.m27052RSAaYb("Could not forward getLoadedAdapterResponse to ResponseInfo.", e2);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static ResponseInfo m26433jtfZsNJMlC(zzdx zzdxVar) {
        return new ResponseInfo(zzdxVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static ResponseInfo m26434oBRSAaY(zzdx zzdxVar) {
        if (zzdxVar != null) {
            return new ResponseInfo(zzdxVar);
        }
        return null;
    }

    public String toString() {
        try {
            return m26436RSAaYb().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Bundle m26435EcrQTnpuWeUzy() {
        try {
            zzdx zzdxVar = this.f23907zyhKqkFVOX;
            if (zzdxVar != null) {
                return zzdxVar.mo26713YbLdHgwGPDjtfZsN();
            }
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Could not forward getResponseExtras to ResponseInfo.", e);
        }
        return new Bundle();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final JSONObject m26436RSAaYb() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strM26437ixm = m26437ixm();
        if (strM26437ixm == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strM26437ixm);
        }
        String strM26438zyhKqkFVOX = m26438zyhKqkFVOX();
        if (strM26438zyhKqkFVOX == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strM26438zyhKqkFVOX);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f23905EcrQTnpuWeUzy.iterator();
        while (it.hasNext()) {
            jSONArray.put(((AdapterResponseInfo) it.next()).m26408jtfZsNJMlC());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        AdapterResponseInfo adapterResponseInfo = this.f23906ixm;
        if (adapterResponseInfo != null) {
            jSONObject.put("Loaded Adapter Response", adapterResponseInfo.m26408jtfZsNJMlC());
        }
        Bundle bundleM26435EcrQTnpuWeUzy = m26435EcrQTnpuWeUzy();
        if (bundleM26435EcrQTnpuWeUzy != null) {
            jSONObject.put("Response Extras", zzay.m26560zyhKqkFVOX().m27024hKqkFVOX(bundleM26435EcrQTnpuWeUzy));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String m26437ixm() {
        try {
            zzdx zzdxVar = this.f23907zyhKqkFVOX;
            if (zzdxVar != null) {
                return zzdxVar.mo26710RSAaYb();
            }
            return null;
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Could not forward getResponseId to ResponseInfo.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String m26438zyhKqkFVOX() {
        try {
            zzdx zzdxVar = this.f23907zyhKqkFVOX;
            if (zzdxVar != null) {
                return zzdxVar.mo26711ixm();
            }
            return null;
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Could not forward getMediationAdapterClassName to ResponseInfo.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdx m26439qkFVOXoBRSAaY() {
        return this.f23907zyhKqkFVOX;
    }
}
