package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: loaded from: classes.dex */
class CursorFilter extends Filter {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CursorFilterClient f5683zyhKqkFVOX;

    public interface CursorFilterClient {
        CharSequence convertToString(Cursor cursor);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        Cursor mo5703EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        Cursor mo1484ixm(CharSequence charSequence);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo1486zyhKqkFVOX(Cursor cursor);
    }

    public CursorFilter(CursorFilterClient cursorFilterClient) {
        this.f5683zyhKqkFVOX = cursorFilterClient;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f5683zyhKqkFVOX.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo1484ixm = this.f5683zyhKqkFVOX.mo1484ixm(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo1484ixm != null) {
            filterResults.count = cursorMo1484ixm.getCount();
            filterResults.values = cursorMo1484ixm;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo5703EcrQTnpuWeUzy = this.f5683zyhKqkFVOX.mo5703EcrQTnpuWeUzy();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo5703EcrQTnpuWeUzy) {
            return;
        }
        this.f5683zyhKqkFVOX.mo1486zyhKqkFVOX((Cursor) obj);
    }
}
