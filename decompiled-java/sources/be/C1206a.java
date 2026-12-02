package be;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import de.C3718d0;
import de.C3732i;
import de.C3741l;
import de.C3747n;
import de.C3753p;
import de.C3758q1;
import de.InterfaceC3750o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p047ce.C1535a1;
import p047ce.C1540c0;
import p047ce.C1576u0;
import p047ce.C1578v0;
import p047ce.EnumC1570r0;
import p354p1.C9880t;

/* JADX INFO: renamed from: be.a */
/* JADX INFO: loaded from: classes2.dex */
public class C1206a {

    /* JADX INFO: renamed from: e */
    public static final AtomicReference f5027e = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public final C1211f f5028a;

    /* JADX INFO: renamed from: b */
    public final C1540c0 f5029b;

    /* JADX INFO: renamed from: c */
    public final Set f5030c = new HashSet();

    /* JADX INFO: renamed from: d */
    public final C1207b f5031d;

    public C1206a(Context context) {
        try {
            C1211f c1211f = new C1211f(context);
            this.f5028a = c1211f;
            this.f5031d = new C1207b(c1211f);
            this.f5029b = new C1540c0(context);
        } catch (PackageManager.NameNotFoundException e10) {
            throw new C3718d0("Failed to initialize FileStorage", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6613a(@NonNull Context context) {
        return m6620k(context, false);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6614b(@NonNull Context context) {
        if (m6621l()) {
            return false;
        }
        C1206a c1206a = (C1206a) f5027e.get();
        if (c1206a != null) {
            return c1206a.f5031d.m6627b(context, c1206a.m6622h());
        }
        if (context.getApplicationContext() != null) {
            m6613a(context.getApplicationContext());
        }
        return m6613a(context);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6618f(Context context) {
        return m6620k(context, true);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6619g() {
        return f5027e.get() != null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m6620k(Context context, boolean z10) {
        boolean z11;
        final Context context2;
        if (m6621l()) {
            return false;
        }
        AtomicReference atomicReference = f5027e;
        C1206a c1206a = new C1206a(context);
        while (true) {
            if (C9880t.m39450a(atomicReference, null, c1206a)) {
                z11 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z11 = false;
                break;
            }
        }
        C1206a c1206a2 = (C1206a) f5027e.get();
        if (z11) {
            context2 = context;
            EnumC1570r0.INSTANCE.m8320a(new C3741l(context2, C1210e.m6630a(), new C3747n(context, c1206a2.f5028a, new C3732i()), c1206a2.f5028a, new C1225t()));
            C1576u0.m8323b(new C1222q(c1206a2));
            C1210e.m6630a().execute(new Runnable() { // from class: be.p
                @Override // java.lang.Runnable
                public final void run() {
                    Context context3 = context2;
                    AtomicReference atomicReference2 = C1206a.f5027e;
                    try {
                        C1535a1.m8266h(context3).m19355c(true);
                    } catch (SecurityException unused) {
                        Log.e("SplitCompat", "Failed to set broadcast receiver to always on.");
                    }
                }
            });
        } else {
            context2 = context;
        }
        try {
            c1206a2.m6624j(context2, z10);
            return true;
        } catch (Exception e10) {
            Log.e("SplitCompat", "Error installing additional splits", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m6621l() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final Set m6622h() {
        HashSet hashSet;
        synchronized (this.f5030c) {
            hashSet = new HashSet(this.f5030c);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: i */
    public final void m6623i(Set set) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C1211f.m6631l(this.f5028a.m6643g((String) it.next()));
        }
        this.f5029b.m8278b();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m6624j(Context context, boolean z10) {
        ZipFile zipFile;
        try {
            if (z10) {
                this.f5028a.m6647k();
            } else {
                C1210e.m6630a().execute(new RunnableC1223r(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                Set<AbstractC1226u> setM6646j = this.f5028a.m6646j();
                Set setM8277a = this.f5029b.m8277a();
                HashSet hashSet = new HashSet();
                Iterator it = setM6646j.iterator();
                while (it.hasNext()) {
                    String strMo6629b = ((AbstractC1226u) it.next()).mo6629b();
                    if (arrayList.contains(strMo6629b) || setM8277a.contains(C1578v0.m8325b(strMo6629b))) {
                        hashSet.add(strMo6629b);
                        it.remove();
                    }
                }
                if (z10) {
                    m6623i(hashSet);
                } else if (!hashSet.isEmpty()) {
                    C1210e.m6630a().execute(new RunnableC1224s(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = setM6646j.iterator();
                while (it2.hasNext()) {
                    String strMo6629b2 = ((AbstractC1226u) it2.next()).mo6629b();
                    if (!C1578v0.m8326e(strMo6629b2)) {
                        hashSet2.add(strMo6629b2);
                    }
                }
                for (String str : arrayList) {
                    if (!C1578v0.m8326e(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<AbstractC1226u> hashSet3 = new HashSet(setM6646j.size());
                for (AbstractC1226u abstractC1226u : setM6646j) {
                    String strMo6629b3 = abstractC1226u.mo6629b();
                    C3758q1 c3758q1 = C1578v0.f6499c;
                    if (strMo6629b3.startsWith("config.") || hashSet2.contains(C1578v0.m8325b(abstractC1226u.mo6629b()))) {
                        hashSet3.add(abstractC1226u);
                    }
                }
                C1220o c1220o = new C1220o(this.f5028a);
                InterfaceC3750o interfaceC3750oM19359a = C3753p.m19359a();
                ClassLoader classLoader = context.getClassLoader();
                if (z10) {
                    interfaceC3750oM19359a.mo19261b(classLoader, c1220o.m6662c());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        Set setM6661b = c1220o.m6661b((AbstractC1226u) it3.next());
                        if (setM6661b == null) {
                            it3.remove();
                        } else {
                            interfaceC3750oM19359a.mo19261b(classLoader, setM6661b);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (AbstractC1226u abstractC1226u2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(abstractC1226u2.mo6628a());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || interfaceC3750oM19359a.mo19260a(classLoader, this.f5028a.m6637a(abstractC1226u2.mo6629b()), abstractC1226u2.mo6628a(), z10)) {
                                hashSet4.add(abstractC1226u2.mo6628a());
                            } else {
                                Log.w("SplitCompat", "split was not installed ".concat(abstractC1226u2.mo6628a().toString()));
                            }
                        } catch (IOException e10) {
                            e = e10;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e11) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e11);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        zipFile = null;
                    }
                }
                this.f5031d.m6626a(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (AbstractC1226u abstractC1226u3 : hashSet3) {
                    if (hashSet4.contains(abstractC1226u3.mo6628a())) {
                        Log.d("SplitCompat", "Split '" + abstractC1226u3.mo6629b() + "' installation emulated");
                        hashSet5.add(abstractC1226u3.mo6629b());
                    } else {
                        Log.d("SplitCompat", "Split '" + abstractC1226u3.mo6629b() + "' installation not emulated.");
                    }
                }
                synchronized (this.f5030c) {
                    this.f5030c.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e13) {
                throw new IOException(String.format("Cannot load data for application '%s'", packageName), e13);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
