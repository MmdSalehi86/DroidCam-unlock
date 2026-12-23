package androidx.media3.exoplayer.source;

import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultCompositeSequenceableLoaderFactory implements CompositeSequenceableLoaderFactory {
    @Override // androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory
    public SequenceableLoader empty() {
        return new CompositeSequenceableLoader(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ());
    }

    @Override // androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public SequenceableLoader mo10807zyhKqkFVOX(List list, List list2) {
        return new CompositeSequenceableLoader(list, list2);
    }
}
