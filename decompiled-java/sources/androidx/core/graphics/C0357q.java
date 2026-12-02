package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p299n2.C8588e;
import p495v2.C11971g;

/* JADX INFO: renamed from: androidx.core.graphics.q */
/* JADX INFO: loaded from: classes.dex */
public class C0357q {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, C8588e.c> f2038a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: androidx.core.graphics.q$a */
    public class a implements b<C11971g.b> {
        public a() {
        }

        @Override // androidx.core.graphics.C0357q.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo2026b(C11971g.b bVar) {
            return bVar.m46439g();
        }

        @Override // androidx.core.graphics.C0357q.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo2025a(C11971g.b bVar) {
            return bVar.m46440h();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.q$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        boolean mo2025a(T t8);

        /* JADX INFO: renamed from: b */
        int mo2026b(T t8);
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m2023e(T[] tArr, int i10, b<T> bVar) {
        return (T) m2024f(tArr, (i10 & 1) == 0 ? 400 : 700, (i10 & 2) != 0, bVar);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m2024f(T[] tArr, int i10, boolean z10, b<T> bVar) {
        T t8 = null;
        int i11 = Integer.MAX_VALUE;
        for (T t10 : tArr) {
            int iAbs = (Math.abs(bVar.mo2026b(t10) - i10) * 2) + (bVar.mo2025a(t10) == z10 ? 0 : 1);
            if (t8 == null || i11 > iAbs) {
                t8 = t10;
                i11 = iAbs;
            }
        }
        return t8;
    }

    /* JADX INFO: renamed from: a */
    public Typeface mo1997a(Context context, C8588e.c cVar, Resources resources, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public Typeface mo1998b(Context context, CancellationSignal cancellationSignal, C11971g.b[] bVarArr, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public Typeface mo1999c(Context context, CancellationSignal cancellationSignal, List<C11971g.b[]> list, int i10) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX INFO: renamed from: d */
    public Typeface mo2000d(Context context, Resources resources, int i10, String str, int i11) {
        File fileM2032d = C0358r.m2032d(context);
        if (fileM2032d == null) {
            return null;
        }
        try {
            if (C0358r.m2030b(fileM2032d, resources, i10)) {
                return Typeface.createFromFile(fileM2032d.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2032d.delete();
        }
    }

    /* JADX INFO: renamed from: g */
    public C11971g.b mo2016g(C11971g.b[] bVarArr, int i10) {
        return (C11971g.b) m2023e(bVarArr, i10, new a());
    }
}
