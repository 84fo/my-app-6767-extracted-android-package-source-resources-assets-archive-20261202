package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import p299n2.C8588e;
import p495v2.C11971g;

/* JADX INFO: renamed from: androidx.core.graphics.o */
/* JADX INFO: loaded from: classes.dex */
public class C0355o extends C0357q {
    /* JADX INFO: renamed from: m */
    public static int m2015m(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: a */
    public Typeface mo1997a(Context context, C8588e.c cVar, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (C8588e.d dVar : cVar.m35354a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, dVar.m35356b()).setWeight(dVar.m35359e()).setSlant(dVar.m35360f() ? 1 : 0).setTtcIndex(dVar.m35357c()).setFontVariationSettings(dVar.m35358d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m2017h(fontFamilyBuild, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: b */
    public Typeface mo1998b(Context context, CancellationSignal cancellationSignal, C11971g.b[] bVarArr, int i10) {
        try {
            FontFamily fontFamilyM2019j = m2019j(cancellationSignal, bVarArr, context.getContentResolver());
            if (fontFamilyM2019j == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM2019j).setStyle(m2017h(fontFamilyM2019j, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: c */
    public Typeface mo1999c(Context context, CancellationSignal cancellationSignal, List<C11971g.b[]> list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM2019j = m2019j(cancellationSignal, list.get(0), contentResolver);
            if (fontFamilyM2019j == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM2019j);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyM2019j2 = m2019j(cancellationSignal, list.get(i11), contentResolver);
                if (fontFamilyM2019j2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM2019j2);
                }
            }
            return customFallbackBuilder.setStyle(m2017h(fontFamilyM2019j, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: d */
    public Typeface mo2000d(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: g */
    public C11971g.b mo2016g(C11971g.b[] bVarArr, int i10) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    /* JADX INFO: renamed from: h */
    public final Font m2017h(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : 400, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM2015m = m2015m(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iM2015m2 = m2015m(fontStyle, font2.getStyle());
            if (iM2015m2 < iM2015m) {
                font = font2;
                iM2015m = iM2015m2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: i */
    public final Font m2018i(CancellationSignal cancellationSignal, C11971g.b bVar, ContentResolver contentResolver) {
        return bVar.m46441i() ? mo2021l(bVar) : m2020k(cancellationSignal, bVar, contentResolver);
    }

    /* JADX INFO: renamed from: j */
    public FontFamily m2019j(CancellationSignal cancellationSignal, C11971g.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (C11971g.b bVar : bVarArr) {
            Font fontM2018i = m2018i(cancellationSignal, bVar, contentResolver);
            if (fontM2018i != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontM2018i);
                } else {
                    builder.addFont(fontM2018i);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: k */
    public final Font m2020k(CancellationSignal cancellationSignal, C11971g.b bVar, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.m46437e(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.m46439g()).setSlant(bVar.m46440h() ? 1 : 0).setTtcIndex(bVar.m46436d());
                if (!TextUtils.isEmpty(bVar.m46438f())) {
                    ttcIndex.setFontVariationSettings(bVar.m46438f());
                }
                Font fontBuild = ttcIndex.build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return fontBuild;
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public Font mo2021l(C11971g.b bVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
