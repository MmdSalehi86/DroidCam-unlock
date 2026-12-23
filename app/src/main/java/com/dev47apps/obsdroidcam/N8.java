package com.dev47apps.obsdroidcam;

import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N8 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.N8$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static abstract class EcrQTnpuWeUzy extends AbstractCollection {
        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo18296ixm().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo18296ixm().mo18010ixm(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo18296ixm().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo18296ixm().size();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract L8 mo18296ixm();
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.N8$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractC1582lCixm {

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public transient InterfaceC0494cl f17377zyhKqkFVO;

        public zyhKqkFVOX(Map map, InterfaceC0494cl interfaceC0494cl) {
            super(map);
            this.f17377zyhKqkFVO = (InterfaceC0494cl) AbstractC0342Vc.m19211fZsNJMl(interfaceC0494cl);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List mo18298DjtfZsNJMl() {
            return (List) this.f17377zyhKqkFVO.get();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Set mo18299qkFVOXoBRSAaY() {
            return m23008xm();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Map mo18300oBRSAaY() {
            return m23002lCixm();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceC0602f3 m18294EcrQTnpuWeUzy(Map map, InterfaceC0494cl interfaceC0494cl) {
        return new zyhKqkFVOX(map, interfaceC0494cl);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m18295zyhKqkFVOX(L8 l8, Object obj) {
        if (obj == l8) {
            return true;
        }
        if (obj instanceof L8) {
            return l8.mo18009EcrQTnpuWeUzy().equals(((L8) obj).mo18009EcrQTnpuWeUzy());
        }
        return false;
    }
}
