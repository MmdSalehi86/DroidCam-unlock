package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfvw implements zzfvu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfvu f40122zyhKqkFVOX;

    public zzfvw(zzfvu zzfvuVar) {
        this.f40122zyhKqkFVOX = zzfvuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfvu
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo36402EcrQTnpuWeUzy(View view, JSONObject jSONObject, zzfvt zzfvtVar, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        zzfvi zzfviVarM36355zyhKqkFVOX = zzfvi.m36355zyhKqkFVOX();
        if (zzfviVarM36355zyhKqkFVOX != null) {
            Collection collectionM36359jtfZsNJMlC = zzfviVarM36355zyhKqkFVOX.m36359jtfZsNJMlC();
            int size = collectionM36359jtfZsNJMlC.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator it = collectionM36359jtfZsNJMlC.iterator();
            while (it.hasNext()) {
                View viewM36323lCixm = ((zzfuo) it.next()).m36323lCixm();
                if (viewM36323lCixm != null && viewM36323lCixm.isAttachedToWindow() && viewM36323lCixm.isShown()) {
                    View view2 = viewM36323lCixm;
                    while (true) {
                        if (view2 == null) {
                            View rootView = viewM36323lCixm.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float z3 = rootView.getZ();
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i = size2 - 1;
                                    if (((View) arrayList.get(i)).getZ() <= z3) {
                                        break;
                                    } else {
                                        size2 = i;
                                    }
                                }
                                arrayList.add(size2, rootView);
                                break;
                            }
                            break;
                        }
                        if (view2.getAlpha() == 0.0f) {
                            break;
                        }
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            zzfvtVar.mo36401zyhKqkFVOX((View) arrayList.get(i2), this.f40122zyhKqkFVOX, jSONObject, z2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final JSONObject mo36403zyhKqkFVOX(View view) {
        JSONObject jSONObjectM36425EcrQTnpuWeUzy = zzfwe.m36425EcrQTnpuWeUzy(0, 0, 0, 0);
        int iM36434EcrQTnpuWeUzy = zzfwh.m36434EcrQTnpuWeUzy();
        int i = iM36434EcrQTnpuWeUzy - 1;
        if (iM36434EcrQTnpuWeUzy == 0) {
            throw null;
        }
        try {
            jSONObjectM36425EcrQTnpuWeUzy.put("noOutputDevice", i == 0);
            return jSONObjectM36425EcrQTnpuWeUzy;
        } catch (JSONException e) {
            zzfwf.m36433zyhKqkFVOX("Error with setting output device status", e);
            return jSONObjectM36425EcrQTnpuWeUzy;
        }
    }
}
