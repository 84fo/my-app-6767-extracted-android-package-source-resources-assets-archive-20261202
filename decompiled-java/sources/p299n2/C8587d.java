package p299n2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: n2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8587d {

    /* JADX INFO: renamed from: a */
    public final Shader f32827a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f32828b;

    /* JADX INFO: renamed from: c */
    public int f32829c;

    public C8587d(Shader shader, ColorStateList colorStateList, int i10) {
        this.f32827a = shader;
        this.f32828b = colorStateList;
        this.f32829c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C8587d m35332a(Resources resources, int i10, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m35335d(C8589f.m35366b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m35334c(C8586c.m35325b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: b */
    public static C8587d m35333b(int i10) {
        return new C8587d(null, null, i10);
    }

    /* JADX INFO: renamed from: c */
    public static C8587d m35334c(ColorStateList colorStateList) {
        return new C8587d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: d */
    public static C8587d m35335d(Shader shader) {
        return new C8587d(shader, null, 0);
    }

    /* JADX INFO: renamed from: g */
    public static C8587d m35336g(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m35332a(resources, i10, theme);
        } catch (Exception e10) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m35337e() {
        return this.f32829c;
    }

    /* JADX INFO: renamed from: f */
    public Shader m35338f() {
        return this.f32827a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m35339h() {
        return this.f32827a != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m35340i() {
        ColorStateList colorStateList;
        return this.f32827a == null && (colorStateList = this.f32828b) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public boolean m35341j(int[] iArr) {
        if (!m35340i()) {
            return false;
        }
        ColorStateList colorStateList = this.f32828b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f32829c) {
            return false;
        }
        this.f32829c = colorForState;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public void m35342k(int i10) {
        this.f32829c = i10;
    }

    /* JADX INFO: renamed from: l */
    public boolean m35343l() {
        return m35339h() || this.f32829c != 0;
    }
}
