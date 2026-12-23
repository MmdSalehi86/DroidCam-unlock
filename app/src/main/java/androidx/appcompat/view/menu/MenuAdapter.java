package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f797VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f798RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f799EcrQTnpuWeUz = -1;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final LayoutInflater f800LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f801jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public MenuBuilder f802hKqkFVOX;

    public MenuAdapter(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z, int i) {
        this.f798RSAaY = z;
        this.f800LdHgwGPDjtfZsNJM = layoutInflater;
        this.f802hKqkFVOX = menuBuilder;
        this.f801jtfZsNJMlC = i;
        m753zyhKqkFVOX();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListM789EcrQTnpuWeUz = this.f798RSAaY ? this.f802hKqkFVOX.m789EcrQTnpuWeUz() : this.f802hKqkFVOX.m772zyhKqkFVO();
        return this.f799EcrQTnpuWeUz < 0 ? arrayListM789EcrQTnpuWeUz.size() : arrayListM789EcrQTnpuWeUz.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f800LdHgwGPDjtfZsNJM.inflate(this.f801jtfZsNJMlC, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f802hKqkFVOX.mo776ZsNJMlCixm() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.f797VOXoBRSAa) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.mo686RSAaYb(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m753zyhKqkFVOX();
        super.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MenuBuilder m750EcrQTnpuWeUzy() {
        return this.f802hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m751RSAaYb(boolean z) {
        this.f797VOXoBRSAa = z;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MenuItemImpl getItem(int i) {
        ArrayList arrayListM789EcrQTnpuWeUz = this.f798RSAaY ? this.f802hKqkFVOX.m789EcrQTnpuWeUz() : this.f802hKqkFVOX.m772zyhKqkFVO();
        int i2 = this.f799EcrQTnpuWeUz;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (MenuItemImpl) arrayListM789EcrQTnpuWeUz.get(i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m753zyhKqkFVOX() {
        MenuItemImpl menuItemImplM800xm = this.f802hKqkFVOX.m800xm();
        if (menuItemImplM800xm != null) {
            ArrayList arrayListM789EcrQTnpuWeUz = this.f802hKqkFVOX.m789EcrQTnpuWeUz();
            int size = arrayListM789EcrQTnpuWeUz.size();
            for (int i = 0; i < size; i++) {
                if (((MenuItemImpl) arrayListM789EcrQTnpuWeUz.get(i)) == menuItemImplM800xm) {
                    this.f799EcrQTnpuWeUz = i;
                    return;
                }
            }
        }
        this.f799EcrQTnpuWeUz = -1;
    }
}
