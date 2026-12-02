package p495v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.core.graphics.C0351k;
import backtraceio.library.services.BacktraceMetrics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p144g0.C5542o0;
import p325o5.C9090a;
import p519w1.C12404i;
import p519w1.C12405j;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: v2.f */
/* JADX INFO: loaded from: classes.dex */
public class C11970f {

    /* JADX INFO: renamed from: a */
    public static final C12404i<String, Typeface> f43917a = new C12404i<>(16);

    /* JADX INFO: renamed from: b */
    public static final ExecutorService f43918b = C11972h.m46442a("fonts-androidx", 10, BacktraceMetrics.defaultTimeBetweenRetriesMs);

    /* JADX INFO: renamed from: c */
    public static final Object f43919c = new Object();

    /* JADX INFO: renamed from: d */
    public static final C12405j<String, ArrayList<InterfaceC12772a<e>>> f43920d = new C12405j<>();

    /* JADX INFO: renamed from: v2.f$a */
    public class a implements Callable<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f43921a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f43922b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C11969e f43923c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f43924d;

        public a(String str, Context context, C11969e c11969e, int i10) {
            this.f43921a = str;
            this.f43922b = context;
            this.f43923c = c11969e;
            this.f43924d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return C11970f.m46416c(this.f43921a, this.f43922b, C5542o0.m25279a(new Object[]{this.f43923c}), this.f43924d);
        }
    }

    /* JADX INFO: renamed from: v2.f$b */
    public class b implements InterfaceC12772a<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11965a f43925a;

        public b(C11965a c11965a) {
            this.f43925a = c11965a;
        }

        @Override // p549x2.InterfaceC12772a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f43925a.m46393b(eVar);
        }
    }

    /* JADX INFO: renamed from: v2.f$c */
    public class c implements Callable<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f43926a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f43927b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f43928c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f43929d;

        public c(String str, Context context, List list, int i10) {
            this.f43926a = str;
            this.f43927b = context;
            this.f43928c = list;
            this.f43929d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return C11970f.m46416c(this.f43926a, this.f43927b, this.f43928c, this.f43929d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: renamed from: v2.f$d */
    public class d implements InterfaceC12772a<e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f43930a;

        public d(String str) {
            this.f43930a = str;
        }

        @Override // p549x2.InterfaceC12772a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (C11970f.f43919c) {
                try {
                    C12405j<String, ArrayList<InterfaceC12772a<e>>> c12405j = C11970f.f43920d;
                    ArrayList<InterfaceC12772a<e>> arrayList = c12405j.get(this.f43930a);
                    if (arrayList == null) {
                        return;
                    }
                    c12405j.remove(this.f43930a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList.get(i10).accept(eVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m46414a(List<C11969e> list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).m46408d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: b */
    public static int m46415b(C11971g.a aVar) {
        int i10 = 1;
        if (aVar.m46431e() != 0) {
            return aVar.m46431e() != 1 ? -3 : -2;
        }
        C11971g.b[] bVarArrM46429c = aVar.m46429c();
        if (bVarArrM46429c != null && bVarArrM46429c.length != 0) {
            i10 = 0;
            for (C11971g.b bVar : bVarArrM46429c) {
                int iM46434b = bVar.m46434b();
                if (iM46434b != 0) {
                    if (iM46434b < 0) {
                        return -3;
                    }
                    return iM46434b;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static e m46416c(String str, Context context, List<C11969e> list, int i10) {
        C9090a.m37189c("getFontSync");
        try {
            C12404i<String, Typeface> c12404i = f43917a;
            Typeface typefaceM47891d = c12404i.m47891d(str);
            if (typefaceM47891d != null) {
                e eVar = new e(typefaceM47891d);
                C9090a.m37192f();
                return eVar;
            }
            try {
                C11971g.a aVarM46400e = C11968d.m46400e(context, list, null);
                int iM46415b = m46415b(aVarM46400e);
                if (iM46415b != 0) {
                    e eVar2 = new e(iM46415b);
                    C9090a.m37192f();
                    return eVar2;
                }
                Typeface typefaceM1982b = (!aVarM46400e.m46432f() || Build.VERSION.SDK_INT < 29) ? C0351k.m1982b(context, null, aVarM46400e.m46429c(), i10) : C0351k.m1983c(context, null, aVarM46400e.m46430d(), i10);
                if (typefaceM1982b == null) {
                    e eVar3 = new e(-3);
                    C9090a.m37192f();
                    return eVar3;
                }
                c12404i.m47892e(str, typefaceM1982b);
                e eVar4 = new e(typefaceM1982b);
                C9090a.m37192f();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                C9090a.m37192f();
                return eVar5;
            }
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m46417d(Context context, List<C11969e> list, int i10, Executor executor, C11965a c11965a) {
        String strM46414a = m46414a(list, i10);
        Typeface typefaceM47891d = f43917a.m47891d(strM46414a);
        if (typefaceM47891d != null) {
            c11965a.m46393b(new e(typefaceM47891d));
            return typefaceM47891d;
        }
        b bVar = new b(c11965a);
        synchronized (f43919c) {
            try {
                C12405j<String, ArrayList<InterfaceC12772a<e>>> c12405j = f43920d;
                ArrayList<InterfaceC12772a<e>> arrayList = c12405j.get(strM46414a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<InterfaceC12772a<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                c12405j.put(strM46414a, arrayList2);
                c cVar = new c(strM46414a, context, list, i10);
                if (executor == null) {
                    executor = f43918b;
                }
                C11972h.m46444c(executor, cVar, new d(strM46414a));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m46418e(Context context, C11969e c11969e, C11965a c11965a, int i10, int i11) {
        String strM46414a = m46414a(C5542o0.m25279a(new Object[]{c11969e}), i10);
        Typeface typefaceM47891d = f43917a.m47891d(strM46414a);
        if (typefaceM47891d != null) {
            c11965a.m46393b(new e(typefaceM47891d));
            return typefaceM47891d;
        }
        if (i11 == -1) {
            e eVarM46416c = m46416c(strM46414a, context, C5542o0.m25279a(new Object[]{c11969e}), i10);
            c11965a.m46393b(eVarM46416c);
            return eVarM46416c.f43931a;
        }
        try {
            e eVar = (e) C11972h.m46445d(f43918b, new a(strM46414a, context, c11969e, i10), i11);
            c11965a.m46393b(eVar);
            return eVar.f43931a;
        } catch (InterruptedException unused) {
            c11965a.m46393b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: v2.f$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final Typeface f43931a;

        /* JADX INFO: renamed from: b */
        public final int f43932b;

        public e(int i10) {
            this.f43931a = null;
            this.f43932b = i10;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public boolean m46423a() {
            return this.f43932b == 0;
        }

        @SuppressLint({"WrongConstant"})
        public e(Typeface typeface) {
            this.f43931a = typeface;
            this.f43932b = 0;
        }
    }
}
