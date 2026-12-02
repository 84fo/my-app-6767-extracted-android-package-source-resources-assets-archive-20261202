package androidx.core.graphics;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import p495v2.C11971g;

/* JADX INFO: renamed from: androidx.core.graphics.p */
/* JADX INFO: loaded from: classes.dex */
public class C0356p extends C0355o {
    /* JADX INFO: renamed from: n */
    public static Typeface m2022n(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // androidx.core.graphics.C0355o
    /* JADX INFO: renamed from: l */
    public Font mo2021l(C11971g.b bVar) {
        Typeface typefaceM2022n;
        Font fontM1990j;
        String strM46435c = bVar.m46435c();
        if (strM46435c == null || (typefaceM2022n = m2022n(strM46435c)) == null || (fontM1990j = C0351k.m1990j(typefaceM2022n)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.m46438f())) {
            return fontM1990j;
        }
        try {
            return new Font.Builder(fontM1990j).setFontVariationSettings(bVar.m46438f()).build();
        } catch (IOException unused) {
            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
            return null;
        }
    }
}
