package p299n2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p207j2.C6717a;
import p207j2.C6723g;
import p435s2.C10875a;

/* JADX INFO: renamed from: n2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8586c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f32826a = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m35324a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m35325b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m35325b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m35328e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: c */
    public static TypedValue m35326c() {
        ThreadLocal<TypedValue> threadLocal = f32826a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m35327d(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m35324a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m35328e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i10 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM35369a = new int[20];
        int i11 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i10 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM35331h = m35331h(resources, theme, attributeSet, C6723g.f25976b);
                int resourceId = typedArrayM35331h.getResourceId(C6723g.f25977c, -1);
                if (resourceId == -1 || m35329f(resources, resourceId)) {
                    color = typedArrayM35331h.getColor(C6723g.f25977c, -65281);
                } else {
                    try {
                        color = m35324a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM35331h.getColor(C6723g.f25977c, -65281);
                    }
                }
                float f10 = 1.0f;
                if (typedArrayM35331h.hasValue(C6723g.f25978d)) {
                    f10 = typedArrayM35331h.getFloat(C6723g.f25978d, 1.0f);
                } else if (typedArrayM35331h.hasValue(C6723g.f25980f)) {
                    f10 = typedArrayM35331h.getFloat(C6723g.f25980f, 1.0f);
                }
                float f11 = (Build.VERSION.SDK_INT < 31 || !typedArrayM35331h.hasValue(C6723g.f25979e)) ? typedArrayM35331h.getFloat(C6723g.f25981g, -1.0f) : typedArrayM35331h.getFloat(C6723g.f25979e, -1.0f);
                typedArrayM35331h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i12 = 0;
                for (int i13 = 0; i13 < attributeCount; i13++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i13);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != C6717a.f25890a && attributeNameResource != C6717a.f25891b) {
                        int i14 = i12 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i13, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i12] = attributeNameResource;
                        i12 = i14;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i12);
                iArrM35369a = C8590g.m35369a(iArrM35369a, i11, m35330g(color, f10, f11));
                iArr = (int[][]) C8590g.m35370b(iArr, i11, iArrTrimStateSet);
                i11++;
            }
            i10 = 1;
        }
        int[] iArr3 = new int[i11];
        int[][] iArr4 = new int[i11][];
        System.arraycopy(iArrM35369a, 0, iArr3, 0, i11);
        System.arraycopy(iArr, 0, iArr4, 0, i11);
        return new ColorStateList(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m35329f(Resources resources, int i10) {
        TypedValue typedValueM35326c = m35326c();
        resources.getValue(i10, typedValueM35326c, true);
        int i11 = typedValueM35326c.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: g */
    public static int m35330g(int i10, float f10, float f11) {
        boolean z10 = f11 >= 0.0f && f11 <= 100.0f;
        if (f10 == 1.0f && !z10) {
            return i10;
        }
        int iM42897c = C10875a.m42897c((int) ((Color.alpha(i10) * f10) + 0.5f), 0, 255);
        if (z10) {
            C8584a c8584aM35301c = C8584a.m35301c(i10);
            i10 = C8584a.m35305m(c8584aM35301c.m35311j(), c8584aM35301c.m35310i(), f11);
        }
        return (i10 & 16777215) | (iM42897c << 24);
    }

    /* JADX INFO: renamed from: h */
    public static TypedArray m35331h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
