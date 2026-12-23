package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkx implements Application.ActivityLifecycleCallbacks, zzkv {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzli f48464hKqkFVOX;

    public zzkx(zzli zzliVar) {
        Objects.requireNonNull(zzliVar);
        this.f48464hKqkFVOX = zzliVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        mo45215oBRSAaY(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        mo45211EcrQTnpuWeUzy(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        mo45214zyhKqkFVOX(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        mo45212RSAaYb(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        mo45213ixm(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // com.google.android.gms.measurement.internal.zzkv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo45211EcrQTnpuWeUzy(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        this.f48464hKqkFVOX.f48345zyhKqkFVOX.m45145Cixm().m45299EcrQTnpuWeUz(zzdfVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo45212RSAaYb(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        zzib zzibVar = this.f48464hKqkFVOX.f48345zyhKqkFVOX;
        zzob zzobVarM45147EcrQTnpuWeUz = zzibVar.m45147EcrQTnpuWeUz();
        zzib zzibVar2 = zzobVarM45147EcrQTnpuWeUz.f48345zyhKqkFVOX;
        zzibVar2.mo45126EcrQTnpuWeUzy().m45109ixm(new zznt(zzobVarM45147EcrQTnpuWeUz, zzibVar2.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy()));
        zzibVar.m45145Cixm().m45295sNJMlCixm(zzdfVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo45213ixm(com.google.android.gms.internal.measurement.zzdf zzdfVar, Bundle bundle) {
        this.f48464hKqkFVOX.f48345zyhKqkFVOX.m45145Cixm().m45306hKqkFVOX(zzdfVar, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzkv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo45214zyhKqkFVOX(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        zzib zzibVar = this.f48464hKqkFVOX.f48345zyhKqkFVOX;
        zzibVar.m45145Cixm().m45301AaYbLdHgwGPDjtfZ(zzdfVar);
        zzob zzobVarM45147EcrQTnpuWeUz = zzibVar.m45147EcrQTnpuWeUz();
        zzib zzibVar2 = zzobVarM45147EcrQTnpuWeUz.f48345zyhKqkFVOX;
        zzibVar2.mo45126EcrQTnpuWeUzy().m45109ixm(new zznu(zzobVarM45147EcrQTnpuWeUz, zzibVar2.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy()));
    }

    @Override // com.google.android.gms.measurement.internal.zzkv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo45215oBRSAaY(com.google.android.gms.internal.measurement.zzdf zzdfVar, Bundle bundle) throws Throwable {
        zzkx zzkxVar;
        zzib zzibVar;
        Uri uri;
        try {
            try {
                zzli zzliVar = this.f48464hKqkFVOX;
                zzib zzibVar2 = zzliVar.f48345zyhKqkFVOX;
                zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("onActivityCreated");
                Intent intent = zzdfVar.f46262VOXoBRSAa;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        uri = null;
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        zzibVar2.m45152LdHgwGPDjtfZsNJM();
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter("referrer");
                        zzkxVar = this;
                        try {
                            zzibVar2.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkw(zzkxVar, bundle == null, uri, str, queryParameter));
                        } catch (RuntimeException e) {
                            e = e;
                            zzkxVar.f48464hKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Throwable caught in onActivityCreated", e);
                        }
                        zzibVar = zzkxVar.f48464hKqkFVOX.f48345zyhKqkFVOX;
                    }
                    zzibVar.m45145Cixm().m45302xm(zzdfVar, bundle);
                }
                zzibVar = zzliVar.f48345zyhKqkFVOX;
            } catch (Throwable th) {
                th = th;
                zzkxVar.f48464hKqkFVOX.f48345zyhKqkFVOX.m45145Cixm().m45302xm(zzdfVar, bundle);
                throw th;
            }
        } catch (RuntimeException e2) {
            e = e2;
            zzkxVar = this;
        } catch (Throwable th2) {
            th = th2;
            zzkxVar = this;
            zzkxVar.f48464hKqkFVOX.f48345zyhKqkFVOX.m45145Cixm().m45302xm(zzdfVar, bundle);
            throw th;
        }
        zzibVar.m45145Cixm().m45302xm(zzdfVar, bundle);
    }
}
