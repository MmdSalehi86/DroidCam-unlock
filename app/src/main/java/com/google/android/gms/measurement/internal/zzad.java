package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzpq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzad extends zzor {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f47651RSAaYb;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Long f47652puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Map f47653jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Long f47654qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Set f47655oBRSAaY;

    public zzad(zzpf zzpfVar) {
        super(zzpfVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m44656RSAaYbLdHgwGP(int i, int i2) {
        zzy zzyVar = (zzy) this.f47653jtfZsNJMlC.get(Integer.valueOf(i));
        if (zzyVar == null) {
            return false;
        }
        return zzyVar.m45664ixm().get(i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:105:0x0257  */
    /* JADX WARN: Code duplicated, block: B:107:0x0262  */
    /* JADX WARN: Code duplicated, block: B:111:0x028e A[Catch: all -> 0x02a9, SQLiteException -> 0x02ab, LOOP:11: B:111:0x028e->B:523:?, LOOP_START, TryCatch #5 {all -> 0x02a9, blocks: (B:109:0x0288, B:111:0x028e, B:113:0x029f, B:119:0x02ad, B:122:0x02c2, B:131:0x02d0), top: B:441:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x029f A[Catch: all -> 0x02a9, SQLiteException -> 0x02ab, TryCatch #5 {all -> 0x02a9, blocks: (B:109:0x0288, B:111:0x028e, B:113:0x029f, B:119:0x02ad, B:122:0x02c2, B:131:0x02d0), top: B:441:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02c2 A[Catch: all -> 0x02a9, SQLiteException -> 0x02ab, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02a9, blocks: (B:109:0x0288, B:111:0x028e, B:113:0x029f, B:119:0x02ad, B:122:0x02c2, B:131:0x02d0), top: B:441:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x030b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0322  */
    /* JADX WARN: Code duplicated, block: B:166:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:172:0x0404  */
    /* JADX WARN: Code duplicated, block: B:174:0x0424  */
    /* JADX WARN: Code duplicated, block: B:180:0x043b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0457  */
    /* JADX WARN: Code duplicated, block: B:185:0x0460  */
    /* JADX WARN: Code duplicated, block: B:189:0x046e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0485  */
    /* JADX WARN: Code duplicated, block: B:201:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:208:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:214:0x050d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:242:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:248:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:254:0x062b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0653  */
    /* JADX WARN: Code duplicated, block: B:267:0x0662  */
    /* JADX WARN: Code duplicated, block: B:278:0x0691 A[LOOP:3: B:255:0x062d->B:278:0x0691, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:279:0x0694  */
    /* JADX WARN: Code duplicated, block: B:296:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:300:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:302:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:306:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:312:0x071e  */
    /* JADX WARN: Code duplicated, block: B:314:0x074b A[LOOP:5: B:310:0x0718->B:314:0x074b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:318:0x0767  */
    /* JADX WARN: Code duplicated, block: B:322:0x077c  */
    /* JADX WARN: Code duplicated, block: B:325:0x0784  */
    /* JADX WARN: Code duplicated, block: B:328:0x0793  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:334:0x07df A[Catch: all -> 0x0810, SQLiteException -> 0x0820, LOOP:7: B:334:0x07df->B:356:0x0847, LOOP_START, PHI: r4 r8
  0x07df: PHI (r4v39 java.util.Iterator) = (r4v31 java.util.Iterator), (r4v43 java.util.Iterator) binds: [B:333:0x07dd, B:356:0x0847] A[DONT_GENERATE, DONT_INLINE]
  0x07df: PHI (r8v49 java.lang.String) = (r8v46 java.lang.String), (r8v51 java.lang.String) binds: [B:333:0x07dd, B:356:0x0847] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x0820, blocks: (B:332:0x07d9, B:334:0x07df, B:335:0x07e4, B:337:0x07f5), top: B:439:0x07d9 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x0805  */
    /* JADX WARN: Code duplicated, block: B:345:0x0816  */
    /* JADX WARN: Code duplicated, block: B:356:0x0847 A[LOOP:7: B:334:0x07df->B:356:0x0847, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:359:0x084e  */
    /* JADX WARN: Code duplicated, block: B:361:0x0854 A[PHI: r0 r13 r36
  0x0854: PHI (r0v120 java.util.Map) = (r0v122 java.util.Map), (r0v128 java.util.Map) binds: [B:370:0x0878, B:360:0x0852] A[DONT_GENERATE, DONT_INLINE]
  0x0854: PHI (r13v4 android.database.Cursor) = (r13v5 android.database.Cursor), (r13v6 android.database.Cursor) binds: [B:370:0x0878, B:360:0x0852] A[DONT_GENERATE, DONT_INLINE]
  0x0854: PHI (r36v4 java.util.Iterator) = (r36v5 java.util.Iterator), (r36v9 java.util.Iterator) binds: [B:370:0x0878, B:360:0x0852] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:376:0x0885  */
    /* JADX WARN: Code duplicated, block: B:380:0x0895  */
    /* JADX WARN: Code duplicated, block: B:384:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:387:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:389:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:391:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:393:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:395:0x0928  */
    /* JADX WARN: Code duplicated, block: B:398:0x0932  */
    /* JADX WARN: Code duplicated, block: B:407:0x097d  */
    /* JADX WARN: Code duplicated, block: B:408:0x0986  */
    /* JADX WARN: Code duplicated, block: B:412:0x0999 A[PHI: r16 r37 r40
  0x0999: PHI (r16v8 java.lang.String) = (r16v9 java.lang.String), (r2v25 java.lang.String) binds: [B:411:0x0997, B:409:0x0987] A[DONT_GENERATE, DONT_INLINE]
  0x0999: PHI (r37v3 java.util.Map) = (r37v4 java.util.Map), (r37v5 java.util.Map) binds: [B:411:0x0997, B:409:0x0987] A[DONT_GENERATE, DONT_INLINE]
  0x0999: PHI (r40v3 androidx.collection.ArrayMap) = (r40v4 androidx.collection.ArrayMap), (r3v31 androidx.collection.ArrayMap) binds: [B:411:0x0997, B:409:0x0987] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:417:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:430:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:490:0x05c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x068c A[EDGE_INSN: B:496:0x068c->B:277:0x068c BREAK  A[LOOP:3: B:255:0x062d->B:278:0x0691], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x070d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x06ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x075f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x0759 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0842 A[EDGE_INSN: B:508:0x0842->B:355:0x0842 BREAK  A[LOOP:7: B:334:0x07df->B:356:0x0847], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x08a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x099e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x0991 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x0969 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x0a1a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x09ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x056f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x047f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x0328 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:564:0x020d A[EDGE_INSN: B:564:0x020d->B:83:0x020d BREAK  A[LOOP:20: B:70:0x01c1->B:84:0x0212], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2 A[Catch: all -> 0x01b0, SQLiteException -> 0x01b3, TRY_LEAVE, TryCatch #13 {all -> 0x01b0, blocks: (B:59:0x019c, B:61:0x01a2, B:69:0x01bc, B:70:0x01c1, B:71:0x01cb, B:72:0x01db, B:81:0x0207, B:74:0x01ea, B:78:0x01fa, B:80:0x0200, B:98:0x0230), top: B:453:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc A[Catch: all -> 0x01b0, SQLiteException -> 0x01b3, TRY_ENTER, TryCatch #13 {all -> 0x01b0, blocks: (B:59:0x019c, B:61:0x01a2, B:69:0x01bc, B:70:0x01c1, B:71:0x01cb, B:72:0x01db, B:81:0x0207, B:74:0x01ea, B:78:0x01fa, B:80:0x0200, B:98:0x0230), top: B:453:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0212 A[LOOP:20: B:70:0x01c1->B:84:0x0212, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final List m44657qkFVOXoB(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        int i;
        int i2;
        boolean z2;
        Map map;
        Cursor cursor;
        boolean z3;
        String str2;
        Cursor cursorQuery;
        Map map2;
        HashSet hashSet;
        HashSet<Integer> hashSet2;
        Map map3;
        com.google.android.gms.internal.measurement.zzii zziiVar;
        BitSet bitSet;
        BitSet bitSet2;
        ArrayMap arrayMap;
        com.google.android.gms.internal.measurement.zzii zziiVar2;
        List list3;
        int i3;
        boolean z4;
        Iterator it;
        com.google.android.gms.internal.measurement.zzik zzikVar;
        Long lValueOf;
        String str3;
        Map arrayMap2;
        SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB;
        ?? r5;
        Cursor cursorRawQuery;
        ArrayMap arrayMap3;
        Iterator it2;
        Integer num;
        com.google.android.gms.internal.measurement.zzii zziiVar3;
        List list4;
        Map map4;
        HashSet hashSet3;
        Iterator it3;
        Integer numValueOf;
        List arrayList;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList2;
        zzav zzavVarM45481hKqkFVO;
        String str7;
        ContentValues contentValues;
        ArrayMap arrayMap4;
        Iterator it4;
        String strM43148Cixm;
        Map map5;
        Iterator it5;
        Iterator it6;
        boolean zM44654YbLdHgwGPDjtfZsN;
        Map map6;
        com.google.android.gms.internal.measurement.zzfn zzfnVar;
        zzib zzibVar;
        Integer numValueOf2;
        zzac zzacVar;
        Integer numValueOf3;
        zzav zzavVarM45481hKqkFVO2;
        String str8;
        ArrayMap arrayMap5;
        Cursor cursor2;
        String str9;
        Cursor cursorQuery2;
        Integer numValueOf4;
        List list5;
        List arrayList3;
        zzz zzzVar;
        ArrayMap arrayMap6;
        Iterator it7;
        com.google.android.gms.internal.measurement.zzhs zzhsVar;
        com.google.android.gms.internal.measurement.zzhs zzhsVarM45666zyhKqkFVOX;
        zzpf zzpfVar;
        zzbc zzbcVarM44768MlCixm;
        long j;
        String strM42729XoBRSAaYbLdHgw;
        Map map7;
        zzbc zzbcVar;
        Iterator it8;
        Integer num2;
        int iIntValue;
        Iterator it9;
        boolean zM44646YbLdHgwGPDjtfZsN;
        Map map8;
        Iterator it10;
        long j2;
        zzaa zzaaVar;
        zzav zzavVarM45481hKqkFVO3;
        String str10;
        ArrayMap arrayMap7;
        String str11;
        Cursor cursor3;
        Cursor cursorQuery3;
        Cursor cursor4;
        Integer numValueOf5;
        List list6;
        List arrayList4;
        ArrayMap arrayMap8;
        int i4;
        Cursor cursorQuery4;
        List arrayList5;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28484qkFVOXoB(list);
        Preconditions.m28484qkFVOXoB(list2);
        this.f47651RSAaYb = str;
        this.f47655oBRSAaY = new HashSet();
        this.f47653jtfZsNJMlC = new ArrayMap();
        this.f47654qkFVOXoBRSAaY = l;
        this.f47652puWeUzyhK = l2;
        Iterator it11 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it11.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.zzhs) it11.next()).m42729XoBRSAaYbLdHgw())) {
                z2 = true;
                break;
            }
        }
        zzpq.m43819zyhKqkFVOX();
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        boolean zM44673EcrQTnpuWeU = zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(this.f47651RSAaYb, zzfx.f47964EcrQTnpuWeUzyhK);
        zzpq.m43819zyhKqkFVOX();
        boolean zM44673EcrQTnpuWeU2 = zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(this.f47651RSAaYb, zzfx.f47938hKqkFVO);
        if (z2) {
            zzav zzavVarM45481hKqkFVO4 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
            String str12 = this.f47651RSAaYb;
            zzavVarM45481hKqkFVO4.m45418fZsNJMl();
            zzavVarM45481hKqkFVO4.mo44836puWeUzyhK();
            Preconditions.m28491qkFVOXoBRSAaY(str12);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                zzavVarM45481hKqkFVO4.m44718yhKqkFVOXoB().update("events", contentValues2, "app_id = ?", new String[]{str12});
            } catch (SQLiteException e) {
                zzavVarM45481hKqkFVO4.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error resetting session-scoped event counts. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str12), e);
            }
        }
        Map map9 = Collections.EMPTY_MAP;
        String str13 = "data";
        String str14 = "audience_id";
        if (zM44673EcrQTnpuWeU2 && zM44673EcrQTnpuWeU) {
            zzav zzavVarM45481hKqkFVO5 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
            String str15 = this.f47651RSAaYb;
            Preconditions.m28491qkFVOXoBRSAaY(str15);
            ArrayMap arrayMap9 = new ArrayMap();
            try {
                cursorQuery4 = zzavVarM45481hKqkFVO5.m44718yhKqkFVOXoB().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str15}, null, null, null);
                try {
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.zzff zzffVar = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzff.m42415Cixm(), cursorQuery4.getBlob(i2))).m43395ixm();
                                    if (zzffVar.m42419OXoBRS()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list7 = (List) arrayMap9.get(numValueOf6);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            arrayMap9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(zzffVar);
                                    }
                                } catch (IOException e2) {
                                    zzavVarM45481hKqkFVO5.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to merge filter. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str15), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            cursorQuery4.close();
                            map = arrayMap9;
                        } else {
                            cursorQuery4.close();
                            map = map9;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        zzavVarM45481hKqkFVO5.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str15), e);
                        map9 = Collections.EMPTY_MAP;
                        if (cursorQuery4 != null) {
                        }
                        map = map9;
                        zzav zzavVarM45481hKqkFVO6 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                        String str16 = this.f47651RSAaYb;
                        zzavVarM45481hKqkFVO6.m45418fZsNJMl();
                        zzavVarM45481hKqkFVO6.mo44836puWeUzyhK();
                        Preconditions.m28491qkFVOXoBRSAaY(str16);
                        cursorQuery = zzavVarM45481hKqkFVO6.m44718yhKqkFVOXoB().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str16}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    arrayMap8 = new ArrayMap();
                                    while (true) {
                                        i4 = cursorQuery.getInt(0);
                                        try {
                                            arrayMap8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzii.m43083VOXoBRSAaYb(), cursorQuery.getBlob(1))).m43395ixm());
                                            z3 = z2;
                                            str2 = str13;
                                        } catch (IOException e4) {
                                            z3 = z2;
                                            str2 = str13;
                                            try {
                                                zzavVarM45481hKqkFVO6.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Failed to merge filter results. appId, audienceId, error", zzgt.m44916AaYbLdHgwGPDjtfZ(str16), Integer.valueOf(i4), e4);
                                            } catch (SQLiteException e5) {
                                                e = e5;
                                                str14 = str14;
                                                zzavVarM45481hKqkFVO6.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filter results. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str16), e);
                                                Map map10 = Collections.EMPTY_MAP;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = map10;
                                                if (!map2.isEmpty()) {
                                                    hashSet = new HashSet(map2.keySet());
                                                    if (z3) {
                                                        String str17 = this.f47651RSAaYb;
                                                        zzav zzavVarM45481hKqkFVO7 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                                        str3 = this.f47651RSAaYb;
                                                        zzavVarM45481hKqkFVO7.m45418fZsNJMl();
                                                        zzavVarM45481hKqkFVO7.mo44836puWeUzyhK();
                                                        Preconditions.m28491qkFVOXoBRSAaY(str3);
                                                        arrayMap2 = new ArrayMap();
                                                        sQLiteDatabaseM44718yhKqkFVOXoB = zzavVarM45481hKqkFVO7.m44718yhKqkFVOXoB();
                                                        try {
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) arrayMap2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                arrayMap2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        arrayMap2 = Collections.EMPTY_MAP;
                                                                    }
                                                                } catch (SQLiteException e6) {
                                                                    e = e6;
                                                                    zzavVarM45481hKqkFVO7.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying scoped filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str3), e);
                                                                    arrayMap2 = Collections.EMPTY_MAP;
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    Preconditions.m28491qkFVOXoBRSAaY(str17);
                                                                    Preconditions.m28484qkFVOXoB(map2);
                                                                    arrayMap3 = new ArrayMap();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.intValue();
                                                                            zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                                                            list4 = (List) arrayMap2.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = arrayMap2;
                                                                            hashSet3 = hashSet;
                                                                            it3 = it2;
                                                                            arrayMap3.put(num, zziiVar3);
                                                                            arrayMap2 = map4;
                                                                            hashSet = hashSet3;
                                                                            it2 = it3;
                                                                        }
                                                                    }
                                                                    hashSet2 = hashSet;
                                                                    map3 = arrayMap3;
                                                                    for (Integer num3 : hashSet2) {
                                                                        num3.intValue();
                                                                        zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        arrayMap = new ArrayMap();
                                                                        if (zziiVar != null) {
                                                                            for (com.google.android.gms.internal.measurement.zzhq zzhqVar : zziiVar.m43091eUzyhK()) {
                                                                                if (zzhqVar.m42698lCixm()) {
                                                                                    Map map11 = map3;
                                                                                    Integer numValueOf7 = Integer.valueOf(zzhqVar.m42700EcrQTnpuWeU());
                                                                                    if (zzhqVar.m42702Cixm()) {
                                                                                        lValueOf = Long.valueOf(zzhqVar.m42701XoBRSAaYbLdHgw());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    arrayMap.put(numValueOf7, lValueOf);
                                                                                    map3 = map11;
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map12 = map3;
                                                                        ArrayMap arrayMap10 = new ArrayMap();
                                                                        if (zziiVar != null) {
                                                                            it = zziiVar.m43086OXoBRS().iterator();
                                                                            while (it.hasNext()) {
                                                                                zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                                                                if (!zzikVar.m43104lCixm()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        zziiVar2 = zziiVar;
                                                                        if (zziiVar2 != null) {
                                                                            i3 = 0;
                                                                            while (i3 < zziiVar2.m43088EcrQTnpuWeU() * 64) {
                                                                                if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43084lCixm(), i3)) {
                                                                                    z4 = zM44673EcrQTnpuWeU;
                                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43094Cixm(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    zM44673EcrQTnpuWeU = z4;
                                                                                } else {
                                                                                    z4 = zM44673EcrQTnpuWeU;
                                                                                }
                                                                                arrayMap.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                zM44673EcrQTnpuWeU = z4;
                                                                            }
                                                                        }
                                                                        boolean z5 = zM44673EcrQTnpuWeU;
                                                                        com.google.android.gms.internal.measurement.zzii zziiVar4 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                                                        if (!zM44673EcrQTnpuWeU2) {
                                                                        }
                                                                        this.f47653jtfZsNJMlC.put(num3, new zzy(this, this.f47651RSAaYb, zziiVar4, bitSet, bitSet2, arrayMap, arrayMap10, null));
                                                                        str2 = str2;
                                                                        map = map;
                                                                        str14 = str14;
                                                                        map2 = map2;
                                                                        zM44673EcrQTnpuWeU = z5;
                                                                        map3 = map12;
                                                                    }
                                                                    str4 = str2;
                                                                    str5 = str14;
                                                                    str6 = "Skipping failed audience ID";
                                                                    if (!list.isEmpty()) {
                                                                        zzzVar = new zzz(this, null);
                                                                        arrayMap6 = new ArrayMap();
                                                                        it7 = list.iterator();
                                                                        while (it7.hasNext()) {
                                                                            zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it7.next();
                                                                            zzhsVarM45666zyhKqkFVOX = zzzVar.m45666zyhKqkFVOX(this.f47651RSAaYb, zzhsVar);
                                                                            if (zzhsVarM45666zyhKqkFVOX != null) {
                                                                                zzpfVar = this.f48736EcrQTnpuWeUzy;
                                                                                zzbcVarM44768MlCixm = zzpfVar.m45481hKqkFVO().m44768MlCixm(this.f47651RSAaYb, zzhsVar, zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw());
                                                                                zzpfVar.m45481hKqkFVO().m44717yhKqkFVOX(zzbcVarM44768MlCixm);
                                                                                if (z) {
                                                                                    continue;
                                                                                } else {
                                                                                    j = zzbcVarM44768MlCixm.f47747ixm;
                                                                                    strM42729XoBRSAaYbLdHgw = zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw();
                                                                                    map7 = (Map) arrayMap6.get(strM42729XoBRSAaYbLdHgw);
                                                                                    if (map7 == null) {
                                                                                        zzavVarM45481hKqkFVO3 = zzpfVar.m45481hKqkFVO();
                                                                                        str10 = this.f47651RSAaYb;
                                                                                        zzavVarM45481hKqkFVO3.m45418fZsNJMl();
                                                                                        zzavVarM45481hKqkFVO3.mo44836puWeUzyhK();
                                                                                        Preconditions.m28491qkFVOXoBRSAaY(str10);
                                                                                        Preconditions.m28491qkFVOXoBRSAaY(strM42729XoBRSAaYbLdHgw);
                                                                                        arrayMap7 = new ArrayMap();
                                                                                        try {
                                                                                            try {
                                                                                                str11 = str10;
                                                                                                try {
                                                                                                    cursorQuery3 = zzavVarM45481hKqkFVO3.m44718yhKqkFVOXoB().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM42729XoBRSAaYbLdHgw}, null, null, null);
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                                zzbcVar = zzbcVarM44768MlCixm;
                                                                                                                while (true) {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            com.google.android.gms.internal.measurement.zzff zzffVar2 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzff.m42415Cixm(), cursorQuery3.getBlob(1))).m43395ixm();
                                                                                                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                                            list6 = (List) arrayMap7.get(numValueOf5);
                                                                                                                            if (list6 == null) {
                                                                                                                                cursor4 = cursorQuery3;
                                                                                                                                try {
                                                                                                                                    arrayList4 = new ArrayList();
                                                                                                                                    arrayMap7.put(numValueOf5, arrayList4);
                                                                                                                                } catch (SQLiteException e7) {
                                                                                                                                    e = e7;
                                                                                                                                    cursor3 = cursor4;
                                                                                                                                    try {
                                                                                                                                        zzavVarM45481hKqkFVO3.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str11), e);
                                                                                                                                        map7 = Collections.EMPTY_MAP;
                                                                                                                                        if (cursor3 != null) {
                                                                                                                                            cursor3.close();
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th) {
                                                                                                                                        th = th;
                                                                                                                                        if (cursor3 != null) {
                                                                                                                                            cursor3.close();
                                                                                                                                        }
                                                                                                                                        throw th;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th2) {
                                                                                                                                    th = th2;
                                                                                                                                    cursor3 = cursor4;
                                                                                                                                    if (cursor3 != null) {
                                                                                                                                        cursor3.close();
                                                                                                                                    }
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                cursor4 = cursorQuery3;
                                                                                                                                arrayList4 = list6;
                                                                                                                            }
                                                                                                                            arrayList4.add(zzffVar2);
                                                                                                                        } catch (IOException e8) {
                                                                                                                            cursor4 = cursorQuery3;
                                                                                                                            zzavVarM45481hKqkFVO3.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to merge filter. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str11), e8);
                                                                                                                        }
                                                                                                                        if (!cursor4.moveToNext()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        cursorQuery3 = cursor4;
                                                                                                                    } catch (SQLiteException e9) {
                                                                                                                        e = e9;
                                                                                                                        cursor4 = cursorQuery3;
                                                                                                                    }
                                                                                                                }
                                                                                                                cursor4.close();
                                                                                                                map7 = arrayMap7;
                                                                                                            } else {
                                                                                                                zzbcVar = zzbcVarM44768MlCixm;
                                                                                                                map7 = Collections.EMPTY_MAP;
                                                                                                                cursorQuery3.close();
                                                                                                            }
                                                                                                        } catch (Throwable th3) {
                                                                                                            th = th3;
                                                                                                            cursor4 = cursorQuery3;
                                                                                                        }
                                                                                                    } catch (SQLiteException e10) {
                                                                                                        e = e10;
                                                                                                        cursor4 = cursorQuery3;
                                                                                                        zzbcVar = zzbcVarM44768MlCixm;
                                                                                                    }
                                                                                                } catch (SQLiteException e11) {
                                                                                                    e = e11;
                                                                                                    zzbcVar = zzbcVarM44768MlCixm;
                                                                                                    cursor3 = null;
                                                                                                    zzavVarM45481hKqkFVO3.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str11), e);
                                                                                                    map7 = Collections.EMPTY_MAP;
                                                                                                    if (cursor3 != null) {
                                                                                                        cursor3.close();
                                                                                                    }
                                                                                                    arrayMap6.put(strM42729XoBRSAaYbLdHgw, map7);
                                                                                                    it8 = map7.keySet().iterator();
                                                                                                    while (it8.hasNext()) {
                                                                                                        num2 = (Integer) it8.next();
                                                                                                        iIntValue = num2.intValue();
                                                                                                        if (this.f47655oBRSAaY.contains(num2)) {
                                                                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Skipping failed audience ID", num2);
                                                                                                        } else {
                                                                                                            it9 = ((List) map7.get(num2)).iterator();
                                                                                                            zM44646YbLdHgwGPDjtfZsN = true;
                                                                                                            while (true) {
                                                                                                                if (!it9.hasNext()) {
                                                                                                                    map8 = map7;
                                                                                                                    it10 = it8;
                                                                                                                    j2 = j;
                                                                                                                    break;
                                                                                                                }
                                                                                                                com.google.android.gms.internal.measurement.zzff zzffVar3 = (com.google.android.gms.internal.measurement.zzff) it9.next();
                                                                                                                map8 = map7;
                                                                                                                it10 = it8;
                                                                                                                zzaaVar = new zzaa(this, this.f47651RSAaYb, iIntValue, zzffVar3);
                                                                                                                j2 = j;
                                                                                                                zM44646YbLdHgwGPDjtfZsN = zzaaVar.m44646YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zzhsVarM45666zyhKqkFVOX, j2, zzbcVar, m44656RSAaYbLdHgwGP(iIntValue, zzffVar3.m42421EcrQTnpuWeU()));
                                                                                                                if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                                                                    this.f47655oBRSAaY.add(num2);
                                                                                                                    break;
                                                                                                                }
                                                                                                                m44658zyhKq(num2).m45665zyhKqkFVOX(zzaaVar);
                                                                                                                j = j2;
                                                                                                                map7 = map8;
                                                                                                                it8 = it10;
                                                                                                            }
                                                                                                            if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                                                                this.f47655oBRSAaY.add(num2);
                                                                                                            }
                                                                                                            j = j2;
                                                                                                            map7 = map8;
                                                                                                            it8 = it10;
                                                                                                        }
                                                                                                    }
                                                                                                    it7 = it7;
                                                                                                    zzzVar = zzzVar;
                                                                                                }
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                cursor3 = null;
                                                                                            }
                                                                                        } catch (SQLiteException e12) {
                                                                                            e = e12;
                                                                                            str11 = str10;
                                                                                        }
                                                                                        arrayMap6.put(strM42729XoBRSAaYbLdHgw, map7);
                                                                                    } else {
                                                                                        zzbcVar = zzbcVarM44768MlCixm;
                                                                                    }
                                                                                    it8 = map7.keySet().iterator();
                                                                                    while (it8.hasNext()) {
                                                                                        num2 = (Integer) it8.next();
                                                                                        iIntValue = num2.intValue();
                                                                                        if (this.f47655oBRSAaY.contains(num2)) {
                                                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Skipping failed audience ID", num2);
                                                                                        } else {
                                                                                            it9 = ((List) map7.get(num2)).iterator();
                                                                                            zM44646YbLdHgwGPDjtfZsN = true;
                                                                                            while (true) {
                                                                                                if (!it9.hasNext()) {
                                                                                                    map8 = map7;
                                                                                                    it10 = it8;
                                                                                                    j2 = j;
                                                                                                    break;
                                                                                                }
                                                                                                com.google.android.gms.internal.measurement.zzff zzffVar4 = (com.google.android.gms.internal.measurement.zzff) it9.next();
                                                                                                map8 = map7;
                                                                                                it10 = it8;
                                                                                                zzaaVar = new zzaa(this, this.f47651RSAaYb, iIntValue, zzffVar4);
                                                                                                j2 = j;
                                                                                                zM44646YbLdHgwGPDjtfZsN = zzaaVar.m44646YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zzhsVarM45666zyhKqkFVOX, j2, zzbcVar, m44656RSAaYbLdHgwGP(iIntValue, zzffVar4.m42421EcrQTnpuWeU()));
                                                                                                if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                                                    this.f47655oBRSAaY.add(num2);
                                                                                                    break;
                                                                                                }
                                                                                                m44658zyhKq(num2).m45665zyhKqkFVOX(zzaaVar);
                                                                                                j = j2;
                                                                                                map7 = map8;
                                                                                                it8 = it10;
                                                                                            }
                                                                                            if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                                                this.f47655oBRSAaY.add(num2);
                                                                                            }
                                                                                            j = j2;
                                                                                            map7 = map8;
                                                                                            it8 = it10;
                                                                                        }
                                                                                    }
                                                                                    it7 = it7;
                                                                                    zzzVar = zzzVar;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (!z) {
                                                                        return new ArrayList();
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        arrayMap4 = new ArrayMap();
                                                                        it4 = list2.iterator();
                                                                        while (it4.hasNext()) {
                                                                            com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) it4.next();
                                                                            strM43148Cixm = zziuVar.m43148Cixm();
                                                                            map5 = (Map) arrayMap4.get(strM43148Cixm);
                                                                            if (map5 == null) {
                                                                                zzavVarM45481hKqkFVO2 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                                                                str8 = this.f47651RSAaYb;
                                                                                zzavVarM45481hKqkFVO2.m45418fZsNJMl();
                                                                                zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
                                                                                Preconditions.m28491qkFVOXoBRSAaY(str8);
                                                                                Preconditions.m28491qkFVOXoBRSAaY(strM43148Cixm);
                                                                                arrayMap5 = new ArrayMap();
                                                                                try {
                                                                                    cursorQuery2 = zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM43148Cixm}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.zzfn zzfnVar2 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzfn.m42459VOXoBRSAaYb(), cursorQuery2.getBlob(1))).m43395ixm();
                                                                                                        numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                        list5 = (List) arrayMap5.get(numValueOf4);
                                                                                                        if (list5 == null) {
                                                                                                            it5 = it4;
                                                                                                            try {
                                                                                                                arrayList3 = new ArrayList();
                                                                                                                arrayMap5.put(numValueOf4, arrayList3);
                                                                                                            } catch (SQLiteException e13) {
                                                                                                                e = e13;
                                                                                                                str9 = str8;
                                                                                                                zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str9), e);
                                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                                if (cursorQuery2 != null) {
                                                                                                                    cursorQuery2.close();
                                                                                                                }
                                                                                                                arrayMap4.put(strM43148Cixm, map5);
                                                                                                                for (Integer num4 : map5.keySet()) {
                                                                                                                    int iIntValue2 = num4.intValue();
                                                                                                                    if (this.f47655oBRSAaY.contains(num4)) {
                                                                                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy(str6, num4);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    it6 = ((List) map5.get(num4)).iterator();
                                                                                                                    zM44654YbLdHgwGPDjtfZsN = true;
                                                                                                                    while (true) {
                                                                                                                        if (it6.hasNext()) {
                                                                                                                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it6.next();
                                                                                                                            zzibVar = this.f48345zyhKqkFVOX;
                                                                                                                            map6 = map5;
                                                                                                                            if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                                                                                                                                zzgr zzgrVarM44922sNJMlCixm = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                                                                                                                                if (zzfnVar.m42460lCixm()) {
                                                                                                                                    numValueOf3 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                                                                                } else {
                                                                                                                                    numValueOf3 = null;
                                                                                                                                }
                                                                                                                                zzgrVarM44922sNJMlCixm.m44909RSAaYb("Evaluating filter. audience, filter, property", num4, numValueOf3, zzibVar.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
                                                                                                                                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45582YbLdHgw(zzfnVar));
                                                                                                                            }
                                                                                                                            if (zzfnVar.m42460lCixm()) {
                                                                                                                            }
                                                                                                                            zzgr zzgrVarM44928OXoBRSAaYbL = zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                                                                                                                            Object objM44916AaYbLdHgwGPDjtfZ = zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47651RSAaYb);
                                                                                                                            if (zzfnVar.m42460lCixm()) {
                                                                                                                                numValueOf2 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                                                                            } else {
                                                                                                                                numValueOf2 = null;
                                                                                                                            }
                                                                                                                            zzgrVarM44928OXoBRSAaYbL.m44910ixm("Invalid property filter ID. appId, id", objM44916AaYbLdHgwGPDjtfZ, String.valueOf(numValueOf2));
                                                                                                                            this.f47655oBRSAaY.add(num4);
                                                                                                                            map5 = map6;
                                                                                                                            arrayMap4 = arrayMap4;
                                                                                                                            str6 = str6;
                                                                                                                        } else {
                                                                                                                            map6 = map5;
                                                                                                                            str6 = str6;
                                                                                                                            arrayMap4 = arrayMap4;
                                                                                                                        }
                                                                                                                        if (!zM44654YbLdHgwGPDjtfZsN) {
                                                                                                                            this.f47655oBRSAaY.add(num4);
                                                                                                                        }
                                                                                                                        map5 = map6;
                                                                                                                        arrayMap4 = arrayMap4;
                                                                                                                        str6 = str6;
                                                                                                                        m44658zyhKq(num4).m45665zyhKqkFVOX(zzacVar);
                                                                                                                        map5 = map6;
                                                                                                                        arrayMap4 = arrayMap4;
                                                                                                                        str6 = str6;
                                                                                                                    }
                                                                                                                }
                                                                                                                it4 = it5;
                                                                                                            }
                                                                                                        } else {
                                                                                                            it5 = it4;
                                                                                                            arrayList3 = list5;
                                                                                                        }
                                                                                                        arrayList3.add(zzfnVar2);
                                                                                                        str9 = str8;
                                                                                                    } catch (IOException e14) {
                                                                                                        it5 = it4;
                                                                                                        str9 = str8;
                                                                                                        zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to merge filter", zzgt.m44916AaYbLdHgwGPDjtfZ(str9), e14);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it4 = it5;
                                                                                                        str8 = str9;
                                                                                                    } catch (SQLiteException e15) {
                                                                                                        e = e15;
                                                                                                        zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str9), e);
                                                                                                        map5 = Collections.EMPTY_MAP;
                                                                                                        if (cursorQuery2 != null) {
                                                                                                            cursorQuery2.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                cursorQuery2.close();
                                                                                                map5 = arrayMap5;
                                                                                            } else {
                                                                                                it5 = it4;
                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                        } catch (SQLiteException e16) {
                                                                                            e = e16;
                                                                                            it5 = it4;
                                                                                        }
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        cursor2 = cursorQuery2;
                                                                                        if (cursor2 != null) {
                                                                                            cursor2.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e17) {
                                                                                    e = e17;
                                                                                    it5 = it4;
                                                                                    str9 = str8;
                                                                                    cursorQuery2 = null;
                                                                                } catch (Throwable th6) {
                                                                                    th = th6;
                                                                                    cursor2 = null;
                                                                                }
                                                                                arrayMap4.put(strM43148Cixm, map5);
                                                                            } else {
                                                                                it5 = it4;
                                                                            }
                                                                            while (r4.hasNext()) {
                                                                                int iIntValue3 = num4.intValue();
                                                                                if (this.f47655oBRSAaY.contains(num4)) {
                                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy(str6, num4);
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it6 = ((List) map5.get(num4)).iterator();
                                                                                zM44654YbLdHgwGPDjtfZsN = true;
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it6.next();
                                                                                        zzibVar = this.f48345zyhKqkFVOX;
                                                                                        map6 = map5;
                                                                                        if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                                                                                            zzgr zzgrVarM44922sNJMlCixm2 = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                                                                                            if (zzfnVar.m42460lCixm()) {
                                                                                                numValueOf3 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                                            } else {
                                                                                                numValueOf3 = null;
                                                                                            }
                                                                                            zzgrVarM44922sNJMlCixm2.m44909RSAaYb("Evaluating filter. audience, filter, property", num4, numValueOf3, zzibVar.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
                                                                                            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45582YbLdHgw(zzfnVar));
                                                                                        }
                                                                                        if (zzfnVar.m42460lCixm()) {
                                                                                        }
                                                                                        zzgr zzgrVarM44928OXoBRSAaYbL2 = zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                                                                                        Object objM44916AaYbLdHgwGPDjtfZ2 = zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47651RSAaYb);
                                                                                        if (zzfnVar.m42460lCixm()) {
                                                                                            numValueOf2 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                                        } else {
                                                                                            numValueOf2 = null;
                                                                                        }
                                                                                        zzgrVarM44928OXoBRSAaYbL2.m44910ixm("Invalid property filter ID. appId, id", objM44916AaYbLdHgwGPDjtfZ2, String.valueOf(numValueOf2));
                                                                                        this.f47655oBRSAaY.add(num4);
                                                                                        map5 = map6;
                                                                                        arrayMap4 = arrayMap4;
                                                                                        str6 = str6;
                                                                                    } else {
                                                                                        map6 = map5;
                                                                                        str6 = str6;
                                                                                        arrayMap4 = arrayMap4;
                                                                                    }
                                                                                    if (!zM44654YbLdHgwGPDjtfZsN) {
                                                                                        this.f47655oBRSAaY.add(num4);
                                                                                    }
                                                                                    map5 = map6;
                                                                                    arrayMap4 = arrayMap4;
                                                                                    str6 = str6;
                                                                                    m44658zyhKq(num4).m45665zyhKqkFVOX(zzacVar);
                                                                                    map5 = map6;
                                                                                    arrayMap4 = arrayMap4;
                                                                                    str6 = str6;
                                                                                }
                                                                            }
                                                                            it4 = it5;
                                                                        }
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.f47653jtfZsNJMlC.keySet();
                                                                    setKeySet.removeAll(this.f47655oBRSAaY);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue4 = num5.intValue();
                                                                        zzy zzyVar = (zzy) this.f47653jtfZsNJMlC.get(num5);
                                                                        Preconditions.m28484qkFVOXoB(zzyVar);
                                                                        com.google.android.gms.internal.measurement.zzhg zzhgVarM45663EcrQTnpuWeUzy = zzyVar.m45663EcrQTnpuWeUzy(iIntValue4);
                                                                        arrayList2.add(zzhgVarM45663EcrQTnpuWeUzy);
                                                                        zzavVarM45481hKqkFVO = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                                                        str7 = this.f47651RSAaYb;
                                                                        com.google.android.gms.internal.measurement.zzii zziiVarM42675Cixm = zzhgVarM45663EcrQTnpuWeUzy.m42675Cixm();
                                                                        zzavVarM45481hKqkFVO.m45418fZsNJMl();
                                                                        zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
                                                                        Preconditions.m28491qkFVOXoBRSAaY(str7);
                                                                        Preconditions.m28484qkFVOXoB(zziiVarM42675Cixm);
                                                                        byte[] bArrM43228oBRSAaY = zziiVarM42675Cixm.m43228oBRSAaY();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str7);
                                                                        contentValues.put(str5, num5);
                                                                        contentValues.put("current_results", bArrM43228oBRSAaY);
                                                                        try {
                                                                            try {
                                                                                if (zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert filter results (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str7));
                                                                                }
                                                                            } catch (SQLiteException e18) {
                                                                                e = e18;
                                                                                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing filter results. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str7), e);
                                                                            }
                                                                        } catch (SQLiteException e19) {
                                                                            e = e19;
                                                                        }
                                                                    }
                                                                    return arrayList2;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                r5 = sQLiteDatabaseM44718yhKqkFVOXoB;
                                                                if (r5 != 0) {
                                                                    r5.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e20) {
                                                            e = e20;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            r5 = 0;
                                                            if (r5 != 0) {
                                                                r5.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        Preconditions.m28491qkFVOXoBRSAaY(str17);
                                                        Preconditions.m28484qkFVOXoB(map2);
                                                        arrayMap3 = new ArrayMap();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                                                list4 = (List) arrayMap2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = arrayMap2;
                                                                hashSet3 = hashSet;
                                                                it3 = it2;
                                                                arrayMap3.put(num, zziiVar3);
                                                                arrayMap2 = map4;
                                                                hashSet = hashSet3;
                                                                it2 = it3;
                                                            }
                                                        }
                                                        hashSet2 = hashSet;
                                                        map3 = arrayMap3;
                                                    } else {
                                                        hashSet2 = hashSet;
                                                        map3 = map2;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num3.intValue();
                                                        zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        arrayMap = new ArrayMap();
                                                        if (zziiVar != null) {
                                                            while (r7.hasNext()) {
                                                                if (zzhqVar.m42698lCixm()) {
                                                                    Map map13 = map3;
                                                                    Integer numValueOf8 = Integer.valueOf(zzhqVar.m42700EcrQTnpuWeU());
                                                                    if (zzhqVar.m42702Cixm()) {
                                                                        lValueOf = Long.valueOf(zzhqVar.m42701XoBRSAaYbLdHgw());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    arrayMap.put(numValueOf8, lValueOf);
                                                                    map3 = map13;
                                                                }
                                                            }
                                                        }
                                                        Map map14 = map3;
                                                        ArrayMap arrayMap11 = new ArrayMap();
                                                        if (zziiVar != null) {
                                                            it = zziiVar.m43086OXoBRS().iterator();
                                                            while (it.hasNext()) {
                                                                zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                                                if (!zzikVar.m43104lCixm()) {
                                                                }
                                                            }
                                                        }
                                                        zziiVar2 = zziiVar;
                                                        if (zziiVar2 != null) {
                                                            i3 = 0;
                                                            while (i3 < zziiVar2.m43088EcrQTnpuWeU() * 64) {
                                                                if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43084lCixm(), i3)) {
                                                                    z4 = zM44673EcrQTnpuWeU;
                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43094Cixm(), i3)) {
                                                                        bitSet.set(i3);
                                                                    }
                                                                    i3++;
                                                                    zM44673EcrQTnpuWeU = z4;
                                                                } else {
                                                                    z4 = zM44673EcrQTnpuWeU;
                                                                }
                                                                arrayMap.remove(Integer.valueOf(i3));
                                                                i3++;
                                                                zM44673EcrQTnpuWeU = z4;
                                                            }
                                                        }
                                                        boolean z6 = zM44673EcrQTnpuWeU;
                                                        com.google.android.gms.internal.measurement.zzii zziiVar5 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                                        if (!zM44673EcrQTnpuWeU2) {
                                                        }
                                                        this.f47653jtfZsNJMlC.put(num3, new zzy(this, this.f47651RSAaYb, zziiVar5, bitSet, bitSet2, arrayMap, arrayMap11, null));
                                                        str2 = str2;
                                                        map = map;
                                                        str14 = str14;
                                                        map2 = map2;
                                                        zM44673EcrQTnpuWeU = z6;
                                                        map3 = map14;
                                                    }
                                                }
                                                str4 = str2;
                                                str5 = str14;
                                                str6 = "Skipping failed audience ID";
                                                if (!list.isEmpty()) {
                                                    zzzVar = new zzz(this, null);
                                                    arrayMap6 = new ArrayMap();
                                                    it7 = list.iterator();
                                                    while (it7.hasNext()) {
                                                        zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it7.next();
                                                        zzhsVarM45666zyhKqkFVOX = zzzVar.m45666zyhKqkFVOX(this.f47651RSAaYb, zzhsVar);
                                                        if (zzhsVarM45666zyhKqkFVOX != null) {
                                                            zzpfVar = this.f48736EcrQTnpuWeUzy;
                                                            zzbcVarM44768MlCixm = zzpfVar.m45481hKqkFVO().m44768MlCixm(this.f47651RSAaYb, zzhsVar, zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw());
                                                            zzpfVar.m45481hKqkFVO().m44717yhKqkFVOX(zzbcVarM44768MlCixm);
                                                            if (z) {
                                                                j = zzbcVarM44768MlCixm.f47747ixm;
                                                                strM42729XoBRSAaYbLdHgw = zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw();
                                                                map7 = (Map) arrayMap6.get(strM42729XoBRSAaYbLdHgw);
                                                                if (map7 == null) {
                                                                    zzavVarM45481hKqkFVO3 = zzpfVar.m45481hKqkFVO();
                                                                    str10 = this.f47651RSAaYb;
                                                                    zzavVarM45481hKqkFVO3.m45418fZsNJMl();
                                                                    zzavVarM45481hKqkFVO3.mo44836puWeUzyhK();
                                                                    Preconditions.m28491qkFVOXoBRSAaY(str10);
                                                                    Preconditions.m28491qkFVOXoBRSAaY(strM42729XoBRSAaYbLdHgw);
                                                                    arrayMap7 = new ArrayMap();
                                                                    str11 = str10;
                                                                    cursorQuery3 = zzavVarM45481hKqkFVO3.m44718yhKqkFVOXoB().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM42729XoBRSAaYbLdHgw}, null, null, null);
                                                                    if (cursorQuery3.moveToFirst()) {
                                                                        zzbcVar = zzbcVarM44768MlCixm;
                                                                        while (true) {
                                                                            com.google.android.gms.internal.measurement.zzff zzffVar5 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzff.m42415Cixm(), cursorQuery3.getBlob(1))).m43395ixm();
                                                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                            list6 = (List) arrayMap7.get(numValueOf5);
                                                                            if (list6 == null) {
                                                                                cursor4 = cursorQuery3;
                                                                                arrayList4 = new ArrayList();
                                                                                arrayMap7.put(numValueOf5, arrayList4);
                                                                            } else {
                                                                                cursor4 = cursorQuery3;
                                                                                arrayList4 = list6;
                                                                            }
                                                                            arrayList4.add(zzffVar5);
                                                                            if (!cursor4.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            cursorQuery3 = cursor4;
                                                                        }
                                                                        cursor4.close();
                                                                        map7 = arrayMap7;
                                                                    } else {
                                                                        zzbcVar = zzbcVarM44768MlCixm;
                                                                        map7 = Collections.EMPTY_MAP;
                                                                        cursorQuery3.close();
                                                                    }
                                                                    arrayMap6.put(strM42729XoBRSAaYbLdHgw, map7);
                                                                } else {
                                                                    zzbcVar = zzbcVarM44768MlCixm;
                                                                }
                                                                it8 = map7.keySet().iterator();
                                                                while (it8.hasNext()) {
                                                                    num2 = (Integer) it8.next();
                                                                    iIntValue = num2.intValue();
                                                                    if (this.f47655oBRSAaY.contains(num2)) {
                                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Skipping failed audience ID", num2);
                                                                    } else {
                                                                        it9 = ((List) map7.get(num2)).iterator();
                                                                        zM44646YbLdHgwGPDjtfZsN = true;
                                                                        while (true) {
                                                                            if (!it9.hasNext()) {
                                                                                map8 = map7;
                                                                                it10 = it8;
                                                                                j2 = j;
                                                                                break;
                                                                            }
                                                                            com.google.android.gms.internal.measurement.zzff zzffVar6 = (com.google.android.gms.internal.measurement.zzff) it9.next();
                                                                            map8 = map7;
                                                                            it10 = it8;
                                                                            zzaaVar = new zzaa(this, this.f47651RSAaYb, iIntValue, zzffVar6);
                                                                            j2 = j;
                                                                            zM44646YbLdHgwGPDjtfZsN = zzaaVar.m44646YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zzhsVarM45666zyhKqkFVOX, j2, zzbcVar, m44656RSAaYbLdHgwGP(iIntValue, zzffVar6.m42421EcrQTnpuWeU()));
                                                                            if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                                this.f47655oBRSAaY.add(num2);
                                                                                break;
                                                                            }
                                                                            m44658zyhKq(num2).m45665zyhKqkFVOX(zzaaVar);
                                                                            j = j2;
                                                                            map7 = map8;
                                                                            it8 = it10;
                                                                        }
                                                                        if (!zM44646YbLdHgwGPDjtfZsN) {
                                                                            this.f47655oBRSAaY.add(num2);
                                                                        }
                                                                        j = j2;
                                                                        map7 = map8;
                                                                        it8 = it10;
                                                                    }
                                                                }
                                                                it7 = it7;
                                                                zzzVar = zzzVar;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!z) {
                                                    return new ArrayList();
                                                }
                                                if (!list2.isEmpty()) {
                                                    arrayMap4 = new ArrayMap();
                                                    it4 = list2.iterator();
                                                    while (it4.hasNext()) {
                                                        com.google.android.gms.internal.measurement.zziu zziuVar2 = (com.google.android.gms.internal.measurement.zziu) it4.next();
                                                        strM43148Cixm = zziuVar2.m43148Cixm();
                                                        map5 = (Map) arrayMap4.get(strM43148Cixm);
                                                        if (map5 == null) {
                                                            zzavVarM45481hKqkFVO2 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                                            str8 = this.f47651RSAaYb;
                                                            zzavVarM45481hKqkFVO2.m45418fZsNJMl();
                                                            zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
                                                            Preconditions.m28491qkFVOXoBRSAaY(str8);
                                                            Preconditions.m28491qkFVOXoBRSAaY(strM43148Cixm);
                                                            arrayMap5 = new ArrayMap();
                                                            cursorQuery2 = zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM43148Cixm}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                while (true) {
                                                                    com.google.android.gms.internal.measurement.zzfn zzfnVar3 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzfn.m42459VOXoBRSAaYb(), cursorQuery2.getBlob(1))).m43395ixm();
                                                                    numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) arrayMap5.get(numValueOf4);
                                                                    if (list5 == null) {
                                                                        it5 = it4;
                                                                        arrayList3 = new ArrayList();
                                                                        arrayMap5.put(numValueOf4, arrayList3);
                                                                    } else {
                                                                        it5 = it4;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(zzfnVar3);
                                                                    str9 = str8;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it4 = it5;
                                                                    str8 = str9;
                                                                }
                                                                cursorQuery2.close();
                                                                map5 = arrayMap5;
                                                            } else {
                                                                it5 = it4;
                                                                map5 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            arrayMap4.put(strM43148Cixm, map5);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        while (r4.hasNext()) {
                                                            int iIntValue5 = num4.intValue();
                                                            if (this.f47655oBRSAaY.contains(num4)) {
                                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy(str6, num4);
                                                                break;
                                                                break;
                                                            }
                                                            it6 = ((List) map5.get(num4)).iterator();
                                                            zM44654YbLdHgwGPDjtfZsN = true;
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it6.next();
                                                                    zzibVar = this.f48345zyhKqkFVOX;
                                                                    map6 = map5;
                                                                    if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                                                                        zzgr zzgrVarM44922sNJMlCixm3 = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                                                                        if (zzfnVar.m42460lCixm()) {
                                                                            numValueOf3 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                        } else {
                                                                            numValueOf3 = null;
                                                                        }
                                                                        zzgrVarM44922sNJMlCixm3.m44909RSAaYb("Evaluating filter. audience, filter, property", num4, numValueOf3, zzibVar.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
                                                                        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45582YbLdHgw(zzfnVar));
                                                                    }
                                                                    if (zzfnVar.m42460lCixm()) {
                                                                    }
                                                                    zzgr zzgrVarM44928OXoBRSAaYbL3 = zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                                                                    Object objM44916AaYbLdHgwGPDjtfZ3 = zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47651RSAaYb);
                                                                    if (zzfnVar.m42460lCixm()) {
                                                                        numValueOf2 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                                    } else {
                                                                        numValueOf2 = null;
                                                                    }
                                                                    zzgrVarM44928OXoBRSAaYbL3.m44910ixm("Invalid property filter ID. appId, id", objM44916AaYbLdHgwGPDjtfZ3, String.valueOf(numValueOf2));
                                                                    this.f47655oBRSAaY.add(num4);
                                                                    map5 = map6;
                                                                    arrayMap4 = arrayMap4;
                                                                    str6 = str6;
                                                                } else {
                                                                    map6 = map5;
                                                                    str6 = str6;
                                                                    arrayMap4 = arrayMap4;
                                                                }
                                                                if (!zM44654YbLdHgwGPDjtfZsN) {
                                                                    this.f47655oBRSAaY.add(num4);
                                                                }
                                                                map5 = map6;
                                                                arrayMap4 = arrayMap4;
                                                                str6 = str6;
                                                                m44658zyhKq(num4).m45665zyhKqkFVOX(zzacVar);
                                                                map5 = map6;
                                                                arrayMap4 = arrayMap4;
                                                                str6 = str6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                Set<Integer> setKeySet2 = this.f47653jtfZsNJMlC.keySet();
                                                setKeySet2.removeAll(this.f47655oBRSAaY);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num5.intValue();
                                                    zzy zzyVar2 = (zzy) this.f47653jtfZsNJMlC.get(num5);
                                                    Preconditions.m28484qkFVOXoB(zzyVar2);
                                                    com.google.android.gms.internal.measurement.zzhg zzhgVarM45663EcrQTnpuWeUzy2 = zzyVar2.m45663EcrQTnpuWeUzy(iIntValue6);
                                                    arrayList2.add(zzhgVarM45663EcrQTnpuWeUzy2);
                                                    zzavVarM45481hKqkFVO = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                                    str7 = this.f47651RSAaYb;
                                                    com.google.android.gms.internal.measurement.zzii zziiVarM42675Cixm2 = zzhgVarM45663EcrQTnpuWeUzy2.m42675Cixm();
                                                    zzavVarM45481hKqkFVO.m45418fZsNJMl();
                                                    zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
                                                    Preconditions.m28491qkFVOXoBRSAaY(str7);
                                                    Preconditions.m28484qkFVOXoB(zziiVarM42675Cixm2);
                                                    byte[] bArrM43228oBRSAaY2 = zziiVarM42675Cixm2.m43228oBRSAaY();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str7);
                                                    contentValues.put(str5, num5);
                                                    contentValues.put("current_results", bArrM43228oBRSAaY2);
                                                    if (zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert filter results (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str7));
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z2 = z3;
                                            str13 = str2;
                                            str14 = str14;
                                        } catch (SQLiteException e21) {
                                            e = e21;
                                            zzavVarM45481hKqkFVO6.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filter results. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str16), e);
                                            Map map15 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = map15;
                                        }
                                    }
                                    cursorQuery.close();
                                    map2 = arrayMap8;
                                } else {
                                    Map map16 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map2 = map16;
                                    z3 = z2;
                                    str2 = "data";
                                    str14 = "audience_id";
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e22) {
                            e = e22;
                            z3 = z2;
                            str2 = "data";
                        }
                        if (!map2.isEmpty()) {
                            hashSet = new HashSet(map2.keySet());
                            if (z3) {
                                String str18 = this.f47651RSAaYb;
                                zzav zzavVarM45481hKqkFVO8 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                str3 = this.f47651RSAaYb;
                                zzavVarM45481hKqkFVO8.m45418fZsNJMl();
                                zzavVarM45481hKqkFVO8.mo44836puWeUzyhK();
                                Preconditions.m28491qkFVOXoBRSAaY(str3);
                                arrayMap2 = new ArrayMap();
                                sQLiteDatabaseM44718yhKqkFVOXoB = zzavVarM45481hKqkFVO8.m44718yhKqkFVOXoB();
                                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) arrayMap2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            arrayMap2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    arrayMap2 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                Preconditions.m28491qkFVOXoBRSAaY(str18);
                                Preconditions.m28484qkFVOXoB(map2);
                                arrayMap3 = new ArrayMap();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                                        list4 = (List) arrayMap2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = arrayMap2;
                                        hashSet3 = hashSet;
                                        it3 = it2;
                                        arrayMap3.put(num, zziiVar3);
                                        arrayMap2 = map4;
                                        hashSet = hashSet3;
                                        it2 = it3;
                                    }
                                }
                                hashSet2 = hashSet;
                                map3 = arrayMap3;
                            } else {
                                hashSet2 = hashSet;
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num3.intValue();
                                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                arrayMap = new ArrayMap();
                                if (zziiVar != null) {
                                    while (r7.hasNext()) {
                                        if (zzhqVar.m42698lCixm()) {
                                            Map map17 = map3;
                                            Integer numValueOf9 = Integer.valueOf(zzhqVar.m42700EcrQTnpuWeU());
                                            if (zzhqVar.m42702Cixm()) {
                                                lValueOf = Long.valueOf(zzhqVar.m42701XoBRSAaYbLdHgw());
                                            } else {
                                                lValueOf = null;
                                            }
                                            arrayMap.put(numValueOf9, lValueOf);
                                            map3 = map17;
                                        }
                                    }
                                }
                                Map map18 = map3;
                                ArrayMap arrayMap12 = new ArrayMap();
                                if (zziiVar != null) {
                                    it = zziiVar.m43086OXoBRS().iterator();
                                    while (it.hasNext()) {
                                        zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                                        if (!zzikVar.m43104lCixm()) {
                                        }
                                    }
                                }
                                zziiVar2 = zziiVar;
                                if (zziiVar2 != null) {
                                    i3 = 0;
                                    while (i3 < zziiVar2.m43088EcrQTnpuWeU() * 64) {
                                        if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43084lCixm(), i3)) {
                                            z4 = zM44673EcrQTnpuWeU;
                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43094Cixm(), i3)) {
                                                bitSet.set(i3);
                                            }
                                            i3++;
                                            zM44673EcrQTnpuWeU = z4;
                                        } else {
                                            z4 = zM44673EcrQTnpuWeU;
                                        }
                                        arrayMap.remove(Integer.valueOf(i3));
                                        i3++;
                                        zM44673EcrQTnpuWeU = z4;
                                    }
                                }
                                boolean z7 = zM44673EcrQTnpuWeU;
                                com.google.android.gms.internal.measurement.zzii zziiVar6 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                                if (!zM44673EcrQTnpuWeU2) {
                                }
                                this.f47653jtfZsNJMlC.put(num3, new zzy(this, this.f47651RSAaYb, zziiVar6, bitSet, bitSet2, arrayMap, arrayMap12, null));
                                str2 = str2;
                                map = map;
                                str14 = str14;
                                map2 = map2;
                                zM44673EcrQTnpuWeU = z7;
                                map3 = map18;
                            }
                        }
                        str4 = str2;
                        str5 = str14;
                        str6 = "Skipping failed audience ID";
                        if (!list.isEmpty()) {
                            zzzVar = new zzz(this, null);
                            arrayMap6 = new ArrayMap();
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it7.next();
                                zzhsVarM45666zyhKqkFVOX = zzzVar.m45666zyhKqkFVOX(this.f47651RSAaYb, zzhsVar);
                                if (zzhsVarM45666zyhKqkFVOX != null) {
                                    zzpfVar = this.f48736EcrQTnpuWeUzy;
                                    zzbcVarM44768MlCixm = zzpfVar.m45481hKqkFVO().m44768MlCixm(this.f47651RSAaYb, zzhsVar, zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw());
                                    zzpfVar.m45481hKqkFVO().m44717yhKqkFVOX(zzbcVarM44768MlCixm);
                                    if (z) {
                                        j = zzbcVarM44768MlCixm.f47747ixm;
                                        strM42729XoBRSAaYbLdHgw = zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw();
                                        map7 = (Map) arrayMap6.get(strM42729XoBRSAaYbLdHgw);
                                        if (map7 == null) {
                                            zzavVarM45481hKqkFVO3 = zzpfVar.m45481hKqkFVO();
                                            str10 = this.f47651RSAaYb;
                                            zzavVarM45481hKqkFVO3.m45418fZsNJMl();
                                            zzavVarM45481hKqkFVO3.mo44836puWeUzyhK();
                                            Preconditions.m28491qkFVOXoBRSAaY(str10);
                                            Preconditions.m28491qkFVOXoBRSAaY(strM42729XoBRSAaYbLdHgw);
                                            arrayMap7 = new ArrayMap();
                                            str11 = str10;
                                            cursorQuery3 = zzavVarM45481hKqkFVO3.m44718yhKqkFVOXoB().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM42729XoBRSAaYbLdHgw}, null, null, null);
                                            if (cursorQuery3.moveToFirst()) {
                                                zzbcVar = zzbcVarM44768MlCixm;
                                                while (true) {
                                                    com.google.android.gms.internal.measurement.zzff zzffVar7 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzff.m42415Cixm(), cursorQuery3.getBlob(1))).m43395ixm();
                                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                    list6 = (List) arrayMap7.get(numValueOf5);
                                                    if (list6 == null) {
                                                        cursor4 = cursorQuery3;
                                                        arrayList4 = new ArrayList();
                                                        arrayMap7.put(numValueOf5, arrayList4);
                                                    } else {
                                                        cursor4 = cursorQuery3;
                                                        arrayList4 = list6;
                                                    }
                                                    arrayList4.add(zzffVar7);
                                                    if (!cursor4.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    cursorQuery3 = cursor4;
                                                }
                                                cursor4.close();
                                                map7 = arrayMap7;
                                            } else {
                                                zzbcVar = zzbcVarM44768MlCixm;
                                                map7 = Collections.EMPTY_MAP;
                                                cursorQuery3.close();
                                            }
                                            arrayMap6.put(strM42729XoBRSAaYbLdHgw, map7);
                                        } else {
                                            zzbcVar = zzbcVarM44768MlCixm;
                                        }
                                        it8 = map7.keySet().iterator();
                                        while (it8.hasNext()) {
                                            num2 = (Integer) it8.next();
                                            iIntValue = num2.intValue();
                                            if (this.f47655oBRSAaY.contains(num2)) {
                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Skipping failed audience ID", num2);
                                            } else {
                                                it9 = ((List) map7.get(num2)).iterator();
                                                zM44646YbLdHgwGPDjtfZsN = true;
                                                while (true) {
                                                    if (!it9.hasNext()) {
                                                        map8 = map7;
                                                        it10 = it8;
                                                        j2 = j;
                                                        break;
                                                    }
                                                    com.google.android.gms.internal.measurement.zzff zzffVar8 = (com.google.android.gms.internal.measurement.zzff) it9.next();
                                                    map8 = map7;
                                                    it10 = it8;
                                                    zzaaVar = new zzaa(this, this.f47651RSAaYb, iIntValue, zzffVar8);
                                                    j2 = j;
                                                    zM44646YbLdHgwGPDjtfZsN = zzaaVar.m44646YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zzhsVarM45666zyhKqkFVOX, j2, zzbcVar, m44656RSAaYbLdHgwGP(iIntValue, zzffVar8.m42421EcrQTnpuWeU()));
                                                    if (!zM44646YbLdHgwGPDjtfZsN) {
                                                        this.f47655oBRSAaY.add(num2);
                                                        break;
                                                    }
                                                    m44658zyhKq(num2).m45665zyhKqkFVOX(zzaaVar);
                                                    j = j2;
                                                    map7 = map8;
                                                    it8 = it10;
                                                }
                                                if (!zM44646YbLdHgwGPDjtfZsN) {
                                                    this.f47655oBRSAaY.add(num2);
                                                }
                                                j = j2;
                                                map7 = map8;
                                                it8 = it10;
                                            }
                                        }
                                        it7 = it7;
                                        zzzVar = zzzVar;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        if (!z) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            arrayMap4 = new ArrayMap();
                            it4 = list2.iterator();
                            while (it4.hasNext()) {
                                com.google.android.gms.internal.measurement.zziu zziuVar3 = (com.google.android.gms.internal.measurement.zziu) it4.next();
                                strM43148Cixm = zziuVar3.m43148Cixm();
                                map5 = (Map) arrayMap4.get(strM43148Cixm);
                                if (map5 == null) {
                                    zzavVarM45481hKqkFVO2 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                                    str8 = this.f47651RSAaYb;
                                    zzavVarM45481hKqkFVO2.m45418fZsNJMl();
                                    zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
                                    Preconditions.m28491qkFVOXoBRSAaY(str8);
                                    Preconditions.m28491qkFVOXoBRSAaY(strM43148Cixm);
                                    arrayMap5 = new ArrayMap();
                                    cursorQuery2 = zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM43148Cixm}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        while (true) {
                                            com.google.android.gms.internal.measurement.zzfn zzfnVar4 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzfn.m42459VOXoBRSAaYb(), cursorQuery2.getBlob(1))).m43395ixm();
                                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) arrayMap5.get(numValueOf4);
                                            if (list5 == null) {
                                                it5 = it4;
                                                arrayList3 = new ArrayList();
                                                arrayMap5.put(numValueOf4, arrayList3);
                                            } else {
                                                it5 = it4;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(zzfnVar4);
                                            str9 = str8;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it4 = it5;
                                            str8 = str9;
                                        }
                                        cursorQuery2.close();
                                        map5 = arrayMap5;
                                    } else {
                                        it5 = it4;
                                        map5 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    arrayMap4.put(strM43148Cixm, map5);
                                } else {
                                    it5 = it4;
                                }
                                while (r4.hasNext()) {
                                    int iIntValue7 = num4.intValue();
                                    if (this.f47655oBRSAaY.contains(num4)) {
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy(str6, num4);
                                        break;
                                        break;
                                    }
                                    it6 = ((List) map5.get(num4)).iterator();
                                    zM44654YbLdHgwGPDjtfZsN = true;
                                    while (true) {
                                        if (it6.hasNext()) {
                                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it6.next();
                                            zzibVar = this.f48345zyhKqkFVOX;
                                            map6 = map5;
                                            if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                                                zzgr zzgrVarM44922sNJMlCixm4 = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                                                if (zzfnVar.m42460lCixm()) {
                                                    numValueOf3 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                zzgrVarM44922sNJMlCixm4.m44909RSAaYb("Evaluating filter. audience, filter, property", num4, numValueOf3, zzibVar.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
                                                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45582YbLdHgw(zzfnVar));
                                            }
                                            if (zzfnVar.m42460lCixm()) {
                                            }
                                            zzgr zzgrVarM44928OXoBRSAaYbL4 = zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                                            Object objM44916AaYbLdHgwGPDjtfZ4 = zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47651RSAaYb);
                                            if (zzfnVar.m42460lCixm()) {
                                                numValueOf2 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            zzgrVarM44928OXoBRSAaYbL4.m44910ixm("Invalid property filter ID. appId, id", objM44916AaYbLdHgwGPDjtfZ4, String.valueOf(numValueOf2));
                                            this.f47655oBRSAaY.add(num4);
                                            map5 = map6;
                                            arrayMap4 = arrayMap4;
                                            str6 = str6;
                                        } else {
                                            map6 = map5;
                                            str6 = str6;
                                            arrayMap4 = arrayMap4;
                                        }
                                        if (!zM44654YbLdHgwGPDjtfZsN) {
                                            this.f47655oBRSAaY.add(num4);
                                        }
                                        map5 = map6;
                                        arrayMap4 = arrayMap4;
                                        str6 = str6;
                                        m44658zyhKq(num4).m45665zyhKqkFVOX(zzacVar);
                                        map5 = map6;
                                        arrayMap4 = arrayMap4;
                                        str6 = str6;
                                    }
                                }
                                it4 = it5;
                            }
                        }
                        arrayList2 = new ArrayList();
                        Set<Integer> setKeySet3 = this.f47653jtfZsNJMlC.keySet();
                        setKeySet3.removeAll(this.f47655oBRSAaY);
                        while (r3.hasNext()) {
                            int iIntValue8 = num5.intValue();
                            zzy zzyVar3 = (zzy) this.f47653jtfZsNJMlC.get(num5);
                            Preconditions.m28484qkFVOXoB(zzyVar3);
                            com.google.android.gms.internal.measurement.zzhg zzhgVarM45663EcrQTnpuWeUzy3 = zzyVar3.m45663EcrQTnpuWeUzy(iIntValue8);
                            arrayList2.add(zzhgVarM45663EcrQTnpuWeUzy3);
                            zzavVarM45481hKqkFVO = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                            str7 = this.f47651RSAaYb;
                            com.google.android.gms.internal.measurement.zzii zziiVarM42675Cixm3 = zzhgVarM45663EcrQTnpuWeUzy3.m42675Cixm();
                            zzavVarM45481hKqkFVO.m45418fZsNJMl();
                            zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
                            Preconditions.m28491qkFVOXoBRSAaY(str7);
                            Preconditions.m28484qkFVOXoB(zziiVarM42675Cixm3);
                            byte[] bArrM43228oBRSAaY3 = zziiVarM42675Cixm3.m43228oBRSAaY();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str7);
                            contentValues.put(str5, num5);
                            contentValues.put("current_results", bArrM43228oBRSAaY3);
                            if (zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert filter results (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str7));
                            }
                        }
                        return arrayList2;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    if (cursorQuery4 != null) {
                        cursorQuery4.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e23) {
                e = e23;
                cursorQuery4 = null;
            } catch (Throwable th11) {
                th = th11;
                cursorQuery4 = null;
                if (cursorQuery4 != null) {
                    cursorQuery4.close();
                }
                throw th;
            }
        } else {
            map = map9;
        }
        zzav zzavVarM45481hKqkFVO9 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
        String str19 = this.f47651RSAaYb;
        zzavVarM45481hKqkFVO9.m45418fZsNJMl();
        zzavVarM45481hKqkFVO9.mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str19);
        try {
            cursorQuery = zzavVarM45481hKqkFVO9.m44718yhKqkFVOXoB().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str19}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map19 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map2 = map19;
                z3 = z2;
                str2 = "data";
                str14 = "audience_id";
            } else {
                arrayMap8 = new ArrayMap();
                while (true) {
                    i4 = cursorQuery.getInt(0);
                    arrayMap8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.zzii) ((com.google.android.gms.internal.measurement.zzih) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzii.m43083VOXoBRSAaYb(), cursorQuery.getBlob(1))).m43395ixm());
                    z3 = z2;
                    str2 = str13;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z2 = z3;
                    str13 = str2;
                    str14 = str14;
                }
                cursorQuery.close();
                map2 = arrayMap8;
            }
        } catch (SQLiteException e24) {
            e = e24;
            z3 = z2;
            str2 = "data";
            str14 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th12) {
            th = th12;
            cursor = null;
        }
        if (!map2.isEmpty()) {
            hashSet = new HashSet(map2.keySet());
            if (z3) {
                String str110 = this.f47651RSAaYb;
                zzav zzavVarM45481hKqkFVO10 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                str3 = this.f47651RSAaYb;
                zzavVarM45481hKqkFVO10.m45418fZsNJMl();
                zzavVarM45481hKqkFVO10.mo44836puWeUzyhK();
                Preconditions.m28491qkFVOXoBRSAaY(str3);
                arrayMap2 = new ArrayMap();
                sQLiteDatabaseM44718yhKqkFVOXoB = zzavVarM45481hKqkFVO10.m44718yhKqkFVOXoB();
                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) arrayMap2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    arrayMap2 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                Preconditions.m28491qkFVOXoBRSAaY(str110);
                Preconditions.m28484qkFVOXoB(map2);
                arrayMap3 = new ArrayMap();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        zziiVar3 = (com.google.android.gms.internal.measurement.zzii) map2.get(num);
                        list4 = (List) arrayMap2.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = arrayMap2;
                            hashSet3 = hashSet;
                            it3 = it2;
                            arrayMap3.put(num, zziiVar3);
                            arrayMap2 = map4;
                            hashSet = hashSet3;
                            it2 = it3;
                        } else {
                            zzpf zzpfVar2 = this.f48736EcrQTnpuWeUzy;
                            map4 = arrayMap2;
                            hashSet3 = hashSet;
                            List listM45570zyhKq = zzpfVar2.m45507qkFVOXoBRSAaY().m45570zyhKq(zziiVar3.m43094Cixm(), list4);
                            if (listM45570zyhKq.isEmpty()) {
                                arrayMap2 = map4;
                                hashSet = hashSet3;
                            } else {
                                com.google.android.gms.internal.measurement.zzih zzihVar = (com.google.android.gms.internal.measurement.zzih) zziiVar3.m43420zyhKqkFVOX();
                                zzihVar.m43074VOXoBRSAa();
                                zzihVar.m43080hKqkFVOX(listM45570zyhKq);
                                List listM45570zyhKq2 = zzpfVar2.m45507qkFVOXoBRSAaY().m45570zyhKq(zziiVar3.m43084lCixm(), list4);
                                zzihVar.m43078AaYbLdHgwGPDjtfZ();
                                zzihVar.m43076sNJMlCixm(listM45570zyhKq2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it12 = zziiVar3.m43091eUzyhK().iterator();
                                while (it12.hasNext()) {
                                    Iterator it13 = it2;
                                    com.google.android.gms.internal.measurement.zzhq zzhqVar2 = (com.google.android.gms.internal.measurement.zzhq) it12.next();
                                    Iterator it14 = it12;
                                    if (!list4.contains(Integer.valueOf(zzhqVar2.m42700EcrQTnpuWeU()))) {
                                        arrayList6.add(zzhqVar2);
                                    }
                                    it2 = it13;
                                    it12 = it14;
                                }
                                it3 = it2;
                                zzihVar.m43079jtfZsNJMlC();
                                zzihVar.m43077LdHgwGPDjtfZsNJM(arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.zzik zzikVar2 : zziiVar3.m43086OXoBRS()) {
                                    if (!list4.contains(Integer.valueOf(zzikVar2.m43107EcrQTnpuWeU()))) {
                                        arrayList7.add(zzikVar2);
                                    }
                                }
                                zzihVar.m43073lCixm();
                                zzihVar.m43075zyhKqkFVO(arrayList7);
                                arrayMap3.put(num, (com.google.android.gms.internal.measurement.zzii) zzihVar.m43395ixm());
                                arrayMap2 = map4;
                                hashSet = hashSet3;
                                it2 = it3;
                            }
                        }
                    }
                }
                hashSet2 = hashSet;
                map3 = arrayMap3;
            } else {
                hashSet2 = hashSet;
                map3 = map2;
            }
            while (r16.hasNext()) {
                num3.intValue();
                zziiVar = (com.google.android.gms.internal.measurement.zzii) map3.get(num3);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                arrayMap = new ArrayMap();
                if (zziiVar != null && zziiVar.m43095YbLdHgw() != 0) {
                    while (r7.hasNext()) {
                        if (zzhqVar.m42698lCixm()) {
                            Map map110 = map3;
                            Integer numValueOf10 = Integer.valueOf(zzhqVar.m42700EcrQTnpuWeU());
                            if (zzhqVar.m42702Cixm()) {
                                lValueOf = Long.valueOf(zzhqVar.m42701XoBRSAaYbLdHgw());
                            } else {
                                lValueOf = null;
                            }
                            arrayMap.put(numValueOf10, lValueOf);
                            map3 = map110;
                        }
                    }
                }
                Map map111 = map3;
                ArrayMap arrayMap13 = new ArrayMap();
                if (zziiVar != null && zziiVar.m43085xb13f1487() != 0) {
                    it = zziiVar.m43086OXoBRS().iterator();
                    while (it.hasNext()) {
                        zzikVar = (com.google.android.gms.internal.measurement.zzik) it.next();
                        if (!zzikVar.m43104lCixm() && zzikVar.m43108XoBRSAaYbLdHgw() > 0) {
                            arrayMap13.put(Integer.valueOf(zzikVar.m43107EcrQTnpuWeU()), Long.valueOf(zzikVar.m43109eUzyhK(zzikVar.m43108XoBRSAaYbLdHgw() - 1)));
                            it = it;
                            zziiVar = zziiVar;
                        }
                    }
                }
                zziiVar2 = zziiVar;
                if (zziiVar2 != null) {
                    i3 = 0;
                    while (i3 < zziiVar2.m43088EcrQTnpuWeU() * 64) {
                        if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43084lCixm(), i3)) {
                            z4 = zM44673EcrQTnpuWeU;
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzpj.m45564VOXoBRSAaYb(zziiVar2.m43094Cixm(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            zM44673EcrQTnpuWeU = z4;
                        } else {
                            z4 = zM44673EcrQTnpuWeU;
                        }
                        arrayMap.remove(Integer.valueOf(i3));
                        i3++;
                        zM44673EcrQTnpuWeU = z4;
                    }
                }
                boolean z8 = zM44673EcrQTnpuWeU;
                com.google.android.gms.internal.measurement.zzii zziiVar7 = (com.google.android.gms.internal.measurement.zzii) map2.get(num3);
                if (!zM44673EcrQTnpuWeU2 && z8 && (list3 = (List) map.get(num3)) != null && this.f47652puWeUzyhK != null && this.f47654qkFVOXoBRSAaY != null) {
                    Iterator it15 = list3.iterator();
                    while (it15.hasNext()) {
                        com.google.android.gms.internal.measurement.zzff zzffVar9 = (com.google.android.gms.internal.measurement.zzff) it15.next();
                        int iM42421EcrQTnpuWeU = zzffVar9.m42421EcrQTnpuWeU();
                        Iterator it16 = it15;
                        long jLongValue = this.f47652puWeUzyhK.longValue() / 1000;
                        if (zzffVar9.m42426sNJMlCixm()) {
                            jLongValue = this.f47654qkFVOXoBRSAaY.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iM42421EcrQTnpuWeU);
                        if (arrayMap.containsKey(numValueOf11)) {
                            arrayMap.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (arrayMap13.containsKey(numValueOf11)) {
                            arrayMap13.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        it15 = it16;
                    }
                }
                this.f47653jtfZsNJMlC.put(num3, new zzy(this, this.f47651RSAaYb, zziiVar7, bitSet, bitSet2, arrayMap, arrayMap13, null));
                str2 = str2;
                map = map;
                str14 = str14;
                map2 = map2;
                zM44673EcrQTnpuWeU = z8;
                map3 = map111;
            }
        }
        str4 = str2;
        str5 = str14;
        str6 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            zzzVar = new zzz(this, null);
            arrayMap6 = new ArrayMap();
            it7 = list.iterator();
            while (it7.hasNext()) {
                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) it7.next();
                zzhsVarM45666zyhKqkFVOX = zzzVar.m45666zyhKqkFVOX(this.f47651RSAaYb, zzhsVar);
                if (zzhsVarM45666zyhKqkFVOX != null) {
                    zzpfVar = this.f48736EcrQTnpuWeUzy;
                    zzbcVarM44768MlCixm = zzpfVar.m45481hKqkFVO().m44768MlCixm(this.f47651RSAaYb, zzhsVar, zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw());
                    zzpfVar.m45481hKqkFVO().m44717yhKqkFVOX(zzbcVarM44768MlCixm);
                    if (z) {
                        j = zzbcVarM44768MlCixm.f47747ixm;
                        strM42729XoBRSAaYbLdHgw = zzhsVarM45666zyhKqkFVOX.m42729XoBRSAaYbLdHgw();
                        map7 = (Map) arrayMap6.get(strM42729XoBRSAaYbLdHgw);
                        if (map7 == null) {
                            zzavVarM45481hKqkFVO3 = zzpfVar.m45481hKqkFVO();
                            str10 = this.f47651RSAaYb;
                            zzavVarM45481hKqkFVO3.m45418fZsNJMl();
                            zzavVarM45481hKqkFVO3.mo44836puWeUzyhK();
                            Preconditions.m28491qkFVOXoBRSAaY(str10);
                            Preconditions.m28491qkFVOXoBRSAaY(strM42729XoBRSAaYbLdHgw);
                            arrayMap7 = new ArrayMap();
                            str11 = str10;
                            cursorQuery3 = zzavVarM45481hKqkFVO3.m44718yhKqkFVOXoB().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM42729XoBRSAaYbLdHgw}, null, null, null);
                            if (cursorQuery3.moveToFirst()) {
                                zzbcVar = zzbcVarM44768MlCixm;
                                while (true) {
                                    com.google.android.gms.internal.measurement.zzff zzffVar10 = (com.google.android.gms.internal.measurement.zzff) ((com.google.android.gms.internal.measurement.zzfe) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzff.m42415Cixm(), cursorQuery3.getBlob(1))).m43395ixm();
                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                    list6 = (List) arrayMap7.get(numValueOf5);
                                    if (list6 == null) {
                                        cursor4 = cursorQuery3;
                                        arrayList4 = new ArrayList();
                                        arrayMap7.put(numValueOf5, arrayList4);
                                    } else {
                                        cursor4 = cursorQuery3;
                                        arrayList4 = list6;
                                    }
                                    arrayList4.add(zzffVar10);
                                    if (!cursor4.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    cursorQuery3 = cursor4;
                                }
                                cursor4.close();
                                map7 = arrayMap7;
                            } else {
                                zzbcVar = zzbcVarM44768MlCixm;
                                map7 = Collections.EMPTY_MAP;
                                cursorQuery3.close();
                            }
                            arrayMap6.put(strM42729XoBRSAaYbLdHgw, map7);
                        } else {
                            zzbcVar = zzbcVarM44768MlCixm;
                        }
                        it8 = map7.keySet().iterator();
                        while (it8.hasNext()) {
                            num2 = (Integer) it8.next();
                            iIntValue = num2.intValue();
                            if (this.f47655oBRSAaY.contains(num2)) {
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Skipping failed audience ID", num2);
                            } else {
                                it9 = ((List) map7.get(num2)).iterator();
                                zM44646YbLdHgwGPDjtfZsN = true;
                                while (true) {
                                    if (!it9.hasNext()) {
                                        map8 = map7;
                                        it10 = it8;
                                        j2 = j;
                                        break;
                                    }
                                    com.google.android.gms.internal.measurement.zzff zzffVar11 = (com.google.android.gms.internal.measurement.zzff) it9.next();
                                    map8 = map7;
                                    it10 = it8;
                                    zzaaVar = new zzaa(this, this.f47651RSAaYb, iIntValue, zzffVar11);
                                    j2 = j;
                                    zM44646YbLdHgwGPDjtfZsN = zzaaVar.m44646YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zzhsVarM45666zyhKqkFVOX, j2, zzbcVar, m44656RSAaYbLdHgwGP(iIntValue, zzffVar11.m42421EcrQTnpuWeU()));
                                    if (!zM44646YbLdHgwGPDjtfZsN) {
                                        this.f47655oBRSAaY.add(num2);
                                        break;
                                    }
                                    m44658zyhKq(num2).m45665zyhKqkFVOX(zzaaVar);
                                    j = j2;
                                    map7 = map8;
                                    it8 = it10;
                                }
                                if (!zM44646YbLdHgwGPDjtfZsN) {
                                    this.f47655oBRSAaY.add(num2);
                                }
                                j = j2;
                                map7 = map8;
                                it8 = it10;
                            }
                        }
                        it7 = it7;
                        zzzVar = zzzVar;
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            arrayMap4 = new ArrayMap();
            it4 = list2.iterator();
            while (it4.hasNext()) {
                com.google.android.gms.internal.measurement.zziu zziuVar4 = (com.google.android.gms.internal.measurement.zziu) it4.next();
                strM43148Cixm = zziuVar4.m43148Cixm();
                map5 = (Map) arrayMap4.get(strM43148Cixm);
                if (map5 == null) {
                    zzavVarM45481hKqkFVO2 = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                    str8 = this.f47651RSAaYb;
                    zzavVarM45481hKqkFVO2.m45418fZsNJMl();
                    zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
                    Preconditions.m28491qkFVOXoBRSAaY(str8);
                    Preconditions.m28491qkFVOXoBRSAaY(strM43148Cixm);
                    arrayMap5 = new ArrayMap();
                    cursorQuery2 = zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM43148Cixm}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        while (true) {
                            com.google.android.gms.internal.measurement.zzfn zzfnVar5 = (com.google.android.gms.internal.measurement.zzfn) ((com.google.android.gms.internal.measurement.zzfm) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzfn.m42459VOXoBRSAaYb(), cursorQuery2.getBlob(1))).m43395ixm();
                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) arrayMap5.get(numValueOf4);
                            if (list5 == null) {
                                it5 = it4;
                                arrayList3 = new ArrayList();
                                arrayMap5.put(numValueOf4, arrayList3);
                            } else {
                                it5 = it4;
                                arrayList3 = list5;
                            }
                            arrayList3.add(zzfnVar5);
                            str9 = str8;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            it4 = it5;
                            str8 = str9;
                        }
                        cursorQuery2.close();
                        map5 = arrayMap5;
                    } else {
                        it5 = it4;
                        map5 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    arrayMap4.put(strM43148Cixm, map5);
                } else {
                    it5 = it4;
                }
                while (r4.hasNext()) {
                    int iIntValue9 = num4.intValue();
                    if (this.f47655oBRSAaY.contains(num4)) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy(str6, num4);
                        break;
                        break;
                    }
                    it6 = ((List) map5.get(num4)).iterator();
                    zM44654YbLdHgwGPDjtfZsN = true;
                    while (true) {
                        if (it6.hasNext()) {
                            zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it6.next();
                            zzibVar = this.f48345zyhKqkFVOX;
                            map6 = map5;
                            if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                                zzgr zzgrVarM44922sNJMlCixm5 = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                                if (zzfnVar.m42460lCixm()) {
                                    numValueOf3 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                } else {
                                    numValueOf3 = null;
                                }
                                zzgrVarM44922sNJMlCixm5.m44909RSAaYb("Evaluating filter. audience, filter, property", num4, numValueOf3, zzibVar.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
                                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45582YbLdHgw(zzfnVar));
                            }
                            if (zzfnVar.m42460lCixm() || zzfnVar.m42463EcrQTnpuWeU() > 256) {
                                zzgr zzgrVarM44928OXoBRSAaYbL5 = zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                                Object objM44916AaYbLdHgwGPDjtfZ5 = zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47651RSAaYb);
                                if (zzfnVar.m42460lCixm()) {
                                    numValueOf2 = Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU());
                                } else {
                                    numValueOf2 = null;
                                }
                                zzgrVarM44928OXoBRSAaYbL5.m44910ixm("Invalid property filter ID. appId, id", objM44916AaYbLdHgwGPDjtfZ5, String.valueOf(numValueOf2));
                                this.f47655oBRSAaY.add(num4);
                                map5 = map6;
                                arrayMap4 = arrayMap4;
                                str6 = str6;
                            } else {
                                zzacVar = new zzac(this, this.f47651RSAaYb, iIntValue9, zzfnVar);
                                zM44654YbLdHgwGPDjtfZsN = zzacVar.m44654YbLdHgwGPDjtfZsN(this.f47654qkFVOXoBRSAaY, this.f47652puWeUzyhK, zziuVar4, m44656RSAaYbLdHgwGP(iIntValue9, zzfnVar.m42463EcrQTnpuWeU()));
                                if (zM44654YbLdHgwGPDjtfZsN) {
                                    m44658zyhKq(num4).m45665zyhKqkFVOX(zzacVar);
                                    map5 = map6;
                                    arrayMap4 = arrayMap4;
                                    str6 = str6;
                                } else {
                                    this.f47655oBRSAaY.add(num4);
                                }
                            }
                        } else {
                            map6 = map5;
                            str6 = str6;
                            arrayMap4 = arrayMap4;
                        }
                        if (!zM44654YbLdHgwGPDjtfZsN) {
                            this.f47655oBRSAaY.add(num4);
                        }
                        map5 = map6;
                        arrayMap4 = arrayMap4;
                        str6 = str6;
                    }
                }
                it4 = it5;
            }
        }
        arrayList2 = new ArrayList();
        Set<Integer> setKeySet4 = this.f47653jtfZsNJMlC.keySet();
        setKeySet4.removeAll(this.f47655oBRSAaY);
        while (r3.hasNext()) {
            int iIntValue10 = num5.intValue();
            zzy zzyVar4 = (zzy) this.f47653jtfZsNJMlC.get(num5);
            Preconditions.m28484qkFVOXoB(zzyVar4);
            com.google.android.gms.internal.measurement.zzhg zzhgVarM45663EcrQTnpuWeUzy4 = zzyVar4.m45663EcrQTnpuWeUzy(iIntValue10);
            arrayList2.add(zzhgVarM45663EcrQTnpuWeUzy4);
            zzavVarM45481hKqkFVO = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
            str7 = this.f47651RSAaYb;
            com.google.android.gms.internal.measurement.zzii zziiVarM42675Cixm4 = zzhgVarM45663EcrQTnpuWeUzy4.m42675Cixm();
            zzavVarM45481hKqkFVO.m45418fZsNJMl();
            zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
            Preconditions.m28491qkFVOXoBRSAaY(str7);
            Preconditions.m28484qkFVOXoB(zziiVarM42675Cixm4);
            byte[] bArrM43228oBRSAaY4 = zziiVarM42675Cixm4.m43228oBRSAaY();
            contentValues = new ContentValues();
            contentValues.put("app_id", str7);
            contentValues.put(str5, num5);
            contentValues.put("current_results", bArrM43228oBRSAaY4);
            if (zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert filter results (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str7));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzy m44658zyhKq(Integer num) {
        if (this.f47653jtfZsNJMlC.containsKey(num)) {
            return (zzy) this.f47653jtfZsNJMlC.get(num);
        }
        zzy zzyVar = new zzy(this, this.f47651RSAaYb, null);
        this.f47653jtfZsNJMlC.put(num, zzyVar);
        return zzyVar;
    }
}
