package p299n2;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p089e.C3973j0;
import p207j2.C6723g;
import p495v2.C11969e;

/* JADX INFO: renamed from: n2.e */
/* JADX INFO: loaded from: classes.dex */
public class C8588e {

    /* JADX INFO: renamed from: n2.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m35353a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: renamed from: n2.e$b */
    public interface b {
    }

    /* JADX INFO: renamed from: n2.e$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final d[] f32830a;

        public c(d[] dVarArr) {
            this.f32830a = dVarArr;
        }

        /* JADX INFO: renamed from: a */
        public d[] m35354a() {
            return this.f32830a;
        }
    }

    /* JADX INFO: renamed from: n2.e$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f32831a;

        /* JADX INFO: renamed from: b */
        public final int f32832b;

        /* JADX INFO: renamed from: c */
        public final boolean f32833c;

        /* JADX INFO: renamed from: d */
        public final String f32834d;

        /* JADX INFO: renamed from: e */
        public final int f32835e;

        /* JADX INFO: renamed from: f */
        public final int f32836f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f32831a = str;
            this.f32832b = i10;
            this.f32833c = z10;
            this.f32834d = str2;
            this.f32835e = i11;
            this.f32836f = i12;
        }

        /* JADX INFO: renamed from: a */
        public String m35355a() {
            return this.f32831a;
        }

        /* JADX INFO: renamed from: b */
        public int m35356b() {
            return this.f32836f;
        }

        /* JADX INFO: renamed from: c */
        public int m35357c() {
            return this.f32835e;
        }

        /* JADX INFO: renamed from: d */
        public String m35358d() {
            return this.f32834d;
        }

        /* JADX INFO: renamed from: e */
        public int m35359e() {
            return this.f32832b;
        }

        /* JADX INFO: renamed from: f */
        public boolean m35360f() {
            return this.f32833c;
        }
    }

    /* JADX INFO: renamed from: n2.e$e */
    public static final class e implements b {

        /* JADX INFO: renamed from: a */
        public final List<C11969e> f32837a;

        /* JADX INFO: renamed from: b */
        public final int f32838b;

        /* JADX INFO: renamed from: c */
        public final int f32839c;

        /* JADX INFO: renamed from: d */
        public final String f32840d;

        public e(List<C11969e> list, int i10, int i11, String str) {
            this.f32837a = list;
            this.f32839c = i10;
            this.f32838b = i11;
            this.f32840d = str;
        }

        /* JADX INFO: renamed from: a */
        public int m35361a() {
            return this.f32839c;
        }

        /* JADX INFO: renamed from: b */
        public List<C11969e> m35362b() {
            return this.f32837a;
        }

        /* JADX INFO: renamed from: c */
        public String m35363c() {
            return this.f32840d;
        }

        /* JADX INFO: renamed from: d */
        public int m35364d() {
            return this.f32838b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m35344a(TypedArray typedArray, int i10) {
        return a.m35353a(typedArray, i10);
    }

    /* JADX INFO: renamed from: b */
    public static b m35345b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m35348e(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: c */
    public static List<List<byte[]>> m35346c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m35344a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(m35352i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m35352i(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public static C11969e m35347d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List<List<byte[]>> list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C6723g.f25955B);
        try {
            String string = typedArrayObtainAttributes.getString(C6723g.f25956C);
            String string2 = typedArrayObtainAttributes.getString(C6723g.f25957D);
            String string3 = typedArrayObtainAttributes.getString(C6723g.f25958E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                m35351h(xmlPullParser);
            }
            C11969e c11969e = new C11969e(str, str2, string, list, string2, string3);
            C3973j0.m20140a(typedArrayObtainAttributes);
            return c11969e;
        } catch (Throwable th2) {
            if (typedArrayObtainAttributes == null) {
                throw th2;
            }
            try {
                C3973j0.m20140a(typedArrayObtainAttributes);
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static b m35348e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m35349f(xmlPullParser, resources);
        }
        m35351h(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static b m35349f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C6723g.f25982h);
        String string = typedArrayObtainAttributes.getString(C6723g.f25983i);
        String string2 = typedArrayObtainAttributes.getString(C6723g.f25988n);
        String string3 = typedArrayObtainAttributes.getString(C6723g.f25989o);
        String string4 = typedArrayObtainAttributes.getString(C6723g.f25985k);
        int resourceId = typedArrayObtainAttributes.getResourceId(C6723g.f25984j, 0);
        int integer = typedArrayObtainAttributes.getInteger(C6723g.f25986l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(C6723g.f25987m, 500);
        String string5 = typedArrayObtainAttributes.getString(C6723g.f25990p);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m35350g(xmlPullParser, resources));
                    } else {
                        m35351h(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new c((d[]) arrayList.toArray(new d[0]));
        }
        List<List<byte[]>> listM35346c = m35346c(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(m35347d(xmlPullParser, resources, string, string2, listM35346c));
                } else {
                    m35351h(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new e(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new C11969e(string, string2, string3, listM35346c, null, null));
        if (string4 != null) {
            arrayList2.add(new C11969e(string, string2, string4, listM35346c, null, null));
        }
        return new e(arrayList2, integer, integer2, string5);
    }

    /* JADX INFO: renamed from: g */
    public static d m35350g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C6723g.f25991q);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C6723g.f26000z) ? C6723g.f26000z : C6723g.f25993s, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C6723g.f25998x) ? C6723g.f25998x : C6723g.f25994t, 0);
        int i11 = typedArrayObtainAttributes.hasValue(C6723g.f25954A) ? C6723g.f25954A : C6723g.f25995u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(C6723g.f25999y) ? C6723g.f25999y : C6723g.f25996v);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(C6723g.f25997w) ? C6723g.f25997w : C6723g.f25992r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m35351h(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public static void m35351h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static List<byte[]> m35352i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
