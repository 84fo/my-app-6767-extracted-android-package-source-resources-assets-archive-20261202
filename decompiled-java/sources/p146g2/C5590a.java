package p146g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: loaded from: classes.dex */
public class C5590a {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f21889a;

    /* JADX INFO: renamed from: b */
    public C0320c f21890b;

    /* JADX INFO: renamed from: c */
    public int f21891c = -1;

    /* JADX INFO: renamed from: d */
    public int f21892d = -1;

    /* JADX INFO: renamed from: e */
    public SparseArray<a> f21893e = new SparseArray<>();

    /* JADX INFO: renamed from: f */
    public SparseArray<C0320c> f21894f = new SparseArray<>();

    /* JADX INFO: renamed from: g2.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f21895a;

        /* JADX INFO: renamed from: b */
        public ArrayList<b> f21896b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public int f21897c;

        /* JADX INFO: renamed from: d */
        public C0320c f21898d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f21897c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C5593d.f22032P6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22040Q6) {
                    this.f21895a = typedArrayObtainStyledAttributes.getResourceId(index, this.f21895a);
                } else if (index == C5593d.f22048R6) {
                    this.f21897c = typedArrayObtainStyledAttributes.getResourceId(index, this.f21897c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f21897c);
                    context.getResources().getResourceName(this.f21897c);
                    if ("layout".equals(resourceTypeName)) {
                        C0320c c0320c = new C0320c();
                        this.f21898d = c0320c;
                        c0320c.m1752e(context, this.f21897c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public void m25500a(b bVar) {
            this.f21896b.add(bVar);
        }

        /* JADX INFO: renamed from: b */
        public int m25501b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f21896b.size(); i10++) {
                if (this.f21896b.get(i10).m25502a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: g2.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public float f21899a;

        /* JADX INFO: renamed from: b */
        public float f21900b;

        /* JADX INFO: renamed from: c */
        public float f21901c;

        /* JADX INFO: renamed from: d */
        public float f21902d;

        /* JADX INFO: renamed from: e */
        public int f21903e;

        /* JADX INFO: renamed from: f */
        public C0320c f21904f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f21899a = Float.NaN;
            this.f21900b = Float.NaN;
            this.f21901c = Float.NaN;
            this.f21902d = Float.NaN;
            this.f21903e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C5593d.f22193i7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22202j7) {
                    this.f21903e = typedArrayObtainStyledAttributes.getResourceId(index, this.f21903e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f21903e);
                    context.getResources().getResourceName(this.f21903e);
                    if ("layout".equals(resourceTypeName)) {
                        C0320c c0320c = new C0320c();
                        this.f21904f = c0320c;
                        c0320c.m1752e(context, this.f21903e);
                    }
                } else if (index == C5593d.f22211k7) {
                    this.f21902d = typedArrayObtainStyledAttributes.getDimension(index, this.f21902d);
                } else if (index == C5593d.f22220l7) {
                    this.f21900b = typedArrayObtainStyledAttributes.getDimension(index, this.f21900b);
                } else if (index == C5593d.f22229m7) {
                    this.f21901c = typedArrayObtainStyledAttributes.getDimension(index, this.f21901c);
                } else if (index == C5593d.f22238n7) {
                    this.f21899a = typedArrayObtainStyledAttributes.getDimension(index, this.f21899a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public boolean m25502a(float f10, float f11) {
            if (!Float.isNaN(this.f21899a) && f10 < this.f21899a) {
                return false;
            }
            if (!Float.isNaN(this.f21900b) && f11 < this.f21900b) {
                return false;
            }
            if (Float.isNaN(this.f21901c) || f10 <= this.f21901c) {
                return Float.isNaN(this.f21902d) || f11 <= this.f21902d;
            }
            return false;
        }
    }

    public C5590a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f21889a = constraintLayout;
        m25496a(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m25496a(Context context, int i10) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m25497b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                a aVar2 = new a(context, xml);
                                this.f21893e.put(aVar2.f21895a, aVar2);
                                aVar = aVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.m25500a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i10, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i10, e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25497b(Context context, XmlPullParser xmlPullParser) {
        C0320c c0320c = new C0320c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c0320c.m1768u(context, xmlPullParser);
                this.f21894f.put(identifier, c0320c);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25498c(AbstractC5591b abstractC5591b) {
    }

    /* JADX INFO: renamed from: d */
    public void m25499d(int i10, float f10, float f11) {
        int iM25501b;
        int i11 = this.f21891c;
        if (i11 == i10) {
            a aVarValueAt = i10 == -1 ? this.f21893e.valueAt(0) : this.f21893e.get(i11);
            int i12 = this.f21892d;
            if ((i12 == -1 || !aVarValueAt.f21896b.get(i12).m25502a(f10, f11)) && this.f21892d != (iM25501b = aVarValueAt.m25501b(f10, f11))) {
                C0320c c0320c = iM25501b == -1 ? this.f21890b : aVarValueAt.f21896b.get(iM25501b).f21904f;
                if (iM25501b != -1) {
                    int i13 = aVarValueAt.f21896b.get(iM25501b).f21903e;
                }
                if (c0320c == null) {
                    return;
                }
                this.f21892d = iM25501b;
                c0320c.m1750c(this.f21889a);
                return;
            }
            return;
        }
        this.f21891c = i10;
        a aVar = this.f21893e.get(i10);
        int iM25501b2 = aVar.m25501b(f10, f11);
        C0320c c0320c2 = iM25501b2 == -1 ? aVar.f21898d : aVar.f21896b.get(iM25501b2).f21904f;
        if (iM25501b2 != -1) {
            int i14 = aVar.f21896b.get(iM25501b2).f21903e;
        }
        if (c0320c2 != null) {
            this.f21892d = iM25501b2;
            c0320c2.m1750c(this.f21889a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
    }
}
