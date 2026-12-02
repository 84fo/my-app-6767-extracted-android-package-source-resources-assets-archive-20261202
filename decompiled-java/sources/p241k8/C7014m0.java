package p241k8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p044c8.AbstractC1503i;
import p044c8.AbstractC1509o;
import p044c8.C1502h;
import p125f8.C4978a;
import p125f8.C4979b;
import p125f8.C4980c;
import p125f8.C4981d;
import p125f8.C4982e;
import p125f8.C4983f;
import p152g8.C5768a;
import p267l8.C7478a;
import p267l8.InterfaceC7479b;
import p290m8.InterfaceC7899a;
import p305n8.C8650a;
import p615z7.C13745c;
import p615z7.EnumC13747e;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: k8.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C7014m0 implements InterfaceC6995d, InterfaceC7479b, InterfaceC6993c {

    /* JADX INFO: renamed from: f */
    public static final C13745c f27652f = C13745c.m52282b("proto");

    /* JADX INFO: renamed from: a */
    public final C7028t0 f27653a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7899a f27654b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7899a f27655c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6997e f27656d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13406a<String> f27657e;

    /* JADX INFO: renamed from: k8.m0$b */
    public interface b<T, U> {
        U apply(T t8);
    }

    /* JADX INFO: renamed from: k8.m0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final String f27658a;

        /* JADX INFO: renamed from: b */
        public final String f27659b;

        public c(String str, String str2) {
            this.f27658a = str;
            this.f27659b = str2;
        }
    }

    /* JADX INFO: renamed from: k8.m0$d */
    public interface d<T> {
        /* JADX INFO: renamed from: a */
        T mo29438a();
    }

    public C7014m0(InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, AbstractC6997e abstractC6997e, C7028t0 c7028t0, InterfaceC13406a<String> interfaceC13406a) {
        this.f27653a = c7028t0;
        this.f27654b = interfaceC7899a;
        this.f27655c = interfaceC7899a2;
        this.f27656d = abstractC6997e;
        this.f27657e = interfaceC13406a;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ Long m29459A(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ Object m29460E(Throwable th2) {
        throw new C7478a("Timed out while trying to acquire the lock.", th2);
    }

    /* JADX INFO: renamed from: F0 */
    public static byte[] m29461F0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ Object m29462I(String str, C4980c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) m29469P0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: k8.y
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ Object m29463K(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ Integer m29464L(final C7014m0 c7014m0, long j10, SQLiteDatabase sQLiteDatabase) {
        c7014m0.getClass();
        String[] strArr = {String.valueOf(j10)};
        m29469P0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: k8.s
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29478m(this.f27673a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: renamed from: M0 */
    public static C13745c m29465M0(String str) {
        return str == null ? f27652f : C13745c.m52282b(str);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ Object m29466N(C7014m0 c7014m0, List list, AbstractC1509o abstractC1509o, Cursor cursor) {
        c7014m0.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            AbstractC1503i.a aVarMo8174k = AbstractC1503i.m8201a().mo8173j(cursor.getString(1)).mo8172i(cursor.getLong(2)).mo8174k(cursor.getLong(3));
            if (z10) {
                aVarMo8174k.mo8171h(new C1502h(m29465M0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarMo8174k.mo8171h(new C1502h(m29465M0(cursor.getString(4)), c7014m0.m29491I0(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarMo8174k.mo8170g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC7009k.m29458a(j10, abstractC1509o, aVarMo8174k.mo8167d()));
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ Object m29467O(C7014m0 c7014m0, SQLiteDatabase sQLiteDatabase) {
        c7014m0.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c7014m0.f27654b.mo32403a()).execute();
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public static String m29468O0(Iterable<AbstractC7009k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<AbstractC7009k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().mo29424c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: P0 */
    public static <T> T m29469P0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ C4978a m29470Q(final C7014m0 c7014m0, String str, final Map map, final C4978a.a aVar, SQLiteDatabase sQLiteDatabase) {
        c7014m0.getClass();
        return (C4978a) m29469P0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: k8.a0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29484u(this.f27627a, map, aVar, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ Long m29471T(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ C4983f m29472Y(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (C4983f) m29469P0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: k8.d0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29473e(j10, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C4983f m29473e(long j10, Cursor cursor) {
        cursor.moveToNext();
        return C4983f.m23839c().m23844c(cursor.getLong(0)).m23843b(j10).m23842a();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m29474f(C7014m0 c7014m0, AbstractC1509o abstractC1509o, SQLiteDatabase sQLiteDatabase) {
        List<AbstractC7009k> listM29488A0 = c7014m0.m29488A0(sQLiteDatabase, abstractC1509o, c7014m0.f27656d.mo29414d());
        for (EnumC13747e enumC13747e : EnumC13747e.values()) {
            if (enumC13747e != abstractC1509o.mo8188d()) {
                int iMo29414d = c7014m0.f27656d.mo29414d() - listM29488A0.size();
                if (iMo29414d <= 0) {
                    break;
                }
                listM29488A0.addAll(c7014m0.m29488A0(sQLiteDatabase, abstractC1509o.m8221f(enumC13747e), iMo29414d));
            }
        }
        return c7014m0.m29506z0(listM29488A0, c7014m0.m29489E0(sQLiteDatabase, listM29488A0));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ List m29475g(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC1509o.m8219a().mo8190b(cursor.getString(1)).mo8192d(C8650a.m35585b(cursor.getInt(2))).mo8191c(m29461F0(cursor.getString(3))).mo8189a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m29476h(C7014m0 c7014m0, Cursor cursor) {
        c7014m0.getClass();
        while (cursor.moveToNext()) {
            c7014m0.mo29428d(cursor.getInt(0), C4980c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ SQLiteDatabase m29477k(Throwable th2) {
        throw new C7478a("Timed out while trying to open db.", th2);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m29478m(C7014m0 c7014m0, Cursor cursor) {
        c7014m0.getClass();
        while (cursor.moveToNext()) {
            c7014m0.mo29428d(cursor.getInt(0), C4980c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m29479n(final C7014m0 c7014m0, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c7014m0.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m29469P0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: k8.v
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29476h(this.f27691a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Boolean m29480o(C7014m0 c7014m0, AbstractC1509o abstractC1509o, SQLiteDatabase sQLiteDatabase) {
        Long lM29503s0 = c7014m0.m29503s0(sQLiteDatabase, abstractC1509o);
        return lM29503s0 == null ? Boolean.FALSE : (Boolean) m29469P0(c7014m0.m29498f0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM29503s0.toString()}), new b() { // from class: k8.u
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m29481p(long j10, AbstractC1509o abstractC1509o, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC1509o.mo8186b(), String.valueOf(C8650a.m35584a(abstractC1509o.mo8188d()))}) < 1) {
            contentValues.put("backend_name", abstractC1509o.mo8186b());
            contentValues.put("priority", Integer.valueOf(C8650a.m35584a(abstractC1509o.mo8188d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ byte[] m29482r(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ List m29483s(SQLiteDatabase sQLiteDatabase) {
        return (List) m29469P0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: k8.k0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29475g((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ C4978a m29484u(C7014m0 c7014m0, Map map, C4978a.a aVar, Cursor cursor) {
        c7014m0.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            C4980c.b bVarM29494b0 = c7014m0.m29494b0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(C4980c.m23821c().m23826c(bVarM29494b0).m23825b(j10).m23824a());
        }
        c7014m0.m29490G0(aVar, map);
        aVar.m23816e(c7014m0.m29502n0());
        aVar.m23815d(c7014m0.m29499h0());
        aVar.m23814c(c7014m0.f27657e.get());
        return aVar.m23813b();
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ Long m29486y(C7014m0 c7014m0, AbstractC1503i abstractC1503i, AbstractC1509o abstractC1509o, SQLiteDatabase sQLiteDatabase) {
        if (c7014m0.m29505x0()) {
            c7014m0.mo29428d(1L, C4980c.b.CACHE_FULL, abstractC1503i.mo8165j());
            return -1L;
        }
        long jM29496d0 = c7014m0.m29496d0(sQLiteDatabase, abstractC1509o);
        int iMo29415e = c7014m0.f27656d.mo29415e();
        byte[] bArrM8199a = abstractC1503i.mo8163e().m8199a();
        boolean z10 = bArrM8199a.length <= iMo29415e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM29496d0));
        contentValues.put("transport_name", abstractC1503i.mo8165j());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC1503i.mo8164f()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC1503i.mo8166k()));
        contentValues.put("payload_encoding", abstractC1503i.mo8163e().m8200b().m52283a());
        contentValues.put("code", abstractC1503i.mo8162d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrM8199a : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrM8199a.length) / ((double) iMo29415e));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM8199a, (i10 - 1) * iMo29415e, Math.min(i10 * iMo29415e, bArrM8199a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : abstractC1503i.m8205i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Object m29487z(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: renamed from: A0 */
    public final List<AbstractC7009k> m29488A0(SQLiteDatabase sQLiteDatabase, final AbstractC1509o abstractC1509o, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lM29503s0 = m29503s0(sQLiteDatabase, abstractC1509o);
        if (lM29503s0 == null) {
            return arrayList;
        }
        m29469P0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lM29503s0.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: k8.x
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29466N(this.f27692a, arrayList, abstractC1509o, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: E0 */
    public final Map<Long, Set<c>> m29489E0(SQLiteDatabase sQLiteDatabase, List<AbstractC7009k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).mo29424c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        m29469P0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: k8.z
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29463K(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m29490G0(C4978a.a aVar, Map<String, List<C4980c>> map) {
        for (Map.Entry<String, List<C4980c>> entry : map.entrySet()) {
            aVar.m23812a(C4981d.m23827c().m23832c(entry.getKey()).m23831b(entry.getValue()).m23830a());
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final byte[] m29491I0(long j10) {
        return (byte[]) m29469P0(m29498f0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: k8.b0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29482r((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: K0 */
    public final <T> T m29492K0(d<T> dVar, b<Throwable, T> bVar) {
        long jMo32403a = this.f27655c.mo32403a();
        while (true) {
            try {
                return dVar.mo29438a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f27655c.mo32403a() >= ((long) this.f27656d.mo29412b()) + jMo32403a) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: M */
    public void mo29429M(Iterable<AbstractC7009k> iterable) {
        if (iterable.iterator().hasNext()) {
            m29498f0().compileStatement("DELETE FROM events WHERE _id in " + m29468O0(iterable)).execute();
        }
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: S1 */
    public AbstractC7009k mo29430S1(final AbstractC1509o abstractC1509o, final AbstractC1503i abstractC1503i) {
        C5768a.m25950b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC1509o.mo8188d(), abstractC1503i.mo8165j(), abstractC1509o.mo8186b());
        long jLongValue = ((Long) m29504w0(new b() { // from class: k8.i0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29486y(this.f27640a, abstractC1503i, abstractC1509o, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC7009k.m29458a(jLongValue, abstractC1509o, abstractC1503i);
    }

    @Override // p241k8.InterfaceC6993c
    /* JADX INFO: renamed from: a */
    public void mo29426a() {
        m29504w0(new b() { // from class: k8.q
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29467O(this.f27669a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p267l8.InterfaceC7479b
    /* JADX INFO: renamed from: b */
    public <T> T mo29493b(InterfaceC7479b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseM29498f0 = m29498f0();
        m29495c0(sQLiteDatabaseM29498f0);
        try {
            T tMo27594j = aVar.mo27594j();
            sQLiteDatabaseM29498f0.setTransactionSuccessful();
            return tMo27594j;
        } finally {
            sQLiteDatabaseM29498f0.endTransaction();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final C4980c.b m29494b0(int i10) {
        C4980c.b bVar = C4980c.b.REASON_UNKNOWN;
        if (i10 == bVar.getNumber()) {
            return bVar;
        }
        C4980c.b bVar2 = C4980c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.getNumber()) {
            return bVar2;
        }
        C4980c.b bVar3 = C4980c.b.CACHE_FULL;
        if (i10 == bVar3.getNumber()) {
            return bVar3;
        }
        C4980c.b bVar4 = C4980c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.getNumber()) {
            return bVar4;
        }
        C4980c.b bVar5 = C4980c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.getNumber()) {
            return bVar5;
        }
        C4980c.b bVar6 = C4980c.b.INVALID_PAYLOD;
        if (i10 == bVar6.getNumber()) {
            return bVar6;
        }
        C4980c.b bVar7 = C4980c.b.SERVER_ERROR;
        if (i10 == bVar7.getNumber()) {
            return bVar7;
        }
        C5768a.m25949a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    @Override // p241k8.InterfaceC6993c
    /* JADX INFO: renamed from: c */
    public C4978a mo29427c() {
        final C4978a.a aVarM23806e = C4978a.m23806e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C4978a) m29504w0(new b() { // from class: k8.t
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29470Q(this.f27674a, str, map, aVarM23806e, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public final void m29495c0(final SQLiteDatabase sQLiteDatabase) {
        m29492K0(new d() { // from class: k8.l
            @Override // p241k8.C7014m0.d
            /* JADX INFO: renamed from: a */
            public final Object mo29438a() {
                return C7014m0.m29487z(sQLiteDatabase);
            }
        }, new b() { // from class: k8.w
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29460E((Throwable) obj);
            }
        });
    }

    @Override // p241k8.InterfaceC6995d
    public int cleanUp() {
        final long jMo32403a = this.f27654b.mo32403a() - this.f27656d.mo29413c();
        return ((Integer) m29504w0(new b() { // from class: k8.j0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29464L(this.f27644a, jMo32403a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27653a.close();
    }

    @Override // p241k8.InterfaceC6993c
    /* JADX INFO: renamed from: d */
    public void mo29428d(final long j10, final C4980c.b bVar, final String str) {
        m29504w0(new b() { // from class: k8.r
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29462I(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public final long m29496d0(SQLiteDatabase sQLiteDatabase, AbstractC1509o abstractC1509o) {
        Long lM29503s0 = m29503s0(sQLiteDatabase, abstractC1509o);
        if (lM29503s0 != null) {
            return lM29503s0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC1509o.mo8186b());
        contentValues.put("priority", Integer.valueOf(C8650a.m35584a(abstractC1509o.mo8188d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC1509o.mo8187c() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC1509o.mo8187c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* JADX INFO: renamed from: e0 */
    public long m29497e0() {
        return m29500i0() * m29501k0();
    }

    /* JADX INFO: renamed from: f0 */
    public SQLiteDatabase m29498f0() {
        final C7028t0 c7028t0 = this.f27653a;
        Objects.requireNonNull(c7028t0);
        return (SQLiteDatabase) m29492K0(new d() { // from class: k8.e0
            @Override // p241k8.C7014m0.d
            /* JADX INFO: renamed from: a */
            public final Object mo29438a() {
                return c7028t0.getWritableDatabase();
            }
        }, new b() { // from class: k8.f0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29477k((Throwable) obj);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final C4979b m29499h0() {
        return C4979b.m23817b().m23820b(C4982e.m23833c().m23837b(m29497e0()).m23838c(AbstractC6997e.f27635a.mo29416f()).m23836a()).m23819a();
    }

    /* JADX INFO: renamed from: i0 */
    public final long m29500i0() {
        return m29498f0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: j0 */
    public Iterable<AbstractC1509o> mo29431j0() {
        return (Iterable) m29504w0(new b() { // from class: k8.g0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29483s((SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final long m29501k0() {
        return m29498f0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: k2 */
    public void mo29432k2(final AbstractC1509o abstractC1509o, final long j10) {
        m29504w0(new b() { // from class: k8.p
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29481p(j10, abstractC1509o, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n0 */
    public final C4983f m29502n0() {
        final long jMo32403a = this.f27654b.mo32403a();
        return (C4983f) m29504w0(new b() { // from class: k8.c0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29472Y(jMo32403a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: o2 */
    public boolean mo29433o2(final AbstractC1509o abstractC1509o) {
        return ((Boolean) m29504w0(new b() { // from class: k8.o
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29480o(this.f27665a, abstractC1509o, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: q1 */
    public Iterable<AbstractC7009k> mo29434q1(final AbstractC1509o abstractC1509o) {
        return (Iterable) m29504w0(new b() { // from class: k8.m
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29474f(this.f27650a, abstractC1509o, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final Long m29503s0(SQLiteDatabase sQLiteDatabase, AbstractC1509o abstractC1509o) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC1509o.mo8186b(), String.valueOf(C8650a.m35584a(abstractC1509o.mo8188d()))));
        if (abstractC1509o.mo8187c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC1509o.mo8187c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) m29469P0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: k8.n
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29459A((Cursor) obj);
            }
        });
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: t1 */
    public void mo29435t1(Iterable<AbstractC7009k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m29468O0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m29504w0(new b() { // from class: k8.l0
                @Override // p241k8.C7014m0.b
                public final Object apply(Object obj) {
                    return C7014m0.m29479n(this.f27647a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w0 */
    public <T> T m29504w0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseM29498f0 = m29498f0();
        sQLiteDatabaseM29498f0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseM29498f0);
            sQLiteDatabaseM29498f0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseM29498f0.endTransaction();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m29505x0() {
        return m29500i0() * m29501k0() >= this.f27656d.mo29416f();
    }

    @Override // p241k8.InterfaceC6995d
    /* JADX INFO: renamed from: y0 */
    public long mo29436y0(AbstractC1509o abstractC1509o) {
        return ((Long) m29469P0(m29498f0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC1509o.mo8186b(), String.valueOf(C8650a.m35584a(abstractC1509o.mo8188d()))}), new b() { // from class: k8.h0
            @Override // p241k8.C7014m0.b
            public final Object apply(Object obj) {
                return C7014m0.m29471T((Cursor) obj);
            }
        })).longValue();
    }

    /* JADX INFO: renamed from: z0 */
    public final List<AbstractC7009k> m29506z0(List<AbstractC7009k> list, Map<Long, Set<c>> map) {
        ListIterator<AbstractC7009k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC7009k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.mo29424c()))) {
                AbstractC1503i.a aVarM8206l = next.mo29423b().m8206l();
                for (c cVar : map.get(Long.valueOf(next.mo29424c()))) {
                    aVarM8206l.m8209c(cVar.f27658a, cVar.f27659b);
                }
                listIterator.set(AbstractC7009k.m29458a(next.mo29424c(), next.mo29425d(), aVarM8206l.mo8167d()));
            }
        }
        return list;
    }
}
