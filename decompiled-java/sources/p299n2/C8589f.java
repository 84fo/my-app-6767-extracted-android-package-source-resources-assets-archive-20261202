package p299n2;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import com.appsflyer.sdk_base.referrer.Payload;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p207j2.C6723g;

/* JADX INFO: renamed from: n2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8589f {
    /* JADX INFO: renamed from: a */
    public static a m35365a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static Shader m35366b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C6723g.f25959F);
        float fM35404f = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "startX", C6723g.f25968O, 0.0f);
        float fM35404f2 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "startY", C6723g.f25969P, 0.0f);
        float fM35404f3 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "endX", C6723g.f25970Q, 0.0f);
        float fM35404f4 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "endY", C6723g.f25971R, 0.0f);
        float fM35404f5 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "centerX", C6723g.f25963J, 0.0f);
        float fM35404f6 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "centerY", C6723g.f25964K, 0.0f);
        int iM35405g = C8594k.m35405g(typedArrayM35407i, xmlPullParser, Payload.TYPE, C6723g.f25962I, 0);
        int iM35400b = C8594k.m35400b(typedArrayM35407i, xmlPullParser, "startColor", C6723g.f25960G, 0);
        boolean zM35406h = C8594k.m35406h(xmlPullParser, "centerColor");
        int iM35400b2 = C8594k.m35400b(typedArrayM35407i, xmlPullParser, "centerColor", C6723g.f25967N, 0);
        int iM35400b3 = C8594k.m35400b(typedArrayM35407i, xmlPullParser, "endColor", C6723g.f25961H, 0);
        int iM35405g2 = C8594k.m35405g(typedArrayM35407i, xmlPullParser, "tileMode", C6723g.f25966M, 0);
        float fM35404f7 = C8594k.m35404f(typedArrayM35407i, xmlPullParser, "gradientRadius", C6723g.f25965L, 0.0f);
        typedArrayM35407i.recycle();
        a aVarM35365a = m35365a(m35367c(resources, xmlPullParser, attributeSet, theme), iM35400b, iM35400b3, zM35406h, iM35400b2);
        if (iM35405g != 1) {
            return iM35405g != 2 ? new LinearGradient(fM35404f, fM35404f2, fM35404f3, fM35404f4, aVarM35365a.f32841a, aVarM35365a.f32842b, m35368d(iM35405g2)) : new SweepGradient(fM35404f5, fM35404f6, aVarM35365a.f32841a, aVarM35365a.f32842b);
        }
        if (fM35404f7 > 0.0f) {
            return new RadialGradient(fM35404f5, fM35404f6, fM35404f7, aVarM35365a.f32841a, aVarM35365a.f32842b, m35368d(iM35405g2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: c */
    public static a m35367c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C6723g.f25972S);
                boolean zHasValue = typedArrayM35407i.hasValue(C6723g.f25973T);
                boolean zHasValue2 = typedArrayM35407i.hasValue(C6723g.f25974U);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM35407i.getColor(C6723g.f25973T, 0);
                float f10 = typedArrayM35407i.getFloat(C6723g.f25974U, 0.0f);
                typedArrayM35407i.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Shader.TileMode m35368d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: n2.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int[] f32841a;

        /* JADX INFO: renamed from: b */
        public final float[] f32842b;

        public a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f32841a = new int[size];
            this.f32842b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f32841a[i10] = list.get(i10).intValue();
                this.f32842b[i10] = list2.get(i10).floatValue();
            }
        }

        public a(int i10, int i11) {
            this.f32841a = new int[]{i10, i11};
            this.f32842b = new float[]{0.0f, 1.0f};
        }

        public a(int i10, int i11, int i12) {
            this.f32841a = new int[]{i10, i11, i12};
            this.f32842b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
