package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import p299n2.C8588e;
import p299n2.C8591h;
import p325o5.C9090a;
import p495v2.C11969e;
import p495v2.C11971g;
import p519w1.C12404i;

/* JADX INFO: renamed from: androidx.core.graphics.k */
/* JADX INFO: loaded from: classes.dex */
public class C0351k {

    /* JADX INFO: renamed from: a */
    public static final C0357q f2022a;

    /* JADX INFO: renamed from: b */
    public static final C12404i<String, Typeface> f2023b;

    /* JADX INFO: renamed from: c */
    public static Paint f2024c;

    /* JADX INFO: renamed from: androidx.core.graphics.k$a */
    public static class a extends C11971g.c {

        /* JADX INFO: renamed from: a */
        public C8591h.f f2025a;

        public a(C8591h.f fVar) {
            this.f2025a = fVar;
        }

        @Override // p495v2.C11971g.c
        /* JADX INFO: renamed from: a */
        public void mo1991a(int i10) {
            C8591h.f fVar = this.f2025a;
            if (fVar != null) {
                fVar.mo24079f(i10);
            }
        }

        @Override // p495v2.C11971g.c
        /* JADX INFO: renamed from: b */
        public void mo1992b(Typeface typeface) {
            C8591h.f fVar = this.f2025a;
            if (fVar != null) {
                fVar.mo24080g(typeface);
            }
        }
    }

    static {
        C9090a.m37189c("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            f2022a = new C0356p();
        } else if (i10 >= 29) {
            f2022a = new C0355o();
        } else if (i10 >= 28) {
            f2022a = new C0354n();
        } else {
            f2022a = new C0353m();
        }
        f2023b = new C12404i<>(16);
        f2024c = null;
        C9090a.m37192f();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m1981a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m1982b(Context context, CancellationSignal cancellationSignal, C11971g.b[] bVarArr, int i10) {
        C9090a.m37189c("TypefaceCompat.createFromFontInfo");
        try {
            return f2022a.mo1998b(context, cancellationSignal, bVarArr, i10);
        } finally {
            C9090a.m37192f();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m1983c(Context context, CancellationSignal cancellationSignal, List<C11971g.b[]> list, int i10) {
        C9090a.m37189c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f2022a.mo1999c(context, cancellationSignal, list, i10);
        } finally {
            C9090a.m37192f();
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m1984d(Context context, C8588e.b bVar, Resources resources, int i10, String str, int i11, int i12, C8591h.f fVar, Handler handler, boolean z10) {
        Typeface typefaceMo1997a;
        if (bVar instanceof C8588e.e) {
            C8588e.e eVar = (C8588e.e) bVar;
            Typeface typefaceM1989i = m1989i(eVar);
            if (typefaceM1989i != null) {
                if (fVar != null) {
                    fVar.m35395d(typefaceM1989i, handler);
                }
                f2023b.m47892e(m1986f(resources, i10, str, i11, i12), typefaceM1989i);
                return typefaceM1989i;
            }
            typefaceMo1997a = C11971g.m46426c(context, eVar.m35362b(), i12, !z10 ? fVar != null : eVar.m35361a() != 0, z10 ? eVar.m35364d() : -1, C8591h.f.m35393e(handler), new a(fVar));
        } else {
            typefaceMo1997a = f2022a.mo1997a(context, (C8588e.c) bVar, resources, i12);
            if (fVar != null) {
                if (typefaceMo1997a != null) {
                    fVar.m35395d(typefaceMo1997a, handler);
                } else {
                    fVar.m35394c(-3, handler);
                }
            }
        }
        if (typefaceMo1997a != null) {
            f2023b.m47892e(m1986f(resources, i10, str, i11, i12), typefaceMo1997a);
        }
        return typefaceMo1997a;
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m1985e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceMo2000d = f2022a.mo2000d(context, resources, i10, str, i12);
        if (typefaceMo2000d != null) {
            f2023b.m47892e(m1986f(resources, i10, str, i11, i12), typefaceMo2000d);
        }
        return typefaceMo2000d;
    }

    /* JADX INFO: renamed from: f */
    public static String m1986f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    /* JADX INFO: renamed from: g */
    public static Typeface m1987g(Resources resources, int i10, String str, int i11, int i12) {
        return f2023b.m47891d(m1986f(resources, i10, str, i11, i12));
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m1988h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static Typeface m1989i(C8588e.e eVar) {
        FontFamily fontFamilyBuild;
        Typeface typefaceM1988h;
        String strM35363c = eVar.m35363c();
        if (!TextUtils.isEmpty(strM35363c) && (typefaceM1988h = m1988h(strM35363c)) != null) {
            return typefaceM1988h;
        }
        List<C11969e> listM35362b = eVar.m35362b();
        if (listM35362b.size() == 1) {
            return m1988h(listM35362b.get(0).m46412h());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i10 = 0; i10 < listM35362b.size(); i10++) {
            if (m1988h(listM35362b.get(i10).m46412h()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilderM1978a = null;
        for (int i11 = 0; i11 < listM35362b.size(); i11++) {
            C11969e c11969e = listM35362b.get(i11);
            if (i11 == listM35362b.size() - 1 && TextUtils.isEmpty(c11969e.m46413i())) {
                customFallbackBuilderM1978a.setSystemFallback(c11969e.m46412h());
                break;
            }
            Font fontM1990j = m1990j(m1988h(c11969e.m46412h()));
            if (fontM1990j == null) {
                Log.w("TypefaceCompat", "Unable identify the primary font for " + c11969e.m46412h() + ". Falling back to provider font.");
                return null;
            }
            if (TextUtils.isEmpty(c11969e.m46413i())) {
                try {
                    C0349i.m1979a();
                    C0350j.m1980a();
                    fontFamilyBuild = C0347g.m1977a(C0346f.m1976a(fontM1990j).setFontVariationSettings(c11969e.m46413i()).build()).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            } else {
                fontFamilyBuild = C0347g.m1977a(fontM1990j).build();
            }
            if (customFallbackBuilderM1978a == null) {
                customFallbackBuilderM1978a = C0348h.m1978a(fontFamilyBuild);
            } else {
                customFallbackBuilderM1978a.addCustomFallback(fontFamilyBuild);
            }
        }
        return customFallbackBuilderM1978a.build();
    }

    /* JADX INFO: renamed from: j */
    public static Font m1990j(Typeface typeface) {
        if (f2024c == null) {
            f2024c = new Paint();
        }
        f2024c.setTextSize(10.0f);
        f2024c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f2024c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
