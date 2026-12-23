package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzoa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzob f48714zyhKqkFVOX;

    public zzoa(zzob zzobVar) {
        Objects.requireNonNull(zzobVar);
        this.f48714zyhKqkFVOX = zzobVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45382EcrQTnpuWeUzy(long j, boolean z) {
        zzob zzobVar = this.f48714zyhKqkFVOX;
        zzobVar.mo44836puWeUzyhK();
        zzobVar.m45391zyhKqkFVOX();
        zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45045VOXoBRSAa(j)) {
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48161qkFVOXoB.m45031EcrQTnpuWeUzy(true);
            zzobVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44875EcrQTnpuWeU();
        }
        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48173zyhKqkFVOX.m45035EcrQTnpuWeUzy(j);
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().f48161qkFVOXoB.m45032zyhKqkFVOX()) {
            m45383ixm(j, z);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45383ixm(long j, boolean z) {
        zzob zzobVar = this.f48714zyhKqkFVOX;
        zzobVar.mo44836puWeUzyhK();
        if (zzobVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY()) {
            zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48173zyhKqkFVOX.m45035EcrQTnpuWeUzy(j);
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Session started, time", Long.valueOf(zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy()));
            long j2 = j / 1000;
            zzib zzibVar2 = zzobVar.f48345zyhKqkFVOX;
            zzibVar2.m45136RSAaY().m45234RSAaY("auto", "_sid", Long.valueOf(j2), j);
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48172OXoBRSAaYbL.m45035EcrQTnpuWeUzy(j2);
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48161qkFVOXoB.m45031EcrQTnpuWeUzy(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            zzibVar2.m45136RSAaY().m45238lCixm("auto", "_s", j, bundle);
            String strM45042zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48158sNJMlCixm.m45042zyhKqkFVOX();
            if (TextUtils.isEmpty(strM45042zyhKqkFVOX)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strM45042zyhKqkFVOX);
            zzibVar2.m45136RSAaY().m45238lCixm("auto", "_ssr", j, bundle2);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45384zyhKqkFVOX() {
        zzob zzobVar = this.f48714zyhKqkFVOX;
        zzobVar.mo44836puWeUzyhK();
        zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45045VOXoBRSAa(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX())) {
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48161qkFVOXoB.m45031EcrQTnpuWeUzy(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Detected application was in foreground");
                m45383ixm(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), false);
            }
        }
    }
}
