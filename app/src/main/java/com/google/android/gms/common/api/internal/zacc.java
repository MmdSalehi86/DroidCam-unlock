package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class zacc extends zap {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public TaskCompletionSource f25498LdHgwGPDjtfZsNJM;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onDestroy() {
        super.onDestroy();
        this.f25498LdHgwGPDjtfZsNJM.trySetException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28142EcrQTnpuWeUzy(ConnectionResult connectionResult, int i) {
        String strM27825oBRSAaYb = connectionResult.m27825oBRSAaYb();
        if (strM27825oBRSAaYb == null) {
            strM27825oBRSAaYb = "Error connecting to Google Play services";
        }
        this.f25498LdHgwGPDjtfZsNJM.setException(new ApiException(new Status(connectionResult, strM27825oBRSAaYb, connectionResult.m27821AaYbLdH())));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo28144ixm() {
        Activity activityMo28065oBRSAaY = this.mLifecycleFragment.mo28065oBRSAaY();
        if (activityMo28065oBRSAaY == null) {
            this.f25498LdHgwGPDjtfZsNJM.trySetException(new ApiException(new Status(8)));
            return;
        }
        int iMo27834lCixm = this.f25576RSAaY.mo27834lCixm(activityMo28065oBRSAaY);
        if (iMo27834lCixm == 0) {
            this.f25498LdHgwGPDjtfZsNJM.trySetResult(null);
        } else {
            if (this.f25498LdHgwGPDjtfZsNJM.getTask().isComplete()) {
                return;
            }
            m28314puWeUzyhK(new ConnectionResult(iMo27834lCixm, null), 0);
        }
    }
}
