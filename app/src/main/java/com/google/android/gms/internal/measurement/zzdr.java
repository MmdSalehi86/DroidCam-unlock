package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdr extends zzeq {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ zzfb f46293zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ Context f46294LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f46295jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdr(zzfb zzfbVar, Context context, Bundle bundle) {
        super(zzfbVar, true);
        this.f46294LdHgwGPDjtfZsNJM = context;
        this.f46295jtfZsNJMlC = bundle;
        Objects.requireNonNull(zzfbVar);
        this.f46293zyhKqkFVO = zzfbVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzeq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo42360zyhKqkFVOX() {
        try {
            Context context = this.f46294LdHgwGPDjtfZsNJM;
            Preconditions.m28484qkFVOXoB(context);
            String strM45096zyhKqkFVOX = com.google.android.gms.measurement.internal.zzht.m45096zyhKqkFVOX(context);
            Preconditions.m28484qkFVOXoB(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strM45096zyhKqkFVOX)) {
                strM45096zyhKqkFVOX = com.google.android.gms.measurement.internal.zzht.m45096zyhKqkFVOX(context);
            }
            Boolean boolM45095ixm = com.google.android.gms.measurement.internal.zzht.m45095ixm("google_analytics_force_disable_updates", resources, strM45096zyhKqkFVOX);
            zzfb zzfbVar = this.f46293zyhKqkFVO;
            zzfbVar.m42381YbLdHgwGPDjtfZsN(zzfbVar.m42389zyhKqkFVOX(context, boolM45095ixm == null || !boolM45095ixm.booleanValue()));
            if (zzfbVar.m42367fZsNJMl() == null) {
                Log.w(zzfbVar.m42379puWeUzyhK(), SqRlGGiSd.Vxrjl);
                return;
            }
            int iM28867zyhKqkFVOX = DynamiteModule.m28867zyhKqkFVOX(context, ModuleDescriptor.MODULE_ID);
            int iM28865ixm = DynamiteModule.m28865ixm(context, ModuleDescriptor.MODULE_ID);
            ((zzcr) Preconditions.m28484qkFVOXoB(zzfbVar.m42367fZsNJMl())).initialize(ObjectWrapper.m28858xa7fb02d5(context), new zzdd(130000L, Math.max(iM28867zyhKqkFVOX, iM28865ixm), Boolean.TRUE.equals(boolM45095ixm) || iM28865ixm < iM28867zyhKqkFVOX, this.f46295jtfZsNJMlC, com.google.android.gms.measurement.internal.zzht.m45096zyhKqkFVOX(context)), this.f46358hKqkFVOX);
        } catch (Exception e) {
            this.f46293zyhKqkFVO.m42387qkFVOXoBRSAaY(e, true, false);
        }
    }
}
