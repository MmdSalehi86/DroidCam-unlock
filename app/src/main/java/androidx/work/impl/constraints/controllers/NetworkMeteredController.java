package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes.dex */
public class NetworkMeteredController extends ConstraintController<NetworkState> {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f15894oBRSAaY = Logger.m15677jtfZsNJMlC("NetworkMeteredCtrlr");

    public NetworkMeteredController(Context context, TaskExecutor taskExecutor) {
        super(Trackers.m15929ixm(context, taskExecutor).m15931RSAaYb());
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo15898EcrQTnpuWeUzy(WorkSpec workSpec) {
        return workSpec.f15992fZsNJMl.m15620EcrQTnpuWeUzy() == NetworkType.METERED;
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo15900ixm(NetworkState networkState) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (networkState.m15892zyhKqkFVOX() && networkState.m15889EcrQTnpuWeUzy()) ? false : true;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15894oBRSAaY, WjRk.OayN, new Throwable[0]);
        return !networkState.m15892zyhKqkFVOX();
    }
}
