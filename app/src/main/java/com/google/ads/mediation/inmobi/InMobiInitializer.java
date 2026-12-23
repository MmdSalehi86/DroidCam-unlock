package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InMobiInitializer implements SdkInitializationListener {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static InMobiInitializer f23715RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f23716EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f23718zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InMobiSdkWrapper f23717ixm = new InMobiSdkWrapper();

    @Retention(RetentionPolicy.SOURCE)
    public @interface InitializationStatus {
    }

    public interface Listener {
        void onInitializeSuccess();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo26199zyhKqkFVOX(AdError adError);
    }

    private InMobiInitializer() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InMobiInitializer m26197zyhKqkFVOX() {
        if (f23715RSAaYb == null) {
            f23715RSAaYb = new InMobiInitializer();
        }
        return f23715RSAaYb;
    }

    @Override // com.inmobi.sdk.SdkInitializationListener
    public void onInitializationComplete(Error error) {
        int i = 0;
        if (error == null) {
            Log.d(InMobiMediationAdapter.TAG, "InMobi SDK initialized.");
            this.f23718zyhKqkFVOX = 2;
            ArrayList arrayList = this.f23716EcrQTnpuWeUzy;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Listener) obj).onInitializeSuccess();
            }
        } else {
            this.f23718zyhKqkFVOX = 0;
            AdError adErrorM26193zyhKqkFVOX = InMobiConstants.m26193zyhKqkFVOX(101, error.getLocalizedMessage());
            ArrayList arrayList2 = this.f23716EcrQTnpuWeUzy;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((Listener) obj2).mo26199zyhKqkFVOX(adErrorM26193zyhKqkFVOX);
            }
        }
        this.f23716EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m26198EcrQTnpuWeUzy(Context context, String str, Listener listener) {
        if (this.f23718zyhKqkFVOX == 2) {
            listener.onInitializeSuccess();
            return;
        }
        this.f23716EcrQTnpuWeUzy.add(listener);
        if (this.f23718zyhKqkFVOX == 1) {
            return;
        }
        this.f23718zyhKqkFVOX = 1;
        this.f23717ixm.m26232ixm(context, str, InMobiConsent.m26191zyhKqkFVOX(), this);
    }
}
