package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.SparseArray;
import com.dev47apps.obsdroidcam.InterfaceC2125YbLdHgwGPDjt;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzjv implements InterfaceC2125YbLdHgwGPDjt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzli f48387EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzog f48388zyhKqkFVOX;

    public zzjv(zzli zzliVar, zzog zzogVar) {
        this.f48388zyhKqkFVOX = zzogVar;
        Objects.requireNonNull(zzliVar);
        this.f48387EcrQTnpuWeUzy = zzliVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2125YbLdHgwGPDjt
    public final void onSuccess(Object obj) {
        zzli zzliVar = this.f48387EcrQTnpuWeUzy;
        zzliVar.mo44836puWeUzyhK();
        m45209EcrQTnpuWeUzy();
        zzliVar.m45272tfZsNJMlCixm(false);
        zzliVar.m45216vIEcrQTnpuWeU(1);
        zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Successfully registered trigger URI", this.f48388zyhKqkFVOX.f48731hKqkFVOX);
        zzliVar.m45218yhKqkFVOXoB();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45209EcrQTnpuWeUzy() {
        zzib zzibVar = this.f48387EcrQTnpuWeUzy.f48345zyhKqkFVOX;
        SparseArray sparseArrayM45054OXoBRSAaYbL = zzibVar.m45154AaYbLdHgwGPDjtfZ().m45054OXoBRSAaYbL();
        zzog zzogVar = this.f48388zyhKqkFVOX;
        sparseArrayM45054OXoBRSAaYbL.put(zzogVar.f48729VOXoBRSAa, Long.valueOf(zzogVar.f48730EcrQTnpuWeUz));
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
        int[] iArr = new int[sparseArrayM45054OXoBRSAaYbL.size()];
        long[] jArr = new long[sparseArrayM45054OXoBRSAaYbL.size()];
        for (int i = 0; i < sparseArrayM45054OXoBRSAaYbL.size(); i++) {
            iArr[i] = sparseArrayM45054OXoBRSAaYbL.keyAt(i);
            jArr[i] = ((Long) sparseArrayM45054OXoBRSAaYbL.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48160RSAaYbLdHgwGP.m45033EcrQTnpuWeUzy(bundle);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2125YbLdHgwGPDjt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo10904zyhKqkFVOX(Throwable th) {
        zzli zzliVar = this.f48387EcrQTnpuWeUzy;
        zzliVar.mo44836puWeUzyhK();
        zzliVar.m45272tfZsNJMlCixm(false);
        zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
        int iM45248Cixm = (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47948RSAaYbLdHgwGPDjt) ? zzliVar.m45248Cixm(th) : 2) - 1;
        if (iM45248Cixm == 0) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", zzgt.m44916AaYbLdHgwGPDjtfZ(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX()), zzgt.m44916AaYbLdHgwGPDjtfZ(th.toString()));
            zzliVar.m45216vIEcrQTnpuWeU(1);
            zzliVar.m45273oBRSAaYbLdHgwGPD().add(this.f48388zyhKqkFVOX);
            return;
        }
        if (iM45248Cixm != 1) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("registerTriggerAsync failed. Dropping URI. App ID, Throwable", zzgt.m44916AaYbLdHgwGPDjtfZ(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX()), th);
            m45209EcrQTnpuWeUzy();
            zzliVar.m45216vIEcrQTnpuWeU(1);
            zzliVar.m45218yhKqkFVOXoB();
            return;
        }
        zzliVar.m45273oBRSAaYbLdHgwGPD().add(this.f48388zyhKqkFVOX);
        if (zzliVar.m45255YbLdHgwG() > ((Integer) zzfx.f47988Cixm.m44837EcrQTnpuWeUzy(null)).intValue()) {
            zzliVar.m45216vIEcrQTnpuWeU(1);
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("registerTriggerAsync failed. May try later. App ID, throwable", zzgt.m44916AaYbLdHgwGPDjtfZ(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX()), zzgt.m44916AaYbLdHgwGPDjtfZ(th.toString()));
        } else {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("registerTriggerAsync failed. App ID, delay in seconds, throwable", zzgt.m44916AaYbLdHgwGPDjtfZ(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX()), zzgt.m44916AaYbLdHgwGPDjtfZ(String.valueOf(zzliVar.m45255YbLdHgwG())), zzgt.m44916AaYbLdHgwGPDjtfZ(th.toString()));
            zzliVar.m45244x6428a58a(zzliVar.m45255YbLdHgwG());
            int iM45255YbLdHgwG = zzliVar.m45255YbLdHgwG();
            zzliVar.m45216vIEcrQTnpuWeU(iM45255YbLdHgwG + iM45255YbLdHgwG);
        }
    }
}
