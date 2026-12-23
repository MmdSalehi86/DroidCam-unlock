package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzal implements zzao, zzak {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f46125hKqkFVOX = new HashMap();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzal) {
            return this.f46125hKqkFVOX.equals(((zzal) obj).f46125hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46125hKqkFVOX.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        Map map = this.f46125hKqkFVOX;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public zzao mo42268DjtfZs(String str, zzg zzgVar, List list) {
        return "toString".equals(str) ? new zzas(toString()) : zyhKqkFVOX.m43905zyhKqkFVOX(this, new zzas(str), zzgVar, list);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Iterator mo42269RSAaYb() {
        return zyhKqkFVOX.m43904EcrQTnpuWeUzy(this.f46125hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ */
    public final boolean mo42277qkFVOXoBRSAaY(String str) {
        return this.f46125hKqkFVOX.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Boolean mo42278ixm() {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m42291zyhKqkFVOX() {
        return new ArrayList(this.f46125hKqkFVOX.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public final zzao mo42279MlCixm(String str) {
        Map map = this.f46125hKqkFVOX;
        return map.containsKey(str) ? (zzao) map.get(str) : zzao.f46136zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo42282jtfZsNJMlC(String str, zzao zzaoVar) {
        if (zzaoVar == null) {
            this.f46125hKqkFVOX.remove(str);
        } else {
            this.f46125hKqkFVOX.put(str, zzaoVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Double mo42284qkFVOXoBRSAaY() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final zzao mo42286zyhKqkFVOX() {
        zzal zzalVar = new zzal();
        for (Map.Entry entry : this.f46125hKqkFVOX.entrySet()) {
            if (entry.getValue() instanceof zzak) {
                zzalVar.f46125hKqkFVOX.put((String) entry.getKey(), (zzao) entry.getValue());
            } else {
                zzalVar.f46125hKqkFVOX.put((String) entry.getKey(), ((zzao) entry.getValue()).mo42286zyhKqkFVOX());
            }
        }
        return zzalVar;
    }
}
