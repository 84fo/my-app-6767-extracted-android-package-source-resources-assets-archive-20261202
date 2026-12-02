package p309nh;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.TextView;
import bh.C1309t0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import p340ok.C9706d;
import p340ok.C9718n;
import p340ok.C9721q;
import tg.C11375a;
import uk.C11748c;

/* JADX INFO: renamed from: nh.e */
/* JADX INFO: loaded from: classes2.dex */
public class C8720e {

    /* JADX INFO: renamed from: a */
    public static Map<Integer, Pair<String, Float>> f33216a;

    /* JADX INFO: renamed from: nh.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Hashtable<String, Typeface> f33217a = new Hashtable<>();

        /* JADX INFO: renamed from: a */
        public static Typeface m35734a(String str, Context context) {
            Typeface typeface = f33217a.get(str);
            if (typeface != null) {
                return typeface;
            }
            if (C1336h.m7066a().mo7310i1()) {
                C9706d.m38909a(str);
            }
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str);
                f33217a.put(str, typefaceCreateFromAsset);
                return typefaceCreateFromAsset;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<Integer, Pair<String, Float>> m35728a(Context context) {
        try {
            HashMap map = new HashMap();
            if (C1336h.m7066a().mo7310i1()) {
                C9706d.m38909a("android/fonts/font-mappings.json");
            }
            C11375a c11375aM31300p = C9718n.m38937b().m31300p(new BufferedReader(new InputStreamReader(context.getAssets().open("android/fonts/font-mappings.json"))));
            c11375aM31300p.mo38747b();
            while (c11375aM31300p.mo38754p()) {
                String strMo38745N = BuildConfig.FLAVOR;
                c11375aM31300p.mo38748c();
                int iMo38759z = -1;
                float fMo38758y = 0.793f;
                while (c11375aM31300p.mo38754p()) {
                    String strMo38739E = c11375aM31300p.mo38739E();
                    if (strMo38739E.equals("enum")) {
                        iMo38759z = c11375aM31300p.mo38759z();
                    } else if (strMo38739E.equals("font")) {
                        strMo38745N = c11375aM31300p.mo38745N();
                    } else if (strMo38739E.equals("fromRbxFontRatio")) {
                        fMo38758y = (float) c11375aM31300p.mo38758y();
                    } else {
                        c11375aM31300p.mo38753n0();
                    }
                }
                map.put(Integer.valueOf(iMo38759z), Pair.create(strMo38745N, Float.valueOf(fMo38758y)));
                c11375aM31300p.mo38750h();
            }
            c11375aM31300p.mo38749g();
            return map;
        } catch (IOException e10) {
            C9721q.m38946f("rbx.glview.text", "Unable to parse mapping json", e10);
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m35729b(int i10, Context context) {
        if (f33216a == null) {
            f33216a = m35728a(context);
        }
        if (f33216a.containsKey(Integer.valueOf(i10))) {
            return ((Float) f33216a.get(Integer.valueOf(i10)).second).floatValue();
        }
        return 0.793f;
    }

    /* JADX INFO: renamed from: c */
    public static void m35730c(TextView textView, Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1309t0.f5633y0);
        String string = typedArrayObtainStyledAttributes.getString(C1309t0.f5635z0);
        if (string == null) {
            string = "SourceSansPro-Light.ttf";
        }
        m35731d(textView, context, string);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: d */
    public static void m35731d(TextView textView, Context context, String str) {
        if (str != null) {
            Typeface typefaceM35734a = a.m35734a("fonts/" + str, context);
            if (typefaceM35734a != null) {
                textView.setTypeface(typefaceM35734a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m35732e(TextView textView, Context context, int i10) {
        if (f33216a == null) {
            f33216a = m35728a(context);
        }
        if (f33216a.containsKey(Integer.valueOf(i10))) {
            return m35733f(textView, (String) f33216a.get(Integer.valueOf(i10)).first, context);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m35733f(TextView textView, String str, Context context) {
        if (str == null || !C11748c.m45475p().m45477j()) {
            return false;
        }
        Typeface typefaceM35734a = a.m35734a("content/fonts/" + str, context);
        if (typefaceM35734a != null) {
            textView.setTypeface(typefaceM35734a);
            return true;
        }
        C9721q.m38945e("rbx.glview.text", String.format("Attempting to load non-existant font: %s.", str));
        return false;
    }
}
