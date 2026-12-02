package p130fe;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import be.C1210e;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.common.Barcode;
import de.C3751o0;
import de.C3755p1;
import de.C3763s0;
import de.C3766t0;
import de.InterfaceC3769u0;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p047ce.AbstractC1543e;
import p047ce.C1533a;
import p047ce.C1541d;
import p047ce.C1562n0;
import p047ce.C1578v0;
import p047ce.EnumC1570r0;
import p047ce.InterfaceC1536b;
import p047ce.InterfaceC1545f;
import p047ce.InterfaceC1554j0;
import p354p1.C9880t;
import p457tb.C11296m;

/* JADX INFO: renamed from: fe.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5161a implements InterfaceC1536b {

    /* JADX INFO: renamed from: p */
    public static final long f20477p = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f20478q = 0;

    /* JADX INFO: renamed from: a */
    public final Handler f20479a;

    /* JADX INFO: renamed from: b */
    public final Context f20480b;

    /* JADX INFO: renamed from: c */
    public final C1578v0 f20481c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3769u0 f20482d;

    /* JADX INFO: renamed from: e */
    public final C3751o0 f20483e;

    /* JADX INFO: renamed from: f */
    public final C3755p1 f20484f;

    /* JADX INFO: renamed from: g */
    public final C3755p1 f20485g;

    /* JADX INFO: renamed from: h */
    public final Executor f20486h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC1554j0 f20487i;

    /* JADX INFO: renamed from: j */
    public final File f20488j;

    /* JADX INFO: renamed from: k */
    public final AtomicReference f20489k;

    /* JADX INFO: renamed from: l */
    public final Set f20490l;

    /* JADX INFO: renamed from: m */
    public final Set f20491m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f20492n;

    /* JADX INFO: renamed from: o */
    public final C5171k f20493o;

    public C5161a(Context context, File file, C1578v0 c1578v0, InterfaceC3769u0 interfaceC3769u0) {
        Executor executorM6630a = C1210e.m6630a();
        C3751o0 c3751o0 = new C3751o0(context);
        C5171k c5171k = new Object() { // from class: fe.k
        };
        this.f20479a = new Handler(Looper.getMainLooper());
        this.f20489k = new AtomicReference();
        this.f20490l = Collections.synchronizedSet(new HashSet());
        this.f20491m = Collections.synchronizedSet(new HashSet());
        this.f20492n = new AtomicBoolean(false);
        this.f20480b = context;
        this.f20488j = file;
        this.f20481c = c1578v0;
        this.f20482d = interfaceC3769u0;
        this.f20486h = executorM6630a;
        this.f20483e = c3751o0;
        this.f20493o = c5171k;
        this.f20485g = new C3755p1();
        this.f20484f = new C3755p1();
        this.f20487i = EnumC1570r0.INSTANCE;
    }

    /* JADX INFO: renamed from: s */
    public static String m24088s(String str) {
        return str.split("\\.config\\.", 2)[0];
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: a */
    public final Task<Void> mo8270a(List<String> list) {
        return C11296m.m44271e(new C1533a(-5));
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: b */
    public final Set<String> mo8271b() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f20481c.m8330c());
        hashSet.addAll(this.f20490l);
        return hashSet;
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: c */
    public final void mo8272c(InterfaceC1545f interfaceC1545f) {
        this.f20485g.m19361a(interfaceC1545f);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: d */
    public final Task<Integer> mo8273d(C1541d c1541d) {
        Integer numMo24114a;
        int i10;
        File[] fileArr;
        try {
            final C1541d c1541d2 = c1541d;
            AbstractC1543e abstractC1543eM24097r = m24097r(new InterfaceC5178r() { // from class: fe.l
                @Override // p130fe.InterfaceC5178r
                /* JADX INFO: renamed from: a */
                public final AbstractC1543e mo24116a(final AbstractC1543e abstractC1543e) {
                    final C1541d c1541d3 = c1541d2;
                    return (AbstractC1543e) C3766t0.m19378c(new Callable() { // from class: fe.o
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws C1533a {
                            AbstractC1543e abstractC1543e2 = abstractC1543e;
                            C1541d c1541d4 = c1541d3;
                            int i11 = C5161a.f20478q;
                            if (abstractC1543e2 == null || abstractC1543e2.m8293d()) {
                                return AbstractC1543e.m8289b(abstractC1543e2 != null ? 1 + abstractC1543e2.mo8297h() : 1, 1, 0, 0L, 0L, c1541d4.m8284b(), new ArrayList());
                            }
                            throw new C1533a(-1);
                        }
                    });
                }
            });
            if (abstractC1543eM24097r == null) {
                return m24094o(-100);
            }
            int iMo8297h = abstractC1543eM24097r.mo8297h();
            final ArrayList arrayList = new ArrayList();
            Iterator<Locale> it = c1541d2.m8283a().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLanguage());
            }
            HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            File[] fileArrListFiles = this.f20488j.listFiles(new FileFilter() { // from class: fe.m
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    int i11 = C5161a.f20478q;
                    return file.getName().endsWith(".apk");
                }
            });
            if (fileArrListFiles == null) {
                Log.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
                return m24094o(-5);
            }
            int i11 = 0;
            long length = 0;
            while (i11 < fileArrListFiles.length) {
                File file = fileArrListFiles[i11];
                String strM19377a = C3763s0.m19377a(file);
                String strM24088s = m24088s(strM19377a);
                hashSet.add(strM19377a);
                if (c1541d2.m8284b().contains(strM24088s)) {
                    String strM24088s2 = m24088s(strM19377a);
                    HashSet<String> hashSet2 = new HashSet(this.f20483e.m19353a());
                    Map mapM8318a = m24095p().m8318a(Arrays.asList(strM24088s2));
                    HashSet hashSet3 = new HashSet();
                    Iterator it2 = mapM8318a.values().iterator();
                    while (it2.hasNext()) {
                        hashSet3.addAll((Set) it2.next());
                        iMo8297h = iMo8297h;
                    }
                    i10 = iMo8297h;
                    HashSet hashSet4 = new HashSet();
                    for (String str : hashSet2) {
                        File[] fileArr2 = fileArrListFiles;
                        if (str.contains("_")) {
                            str = str.split("_", -1)[0];
                        }
                        hashSet4.add(str);
                        fileArrListFiles = fileArr2;
                        mapM8318a = mapM8318a;
                    }
                    fileArr = fileArrListFiles;
                    hashSet4.addAll(this.f20491m);
                    hashSet4.addAll(arrayList);
                    HashSet hashSet5 = new HashSet();
                    for (Map.Entry entry : mapM8318a.entrySet()) {
                        if (hashSet4.contains(entry.getKey())) {
                            hashSet5.addAll((Collection) entry.getValue());
                        }
                    }
                    if (!hashSet3.contains(strM19377a) || hashSet5.contains(strM19377a)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                    }
                    i11++;
                    c1541d2 = c1541d;
                    fileArrListFiles = fileArr;
                    iMo8297h = i10;
                } else {
                    i10 = iMo8297h;
                    fileArr = fileArrListFiles;
                }
                List<Locale> listM8283a = c1541d.m8283a();
                ArrayList arrayList3 = new ArrayList(this.f20490l);
                arrayList3.addAll(Arrays.asList(BuildConfig.FLAVOR, "base"));
                Map mapM8318a2 = m24095p().m8318a(arrayList3);
                for (Locale locale : listM8283a) {
                    if (mapM8318a2.containsKey(locale.getLanguage()) && ((Set) mapM8318a2.get(locale.getLanguage())).contains(strM19377a)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                        break;
                    }
                }
                i11++;
                c1541d2 = c1541d;
                fileArrListFiles = fileArr;
                iMo8297h = i10;
            }
            int i12 = iMo8297h;
            Log.i("FakeSplitInstallManager", "availableSplits " + hashSet.toString() + " want " + String.valueOf(c1541d.m8284b()));
            if (c1541d.m8284b().size() != 1 || (numMo24114a = (Integer) ((AbstractC5182v) this.f20482d.zza()).mo24115b().get(c1541d.m8284b().get(0))) == null) {
                numMo24114a = ((AbstractC5182v) this.f20482d.zza()).mo24114a();
            }
            if (numMo24114a != null) {
                return m24094o(numMo24114a.intValue());
            }
            if (!hashSet.containsAll(new HashSet(c1541d.m8284b()))) {
                return m24094o(-2);
            }
            Long lValueOf = Long.valueOf(length);
            List<String> listM8284b = c1541d.m8284b();
            Integer numValueOf = Integer.valueOf(i12);
            m24101w(1, 0, 0L, lValueOf, listM8284b, numValueOf, arrayList);
            this.f20486h.execute(new Runnable() { // from class: fe.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20524a.m24093m(arrayList2, arrayList);
                }
            });
            return C11296m.m44272f(numValueOf);
        } catch (C3766t0 e10) {
            return m24094o(((C1533a) e10.m19380b(C1533a.class)).m8253c());
        }
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: e */
    public final Task<Void> mo8274e(List<String> list) {
        return C11296m.m44271e(new C1533a(-5));
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: f */
    public final void mo8275f(InterfaceC1545f interfaceC1545f) {
        this.f20485g.m19362b(interfaceC1545f);
    }

    /* JADX INFO: renamed from: g */
    public final File m24089g() {
        return this.f20488j;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m24090j(final long j10, final List list, final List list2, final List list3) {
        long jMin = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            jMin = Math.min(j10, jMin + (j10 / 3));
            m24101w(2, 0, Long.valueOf(jMin), Long.valueOf(j10), null, null, null);
            SystemClock.sleep(f20477p);
            AbstractC1543e abstractC1543eM24096q = m24096q();
            if (abstractC1543eM24096q.mo8298i() == 9 || abstractC1543eM24096q.mo8298i() == 7 || abstractC1543eM24096q.mo8298i() == 6) {
                return;
            }
        }
        this.f20486h.execute(new Runnable() { // from class: fe.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f20502a.m24092l(list, list2, list3, j10);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m24091k(AbstractC1543e abstractC1543e) {
        this.f20484f.m19363c(abstractC1543e);
        this.f20485g.m19363c(abstractC1543e);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m24092l(List list, List list2, List list3, long j10) {
        if (this.f20492n.get()) {
            m24101w(6, -6, null, null, null, null, null);
        } else if (this.f20487i.zza() != null) {
            m24098t(list, list2, list3, j10, false);
        } else {
            m24100v(list2, list3, j10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m24093m(List list, final List list2) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String strM19377a = C3763s0.m19377a(file);
            Uri uriFromFile = Uri.fromFile(file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriFromFile, this.f20480b.getContentResolver().getType(uriFromFile));
            intent.addFlags(1);
            intent.putExtra("module_name", m24088s(strM19377a));
            intent.putExtra("split_id", strM19377a);
            arrayList.add(intent);
            arrayList2.add(m24088s(C3763s0.m19377a(file)));
        }
        AbstractC1543e abstractC1543eM24096q = m24096q();
        if (abstractC1543eM24096q == null) {
            return;
        }
        final long jMo8299j = abstractC1543eM24096q.mo8299j();
        this.f20486h.execute(new Runnable() { // from class: fe.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f20516a.m24090j(jMo8299j, arrayList, arrayList2, list2);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final Task m24094o(final int i10) {
        m24097r(new InterfaceC5178r() { // from class: fe.p
            @Override // p130fe.InterfaceC5178r
            /* JADX INFO: renamed from: a */
            public final AbstractC1543e mo24116a(AbstractC1543e abstractC1543e) {
                int i11 = i10;
                int i12 = C5161a.f20478q;
                if (abstractC1543e == null) {
                    return null;
                }
                return AbstractC1543e.m8289b(abstractC1543e.mo8297h(), 6, i11, abstractC1543e.mo8291a(), abstractC1543e.mo8299j(), abstractC1543e.m8295f(), abstractC1543e.m8294e());
            }
        });
        return C11296m.m44271e(new C1533a(i10));
    }

    /* JADX INFO: renamed from: p */
    public final C1562n0 m24095p() {
        try {
            C1562n0 c1562n0M8329a = this.f20481c.m8329a(this.f20480b.getPackageManager().getPackageInfo(this.f20480b.getPackageName(), Barcode.FORMAT_ITF).applicationInfo.metaData);
            if (c1562n0M8329a != null) {
                return c1562n0M8329a;
            }
            throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalStateException("App is not found in PackageManager", e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC1543e m24096q() {
        return (AbstractC1543e) this.f20489k.get();
    }

    /* JADX INFO: renamed from: r */
    public final synchronized AbstractC1543e m24097r(InterfaceC5178r interfaceC5178r) {
        AbstractC1543e abstractC1543eM24096q = m24096q();
        AbstractC1543e abstractC1543eMo24116a = interfaceC5178r.mo24116a(abstractC1543eM24096q);
        AtomicReference atomicReference = this.f20489k;
        while (!C9880t.m39450a(atomicReference, abstractC1543eM24096q, abstractC1543eMo24116a)) {
            if (atomicReference.get() != abstractC1543eM24096q) {
                return null;
            }
        }
        return abstractC1543eMo24116a;
    }

    /* JADX INFO: renamed from: t */
    public final void m24098t(List list, List list2, List list3, long j10, boolean z10) {
        this.f20487i.zza().mo8315a(list, new C5177q(this, list2, list3, j10, z10, list));
    }

    /* JADX INFO: renamed from: u */
    public final void m24099u(final AbstractC1543e abstractC1543e) {
        this.f20479a.post(new Runnable() { // from class: fe.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f20507a.m24091k(abstractC1543e);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final void m24100v(List list, List list2, long j10) {
        this.f20490l.addAll(list);
        this.f20491m.addAll(list2);
        Long lValueOf = Long.valueOf(j10);
        m24101w(5, 0, lValueOf, lValueOf, null, null, null);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m24101w(final int i10, final int i11, final Long l10, final Long l11, final List list, final Integer num, final List list2) {
        AbstractC1543e abstractC1543eM24097r = m24097r(new InterfaceC5178r() { // from class: fe.i
            @Override // p130fe.InterfaceC5178r
            /* JADX INFO: renamed from: a */
            public final AbstractC1543e mo24116a(AbstractC1543e abstractC1543e) {
                Integer num2 = num;
                int i12 = i10;
                int i13 = i11;
                Long l12 = l10;
                Long l13 = l11;
                List<String> listM8295f = list;
                List<String> listM8294e = list2;
                int i14 = C5161a.f20478q;
                AbstractC1543e abstractC1543eM8289b = abstractC1543e == null ? AbstractC1543e.m8289b(0, 0, 0, 0L, 0L, new ArrayList(), new ArrayList()) : abstractC1543e;
                int iMo8297h = num2 == null ? abstractC1543eM8289b.mo8297h() : num2.intValue();
                long jMo8291a = l12 == null ? abstractC1543eM8289b.mo8291a() : l12.longValue();
                long jMo8299j = l13 == null ? abstractC1543eM8289b.mo8299j() : l13.longValue();
                if (listM8295f == null) {
                    listM8295f = abstractC1543eM8289b.m8295f();
                }
                if (listM8294e == null) {
                    listM8294e = abstractC1543eM8289b.m8294e();
                }
                return AbstractC1543e.m8289b(iMo8297h, i12, i13, jMo8291a, jMo8299j, listM8295f, listM8294e);
            }
        });
        if (abstractC1543eM24097r == null) {
            return false;
        }
        m24099u(abstractC1543eM24097r);
        return true;
    }
}
