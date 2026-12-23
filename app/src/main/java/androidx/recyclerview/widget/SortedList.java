package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class SortedList<T> {

    public static class BatchedCallback<T2> extends Callback<T2> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final BatchingListUpdateCallback f14426EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Callback f14427hKqkFVOX;

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return this.f14427hKqkFVOX.compare(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13747EcrQTnpuWeUzy(int i, int i2) {
            this.f14426EcrQTnpuWeUz.mo13747EcrQTnpuWeUzy(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo13748RSAaYb(int i, int i2, Object obj) {
            this.f14426EcrQTnpuWeUz.mo13748RSAaYb(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13749ixm(int i, int i2) {
            this.f14426EcrQTnpuWeUz.mo13749ixm(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13750zyhKqkFVOX(int i, int i2) {
            this.f14426EcrQTnpuWeUz.mo13750zyhKqkFVOX(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo14620oBRSAaY(int i, int i2) {
            this.f14426EcrQTnpuWeUz.mo13748RSAaYb(i, i2, null);
        }
    }

    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        @Override // java.util.Comparator
        public abstract int compare(Object obj, Object obj2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo13748RSAaYb(int i, int i2, Object obj) {
            mo14620oBRSAaY(i, i2);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public abstract void mo14620oBRSAaY(int i, int i2);
    }
}
