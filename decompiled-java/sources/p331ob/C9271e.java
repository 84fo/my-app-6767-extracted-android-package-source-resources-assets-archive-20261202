package p331ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.C1867c4;
import com.google.android.gms.internal.measurement.C1878cf;
import com.google.android.gms.internal.measurement.C1886d4;
import com.google.android.gms.internal.measurement.C1945g6;
import com.google.android.gms.internal.measurement.C1984i7;
import com.google.android.gms.internal.measurement.C2002j7;
import com.google.android.gms.internal.measurement.C2018k4;
import com.google.android.gms.internal.measurement.C2037l4;
import com.google.android.gms.internal.measurement.C2040l7;
import com.google.android.gms.internal.measurement.C2130q6;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2221v7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p329o9.C9177s;
import p519w1.C12396a;

/* JADX INFO: renamed from: ob.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9271e extends AbstractC9320ge {

    /* JADX INFO: renamed from: d */
    public String f35145d;

    /* JADX INFO: renamed from: e */
    public Set f35146e;

    /* JADX INFO: renamed from: f */
    public Map f35147f;

    /* JADX INFO: renamed from: g */
    public Long f35148g;

    /* JADX INFO: renamed from: h */
    public Long f35149h;

    public C9271e(C9570ve c9570ve) {
        super(c9570ve);
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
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
      0x0999: PHI (r40v3 w1.a) = (r40v4 w1.a), (r3v31 w1.a) binds: [B:411:0x0997, B:409:0x0987] A[DONT_GENERATE, DONT_INLINE]] */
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
    /* JADX INFO: renamed from: m */
    public final List m37704m(String str, List list, List list2, Long l10, Long l11, boolean z10) throws Throwable {
        int i10;
        int i11;
        boolean z11;
        Map map;
        Cursor cursor;
        boolean z12;
        String str2;
        Cursor cursorQuery;
        Map map2;
        HashSet hashSet;
        HashSet<Integer> hashSet2;
        Map map3;
        C2002j7 c2002j7;
        BitSet bitSet;
        BitSet bitSet2;
        C12396a c12396a;
        C2002j7 c2002j8;
        List list3;
        int i12;
        boolean z13;
        Iterator it;
        C2040l7 c2040l7;
        Long lValueOf;
        String str3;
        Map c12396a2;
        SQLiteDatabase sQLiteDatabaseM38463u0;
        ?? r10;
        Cursor cursorRawQuery;
        C12396a c12396a3;
        Iterator it2;
        Integer num;
        C2002j7 c2002j9;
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
        C9571w c9571wM38319F0;
        String str7;
        ContentValues contentValues;
        C12396a c12396a4;
        Iterator it4;
        String strM11276H;
        Map map5;
        Iterator it5;
        Iterator it6;
        boolean zM37687k;
        Map map6;
        C2037l4 c2037l4;
        C9397l7 c9397l7;
        Integer numValueOf2;
        C9254d c9254d;
        Integer numValueOf3;
        C9571w c9571wM38319F1;
        String str8;
        C12396a c12396a5;
        Cursor cursor2;
        String str9;
        Cursor cursorQuery2;
        Integer numValueOf4;
        List list5;
        List arrayList3;
        C9490qf c9490qf;
        C12396a c12396a6;
        Iterator it7;
        C2166s6 c2166s6;
        C2166s6 c2166s6M38159a;
        C9570ve c9570ve;
        C9272e0 c9272e0M38444Z;
        long j10;
        String strM11171I;
        Map map7;
        C9272e0 c9272e0;
        Iterator it8;
        Integer num2;
        int iIntValue;
        Iterator it9;
        boolean zM37612k;
        Map map8;
        Iterator it10;
        long j11;
        C9220b c9220b;
        C9571w c9571wM38319F2;
        String str10;
        C12396a c12396a7;
        String str11;
        Cursor cursor3;
        Cursor cursorQuery3;
        Cursor cursor4;
        Integer numValueOf5;
        List list6;
        List arrayList4;
        C12396a c12396a8;
        int i13;
        Cursor cursorQuery4;
        List arrayList5;
        C9177s.m37501f(str);
        C9177s.m37507l(list);
        C9177s.m37507l(list2);
        this.f35145d = str;
        this.f35146e = new HashSet();
        this.f35147f = new C12396a();
        this.f35148g = l10;
        this.f35149h = l11;
        Iterator it11 = list.iterator();
        while (true) {
            i10 = 0;
            i11 = 1;
            if (!it11.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(((C2166s6) it11.next()).m11171I())) {
                z11 = true;
                break;
            }
        }
        C1878cf.m10167a();
        C9397l7 c9397l8 = this.f35744a;
        boolean zM38036H = c9397l8.m38018w().m38036H(this.f35145d, C9277e5.f35178G0);
        C1878cf.m10167a();
        boolean zM38036H2 = c9397l8.m38018w().m38036H(this.f35145d, C9277e5.f35176F0);
        if (z11) {
            C9571w c9571wM38319F3 = this.f36236b.m38319F0();
            String str12 = this.f35145d;
            c9571wM38319F3.m37847j();
            c9571wM38319F3.mo37719h();
            C9177s.m37501f(str12);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                c9571wM38319F3.m38463u0().update("events", contentValues2, "app_id = ?", new String[]{str12});
            } catch (SQLiteException e10) {
                c9571wM38319F3.f35744a.mo38001a().m37621o().m38563c("Error resetting session-scoped event counts. appId", C9227b6.m37616x(str12), e10);
            }
        }
        Map map9 = Collections.EMPTY_MAP;
        String str13 = "data";
        String str14 = "audience_id";
        if (zM38036H2 && zM38036H) {
            C9571w c9571wM38319F4 = this.f36236b.m38319F0();
            String str15 = this.f35145d;
            C9177s.m37501f(str15);
            C12396a c12396a9 = new C12396a();
            try {
                cursorQuery4 = c9571wM38319F4.m38463u0().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str15}, null, null, null);
                try {
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    C1886d4 c1886d4 = (C1886d4) ((C1867c4) C9219af.m37578W(C1886d4.m10184S(), cursorQuery4.getBlob(i11))).m10620v();
                                    if (c1886d4.m10192L()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i10));
                                        List list7 = (List) c12396a9.get(numValueOf6);
                                        if (list7 == null) {
                                            arrayList5 = new ArrayList();
                                            c12396a9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list7;
                                        }
                                        arrayList5.add(c1886d4);
                                    }
                                } catch (IOException e11) {
                                    c9571wM38319F4.f35744a.mo38001a().m37621o().m38563c("Failed to merge filter. appId", C9227b6.m37616x(str15), e11);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i10 = 0;
                                i11 = 1;
                            }
                            cursorQuery4.close();
                            map = c12396a9;
                        } else {
                            cursorQuery4.close();
                            map = map9;
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        c9571wM38319F4.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str15), e);
                        map9 = Collections.EMPTY_MAP;
                        if (cursorQuery4 != null) {
                        }
                        map = map9;
                        C9571w c9571wM38319F5 = this.f36236b.m38319F0();
                        String str16 = this.f35145d;
                        c9571wM38319F5.m37847j();
                        c9571wM38319F5.mo37719h();
                        C9177s.m37501f(str16);
                        cursorQuery = c9571wM38319F5.m38463u0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str16}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    c12396a8 = new C12396a();
                                    while (true) {
                                        i13 = cursorQuery.getInt(0);
                                        try {
                                            c12396a8.put(Integer.valueOf(i13), (C2002j7) ((C1984i7) C9219af.m37578W(C2002j7.m10703N(), cursorQuery.getBlob(1))).m10620v());
                                            z12 = z11;
                                            str2 = str13;
                                        } catch (IOException e13) {
                                            z12 = z11;
                                            str2 = str13;
                                            try {
                                                c9571wM38319F5.f35744a.mo38001a().m37621o().m38564d("Failed to merge filter results. appId, audienceId, error", C9227b6.m37616x(str16), Integer.valueOf(i13), e13);
                                            } catch (SQLiteException e14) {
                                                e = e14;
                                                str14 = str14;
                                                c9571wM38319F5.f35744a.mo38001a().m37621o().m38563c("Database error querying filter results. appId", C9227b6.m37616x(str16), e);
                                                Map map10 = Collections.EMPTY_MAP;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = map10;
                                                if (!map2.isEmpty()) {
                                                    hashSet = new HashSet(map2.keySet());
                                                    if (z12) {
                                                        String str17 = this.f35145d;
                                                        C9571w c9571wM38319F6 = this.f36236b.m38319F0();
                                                        str3 = this.f35145d;
                                                        c9571wM38319F6.m37847j();
                                                        c9571wM38319F6.mo37719h();
                                                        C9177s.m37501f(str3);
                                                        c12396a2 = new C12396a();
                                                        sQLiteDatabaseM38463u0 = c9571wM38319F6.m38463u0();
                                                        try {
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) c12396a2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                c12396a2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        c12396a2 = Collections.EMPTY_MAP;
                                                                    }
                                                                } catch (SQLiteException e15) {
                                                                    e = e15;
                                                                    c9571wM38319F6.f35744a.mo38001a().m37621o().m38563c("Database error querying scoped filters. appId", C9227b6.m37616x(str3), e);
                                                                    c12396a2 = Collections.EMPTY_MAP;
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    C9177s.m37501f(str17);
                                                                    C9177s.m37507l(map2);
                                                                    c12396a3 = new C12396a();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.intValue();
                                                                            c2002j9 = (C2002j7) map2.get(num);
                                                                            list4 = (List) c12396a2.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = c12396a2;
                                                                            hashSet3 = hashSet;
                                                                            it3 = it2;
                                                                            c12396a3.put(num, c2002j9);
                                                                            c12396a2 = map4;
                                                                            hashSet = hashSet3;
                                                                            it2 = it3;
                                                                        }
                                                                    }
                                                                    hashSet2 = hashSet;
                                                                    map3 = c12396a3;
                                                                    for (Integer num3 : hashSet2) {
                                                                        num3.intValue();
                                                                        c2002j7 = (C2002j7) map3.get(num3);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        c12396a = new C12396a();
                                                                        if (c2002j7 != null) {
                                                                            for (C2130q6 c2130q6 : c2002j7.m10710J()) {
                                                                                if (c2130q6.m11091F()) {
                                                                                    Map map11 = map3;
                                                                                    Integer numValueOf7 = Integer.valueOf(c2130q6.m11092G());
                                                                                    if (c2130q6.m11093H()) {
                                                                                        lValueOf = Long.valueOf(c2130q6.m11094I());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    c12396a.put(numValueOf7, lValueOf);
                                                                                    map3 = map11;
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map12 = map3;
                                                                        C12396a c12396a10 = new C12396a();
                                                                        if (c2002j7 != null) {
                                                                            it = c2002j7.m10712L().iterator();
                                                                            while (it.hasNext()) {
                                                                                c2040l7 = (C2040l7) it.next();
                                                                                if (!c2040l7.m10889F()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        c2002j8 = c2002j7;
                                                                        if (c2002j8 != null) {
                                                                            i12 = 0;
                                                                            while (i12 < c2002j8.m10707G() * 64) {
                                                                                if (C9219af.m37576P(c2002j8.m10706F(), i12)) {
                                                                                    z13 = zM38036H;
                                                                                    this.f35744a.mo38001a().m37629w().m38563c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i12));
                                                                                    bitSet2.set(i12);
                                                                                    if (C9219af.m37576P(c2002j8.m10708H(), i12)) {
                                                                                        bitSet.set(i12);
                                                                                    }
                                                                                    i12++;
                                                                                    zM38036H = z13;
                                                                                } else {
                                                                                    z13 = zM38036H;
                                                                                }
                                                                                c12396a.remove(Integer.valueOf(i12));
                                                                                i12++;
                                                                                zM38036H = z13;
                                                                            }
                                                                        }
                                                                        boolean z14 = zM38036H;
                                                                        C2002j7 c2002j10 = (C2002j7) map2.get(num3);
                                                                        if (!zM38036H2) {
                                                                        }
                                                                        this.f35147f.put(num3, new C9473pf(this, this.f35145d, c2002j10, bitSet, bitSet2, c12396a, c12396a10, null));
                                                                        str2 = str2;
                                                                        map = map;
                                                                        str14 = str14;
                                                                        map2 = map2;
                                                                        zM38036H = z14;
                                                                        map3 = map12;
                                                                    }
                                                                    str4 = str2;
                                                                    str5 = str14;
                                                                    str6 = "Skipping failed audience ID";
                                                                    if (!list.isEmpty()) {
                                                                        c9490qf = new C9490qf(this, null);
                                                                        c12396a6 = new C12396a();
                                                                        it7 = list.iterator();
                                                                        while (it7.hasNext()) {
                                                                            c2166s6 = (C2166s6) it7.next();
                                                                            c2166s6M38159a = c9490qf.m38159a(this.f35145d, c2166s6);
                                                                            if (c2166s6M38159a != null) {
                                                                                c9570ve = this.f36236b;
                                                                                c9272e0M38444Z = c9570ve.m38319F0().m38444Z(this.f35145d, c2166s6, c2166s6M38159a.m11171I());
                                                                                c9570ve.m38319F0().m38467w0(c9272e0M38444Z);
                                                                                if (z10) {
                                                                                    continue;
                                                                                } else {
                                                                                    j10 = c9272e0M38444Z.f35152c;
                                                                                    strM11171I = c2166s6M38159a.m11171I();
                                                                                    map7 = (Map) c12396a6.get(strM11171I);
                                                                                    if (map7 == null) {
                                                                                        c9571wM38319F2 = c9570ve.m38319F0();
                                                                                        str10 = this.f35145d;
                                                                                        c9571wM38319F2.m37847j();
                                                                                        c9571wM38319F2.mo37719h();
                                                                                        C9177s.m37501f(str10);
                                                                                        C9177s.m37501f(strM11171I);
                                                                                        c12396a7 = new C12396a();
                                                                                        try {
                                                                                            try {
                                                                                                str11 = str10;
                                                                                                try {
                                                                                                    cursorQuery3 = c9571wM38319F2.m38463u0().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM11171I}, null, null, null);
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                                c9272e0 = c9272e0M38444Z;
                                                                                                                while (true) {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            C1886d4 c1886d5 = (C1886d4) ((C1867c4) C9219af.m37578W(C1886d4.m10184S(), cursorQuery3.getBlob(1))).m10620v();
                                                                                                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                                            list6 = (List) c12396a7.get(numValueOf5);
                                                                                                                            if (list6 == null) {
                                                                                                                                cursor4 = cursorQuery3;
                                                                                                                                try {
                                                                                                                                    arrayList4 = new ArrayList();
                                                                                                                                    c12396a7.put(numValueOf5, arrayList4);
                                                                                                                                } catch (SQLiteException e16) {
                                                                                                                                    e = e16;
                                                                                                                                    cursor3 = cursor4;
                                                                                                                                    try {
                                                                                                                                        c9571wM38319F2.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str11), e);
                                                                                                                                        map7 = Collections.EMPTY_MAP;
                                                                                                                                        if (cursor3 != null) {
                                                                                                                                            cursor3.close();
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th2) {
                                                                                                                                        th = th2;
                                                                                                                                        if (cursor3 != null) {
                                                                                                                                            cursor3.close();
                                                                                                                                        }
                                                                                                                                        throw th;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th3) {
                                                                                                                                    th = th3;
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
                                                                                                                            arrayList4.add(c1886d5);
                                                                                                                        } catch (IOException e17) {
                                                                                                                            cursor4 = cursorQuery3;
                                                                                                                            c9571wM38319F2.f35744a.mo38001a().m37621o().m38563c("Failed to merge filter. appId", C9227b6.m37616x(str11), e17);
                                                                                                                        }
                                                                                                                        if (!cursor4.moveToNext()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        cursorQuery3 = cursor4;
                                                                                                                    } catch (SQLiteException e18) {
                                                                                                                        e = e18;
                                                                                                                        cursor4 = cursorQuery3;
                                                                                                                    }
                                                                                                                }
                                                                                                                cursor4.close();
                                                                                                                map7 = c12396a7;
                                                                                                            } else {
                                                                                                                c9272e0 = c9272e0M38444Z;
                                                                                                                map7 = Collections.EMPTY_MAP;
                                                                                                                cursorQuery3.close();
                                                                                                            }
                                                                                                        } catch (Throwable th4) {
                                                                                                            th = th4;
                                                                                                            cursor4 = cursorQuery3;
                                                                                                        }
                                                                                                    } catch (SQLiteException e19) {
                                                                                                        e = e19;
                                                                                                        cursor4 = cursorQuery3;
                                                                                                        c9272e0 = c9272e0M38444Z;
                                                                                                    }
                                                                                                } catch (SQLiteException e20) {
                                                                                                    e = e20;
                                                                                                    c9272e0 = c9272e0M38444Z;
                                                                                                    cursor3 = null;
                                                                                                    c9571wM38319F2.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str11), e);
                                                                                                    map7 = Collections.EMPTY_MAP;
                                                                                                    if (cursor3 != null) {
                                                                                                        cursor3.close();
                                                                                                    }
                                                                                                    c12396a6.put(strM11171I, map7);
                                                                                                    it8 = map7.keySet().iterator();
                                                                                                    while (it8.hasNext()) {
                                                                                                        num2 = (Integer) it8.next();
                                                                                                        iIntValue = num2.intValue();
                                                                                                        if (this.f35146e.contains(num2)) {
                                                                                                            this.f35744a.mo38001a().m37629w().m38562b("Skipping failed audience ID", num2);
                                                                                                        } else {
                                                                                                            it9 = ((List) map7.get(num2)).iterator();
                                                                                                            zM37612k = true;
                                                                                                            while (true) {
                                                                                                                if (!it9.hasNext()) {
                                                                                                                    map8 = map7;
                                                                                                                    it10 = it8;
                                                                                                                    j11 = j10;
                                                                                                                    break;
                                                                                                                }
                                                                                                                C1886d4 c1886d6 = (C1886d4) it9.next();
                                                                                                                map8 = map7;
                                                                                                                it10 = it8;
                                                                                                                c9220b = new C9220b(this, this.f35145d, iIntValue, c1886d6);
                                                                                                                j11 = j10;
                                                                                                                zM37612k = c9220b.m37612k(this.f35148g, this.f35149h, c2166s6M38159a, j11, c9272e0, m37706o(iIntValue, c1886d6.m10187G()));
                                                                                                                if (!zM37612k) {
                                                                                                                    this.f35146e.add(num2);
                                                                                                                    break;
                                                                                                                }
                                                                                                                m37705n(num2).m38149a(c9220b);
                                                                                                                j10 = j11;
                                                                                                                map7 = map8;
                                                                                                                it8 = it10;
                                                                                                            }
                                                                                                            if (!zM37612k) {
                                                                                                                this.f35146e.add(num2);
                                                                                                            }
                                                                                                            j10 = j11;
                                                                                                            map7 = map8;
                                                                                                            it8 = it10;
                                                                                                        }
                                                                                                    }
                                                                                                    it7 = it7;
                                                                                                    c9490qf = c9490qf;
                                                                                                }
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                cursor3 = null;
                                                                                            }
                                                                                        } catch (SQLiteException e21) {
                                                                                            e = e21;
                                                                                            str11 = str10;
                                                                                        }
                                                                                        c12396a6.put(strM11171I, map7);
                                                                                    } else {
                                                                                        c9272e0 = c9272e0M38444Z;
                                                                                    }
                                                                                    it8 = map7.keySet().iterator();
                                                                                    while (it8.hasNext()) {
                                                                                        num2 = (Integer) it8.next();
                                                                                        iIntValue = num2.intValue();
                                                                                        if (this.f35146e.contains(num2)) {
                                                                                            this.f35744a.mo38001a().m37629w().m38562b("Skipping failed audience ID", num2);
                                                                                        } else {
                                                                                            it9 = ((List) map7.get(num2)).iterator();
                                                                                            zM37612k = true;
                                                                                            while (true) {
                                                                                                if (!it9.hasNext()) {
                                                                                                    map8 = map7;
                                                                                                    it10 = it8;
                                                                                                    j11 = j10;
                                                                                                    break;
                                                                                                }
                                                                                                C1886d4 c1886d7 = (C1886d4) it9.next();
                                                                                                map8 = map7;
                                                                                                it10 = it8;
                                                                                                c9220b = new C9220b(this, this.f35145d, iIntValue, c1886d7);
                                                                                                j11 = j10;
                                                                                                zM37612k = c9220b.m37612k(this.f35148g, this.f35149h, c2166s6M38159a, j11, c9272e0, m37706o(iIntValue, c1886d7.m10187G()));
                                                                                                if (!zM37612k) {
                                                                                                    this.f35146e.add(num2);
                                                                                                    break;
                                                                                                }
                                                                                                m37705n(num2).m38149a(c9220b);
                                                                                                j10 = j11;
                                                                                                map7 = map8;
                                                                                                it8 = it10;
                                                                                            }
                                                                                            if (!zM37612k) {
                                                                                                this.f35146e.add(num2);
                                                                                            }
                                                                                            j10 = j11;
                                                                                            map7 = map8;
                                                                                            it8 = it10;
                                                                                        }
                                                                                    }
                                                                                    it7 = it7;
                                                                                    c9490qf = c9490qf;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (!z10) {
                                                                        return new ArrayList();
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        c12396a4 = new C12396a();
                                                                        it4 = list2.iterator();
                                                                        while (it4.hasNext()) {
                                                                            C2221v7 c2221v7 = (C2221v7) it4.next();
                                                                            strM11276H = c2221v7.m11276H();
                                                                            map5 = (Map) c12396a4.get(strM11276H);
                                                                            if (map5 == null) {
                                                                                c9571wM38319F1 = this.f36236b.m38319F0();
                                                                                str8 = this.f35145d;
                                                                                c9571wM38319F1.m37847j();
                                                                                c9571wM38319F1.mo37719h();
                                                                                C9177s.m37501f(str8);
                                                                                C9177s.m37501f(strM11276H);
                                                                                c12396a5 = new C12396a();
                                                                                try {
                                                                                    cursorQuery2 = c9571wM38319F1.m38463u0().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM11276H}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery2.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        C2037l4 c2037l5 = (C2037l4) ((C2018k4) C9219af.m37578W(C2037l4.m10870N(), cursorQuery2.getBlob(1))).m10620v();
                                                                                                        numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                        list5 = (List) c12396a5.get(numValueOf4);
                                                                                                        if (list5 == null) {
                                                                                                            it5 = it4;
                                                                                                            try {
                                                                                                                arrayList3 = new ArrayList();
                                                                                                                c12396a5.put(numValueOf4, arrayList3);
                                                                                                            } catch (SQLiteException e22) {
                                                                                                                e = e22;
                                                                                                                str9 = str8;
                                                                                                                c9571wM38319F1.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str9), e);
                                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                                if (cursorQuery2 != null) {
                                                                                                                    cursorQuery2.close();
                                                                                                                }
                                                                                                                c12396a4.put(strM11276H, map5);
                                                                                                                for (Integer num4 : map5.keySet()) {
                                                                                                                    int iIntValue2 = num4.intValue();
                                                                                                                    if (this.f35146e.contains(num4)) {
                                                                                                                        this.f35744a.mo38001a().m37629w().m38562b(str6, num4);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    it6 = ((List) map5.get(num4)).iterator();
                                                                                                                    zM37687k = true;
                                                                                                                    while (true) {
                                                                                                                        if (it6.hasNext()) {
                                                                                                                            c2037l4 = (C2037l4) it6.next();
                                                                                                                            c9397l7 = this.f35744a;
                                                                                                                            map6 = map5;
                                                                                                                            if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
                                                                                                                                C9625z5 c9625z5M37629w = c9397l7.mo38001a().m37629w();
                                                                                                                                if (c2037l4.m10872F()) {
                                                                                                                                    numValueOf3 = Integer.valueOf(c2037l4.m10873G());
                                                                                                                                } else {
                                                                                                                                    numValueOf3 = null;
                                                                                                                                }
                                                                                                                                c9625z5M37629w.m38564d("Evaluating filter. audience, filter, property", num4, numValueOf3, c9397l7.m37989D().m38208c(c2037l4.m10874H()));
                                                                                                                                c9397l7.mo38001a().m37629w().m38562b("Filter definition", this.f36236b.m38327K0().m37597M(c2037l4));
                                                                                                                            }
                                                                                                                            if (c2037l4.m10872F()) {
                                                                                                                            }
                                                                                                                            C9625z5 c9625z5M37624r = c9397l7.mo38001a().m37624r();
                                                                                                                            Object objM37616x = C9227b6.m37616x(this.f35145d);
                                                                                                                            if (c2037l4.m10872F()) {
                                                                                                                                numValueOf2 = Integer.valueOf(c2037l4.m10873G());
                                                                                                                            } else {
                                                                                                                                numValueOf2 = null;
                                                                                                                            }
                                                                                                                            c9625z5M37624r.m38563c("Invalid property filter ID. appId, id", objM37616x, String.valueOf(numValueOf2));
                                                                                                                            this.f35146e.add(num4);
                                                                                                                            map5 = map6;
                                                                                                                            c12396a4 = c12396a4;
                                                                                                                            str6 = str6;
                                                                                                                        } else {
                                                                                                                            map6 = map5;
                                                                                                                            str6 = str6;
                                                                                                                            c12396a4 = c12396a4;
                                                                                                                        }
                                                                                                                        if (!zM37687k) {
                                                                                                                            this.f35146e.add(num4);
                                                                                                                        }
                                                                                                                        map5 = map6;
                                                                                                                        c12396a4 = c12396a4;
                                                                                                                        str6 = str6;
                                                                                                                        m37705n(num4).m38149a(c9254d);
                                                                                                                        map5 = map6;
                                                                                                                        c12396a4 = c12396a4;
                                                                                                                        str6 = str6;
                                                                                                                    }
                                                                                                                }
                                                                                                                it4 = it5;
                                                                                                            }
                                                                                                        } else {
                                                                                                            it5 = it4;
                                                                                                            arrayList3 = list5;
                                                                                                        }
                                                                                                        arrayList3.add(c2037l5);
                                                                                                        str9 = str8;
                                                                                                    } catch (IOException e23) {
                                                                                                        it5 = it4;
                                                                                                        str9 = str8;
                                                                                                        c9571wM38319F1.f35744a.mo38001a().m37621o().m38563c("Failed to merge filter", C9227b6.m37616x(str9), e23);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it4 = it5;
                                                                                                        str8 = str9;
                                                                                                    } catch (SQLiteException e24) {
                                                                                                        e = e24;
                                                                                                        c9571wM38319F1.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str9), e);
                                                                                                        map5 = Collections.EMPTY_MAP;
                                                                                                        if (cursorQuery2 != null) {
                                                                                                            cursorQuery2.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                cursorQuery2.close();
                                                                                                map5 = c12396a5;
                                                                                            } else {
                                                                                                it5 = it4;
                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                        } catch (SQLiteException e25) {
                                                                                            e = e25;
                                                                                            it5 = it4;
                                                                                        }
                                                                                    } catch (Throwable th6) {
                                                                                        th = th6;
                                                                                        cursor2 = cursorQuery2;
                                                                                        if (cursor2 != null) {
                                                                                            cursor2.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e26) {
                                                                                    e = e26;
                                                                                    it5 = it4;
                                                                                    str9 = str8;
                                                                                    cursorQuery2 = null;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    cursor2 = null;
                                                                                }
                                                                                c12396a4.put(strM11276H, map5);
                                                                            } else {
                                                                                it5 = it4;
                                                                            }
                                                                            while (r4.hasNext()) {
                                                                                int iIntValue3 = num4.intValue();
                                                                                if (this.f35146e.contains(num4)) {
                                                                                    this.f35744a.mo38001a().m37629w().m38562b(str6, num4);
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it6 = ((List) map5.get(num4)).iterator();
                                                                                zM37687k = true;
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        c2037l4 = (C2037l4) it6.next();
                                                                                        c9397l7 = this.f35744a;
                                                                                        map6 = map5;
                                                                                        if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
                                                                                            C9625z5 c9625z5M37629w2 = c9397l7.mo38001a().m37629w();
                                                                                            if (c2037l4.m10872F()) {
                                                                                                numValueOf3 = Integer.valueOf(c2037l4.m10873G());
                                                                                            } else {
                                                                                                numValueOf3 = null;
                                                                                            }
                                                                                            c9625z5M37629w2.m38564d("Evaluating filter. audience, filter, property", num4, numValueOf3, c9397l7.m37989D().m38208c(c2037l4.m10874H()));
                                                                                            c9397l7.mo38001a().m37629w().m38562b("Filter definition", this.f36236b.m38327K0().m37597M(c2037l4));
                                                                                        }
                                                                                        if (c2037l4.m10872F()) {
                                                                                        }
                                                                                        C9625z5 c9625z5M37624r2 = c9397l7.mo38001a().m37624r();
                                                                                        Object objM37616x2 = C9227b6.m37616x(this.f35145d);
                                                                                        if (c2037l4.m10872F()) {
                                                                                            numValueOf2 = Integer.valueOf(c2037l4.m10873G());
                                                                                        } else {
                                                                                            numValueOf2 = null;
                                                                                        }
                                                                                        c9625z5M37624r2.m38563c("Invalid property filter ID. appId, id", objM37616x2, String.valueOf(numValueOf2));
                                                                                        this.f35146e.add(num4);
                                                                                        map5 = map6;
                                                                                        c12396a4 = c12396a4;
                                                                                        str6 = str6;
                                                                                    } else {
                                                                                        map6 = map5;
                                                                                        str6 = str6;
                                                                                        c12396a4 = c12396a4;
                                                                                    }
                                                                                    if (!zM37687k) {
                                                                                        this.f35146e.add(num4);
                                                                                    }
                                                                                    map5 = map6;
                                                                                    c12396a4 = c12396a4;
                                                                                    str6 = str6;
                                                                                    m37705n(num4).m38149a(c9254d);
                                                                                    map5 = map6;
                                                                                    c12396a4 = c12396a4;
                                                                                    str6 = str6;
                                                                                }
                                                                            }
                                                                            it4 = it5;
                                                                        }
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.f35147f.keySet();
                                                                    setKeySet.removeAll(this.f35146e);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue4 = num5.intValue();
                                                                        C9473pf c9473pf = (C9473pf) this.f35147f.get(num5);
                                                                        C9177s.m37507l(c9473pf);
                                                                        C1945g6 c1945g6M38150b = c9473pf.m38150b(iIntValue4);
                                                                        arrayList2.add(c1945g6M38150b);
                                                                        c9571wM38319F0 = this.f36236b.m38319F0();
                                                                        str7 = this.f35145d;
                                                                        C2002j7 c2002j7M10588H = c1945g6M38150b.m10588H();
                                                                        c9571wM38319F0.m37847j();
                                                                        c9571wM38319F0.mo37719h();
                                                                        C9177s.m37501f(str7);
                                                                        C9177s.m37507l(c2002j7M10588H);
                                                                        byte[] bArrM11295d = c2002j7M10588H.m11295d();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str7);
                                                                        contentValues.put(str5, num5);
                                                                        contentValues.put("current_results", bArrM11295d);
                                                                        try {
                                                                            try {
                                                                                if (c9571wM38319F0.m38463u0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Failed to insert filter results (got -1). appId", C9227b6.m37616x(str7));
                                                                                }
                                                                            } catch (SQLiteException e27) {
                                                                                e = e27;
                                                                                c9571wM38319F0.f35744a.mo38001a().m37621o().m38563c("Error storing filter results. appId", C9227b6.m37616x(str7), e);
                                                                            }
                                                                        } catch (SQLiteException e28) {
                                                                            e = e28;
                                                                        }
                                                                    }
                                                                    return arrayList2;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                r10 = sQLiteDatabaseM38463u0;
                                                                if (r10 != 0) {
                                                                    r10.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e29) {
                                                            e = e29;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            r10 = 0;
                                                            if (r10 != 0) {
                                                                r10.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        C9177s.m37501f(str17);
                                                        C9177s.m37507l(map2);
                                                        c12396a3 = new C12396a();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                c2002j9 = (C2002j7) map2.get(num);
                                                                list4 = (List) c12396a2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = c12396a2;
                                                                hashSet3 = hashSet;
                                                                it3 = it2;
                                                                c12396a3.put(num, c2002j9);
                                                                c12396a2 = map4;
                                                                hashSet = hashSet3;
                                                                it2 = it3;
                                                            }
                                                        }
                                                        hashSet2 = hashSet;
                                                        map3 = c12396a3;
                                                    } else {
                                                        hashSet2 = hashSet;
                                                        map3 = map2;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num3.intValue();
                                                        c2002j7 = (C2002j7) map3.get(num3);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        c12396a = new C12396a();
                                                        if (c2002j7 != null) {
                                                            while (r7.hasNext()) {
                                                                if (c2130q6.m11091F()) {
                                                                    Map map13 = map3;
                                                                    Integer numValueOf8 = Integer.valueOf(c2130q6.m11092G());
                                                                    if (c2130q6.m11093H()) {
                                                                        lValueOf = Long.valueOf(c2130q6.m11094I());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    c12396a.put(numValueOf8, lValueOf);
                                                                    map3 = map13;
                                                                }
                                                            }
                                                        }
                                                        Map map14 = map3;
                                                        C12396a c12396a11 = new C12396a();
                                                        if (c2002j7 != null) {
                                                            it = c2002j7.m10712L().iterator();
                                                            while (it.hasNext()) {
                                                                c2040l7 = (C2040l7) it.next();
                                                                if (!c2040l7.m10889F()) {
                                                                }
                                                            }
                                                        }
                                                        c2002j8 = c2002j7;
                                                        if (c2002j8 != null) {
                                                            i12 = 0;
                                                            while (i12 < c2002j8.m10707G() * 64) {
                                                                if (C9219af.m37576P(c2002j8.m10706F(), i12)) {
                                                                    z13 = zM38036H;
                                                                    this.f35744a.mo38001a().m37629w().m38563c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i12));
                                                                    bitSet2.set(i12);
                                                                    if (C9219af.m37576P(c2002j8.m10708H(), i12)) {
                                                                        bitSet.set(i12);
                                                                    }
                                                                    i12++;
                                                                    zM38036H = z13;
                                                                } else {
                                                                    z13 = zM38036H;
                                                                }
                                                                c12396a.remove(Integer.valueOf(i12));
                                                                i12++;
                                                                zM38036H = z13;
                                                            }
                                                        }
                                                        boolean z15 = zM38036H;
                                                        C2002j7 c2002j11 = (C2002j7) map2.get(num3);
                                                        if (!zM38036H2) {
                                                        }
                                                        this.f35147f.put(num3, new C9473pf(this, this.f35145d, c2002j11, bitSet, bitSet2, c12396a, c12396a11, null));
                                                        str2 = str2;
                                                        map = map;
                                                        str14 = str14;
                                                        map2 = map2;
                                                        zM38036H = z15;
                                                        map3 = map14;
                                                    }
                                                }
                                                str4 = str2;
                                                str5 = str14;
                                                str6 = "Skipping failed audience ID";
                                                if (!list.isEmpty()) {
                                                    c9490qf = new C9490qf(this, null);
                                                    c12396a6 = new C12396a();
                                                    it7 = list.iterator();
                                                    while (it7.hasNext()) {
                                                        c2166s6 = (C2166s6) it7.next();
                                                        c2166s6M38159a = c9490qf.m38159a(this.f35145d, c2166s6);
                                                        if (c2166s6M38159a != null) {
                                                            c9570ve = this.f36236b;
                                                            c9272e0M38444Z = c9570ve.m38319F0().m38444Z(this.f35145d, c2166s6, c2166s6M38159a.m11171I());
                                                            c9570ve.m38319F0().m38467w0(c9272e0M38444Z);
                                                            if (z10) {
                                                                j10 = c9272e0M38444Z.f35152c;
                                                                strM11171I = c2166s6M38159a.m11171I();
                                                                map7 = (Map) c12396a6.get(strM11171I);
                                                                if (map7 == null) {
                                                                    c9571wM38319F2 = c9570ve.m38319F0();
                                                                    str10 = this.f35145d;
                                                                    c9571wM38319F2.m37847j();
                                                                    c9571wM38319F2.mo37719h();
                                                                    C9177s.m37501f(str10);
                                                                    C9177s.m37501f(strM11171I);
                                                                    c12396a7 = new C12396a();
                                                                    str11 = str10;
                                                                    cursorQuery3 = c9571wM38319F2.m38463u0().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM11171I}, null, null, null);
                                                                    if (cursorQuery3.moveToFirst()) {
                                                                        c9272e0 = c9272e0M38444Z;
                                                                        while (true) {
                                                                            C1886d4 c1886d8 = (C1886d4) ((C1867c4) C9219af.m37578W(C1886d4.m10184S(), cursorQuery3.getBlob(1))).m10620v();
                                                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                            list6 = (List) c12396a7.get(numValueOf5);
                                                                            if (list6 == null) {
                                                                                cursor4 = cursorQuery3;
                                                                                arrayList4 = new ArrayList();
                                                                                c12396a7.put(numValueOf5, arrayList4);
                                                                            } else {
                                                                                cursor4 = cursorQuery3;
                                                                                arrayList4 = list6;
                                                                            }
                                                                            arrayList4.add(c1886d8);
                                                                            if (!cursor4.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            cursorQuery3 = cursor4;
                                                                        }
                                                                        cursor4.close();
                                                                        map7 = c12396a7;
                                                                    } else {
                                                                        c9272e0 = c9272e0M38444Z;
                                                                        map7 = Collections.EMPTY_MAP;
                                                                        cursorQuery3.close();
                                                                    }
                                                                    c12396a6.put(strM11171I, map7);
                                                                } else {
                                                                    c9272e0 = c9272e0M38444Z;
                                                                }
                                                                it8 = map7.keySet().iterator();
                                                                while (it8.hasNext()) {
                                                                    num2 = (Integer) it8.next();
                                                                    iIntValue = num2.intValue();
                                                                    if (this.f35146e.contains(num2)) {
                                                                        this.f35744a.mo38001a().m37629w().m38562b("Skipping failed audience ID", num2);
                                                                    } else {
                                                                        it9 = ((List) map7.get(num2)).iterator();
                                                                        zM37612k = true;
                                                                        while (true) {
                                                                            if (!it9.hasNext()) {
                                                                                map8 = map7;
                                                                                it10 = it8;
                                                                                j11 = j10;
                                                                                break;
                                                                            }
                                                                            C1886d4 c1886d9 = (C1886d4) it9.next();
                                                                            map8 = map7;
                                                                            it10 = it8;
                                                                            c9220b = new C9220b(this, this.f35145d, iIntValue, c1886d9);
                                                                            j11 = j10;
                                                                            zM37612k = c9220b.m37612k(this.f35148g, this.f35149h, c2166s6M38159a, j11, c9272e0, m37706o(iIntValue, c1886d9.m10187G()));
                                                                            if (!zM37612k) {
                                                                                this.f35146e.add(num2);
                                                                                break;
                                                                            }
                                                                            m37705n(num2).m38149a(c9220b);
                                                                            j10 = j11;
                                                                            map7 = map8;
                                                                            it8 = it10;
                                                                        }
                                                                        if (!zM37612k) {
                                                                            this.f35146e.add(num2);
                                                                        }
                                                                        j10 = j11;
                                                                        map7 = map8;
                                                                        it8 = it10;
                                                                    }
                                                                }
                                                                it7 = it7;
                                                                c9490qf = c9490qf;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!z10) {
                                                    return new ArrayList();
                                                }
                                                if (!list2.isEmpty()) {
                                                    c12396a4 = new C12396a();
                                                    it4 = list2.iterator();
                                                    while (it4.hasNext()) {
                                                        C2221v7 c2221v8 = (C2221v7) it4.next();
                                                        strM11276H = c2221v8.m11276H();
                                                        map5 = (Map) c12396a4.get(strM11276H);
                                                        if (map5 == null) {
                                                            c9571wM38319F1 = this.f36236b.m38319F0();
                                                            str8 = this.f35145d;
                                                            c9571wM38319F1.m37847j();
                                                            c9571wM38319F1.mo37719h();
                                                            C9177s.m37501f(str8);
                                                            C9177s.m37501f(strM11276H);
                                                            c12396a5 = new C12396a();
                                                            cursorQuery2 = c9571wM38319F1.m38463u0().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM11276H}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                while (true) {
                                                                    C2037l4 c2037l6 = (C2037l4) ((C2018k4) C9219af.m37578W(C2037l4.m10870N(), cursorQuery2.getBlob(1))).m10620v();
                                                                    numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) c12396a5.get(numValueOf4);
                                                                    if (list5 == null) {
                                                                        it5 = it4;
                                                                        arrayList3 = new ArrayList();
                                                                        c12396a5.put(numValueOf4, arrayList3);
                                                                    } else {
                                                                        it5 = it4;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(c2037l6);
                                                                    str9 = str8;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it4 = it5;
                                                                    str8 = str9;
                                                                }
                                                                cursorQuery2.close();
                                                                map5 = c12396a5;
                                                            } else {
                                                                it5 = it4;
                                                                map5 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            c12396a4.put(strM11276H, map5);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        while (r4.hasNext()) {
                                                            int iIntValue5 = num4.intValue();
                                                            if (this.f35146e.contains(num4)) {
                                                                this.f35744a.mo38001a().m37629w().m38562b(str6, num4);
                                                                break;
                                                                break;
                                                            }
                                                            it6 = ((List) map5.get(num4)).iterator();
                                                            zM37687k = true;
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    c2037l4 = (C2037l4) it6.next();
                                                                    c9397l7 = this.f35744a;
                                                                    map6 = map5;
                                                                    if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
                                                                        C9625z5 c9625z5M37629w3 = c9397l7.mo38001a().m37629w();
                                                                        if (c2037l4.m10872F()) {
                                                                            numValueOf3 = Integer.valueOf(c2037l4.m10873G());
                                                                        } else {
                                                                            numValueOf3 = null;
                                                                        }
                                                                        c9625z5M37629w3.m38564d("Evaluating filter. audience, filter, property", num4, numValueOf3, c9397l7.m37989D().m38208c(c2037l4.m10874H()));
                                                                        c9397l7.mo38001a().m37629w().m38562b("Filter definition", this.f36236b.m38327K0().m37597M(c2037l4));
                                                                    }
                                                                    if (c2037l4.m10872F()) {
                                                                    }
                                                                    C9625z5 c9625z5M37624r3 = c9397l7.mo38001a().m37624r();
                                                                    Object objM37616x3 = C9227b6.m37616x(this.f35145d);
                                                                    if (c2037l4.m10872F()) {
                                                                        numValueOf2 = Integer.valueOf(c2037l4.m10873G());
                                                                    } else {
                                                                        numValueOf2 = null;
                                                                    }
                                                                    c9625z5M37624r3.m38563c("Invalid property filter ID. appId, id", objM37616x3, String.valueOf(numValueOf2));
                                                                    this.f35146e.add(num4);
                                                                    map5 = map6;
                                                                    c12396a4 = c12396a4;
                                                                    str6 = str6;
                                                                } else {
                                                                    map6 = map5;
                                                                    str6 = str6;
                                                                    c12396a4 = c12396a4;
                                                                }
                                                                if (!zM37687k) {
                                                                    this.f35146e.add(num4);
                                                                }
                                                                map5 = map6;
                                                                c12396a4 = c12396a4;
                                                                str6 = str6;
                                                                m37705n(num4).m38149a(c9254d);
                                                                map5 = map6;
                                                                c12396a4 = c12396a4;
                                                                str6 = str6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                Set<Integer> setKeySet2 = this.f35147f.keySet();
                                                setKeySet2.removeAll(this.f35146e);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num5.intValue();
                                                    C9473pf c9473pf2 = (C9473pf) this.f35147f.get(num5);
                                                    C9177s.m37507l(c9473pf2);
                                                    C1945g6 c1945g6M38150b2 = c9473pf2.m38150b(iIntValue6);
                                                    arrayList2.add(c1945g6M38150b2);
                                                    c9571wM38319F0 = this.f36236b.m38319F0();
                                                    str7 = this.f35145d;
                                                    C2002j7 c2002j7M10588H2 = c1945g6M38150b2.m10588H();
                                                    c9571wM38319F0.m37847j();
                                                    c9571wM38319F0.mo37719h();
                                                    C9177s.m37501f(str7);
                                                    C9177s.m37507l(c2002j7M10588H2);
                                                    byte[] bArrM11295d2 = c2002j7M10588H2.m11295d();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str7);
                                                    contentValues.put(str5, num5);
                                                    contentValues.put("current_results", bArrM11295d2);
                                                    if (c9571wM38319F0.m38463u0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Failed to insert filter results (got -1). appId", C9227b6.m37616x(str7));
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z11 = z12;
                                            str13 = str2;
                                            str14 = str14;
                                        } catch (SQLiteException e30) {
                                            e = e30;
                                            c9571wM38319F5.f35744a.mo38001a().m37621o().m38563c("Database error querying filter results. appId", C9227b6.m37616x(str16), e);
                                            Map map15 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = map15;
                                        }
                                    }
                                    cursorQuery.close();
                                    map2 = c12396a8;
                                } else {
                                    Map map16 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map2 = map16;
                                    z12 = z11;
                                    str2 = "data";
                                    str14 = "audience_id";
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e31) {
                            e = e31;
                            z12 = z11;
                            str2 = "data";
                        }
                        if (!map2.isEmpty()) {
                            hashSet = new HashSet(map2.keySet());
                            if (z12) {
                                String str18 = this.f35145d;
                                C9571w c9571wM38319F7 = this.f36236b.m38319F0();
                                str3 = this.f35145d;
                                c9571wM38319F7.m37847j();
                                c9571wM38319F7.mo37719h();
                                C9177s.m37501f(str3);
                                c12396a2 = new C12396a();
                                sQLiteDatabaseM38463u0 = c9571wM38319F7.m38463u0();
                                cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) c12396a2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            c12396a2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    c12396a2 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                C9177s.m37501f(str18);
                                C9177s.m37507l(map2);
                                c12396a3 = new C12396a();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        c2002j9 = (C2002j7) map2.get(num);
                                        list4 = (List) c12396a2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = c12396a2;
                                        hashSet3 = hashSet;
                                        it3 = it2;
                                        c12396a3.put(num, c2002j9);
                                        c12396a2 = map4;
                                        hashSet = hashSet3;
                                        it2 = it3;
                                    }
                                }
                                hashSet2 = hashSet;
                                map3 = c12396a3;
                            } else {
                                hashSet2 = hashSet;
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num3.intValue();
                                c2002j7 = (C2002j7) map3.get(num3);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                c12396a = new C12396a();
                                if (c2002j7 != null) {
                                    while (r7.hasNext()) {
                                        if (c2130q6.m11091F()) {
                                            Map map17 = map3;
                                            Integer numValueOf9 = Integer.valueOf(c2130q6.m11092G());
                                            if (c2130q6.m11093H()) {
                                                lValueOf = Long.valueOf(c2130q6.m11094I());
                                            } else {
                                                lValueOf = null;
                                            }
                                            c12396a.put(numValueOf9, lValueOf);
                                            map3 = map17;
                                        }
                                    }
                                }
                                Map map18 = map3;
                                C12396a c12396a12 = new C12396a();
                                if (c2002j7 != null) {
                                    it = c2002j7.m10712L().iterator();
                                    while (it.hasNext()) {
                                        c2040l7 = (C2040l7) it.next();
                                        if (!c2040l7.m10889F()) {
                                        }
                                    }
                                }
                                c2002j8 = c2002j7;
                                if (c2002j8 != null) {
                                    i12 = 0;
                                    while (i12 < c2002j8.m10707G() * 64) {
                                        if (C9219af.m37576P(c2002j8.m10706F(), i12)) {
                                            z13 = zM38036H;
                                            this.f35744a.mo38001a().m37629w().m38563c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i12));
                                            bitSet2.set(i12);
                                            if (C9219af.m37576P(c2002j8.m10708H(), i12)) {
                                                bitSet.set(i12);
                                            }
                                            i12++;
                                            zM38036H = z13;
                                        } else {
                                            z13 = zM38036H;
                                        }
                                        c12396a.remove(Integer.valueOf(i12));
                                        i12++;
                                        zM38036H = z13;
                                    }
                                }
                                boolean z16 = zM38036H;
                                C2002j7 c2002j12 = (C2002j7) map2.get(num3);
                                if (!zM38036H2) {
                                }
                                this.f35147f.put(num3, new C9473pf(this, this.f35145d, c2002j12, bitSet, bitSet2, c12396a, c12396a12, null));
                                str2 = str2;
                                map = map;
                                str14 = str14;
                                map2 = map2;
                                zM38036H = z16;
                                map3 = map18;
                            }
                        }
                        str4 = str2;
                        str5 = str14;
                        str6 = "Skipping failed audience ID";
                        if (!list.isEmpty()) {
                            c9490qf = new C9490qf(this, null);
                            c12396a6 = new C12396a();
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                c2166s6 = (C2166s6) it7.next();
                                c2166s6M38159a = c9490qf.m38159a(this.f35145d, c2166s6);
                                if (c2166s6M38159a != null) {
                                    c9570ve = this.f36236b;
                                    c9272e0M38444Z = c9570ve.m38319F0().m38444Z(this.f35145d, c2166s6, c2166s6M38159a.m11171I());
                                    c9570ve.m38319F0().m38467w0(c9272e0M38444Z);
                                    if (z10) {
                                        j10 = c9272e0M38444Z.f35152c;
                                        strM11171I = c2166s6M38159a.m11171I();
                                        map7 = (Map) c12396a6.get(strM11171I);
                                        if (map7 == null) {
                                            c9571wM38319F2 = c9570ve.m38319F0();
                                            str10 = this.f35145d;
                                            c9571wM38319F2.m37847j();
                                            c9571wM38319F2.mo37719h();
                                            C9177s.m37501f(str10);
                                            C9177s.m37501f(strM11171I);
                                            c12396a7 = new C12396a();
                                            str11 = str10;
                                            cursorQuery3 = c9571wM38319F2.m38463u0().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM11171I}, null, null, null);
                                            if (cursorQuery3.moveToFirst()) {
                                                c9272e0 = c9272e0M38444Z;
                                                while (true) {
                                                    C1886d4 c1886d10 = (C1886d4) ((C1867c4) C9219af.m37578W(C1886d4.m10184S(), cursorQuery3.getBlob(1))).m10620v();
                                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                    list6 = (List) c12396a7.get(numValueOf5);
                                                    if (list6 == null) {
                                                        cursor4 = cursorQuery3;
                                                        arrayList4 = new ArrayList();
                                                        c12396a7.put(numValueOf5, arrayList4);
                                                    } else {
                                                        cursor4 = cursorQuery3;
                                                        arrayList4 = list6;
                                                    }
                                                    arrayList4.add(c1886d10);
                                                    if (!cursor4.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    cursorQuery3 = cursor4;
                                                }
                                                cursor4.close();
                                                map7 = c12396a7;
                                            } else {
                                                c9272e0 = c9272e0M38444Z;
                                                map7 = Collections.EMPTY_MAP;
                                                cursorQuery3.close();
                                            }
                                            c12396a6.put(strM11171I, map7);
                                        } else {
                                            c9272e0 = c9272e0M38444Z;
                                        }
                                        it8 = map7.keySet().iterator();
                                        while (it8.hasNext()) {
                                            num2 = (Integer) it8.next();
                                            iIntValue = num2.intValue();
                                            if (this.f35146e.contains(num2)) {
                                                this.f35744a.mo38001a().m37629w().m38562b("Skipping failed audience ID", num2);
                                            } else {
                                                it9 = ((List) map7.get(num2)).iterator();
                                                zM37612k = true;
                                                while (true) {
                                                    if (!it9.hasNext()) {
                                                        map8 = map7;
                                                        it10 = it8;
                                                        j11 = j10;
                                                        break;
                                                    }
                                                    C1886d4 c1886d11 = (C1886d4) it9.next();
                                                    map8 = map7;
                                                    it10 = it8;
                                                    c9220b = new C9220b(this, this.f35145d, iIntValue, c1886d11);
                                                    j11 = j10;
                                                    zM37612k = c9220b.m37612k(this.f35148g, this.f35149h, c2166s6M38159a, j11, c9272e0, m37706o(iIntValue, c1886d11.m10187G()));
                                                    if (!zM37612k) {
                                                        this.f35146e.add(num2);
                                                        break;
                                                    }
                                                    m37705n(num2).m38149a(c9220b);
                                                    j10 = j11;
                                                    map7 = map8;
                                                    it8 = it10;
                                                }
                                                if (!zM37612k) {
                                                    this.f35146e.add(num2);
                                                }
                                                j10 = j11;
                                                map7 = map8;
                                                it8 = it10;
                                            }
                                        }
                                        it7 = it7;
                                        c9490qf = c9490qf;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        if (!z10) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            c12396a4 = new C12396a();
                            it4 = list2.iterator();
                            while (it4.hasNext()) {
                                C2221v7 c2221v9 = (C2221v7) it4.next();
                                strM11276H = c2221v9.m11276H();
                                map5 = (Map) c12396a4.get(strM11276H);
                                if (map5 == null) {
                                    c9571wM38319F1 = this.f36236b.m38319F0();
                                    str8 = this.f35145d;
                                    c9571wM38319F1.m37847j();
                                    c9571wM38319F1.mo37719h();
                                    C9177s.m37501f(str8);
                                    C9177s.m37501f(strM11276H);
                                    c12396a5 = new C12396a();
                                    cursorQuery2 = c9571wM38319F1.m38463u0().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM11276H}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        while (true) {
                                            C2037l4 c2037l7 = (C2037l4) ((C2018k4) C9219af.m37578W(C2037l4.m10870N(), cursorQuery2.getBlob(1))).m10620v();
                                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) c12396a5.get(numValueOf4);
                                            if (list5 == null) {
                                                it5 = it4;
                                                arrayList3 = new ArrayList();
                                                c12396a5.put(numValueOf4, arrayList3);
                                            } else {
                                                it5 = it4;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(c2037l7);
                                            str9 = str8;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it4 = it5;
                                            str8 = str9;
                                        }
                                        cursorQuery2.close();
                                        map5 = c12396a5;
                                    } else {
                                        it5 = it4;
                                        map5 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    c12396a4.put(strM11276H, map5);
                                } else {
                                    it5 = it4;
                                }
                                while (r4.hasNext()) {
                                    int iIntValue7 = num4.intValue();
                                    if (this.f35146e.contains(num4)) {
                                        this.f35744a.mo38001a().m37629w().m38562b(str6, num4);
                                        break;
                                        break;
                                    }
                                    it6 = ((List) map5.get(num4)).iterator();
                                    zM37687k = true;
                                    while (true) {
                                        if (it6.hasNext()) {
                                            c2037l4 = (C2037l4) it6.next();
                                            c9397l7 = this.f35744a;
                                            map6 = map5;
                                            if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
                                                C9625z5 c9625z5M37629w4 = c9397l7.mo38001a().m37629w();
                                                if (c2037l4.m10872F()) {
                                                    numValueOf3 = Integer.valueOf(c2037l4.m10873G());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                c9625z5M37629w4.m38564d("Evaluating filter. audience, filter, property", num4, numValueOf3, c9397l7.m37989D().m38208c(c2037l4.m10874H()));
                                                c9397l7.mo38001a().m37629w().m38562b("Filter definition", this.f36236b.m38327K0().m37597M(c2037l4));
                                            }
                                            if (c2037l4.m10872F()) {
                                            }
                                            C9625z5 c9625z5M37624r4 = c9397l7.mo38001a().m37624r();
                                            Object objM37616x4 = C9227b6.m37616x(this.f35145d);
                                            if (c2037l4.m10872F()) {
                                                numValueOf2 = Integer.valueOf(c2037l4.m10873G());
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            c9625z5M37624r4.m38563c("Invalid property filter ID. appId, id", objM37616x4, String.valueOf(numValueOf2));
                                            this.f35146e.add(num4);
                                            map5 = map6;
                                            c12396a4 = c12396a4;
                                            str6 = str6;
                                        } else {
                                            map6 = map5;
                                            str6 = str6;
                                            c12396a4 = c12396a4;
                                        }
                                        if (!zM37687k) {
                                            this.f35146e.add(num4);
                                        }
                                        map5 = map6;
                                        c12396a4 = c12396a4;
                                        str6 = str6;
                                        m37705n(num4).m38149a(c9254d);
                                        map5 = map6;
                                        c12396a4 = c12396a4;
                                        str6 = str6;
                                    }
                                }
                                it4 = it5;
                            }
                        }
                        arrayList2 = new ArrayList();
                        Set<Integer> setKeySet3 = this.f35147f.keySet();
                        setKeySet3.removeAll(this.f35146e);
                        while (r3.hasNext()) {
                            int iIntValue8 = num5.intValue();
                            C9473pf c9473pf3 = (C9473pf) this.f35147f.get(num5);
                            C9177s.m37507l(c9473pf3);
                            C1945g6 c1945g6M38150b3 = c9473pf3.m38150b(iIntValue8);
                            arrayList2.add(c1945g6M38150b3);
                            c9571wM38319F0 = this.f36236b.m38319F0();
                            str7 = this.f35145d;
                            C2002j7 c2002j7M10588H3 = c1945g6M38150b3.m10588H();
                            c9571wM38319F0.m37847j();
                            c9571wM38319F0.mo37719h();
                            C9177s.m37501f(str7);
                            C9177s.m37507l(c2002j7M10588H3);
                            byte[] bArrM11295d3 = c2002j7M10588H3.m11295d();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str7);
                            contentValues.put(str5, num5);
                            contentValues.put("current_results", bArrM11295d3);
                            if (c9571wM38319F0.m38463u0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Failed to insert filter results (got -1). appId", C9227b6.m37616x(str7));
                            }
                        }
                        return arrayList2;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    if (cursorQuery4 != null) {
                        cursorQuery4.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e32) {
                e = e32;
                cursorQuery4 = null;
            } catch (Throwable th12) {
                th = th12;
                cursorQuery4 = null;
                if (cursorQuery4 != null) {
                    cursorQuery4.close();
                }
                throw th;
            }
        } else {
            map = map9;
        }
        C9571w c9571wM38319F8 = this.f36236b.m38319F0();
        String str19 = this.f35145d;
        c9571wM38319F8.m37847j();
        c9571wM38319F8.mo37719h();
        C9177s.m37501f(str19);
        try {
            cursorQuery = c9571wM38319F8.m38463u0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str19}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map19 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map2 = map19;
                z12 = z11;
                str2 = "data";
                str14 = "audience_id";
            } else {
                c12396a8 = new C12396a();
                while (true) {
                    i13 = cursorQuery.getInt(0);
                    c12396a8.put(Integer.valueOf(i13), (C2002j7) ((C1984i7) C9219af.m37578W(C2002j7.m10703N(), cursorQuery.getBlob(1))).m10620v());
                    z12 = z11;
                    str2 = str13;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z11 = z12;
                    str13 = str2;
                    str14 = str14;
                }
                cursorQuery.close();
                map2 = c12396a8;
            }
        } catch (SQLiteException e33) {
            e = e33;
            z12 = z11;
            str2 = "data";
            str14 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th13) {
            th = th13;
            cursor = null;
        }
        if (!map2.isEmpty()) {
            hashSet = new HashSet(map2.keySet());
            if (z12) {
                String str110 = this.f35145d;
                C9571w c9571wM38319F9 = this.f36236b.m38319F0();
                str3 = this.f35145d;
                c9571wM38319F9.m37847j();
                c9571wM38319F9.mo37719h();
                C9177s.m37501f(str3);
                c12396a2 = new C12396a();
                sQLiteDatabaseM38463u0 = c9571wM38319F9.m38463u0();
                cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) c12396a2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c12396a2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    c12396a2 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                C9177s.m37501f(str110);
                C9177s.m37507l(map2);
                c12396a3 = new C12396a();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        c2002j9 = (C2002j7) map2.get(num);
                        list4 = (List) c12396a2.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = c12396a2;
                            hashSet3 = hashSet;
                            it3 = it2;
                            c12396a3.put(num, c2002j9);
                            c12396a2 = map4;
                            hashSet = hashSet3;
                            it2 = it3;
                        } else {
                            C9570ve c9570ve2 = this.f36236b;
                            map4 = c12396a2;
                            hashSet3 = hashSet;
                            List listM37599R = c9570ve2.m38327K0().m37599R(c2002j9.m10708H(), list4);
                            if (listM37599R.isEmpty()) {
                                c12396a2 = map4;
                                hashSet = hashSet3;
                            } else {
                                C1984i7 c1984i7 = (C1984i7) c2002j9.m10788q();
                                c1984i7.m10666D();
                                c1984i7.m10665C(listM37599R);
                                List listM37599R2 = c9570ve2.m38327K0().m37599R(c2002j9.m10706F(), list4);
                                c1984i7.m10664B();
                                c1984i7.m10671z(listM37599R2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it12 = c2002j9.m10710J().iterator();
                                while (it12.hasNext()) {
                                    Iterator it13 = it2;
                                    C2130q6 c2130q7 = (C2130q6) it12.next();
                                    Iterator it14 = it12;
                                    if (!list4.contains(Integer.valueOf(c2130q7.m11092G()))) {
                                        arrayList6.add(c2130q7);
                                    }
                                    it2 = it13;
                                    it12 = it14;
                                }
                                it3 = it2;
                                c1984i7.m10668G();
                                c1984i7.m10667F(arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (C2040l7 c2040l8 : c2002j9.m10712L()) {
                                    if (!list4.contains(Integer.valueOf(c2040l8.m10890G()))) {
                                        arrayList7.add(c2040l8);
                                    }
                                }
                                c1984i7.m10670J();
                                c1984i7.m10669H(arrayList7);
                                c12396a3.put(num, (C2002j7) c1984i7.m10620v());
                                c12396a2 = map4;
                                hashSet = hashSet3;
                                it2 = it3;
                            }
                        }
                    }
                }
                hashSet2 = hashSet;
                map3 = c12396a3;
            } else {
                hashSet2 = hashSet;
                map3 = map2;
            }
            while (r16.hasNext()) {
                num3.intValue();
                c2002j7 = (C2002j7) map3.get(num3);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                c12396a = new C12396a();
                if (c2002j7 != null && c2002j7.m10711K() != 0) {
                    while (r7.hasNext()) {
                        if (c2130q6.m11091F()) {
                            Map map110 = map3;
                            Integer numValueOf10 = Integer.valueOf(c2130q6.m11092G());
                            if (c2130q6.m11093H()) {
                                lValueOf = Long.valueOf(c2130q6.m11094I());
                            } else {
                                lValueOf = null;
                            }
                            c12396a.put(numValueOf10, lValueOf);
                            map3 = map110;
                        }
                    }
                }
                Map map111 = map3;
                C12396a c12396a13 = new C12396a();
                if (c2002j7 != null && c2002j7.m10713M() != 0) {
                    it = c2002j7.m10712L().iterator();
                    while (it.hasNext()) {
                        c2040l7 = (C2040l7) it.next();
                        if (!c2040l7.m10889F() && c2040l7.m10892I() > 0) {
                            c12396a13.put(Integer.valueOf(c2040l7.m10890G()), Long.valueOf(c2040l7.m10893J(c2040l7.m10892I() - 1)));
                            it = it;
                            c2002j7 = c2002j7;
                        }
                    }
                }
                c2002j8 = c2002j7;
                if (c2002j8 != null) {
                    i12 = 0;
                    while (i12 < c2002j8.m10707G() * 64) {
                        if (C9219af.m37576P(c2002j8.m10706F(), i12)) {
                            z13 = zM38036H;
                            this.f35744a.mo38001a().m37629w().m38563c("Filter already evaluated. audience ID, filter ID", num3, Integer.valueOf(i12));
                            bitSet2.set(i12);
                            if (C9219af.m37576P(c2002j8.m10708H(), i12)) {
                                bitSet.set(i12);
                            }
                            i12++;
                            zM38036H = z13;
                        } else {
                            z13 = zM38036H;
                        }
                        c12396a.remove(Integer.valueOf(i12));
                        i12++;
                        zM38036H = z13;
                    }
                }
                boolean z17 = zM38036H;
                C2002j7 c2002j13 = (C2002j7) map2.get(num3);
                if (!zM38036H2 && z17 && (list3 = (List) map.get(num3)) != null && this.f35149h != null && this.f35148g != null) {
                    Iterator it15 = list3.iterator();
                    while (it15.hasNext()) {
                        C1886d4 c1886d12 = (C1886d4) it15.next();
                        int iM10187G = c1886d12.m10187G();
                        Iterator it16 = it15;
                        long jLongValue = this.f35149h.longValue() / 1000;
                        if (c1886d12.m10195O()) {
                            jLongValue = this.f35148g.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iM10187G);
                        if (c12396a.containsKey(numValueOf11)) {
                            c12396a.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (c12396a13.containsKey(numValueOf11)) {
                            c12396a13.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        it15 = it16;
                    }
                }
                this.f35147f.put(num3, new C9473pf(this, this.f35145d, c2002j13, bitSet, bitSet2, c12396a, c12396a13, null));
                str2 = str2;
                map = map;
                str14 = str14;
                map2 = map2;
                zM38036H = z17;
                map3 = map111;
            }
        }
        str4 = str2;
        str5 = str14;
        str6 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            c9490qf = new C9490qf(this, null);
            c12396a6 = new C12396a();
            it7 = list.iterator();
            while (it7.hasNext()) {
                c2166s6 = (C2166s6) it7.next();
                c2166s6M38159a = c9490qf.m38159a(this.f35145d, c2166s6);
                if (c2166s6M38159a != null) {
                    c9570ve = this.f36236b;
                    c9272e0M38444Z = c9570ve.m38319F0().m38444Z(this.f35145d, c2166s6, c2166s6M38159a.m11171I());
                    c9570ve.m38319F0().m38467w0(c9272e0M38444Z);
                    if (z10) {
                        j10 = c9272e0M38444Z.f35152c;
                        strM11171I = c2166s6M38159a.m11171I();
                        map7 = (Map) c12396a6.get(strM11171I);
                        if (map7 == null) {
                            c9571wM38319F2 = c9570ve.m38319F0();
                            str10 = this.f35145d;
                            c9571wM38319F2.m37847j();
                            c9571wM38319F2.mo37719h();
                            C9177s.m37501f(str10);
                            C9177s.m37501f(strM11171I);
                            c12396a7 = new C12396a();
                            str11 = str10;
                            cursorQuery3 = c9571wM38319F2.m38463u0().query("event_filters", new String[]{str5, str4}, "app_id=? AND event_name=?", new String[]{str10, strM11171I}, null, null, null);
                            if (cursorQuery3.moveToFirst()) {
                                c9272e0 = c9272e0M38444Z;
                                while (true) {
                                    C1886d4 c1886d13 = (C1886d4) ((C1867c4) C9219af.m37578W(C1886d4.m10184S(), cursorQuery3.getBlob(1))).m10620v();
                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                    list6 = (List) c12396a7.get(numValueOf5);
                                    if (list6 == null) {
                                        cursor4 = cursorQuery3;
                                        arrayList4 = new ArrayList();
                                        c12396a7.put(numValueOf5, arrayList4);
                                    } else {
                                        cursor4 = cursorQuery3;
                                        arrayList4 = list6;
                                    }
                                    arrayList4.add(c1886d13);
                                    if (!cursor4.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    cursorQuery3 = cursor4;
                                }
                                cursor4.close();
                                map7 = c12396a7;
                            } else {
                                c9272e0 = c9272e0M38444Z;
                                map7 = Collections.EMPTY_MAP;
                                cursorQuery3.close();
                            }
                            c12396a6.put(strM11171I, map7);
                        } else {
                            c9272e0 = c9272e0M38444Z;
                        }
                        it8 = map7.keySet().iterator();
                        while (it8.hasNext()) {
                            num2 = (Integer) it8.next();
                            iIntValue = num2.intValue();
                            if (this.f35146e.contains(num2)) {
                                this.f35744a.mo38001a().m37629w().m38562b("Skipping failed audience ID", num2);
                            } else {
                                it9 = ((List) map7.get(num2)).iterator();
                                zM37612k = true;
                                while (true) {
                                    if (!it9.hasNext()) {
                                        map8 = map7;
                                        it10 = it8;
                                        j11 = j10;
                                        break;
                                    }
                                    C1886d4 c1886d14 = (C1886d4) it9.next();
                                    map8 = map7;
                                    it10 = it8;
                                    c9220b = new C9220b(this, this.f35145d, iIntValue, c1886d14);
                                    j11 = j10;
                                    zM37612k = c9220b.m37612k(this.f35148g, this.f35149h, c2166s6M38159a, j11, c9272e0, m37706o(iIntValue, c1886d14.m10187G()));
                                    if (!zM37612k) {
                                        this.f35146e.add(num2);
                                        break;
                                    }
                                    m37705n(num2).m38149a(c9220b);
                                    j10 = j11;
                                    map7 = map8;
                                    it8 = it10;
                                }
                                if (!zM37612k) {
                                    this.f35146e.add(num2);
                                }
                                j10 = j11;
                                map7 = map8;
                                it8 = it10;
                            }
                        }
                        it7 = it7;
                        c9490qf = c9490qf;
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!z10) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            c12396a4 = new C12396a();
            it4 = list2.iterator();
            while (it4.hasNext()) {
                C2221v7 c2221v10 = (C2221v7) it4.next();
                strM11276H = c2221v10.m11276H();
                map5 = (Map) c12396a4.get(strM11276H);
                if (map5 == null) {
                    c9571wM38319F1 = this.f36236b.m38319F0();
                    str8 = this.f35145d;
                    c9571wM38319F1.m37847j();
                    c9571wM38319F1.mo37719h();
                    C9177s.m37501f(str8);
                    C9177s.m37501f(strM11276H);
                    c12396a5 = new C12396a();
                    cursorQuery2 = c9571wM38319F1.m38463u0().query("property_filters", new String[]{str5, str4}, "app_id=? AND property_name=?", new String[]{str8, strM11276H}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        while (true) {
                            C2037l4 c2037l8 = (C2037l4) ((C2018k4) C9219af.m37578W(C2037l4.m10870N(), cursorQuery2.getBlob(1))).m10620v();
                            numValueOf4 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) c12396a5.get(numValueOf4);
                            if (list5 == null) {
                                it5 = it4;
                                arrayList3 = new ArrayList();
                                c12396a5.put(numValueOf4, arrayList3);
                            } else {
                                it5 = it4;
                                arrayList3 = list5;
                            }
                            arrayList3.add(c2037l8);
                            str9 = str8;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            it4 = it5;
                            str8 = str9;
                        }
                        cursorQuery2.close();
                        map5 = c12396a5;
                    } else {
                        it5 = it4;
                        map5 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    c12396a4.put(strM11276H, map5);
                } else {
                    it5 = it4;
                }
                while (r4.hasNext()) {
                    int iIntValue9 = num4.intValue();
                    if (this.f35146e.contains(num4)) {
                        this.f35744a.mo38001a().m37629w().m38562b(str6, num4);
                        break;
                        break;
                    }
                    it6 = ((List) map5.get(num4)).iterator();
                    zM37687k = true;
                    while (true) {
                        if (it6.hasNext()) {
                            c2037l4 = (C2037l4) it6.next();
                            c9397l7 = this.f35744a;
                            map6 = map5;
                            if (Log.isLoggable(c9397l7.mo38001a().m37631z(), 2)) {
                                C9625z5 c9625z5M37629w5 = c9397l7.mo38001a().m37629w();
                                if (c2037l4.m10872F()) {
                                    numValueOf3 = Integer.valueOf(c2037l4.m10873G());
                                } else {
                                    numValueOf3 = null;
                                }
                                c9625z5M37629w5.m38564d("Evaluating filter. audience, filter, property", num4, numValueOf3, c9397l7.m37989D().m38208c(c2037l4.m10874H()));
                                c9397l7.mo38001a().m37629w().m38562b("Filter definition", this.f36236b.m38327K0().m37597M(c2037l4));
                            }
                            if (c2037l4.m10872F() || c2037l4.m10873G() > 256) {
                                C9625z5 c9625z5M37624r5 = c9397l7.mo38001a().m37624r();
                                Object objM37616x5 = C9227b6.m37616x(this.f35145d);
                                if (c2037l4.m10872F()) {
                                    numValueOf2 = Integer.valueOf(c2037l4.m10873G());
                                } else {
                                    numValueOf2 = null;
                                }
                                c9625z5M37624r5.m38563c("Invalid property filter ID. appId, id", objM37616x5, String.valueOf(numValueOf2));
                                this.f35146e.add(num4);
                                map5 = map6;
                                c12396a4 = c12396a4;
                                str6 = str6;
                            } else {
                                c9254d = new C9254d(this, this.f35145d, iIntValue9, c2037l4);
                                zM37687k = c9254d.m37687k(this.f35148g, this.f35149h, c2221v10, m37706o(iIntValue9, c2037l4.m10873G()));
                                if (zM37687k) {
                                    m37705n(num4).m38149a(c9254d);
                                    map5 = map6;
                                    c12396a4 = c12396a4;
                                    str6 = str6;
                                } else {
                                    this.f35146e.add(num4);
                                }
                            }
                        } else {
                            map6 = map5;
                            str6 = str6;
                            c12396a4 = c12396a4;
                        }
                        if (!zM37687k) {
                            this.f35146e.add(num4);
                        }
                        map5 = map6;
                        c12396a4 = c12396a4;
                        str6 = str6;
                    }
                }
                it4 = it5;
            }
        }
        arrayList2 = new ArrayList();
        Set<Integer> setKeySet4 = this.f35147f.keySet();
        setKeySet4.removeAll(this.f35146e);
        while (r3.hasNext()) {
            int iIntValue10 = num5.intValue();
            C9473pf c9473pf4 = (C9473pf) this.f35147f.get(num5);
            C9177s.m37507l(c9473pf4);
            C1945g6 c1945g6M38150b4 = c9473pf4.m38150b(iIntValue10);
            arrayList2.add(c1945g6M38150b4);
            c9571wM38319F0 = this.f36236b.m38319F0();
            str7 = this.f35145d;
            C2002j7 c2002j7M10588H4 = c1945g6M38150b4.m10588H();
            c9571wM38319F0.m37847j();
            c9571wM38319F0.mo37719h();
            C9177s.m37501f(str7);
            C9177s.m37507l(c2002j7M10588H4);
            byte[] bArrM11295d4 = c2002j7M10588H4.m11295d();
            contentValues = new ContentValues();
            contentValues.put("app_id", str7);
            contentValues.put(str5, num5);
            contentValues.put("current_results", bArrM11295d4);
            if (c9571wM38319F0.m38463u0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Failed to insert filter results (got -1). appId", C9227b6.m37616x(str7));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public final C9473pf m37705n(Integer num) {
        if (this.f35147f.containsKey(num)) {
            return (C9473pf) this.f35147f.get(num);
        }
        C9473pf c9473pf = new C9473pf(this, this.f35145d, null);
        this.f35147f.put(num, c9473pf);
        return c9473pf;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m37706o(int i10, int i11) {
        C9473pf c9473pf = (C9473pf) this.f35147f.get(Integer.valueOf(i10));
        if (c9473pf == null) {
            return false;
        }
        return c9473pf.m38151c().get(i11);
    }
}
