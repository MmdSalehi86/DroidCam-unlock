package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
class NestedAdapterWrapper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final StableIdStorage.StableIdLookup f14211EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Callback f14212RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final RecyclerView.Adapter f14213ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ViewTypeStorage.ViewTypeLookup f14214zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f14215oBRSAaY;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.NestedAdapterWrapper$1, reason: invalid class name */
    public class AnonymousClass1 extends RecyclerView.AdapterDataObserver {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ NestedAdapterWrapper f14216zyhKqkFVOX;

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14215oBRSAaY = nestedAdapterWrapper.f14213ixm.getItemCount();
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper2.f14212RSAaYb.mo13850oBRSAaY(nestedAdapterWrapper2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14212RSAaYb.mo13827EcrQTnpuWeUzy(nestedAdapterWrapper, i, i2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14215oBRSAaY += i2;
            nestedAdapterWrapper.f14212RSAaYb.mo13839ixm(nestedAdapterWrapper, i, i2);
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f14216zyhKqkFVOX;
            if (nestedAdapterWrapper2.f14215oBRSAaY <= 0 || nestedAdapterWrapper2.f14213ixm.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.f14318EcrQTnpuWeUz) {
                return;
            }
            NestedAdapterWrapper nestedAdapterWrapper3 = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper3.f14212RSAaYb.mo13841zyhKqkFVOX(nestedAdapterWrapper3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            Preconditions.m4742EcrQTnpuWeUzy(i3 == 1, "moving more than 1 item is not supported in RecyclerView");
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14212RSAaYb.mo13829RSAaYb(nestedAdapterWrapper, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14215oBRSAaY -= i2;
            nestedAdapterWrapper.f14212RSAaYb.mo13845jtfZsNJMlC(nestedAdapterWrapper, i, i2);
            NestedAdapterWrapper nestedAdapterWrapper2 = this.f14216zyhKqkFVOX;
            if (nestedAdapterWrapper2.f14215oBRSAaY >= 1 || nestedAdapterWrapper2.f14213ixm.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.f14318EcrQTnpuWeUz) {
                return;
            }
            NestedAdapterWrapper nestedAdapterWrapper3 = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper3.f14212RSAaYb.mo13841zyhKqkFVOX(nestedAdapterWrapper3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onStateRestorationPolicyChanged() {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14212RSAaYb.mo13841zyhKqkFVOX(nestedAdapterWrapper);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            NestedAdapterWrapper nestedAdapterWrapper = this.f14216zyhKqkFVOX;
            nestedAdapterWrapper.f14212RSAaYb.mo13827EcrQTnpuWeUzy(nestedAdapterWrapper, i, i2, obj);
        }
    }

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo13827EcrQTnpuWeUzy(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2, Object obj);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo13829RSAaYb(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo13839ixm(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo13841zyhKqkFVOX(NestedAdapterWrapper nestedAdapterWrapper);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        void mo13845jtfZsNJMlC(NestedAdapterWrapper nestedAdapterWrapper, int i, int i2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        void mo13850oBRSAaY(NestedAdapterWrapper nestedAdapterWrapper);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m14181EcrQTnpuWeUzy(int i) {
        return this.f14211EcrQTnpuWeUzy.mo14622zyhKqkFVOX(this.f14213ixm.getItemId(i));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m14182RSAaYb(RecyclerView.ViewHolder viewHolder, int i) {
        this.f14213ixm.bindViewHolder(viewHolder, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m14183ixm(int i) {
        return this.f14214zyhKqkFVOX.mo14764EcrQTnpuWeUzy(this.f14213ixm.getItemViewType(i));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m14184zyhKqkFVOX() {
        return this.f14215oBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public RecyclerView.ViewHolder m14185oBRSAaY(ViewGroup viewGroup, int i) {
        return this.f14213ixm.onCreateViewHolder(viewGroup, this.f14214zyhKqkFVOX.mo14765zyhKqkFVOX(i));
    }
}
