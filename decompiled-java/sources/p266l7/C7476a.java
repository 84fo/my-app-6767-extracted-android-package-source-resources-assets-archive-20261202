package p266l7;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p151g7.C5718b;
import p289m7.C7892c;
import p289m7.C7898i;
import p454t7.C11196e;

/* JADX INFO: renamed from: l7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7476a {

    /* JADX INFO: renamed from: d */
    public final AssetManager f28674d;

    /* JADX INFO: renamed from: a */
    public final C7898i<String> f28671a = new C7898i<>();

    /* JADX INFO: renamed from: b */
    public final Map<C7898i<String>, Typeface> f28672b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<String, Typeface> f28673c = new HashMap();

    /* JADX INFO: renamed from: e */
    public String f28675e = ".ttf";

    public C7476a(Drawable.Callback callback, C5718b c5718b) {
        if (callback instanceof View) {
            this.f28674d = ((View) callback).getContext().getAssets();
        } else {
            C11196e.m44056c("LottieDrawable must be inside of a view for images to work.");
            this.f28674d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m31173a(C7892c c7892c) {
        String strM32380a = c7892c.m32380a();
        Typeface typeface = this.f28673c.get(strM32380a);
        if (typeface != null) {
            return typeface;
        }
        c7892c.m32382c();
        c7892c.m32381b();
        if (c7892c.m32383d() != null) {
            return c7892c.m32383d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f28674d, "fonts/" + strM32380a + this.f28675e);
        this.f28673c.put(strM32380a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* JADX INFO: renamed from: b */
    public Typeface m31174b(C7892c c7892c) {
        this.f28671a.m32402b(c7892c.m32380a(), c7892c.m32382c());
        Typeface typeface = this.f28672b.get(this.f28671a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM31177e = m31177e(m31173a(c7892c), c7892c.m32382c());
        this.f28672b.put(this.f28671a, typefaceM31177e);
        return typefaceM31177e;
    }

    /* JADX INFO: renamed from: c */
    public void m31175c(String str) {
        this.f28675e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m31176d(C5718b c5718b) {
    }

    /* JADX INFO: renamed from: e */
    public final Typeface m31177e(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }
}
