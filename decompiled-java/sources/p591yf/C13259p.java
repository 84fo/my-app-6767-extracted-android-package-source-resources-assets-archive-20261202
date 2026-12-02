package p591yf;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p331ob.C9634ze;
import p385qf.C10273c;
import p385qf.C10274d;
import p581y3.AbstractC13047f;
import p581y3.C13044c;
import p581y3.C13050i;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: yf.p */
/* JADX INFO: loaded from: classes2.dex */
public class C13259p {

    /* JADX INFO: renamed from: b */
    public static final AbstractC13047f.a<Long> f48544b = C13050i.m49862f("fire-global");

    /* JADX INFO: renamed from: c */
    public static final AbstractC13047f.a<Long> f48545c = C13050i.m49862f("fire-count");

    /* JADX INFO: renamed from: d */
    public static final AbstractC13047f.a<String> f48546d = C13050i.m49863g("last-used-date");

    /* JADX INFO: renamed from: a */
    public final C10273c f48547a;

    public C13259p(Context context, String str) {
        this.f48547a = new C10273c(context, "FirebaseHeartBeat" + str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m50672a(long j10, C13044c c13044c) {
        c13044c.m49839i(f48544b, Long.valueOf(j10));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m50673b(C13259p c13259p, String str, String str2, AbstractC13047f.a aVar, C13044c c13044c) {
        c13259p.getClass();
        AbstractC13047f.a<String> aVar2 = f48546d;
        if (((String) C10274d.m41156a(c13044c, aVar2, BuildConfig.FLAVOR)).equals(str)) {
            AbstractC13047f.a<Set<String>> aVarM50680i = c13259p.m50680i(c13044c, str);
            if (aVarM50680i == null || aVarM50680i.getName().equals(str2)) {
                return null;
            }
            c13259p.m50688q(c13044c, aVar, str);
            return null;
        }
        AbstractC13047f.a<Long> aVar3 = f48545c;
        long jLongValue = ((Long) C10274d.m41156a(c13044c, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = c13259p.m50676e(c13044c);
        }
        HashSet hashSet = new HashSet((Collection) C10274d.m41156a(c13044c, aVar, new HashSet()));
        hashSet.add(str);
        c13044c.m49839i(aVar, hashSet);
        c13044c.m49839i(aVar3, Long.valueOf(jLongValue + 1));
        c13044c.m49839i(aVar2, str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Unit m50674c(C13259p c13259p, C13044c c13044c) {
        c13259p.getClass();
        long j10 = 0;
        for (Map.Entry<AbstractC13047f.a<?>, Object> entry : c13044c.mo49833a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                AbstractC13047f.a<?> key = entry.getKey();
                Set set = (Set) entry.getValue();
                String strM50679h = c13259p.m50679h(System.currentTimeMillis());
                if (set.contains(strM50679h)) {
                    c13044c.m49839i(key, C9634ze.m38567a(new Object[]{strM50679h}));
                    j10++;
                } else {
                    c13044c.m49838h(key);
                }
            }
        }
        if (j10 == 0) {
            c13044c.m49838h(f48545c);
            return null;
        }
        c13044c.m49839i(f48545c, Long.valueOf(j10));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Unit m50675d(C13259p c13259p, String str, C13044c c13044c) {
        c13259p.getClass();
        c13044c.m49839i(f48546d, str);
        c13259p.m50683l(c13044c, str);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized long m50676e(C13044c c13044c) {
        long j10;
        try {
            long jLongValue = ((Long) C10274d.m41156a(c13044c, f48545c, 0L)).longValue();
            String name = BuildConfig.FLAVOR;
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry<AbstractC13047f.a<?>, Object> entry : c13044c.mo49833a().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            name = entry.getKey().getName();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            c13044c.m49839i(C13050i.m49864h(name), hashSet2);
            j10 = jLongValue - 1;
            c13044c.m49839i(f48545c, Long.valueOf(j10));
        } catch (Throwable th2) {
            throw th2;
        }
        return j10;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m50677f() {
        this.f48547a.m41149g(new Function1() { // from class: yf.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13259p.m50674c(this.f48542a, (C13044c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public synchronized List<AbstractC13260q> m50678g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strM50679h = m50679h(System.currentTimeMillis());
            for (Map.Entry<AbstractC13047f.a<?>, Object> entry : this.f48547a.m41150h().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM50679h);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC13260q.m50689a(entry.getKey().getName(), new ArrayList(hashSet)));
                    }
                }
            }
            m50687p(System.currentTimeMillis());
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized String m50679h(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized AbstractC13047f.a<Set<String>> m50680i(C13044c c13044c, String str) {
        for (Map.Entry<AbstractC13047f.a<?>, Object> entry : c13044c.mo49833a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return C13050i.m49864h(entry.getKey().getName());
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m50681j(long j10, long j11) {
        return m50679h(j10).equals(m50679h(j11));
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m50682k() {
        final String strM50679h = m50679h(System.currentTimeMillis());
        this.f48547a.m41149g(new Function1() { // from class: yf.m
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13259p.m50675d(this.f48540a, strM50679h, (C13044c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m50683l(C13044c c13044c, String str) {
        try {
            AbstractC13047f.a<Set<String>> aVarM50680i = m50680i(c13044c, str);
            if (aVarM50680i == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) C10274d.m41156a(c13044c, aVarM50680i, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                c13044c.m49838h(aVarM50680i);
            } else {
                c13044c.m49839i(aVarM50680i, hashSet);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public synchronized boolean m50684m(long j10) {
        return m50685n(f48544b, j10);
    }

    /* JADX INFO: renamed from: n */
    public synchronized boolean m50685n(AbstractC13047f.a<Long> aVar, long j10) {
        if (m50681j(((Long) this.f48547a.m41152j(aVar, -1L)).longValue(), j10)) {
            return false;
        }
        this.f48547a.m41153k(aVar, Long.valueOf(j10));
        return true;
    }

    /* JADX INFO: renamed from: o */
    public synchronized void m50686o(long j10, final String str) {
        final String strM50679h = m50679h(j10);
        final AbstractC13047f.a<Set<String>> aVarM49864h = C13050i.m49864h(str);
        this.f48547a.m41149g(new Function1() { // from class: yf.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13259p.m50673b(this.f48536a, strM50679h, str, aVarM49864h, (C13044c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m50687p(final long j10) {
        this.f48547a.m41149g(new Function1() { // from class: yf.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13259p.m50672a(j10, (C13044c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m50688q(C13044c c13044c, AbstractC13047f.a<Set<String>> aVar, String str) {
        m50683l(c13044c, str);
        HashSet hashSet = new HashSet((Collection) C10274d.m41156a(c13044c, aVar, new HashSet()));
        hashSet.add(str);
        c13044c.m49839i(aVar, hashSet);
    }
}
