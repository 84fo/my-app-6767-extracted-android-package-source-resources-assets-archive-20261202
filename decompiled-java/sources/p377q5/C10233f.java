package p377q5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0345e;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p299n2.C8587d;
import p299n2.C8591h;
import p299n2.C8594k;
import p374q2.C10220a;
import p519w1.C12396a;

/* JADX INFO: renamed from: q5.f */
/* JADX INFO: loaded from: classes.dex */
public class C10233f extends AbstractC10232e {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f38585k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public h f38586b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f38587c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f38588d;

    /* JADX INFO: renamed from: e */
    public boolean f38589e;

    /* JADX INFO: renamed from: f */
    public boolean f38590f;

    /* JADX INFO: renamed from: g */
    public Drawable.ConstantState f38591g;

    /* JADX INFO: renamed from: h */
    public final float[] f38592h;

    /* JADX INFO: renamed from: i */
    public final Matrix f38593i;

    /* JADX INFO: renamed from: j */
    public final Rect f38594j;

    /* JADX INFO: renamed from: q5.f$b */
    public static class b extends f {
        public b() {
        }

        /* JADX INFO: renamed from: f */
        private void m40999f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f38621b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f38620a = C0345e.m1960d(string2);
            }
            this.f38622c = C8594k.m35405g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // p377q5.C10233f.f
        /* JADX INFO: renamed from: c */
        public boolean mo41000c() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m41001e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C8594k.m35406h(xmlPullParser, "pathData")) {
                TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C10228a.f38558d);
                m40999f(typedArrayM35407i, xmlPullParser);
                typedArrayM35407i.recycle();
            }
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: renamed from: q5.f$e */
    public static abstract class e {
        public e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo41002a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo41003b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q5.f$h */
    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public int f38641a;

        /* JADX INFO: renamed from: b */
        public g f38642b;

        /* JADX INFO: renamed from: c */
        public ColorStateList f38643c;

        /* JADX INFO: renamed from: d */
        public PorterDuff.Mode f38644d;

        /* JADX INFO: renamed from: e */
        public boolean f38645e;

        /* JADX INFO: renamed from: f */
        public Bitmap f38646f;

        /* JADX INFO: renamed from: g */
        public ColorStateList f38647g;

        /* JADX INFO: renamed from: h */
        public PorterDuff.Mode f38648h;

        /* JADX INFO: renamed from: i */
        public int f38649i;

        /* JADX INFO: renamed from: j */
        public boolean f38650j;

        /* JADX INFO: renamed from: k */
        public boolean f38651k;

        /* JADX INFO: renamed from: l */
        public Paint f38652l;

        public h(h hVar) {
            this.f38643c = null;
            this.f38644d = C10233f.f38585k;
            if (hVar != null) {
                this.f38641a = hVar.f38641a;
                g gVar = new g(hVar.f38642b);
                this.f38642b = gVar;
                if (hVar.f38642b.f38629e != null) {
                    gVar.f38629e = new Paint(hVar.f38642b.f38629e);
                }
                if (hVar.f38642b.f38628d != null) {
                    this.f38642b.f38628d = new Paint(hVar.f38642b.f38628d);
                }
                this.f38643c = hVar.f38643c;
                this.f38644d = hVar.f38644d;
                this.f38645e = hVar.f38645e;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m41019a(int i10, int i11) {
            return i10 == this.f38646f.getWidth() && i11 == this.f38646f.getHeight();
        }

        /* JADX INFO: renamed from: b */
        public boolean m41020b() {
            return !this.f38651k && this.f38647g == this.f38643c && this.f38648h == this.f38644d && this.f38650j == this.f38645e && this.f38649i == this.f38642b.getRootAlpha();
        }

        /* JADX INFO: renamed from: c */
        public void m41021c(int i10, int i11) {
            if (this.f38646f == null || !m41019a(i10, i11)) {
                this.f38646f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f38651k = true;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m41022d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f38646f, (Rect) null, rect, m41023e(colorFilter));
        }

        /* JADX INFO: renamed from: e */
        public Paint m41023e(ColorFilter colorFilter) {
            if (!m41024f() && colorFilter == null) {
                return null;
            }
            if (this.f38652l == null) {
                Paint paint = new Paint();
                this.f38652l = paint;
                paint.setFilterBitmap(true);
            }
            this.f38652l.setAlpha(this.f38642b.getRootAlpha());
            this.f38652l.setColorFilter(colorFilter);
            return this.f38652l;
        }

        /* JADX INFO: renamed from: f */
        public boolean m41024f() {
            return this.f38642b.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: g */
        public boolean m41025g() {
            return this.f38642b.m41017f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38641a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m41026h(int[] iArr) {
            boolean zM41018g = this.f38642b.m41018g(iArr);
            this.f38651k |= zM41018g;
            return zM41018g;
        }

        /* JADX INFO: renamed from: i */
        public void m41027i() {
            this.f38647g = this.f38643c;
            this.f38648h = this.f38644d;
            this.f38649i = this.f38642b.getRootAlpha();
            this.f38650j = this.f38645e;
            this.f38651k = false;
        }

        /* JADX INFO: renamed from: j */
        public void m41028j(int i10, int i11) {
            this.f38646f.eraseColor(0);
            this.f38642b.m41013b(new Canvas(this.f38646f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new C10233f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new C10233f(this);
        }

        public h() {
            this.f38643c = null;
            this.f38644d = C10233f.f38585k;
            this.f38642b = new g();
        }
    }

    public C10233f() {
        this.f38590f = true;
        this.f38592h = new float[9];
        this.f38593i = new Matrix();
        this.f38594j = new Rect();
        this.f38586b = new h();
    }

    /* JADX INFO: renamed from: a */
    public static int m40990a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static C10233f m40991b(@NonNull Resources resources, int i10, Resources.Theme theme) {
        C10233f c10233f = new C10233f();
        c10233f.f38584a = C8591h.m35376e(resources, i10, theme);
        c10233f.f38591g = new i(c10233f.f38584a.getConstantState());
        return c10233f;
    }

    /* JADX INFO: renamed from: f */
    public static PorterDuff.Mode m40992f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    /* JADX INFO: renamed from: c */
    public Object m40993c(String str) {
        return this.f38586b.f38642b.f38640p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f38584a;
        if (drawable == null) {
            return false;
        }
        C10220a.m40939b(drawable);
        return false;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public final void m40994d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f38586b;
        g gVar = hVar.f38642b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f38632h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.m41006g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f38608b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f38640p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f38641a = cVar.f38623d | hVar.f38641a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.m41001e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f38608b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f38640p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f38641a = bVar.f38623d | hVar.f38641a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.m41008c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f38608b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f38640p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f38641a = dVar2.f38617k | hVar.f38641a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f38594j);
        if (this.f38594j.width() <= 0 || this.f38594j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f38588d;
        if (colorFilter == null) {
            colorFilter = this.f38587c;
        }
        canvas.getMatrix(this.f38593i);
        this.f38593i.getValues(this.f38592h);
        float fAbs = Math.abs(this.f38592h[0]);
        float fAbs2 = Math.abs(this.f38592h[4]);
        float fAbs3 = Math.abs(this.f38592h[1]);
        float fAbs4 = Math.abs(this.f38592h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f38594j.width() * fAbs);
        int iHeight = (int) (this.f38594j.height() * fAbs2);
        int iMin = Math.min(Barcode.FORMAT_PDF417, iWidth);
        int iMin2 = Math.min(Barcode.FORMAT_PDF417, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f38594j;
        canvas.translate(rect.left, rect.top);
        if (m40995e()) {
            canvas.translate(this.f38594j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f38594j.offsetTo(0, 0);
        this.f38586b.m41021c(iMin, iMin2);
        if (!this.f38590f) {
            this.f38586b.m41028j(iMin, iMin2);
        } else if (!this.f38586b.m41020b()) {
            this.f38586b.m41028j(iMin, iMin2);
            this.f38586b.m41027i();
        }
        this.f38586b.m41022d(canvas, colorFilter, this.f38594j);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m40995e() {
        return isAutoMirrored() && C10220a.m40943f(this) == 1;
    }

    /* JADX INFO: renamed from: g */
    public void m40996g(boolean z10) {
        this.f38590f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40941d(drawable) : this.f38586b.f38642b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f38586b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40942e(drawable) : this.f38588d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f38584a != null) {
            return new i(this.f38584a.getConstantState());
        }
        this.f38586b.f38641a = getChangingConfigurations();
        return this.f38586b;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f38586b.f38642b.f38634j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f38586b.f38642b.f38633i;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: renamed from: h */
    public final void m40997h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f38586b;
        g gVar = hVar.f38642b;
        hVar.f38644d = m40992f(C8594k.m35405g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM35401c = C8594k.m35401c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM35401c != null) {
            hVar.f38643c = colorStateListM35401c;
        }
        hVar.f38645e = C8594k.m35399a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f38645e);
        gVar.f38635k = C8594k.m35404f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f38635k);
        float fM35404f = C8594k.m35404f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f38636l);
        gVar.f38636l = fM35404f;
        if (gVar.f38635k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM35404f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f38633i = typedArray.getDimension(3, gVar.f38633i);
        float dimension = typedArray.getDimension(2, gVar.f38634j);
        gVar.f38634j = dimension;
        if (gVar.f38633i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(C8594k.m35404f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f38638n = string;
            gVar.f38640p.put(string, gVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter m40998i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40945h(drawable) : this.f38586b.f38645e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f38586b;
        if (hVar == null) {
            return false;
        }
        if (hVar.m41025g()) {
            return true;
        }
        ColorStateList colorStateList = this.f38586b.f38643c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f38589e && super.mutate() == this) {
            this.f38586b = new h(this.f38586b);
            this.f38589e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f38586b;
        ColorStateList colorStateList = hVar.f38643c;
        if (colorStateList == null || (mode = hVar.f38644d) == null) {
            z10 = false;
        } else {
            this.f38587c = m40998i(this.f38587c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.m41025g() || !hVar.m41026h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f38586b.f38642b.getRootAlpha() != i10) {
            this.f38586b.f38642b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40947j(drawable, z10);
        } else {
            this.f38586b.f38645e = z10;
        }
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40951n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40952o(drawable, colorStateList);
            return;
        }
        h hVar = this.f38586b;
        if (hVar.f38643c != colorStateList) {
            hVar.f38643c = colorStateList;
            this.f38587c = m40998i(this.f38587c, colorStateList, hVar.f38644d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40953p(drawable, mode);
            return;
        }
        h hVar = this.f38586b;
        if (hVar.f38644d != mode) {
            hVar.f38644d = mode;
            this.f38587c = m40998i(this.f38587c, hVar.f38643c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: q5.f$i */
    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f38653a;

        public i(Drawable.ConstantState constantState) {
            this.f38653a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f38653a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38653a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C10233f c10233f = new C10233f();
            c10233f.f38584a = (VectorDrawable) this.f38653a.newDrawable();
            return c10233f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C10233f c10233f = new C10233f();
            c10233f.f38584a = (VectorDrawable) this.f38653a.newDrawable(resources);
            return c10233f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C10233f c10233f = new C10233f();
            c10233f.f38584a = (VectorDrawable) this.f38653a.newDrawable(resources, theme);
            return c10233f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f38588d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: q5.f$f */
    public static abstract class f extends e {

        /* JADX INFO: renamed from: a */
        public C0345e.b[] f38620a;

        /* JADX INFO: renamed from: b */
        public String f38621b;

        /* JADX INFO: renamed from: c */
        public int f38622c;

        /* JADX INFO: renamed from: d */
        public int f38623d;

        public f() {
            super();
            this.f38620a = null;
            this.f38622c = 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo41000c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m41011d(Path path) {
            path.reset();
            C0345e.b[] bVarArr = this.f38620a;
            if (bVarArr != null) {
                C0345e.b.m1975h(bVarArr, path);
            }
        }

        public C0345e.b[] getPathData() {
            return this.f38620a;
        }

        public String getPathName() {
            return this.f38621b;
        }

        public void setPathData(C0345e.b[] bVarArr) {
            if (C0345e.m1958b(this.f38620a, bVarArr)) {
                C0345e.m1967k(this.f38620a, bVarArr);
            } else {
                this.f38620a = C0345e.m1962f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f38620a = null;
            this.f38622c = 0;
            this.f38621b = fVar.f38621b;
            this.f38623d = fVar.f38623d;
            this.f38620a = C0345e.m1962f(fVar.f38620a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40944g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f38586b;
        hVar.f38642b = new g();
        TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C10228a.f38555a);
        m40997h(typedArrayM35407i, xmlPullParser, theme);
        typedArrayM35407i.recycle();
        hVar.f38641a = getChangingConfigurations();
        hVar.f38651k = true;
        m40994d(resources, xmlPullParser, attributeSet, theme);
        this.f38587c = m40998i(this.f38587c, hVar.f38643c, hVar.f38644d);
    }

    public C10233f(@NonNull h hVar) {
        this.f38590f = true;
        this.f38592h = new float[9];
        this.f38593i = new Matrix();
        this.f38594j = new Rect();
        this.f38586b = hVar;
        this.f38587c = m40998i(this.f38587c, hVar.f38643c, hVar.f38644d);
    }

    /* JADX INFO: renamed from: q5.f$c */
    public static class c extends f {

        /* JADX INFO: renamed from: e */
        public int[] f38595e;

        /* JADX INFO: renamed from: f */
        public C8587d f38596f;

        /* JADX INFO: renamed from: g */
        public float f38597g;

        /* JADX INFO: renamed from: h */
        public C8587d f38598h;

        /* JADX INFO: renamed from: i */
        public float f38599i;

        /* JADX INFO: renamed from: j */
        public float f38600j;

        /* JADX INFO: renamed from: k */
        public float f38601k;

        /* JADX INFO: renamed from: l */
        public float f38602l;

        /* JADX INFO: renamed from: m */
        public float f38603m;

        /* JADX INFO: renamed from: n */
        public Paint.Cap f38604n;

        /* JADX INFO: renamed from: o */
        public Paint.Join f38605o;

        /* JADX INFO: renamed from: p */
        public float f38606p;

        public c() {
            this.f38597g = 0.0f;
            this.f38599i = 1.0f;
            this.f38600j = 1.0f;
            this.f38601k = 0.0f;
            this.f38602l = 1.0f;
            this.f38603m = 0.0f;
            this.f38604n = Paint.Cap.BUTT;
            this.f38605o = Paint.Join.MITER;
            this.f38606p = 4.0f;
        }

        @Override // p377q5.C10233f.e
        /* JADX INFO: renamed from: a */
        public boolean mo41002a() {
            return this.f38598h.m35340i() || this.f38596f.m35340i();
        }

        @Override // p377q5.C10233f.e
        /* JADX INFO: renamed from: b */
        public boolean mo41003b(int[] iArr) {
            return this.f38596f.m35341j(iArr) | this.f38598h.m35341j(iArr);
        }

        /* JADX INFO: renamed from: e */
        public final Paint.Cap m41004e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* JADX INFO: renamed from: f */
        public final Paint.Join m41005f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: g */
        public void m41006g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C10228a.f38557c);
            m41007h(typedArrayM35407i, xmlPullParser, theme);
            typedArrayM35407i.recycle();
        }

        public float getFillAlpha() {
            return this.f38600j;
        }

        public int getFillColor() {
            return this.f38598h.m35337e();
        }

        public float getStrokeAlpha() {
            return this.f38599i;
        }

        public int getStrokeColor() {
            return this.f38596f.m35337e();
        }

        public float getStrokeWidth() {
            return this.f38597g;
        }

        public float getTrimPathEnd() {
            return this.f38602l;
        }

        public float getTrimPathOffset() {
            return this.f38603m;
        }

        public float getTrimPathStart() {
            return this.f38601k;
        }

        /* JADX INFO: renamed from: h */
        public final void m41007h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f38595e = null;
            if (C8594k.m35406h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f38621b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f38620a = C0345e.m1960d(string2);
                }
                this.f38598h = C8594k.m35403e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f38600j = C8594k.m35404f(typedArray, xmlPullParser, "fillAlpha", 12, this.f38600j);
                this.f38604n = m41004e(C8594k.m35405g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f38604n);
                this.f38605o = m41005f(C8594k.m35405g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f38605o);
                this.f38606p = C8594k.m35404f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f38606p);
                this.f38596f = C8594k.m35403e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f38599i = C8594k.m35404f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f38599i);
                this.f38597g = C8594k.m35404f(typedArray, xmlPullParser, "strokeWidth", 4, this.f38597g);
                this.f38602l = C8594k.m35404f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f38602l);
                this.f38603m = C8594k.m35404f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f38603m);
                this.f38601k = C8594k.m35404f(typedArray, xmlPullParser, "trimPathStart", 5, this.f38601k);
                this.f38622c = C8594k.m35405g(typedArray, xmlPullParser, "fillType", 13, this.f38622c);
            }
        }

        public void setFillAlpha(float f10) {
            this.f38600j = f10;
        }

        public void setFillColor(int i10) {
            this.f38598h.m35342k(i10);
        }

        public void setStrokeAlpha(float f10) {
            this.f38599i = f10;
        }

        public void setStrokeColor(int i10) {
            this.f38596f.m35342k(i10);
        }

        public void setStrokeWidth(float f10) {
            this.f38597g = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f38602l = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f38603m = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f38601k = f10;
        }

        public c(c cVar) {
            super(cVar);
            this.f38597g = 0.0f;
            this.f38599i = 1.0f;
            this.f38600j = 1.0f;
            this.f38601k = 0.0f;
            this.f38602l = 1.0f;
            this.f38603m = 0.0f;
            this.f38604n = Paint.Cap.BUTT;
            this.f38605o = Paint.Join.MITER;
            this.f38606p = 4.0f;
            this.f38595e = cVar.f38595e;
            this.f38596f = cVar.f38596f;
            this.f38597g = cVar.f38597g;
            this.f38599i = cVar.f38599i;
            this.f38598h = cVar.f38598h;
            this.f38622c = cVar.f38622c;
            this.f38600j = cVar.f38600j;
            this.f38601k = cVar.f38601k;
            this.f38602l = cVar.f38602l;
            this.f38603m = cVar.f38603m;
            this.f38604n = cVar.f38604n;
            this.f38605o = cVar.f38605o;
            this.f38606p = cVar.f38606p;
        }
    }

    /* JADX INFO: renamed from: q5.f$g */
    public static class g {

        /* JADX INFO: renamed from: q */
        public static final Matrix f38624q = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Path f38625a;

        /* JADX INFO: renamed from: b */
        public final Path f38626b;

        /* JADX INFO: renamed from: c */
        public final Matrix f38627c;

        /* JADX INFO: renamed from: d */
        public Paint f38628d;

        /* JADX INFO: renamed from: e */
        public Paint f38629e;

        /* JADX INFO: renamed from: f */
        public PathMeasure f38630f;

        /* JADX INFO: renamed from: g */
        public int f38631g;

        /* JADX INFO: renamed from: h */
        public final d f38632h;

        /* JADX INFO: renamed from: i */
        public float f38633i;

        /* JADX INFO: renamed from: j */
        public float f38634j;

        /* JADX INFO: renamed from: k */
        public float f38635k;

        /* JADX INFO: renamed from: l */
        public float f38636l;

        /* JADX INFO: renamed from: m */
        public int f38637m;

        /* JADX INFO: renamed from: n */
        public String f38638n;

        /* JADX INFO: renamed from: o */
        public Boolean f38639o;

        /* JADX INFO: renamed from: p */
        public final C12396a<String, Object> f38640p;

        public g() {
            this.f38627c = new Matrix();
            this.f38633i = 0.0f;
            this.f38634j = 0.0f;
            this.f38635k = 0.0f;
            this.f38636l = 0.0f;
            this.f38637m = 255;
            this.f38638n = null;
            this.f38639o = null;
            this.f38640p = new C12396a<>();
            this.f38632h = new d();
            this.f38625a = new Path();
            this.f38626b = new Path();
        }

        /* JADX INFO: renamed from: a */
        public static float m41012a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        /* JADX INFO: renamed from: b */
        public void m41013b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            m41014c(this.f38632h, f38624q, canvas, i10, i11, colorFilter);
        }

        /* JADX INFO: renamed from: c */
        public final void m41014c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f38607a.set(matrix);
            dVar2.f38607a.preConcat(dVar2.f38616j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f38608b.size()) {
                e eVar = dVar2.f38608b.get(i12);
                if (eVar instanceof d) {
                    m41014c((d) eVar, dVar2.f38607a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    m41015d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: d */
        public final void m41015d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f38635k;
            float f11 = i11 / this.f38636l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f38607a;
            this.f38627c.set(matrix);
            this.f38627c.postScale(f10, f11);
            float fM41016e = m41016e(matrix);
            if (fM41016e == 0.0f) {
                return;
            }
            fVar.m41011d(this.f38625a);
            Path path = this.f38625a;
            this.f38626b.reset();
            if (fVar.mo41000c()) {
                this.f38626b.setFillType(fVar.f38622c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f38626b.addPath(path, this.f38627c);
                canvas.clipPath(this.f38626b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f38601k;
            if (f12 != 0.0f || cVar.f38602l != 1.0f) {
                float f13 = cVar.f38603m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f38602l + f13) % 1.0f;
                if (this.f38630f == null) {
                    this.f38630f = new PathMeasure();
                }
                this.f38630f.setPath(this.f38625a, false);
                float length = this.f38630f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f38630f.getSegment(f16, length, path, true);
                    this.f38630f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f38630f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f38626b.addPath(path, this.f38627c);
            if (cVar.f38598h.m35343l()) {
                C8587d c8587d = cVar.f38598h;
                if (this.f38629e == null) {
                    Paint paint = new Paint(1);
                    this.f38629e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f38629e;
                if (c8587d.m35339h()) {
                    Shader shaderM35338f = c8587d.m35338f();
                    shaderM35338f.setLocalMatrix(this.f38627c);
                    paint2.setShader(shaderM35338f);
                    paint2.setAlpha(Math.round(cVar.f38600j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C10233f.m40990a(c8587d.m35337e(), cVar.f38600j));
                }
                paint2.setColorFilter(colorFilter);
                this.f38626b.setFillType(cVar.f38622c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f38626b, paint2);
            }
            if (cVar.f38596f.m35343l()) {
                C8587d c8587d2 = cVar.f38596f;
                if (this.f38628d == null) {
                    Paint paint3 = new Paint(1);
                    this.f38628d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f38628d;
                Paint.Join join = cVar.f38605o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f38604n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f38606p);
                if (c8587d2.m35339h()) {
                    Shader shaderM35338f2 = c8587d2.m35338f();
                    shaderM35338f2.setLocalMatrix(this.f38627c);
                    paint4.setShader(shaderM35338f2);
                    paint4.setAlpha(Math.round(cVar.f38599i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(C10233f.m40990a(c8587d2.m35337e(), cVar.f38599i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f38597g * fMin * fM41016e);
                canvas.drawPath(this.f38626b, paint4);
            }
        }

        /* JADX INFO: renamed from: e */
        public final float m41016e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM41012a = m41012a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM41012a) / fMax;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: f */
        public boolean m41017f() {
            if (this.f38639o == null) {
                this.f38639o = Boolean.valueOf(this.f38632h.mo41002a());
            }
            return this.f38639o.booleanValue();
        }

        /* JADX INFO: renamed from: g */
        public boolean m41018g(int[] iArr) {
            return this.f38632h.mo41003b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f38637m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f38637m = i10;
        }

        public g(g gVar) {
            this.f38627c = new Matrix();
            this.f38633i = 0.0f;
            this.f38634j = 0.0f;
            this.f38635k = 0.0f;
            this.f38636l = 0.0f;
            this.f38637m = 255;
            this.f38638n = null;
            this.f38639o = null;
            C12396a<String, Object> c12396a = new C12396a<>();
            this.f38640p = c12396a;
            this.f38632h = new d(gVar.f38632h, c12396a);
            this.f38625a = new Path(gVar.f38625a);
            this.f38626b = new Path(gVar.f38626b);
            this.f38633i = gVar.f38633i;
            this.f38634j = gVar.f38634j;
            this.f38635k = gVar.f38635k;
            this.f38636l = gVar.f38636l;
            this.f38631g = gVar.f38631g;
            this.f38637m = gVar.f38637m;
            this.f38638n = gVar.f38638n;
            String str = gVar.f38638n;
            if (str != null) {
                c12396a.put(str, this);
            }
            this.f38639o = gVar.f38639o;
        }
    }

    /* JADX INFO: renamed from: q5.f$d */
    public static class d extends e {

        /* JADX INFO: renamed from: a */
        public final Matrix f38607a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<e> f38608b;

        /* JADX INFO: renamed from: c */
        public float f38609c;

        /* JADX INFO: renamed from: d */
        public float f38610d;

        /* JADX INFO: renamed from: e */
        public float f38611e;

        /* JADX INFO: renamed from: f */
        public float f38612f;

        /* JADX INFO: renamed from: g */
        public float f38613g;

        /* JADX INFO: renamed from: h */
        public float f38614h;

        /* JADX INFO: renamed from: i */
        public float f38615i;

        /* JADX INFO: renamed from: j */
        public final Matrix f38616j;

        /* JADX INFO: renamed from: k */
        public int f38617k;

        /* JADX INFO: renamed from: l */
        public int[] f38618l;

        /* JADX INFO: renamed from: m */
        public String f38619m;

        public d(d dVar, C12396a<String, Object> c12396a) {
            f bVar;
            super();
            this.f38607a = new Matrix();
            this.f38608b = new ArrayList<>();
            this.f38609c = 0.0f;
            this.f38610d = 0.0f;
            this.f38611e = 0.0f;
            this.f38612f = 1.0f;
            this.f38613g = 1.0f;
            this.f38614h = 0.0f;
            this.f38615i = 0.0f;
            Matrix matrix = new Matrix();
            this.f38616j = matrix;
            this.f38619m = null;
            this.f38609c = dVar.f38609c;
            this.f38610d = dVar.f38610d;
            this.f38611e = dVar.f38611e;
            this.f38612f = dVar.f38612f;
            this.f38613g = dVar.f38613g;
            this.f38614h = dVar.f38614h;
            this.f38615i = dVar.f38615i;
            this.f38618l = dVar.f38618l;
            String str = dVar.f38619m;
            this.f38619m = str;
            this.f38617k = dVar.f38617k;
            if (str != null) {
                c12396a.put(str, this);
            }
            matrix.set(dVar.f38616j);
            ArrayList<e> arrayList = dVar.f38608b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f38608b.add(new d((d) eVar, c12396a));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f38608b.add(bVar);
                    String str2 = bVar.f38621b;
                    if (str2 != null) {
                        c12396a.put(str2, bVar);
                    }
                }
            }
        }

        @Override // p377q5.C10233f.e
        /* JADX INFO: renamed from: a */
        public boolean mo41002a() {
            for (int i10 = 0; i10 < this.f38608b.size(); i10++) {
                if (this.f38608b.get(i10).mo41002a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p377q5.C10233f.e
        /* JADX INFO: renamed from: b */
        public boolean mo41003b(int[] iArr) {
            boolean zMo41003b = false;
            for (int i10 = 0; i10 < this.f38608b.size(); i10++) {
                zMo41003b |= this.f38608b.get(i10).mo41003b(iArr);
            }
            return zMo41003b;
        }

        /* JADX INFO: renamed from: c */
        public void m41008c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C10228a.f38556b);
            m41010e(typedArrayM35407i, xmlPullParser);
            typedArrayM35407i.recycle();
        }

        /* JADX INFO: renamed from: d */
        public final void m41009d() {
            this.f38616j.reset();
            this.f38616j.postTranslate(-this.f38610d, -this.f38611e);
            this.f38616j.postScale(this.f38612f, this.f38613g);
            this.f38616j.postRotate(this.f38609c, 0.0f, 0.0f);
            this.f38616j.postTranslate(this.f38614h + this.f38610d, this.f38615i + this.f38611e);
        }

        /* JADX INFO: renamed from: e */
        public final void m41010e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f38618l = null;
            this.f38609c = C8594k.m35404f(typedArray, xmlPullParser, "rotation", 5, this.f38609c);
            this.f38610d = typedArray.getFloat(1, this.f38610d);
            this.f38611e = typedArray.getFloat(2, this.f38611e);
            this.f38612f = C8594k.m35404f(typedArray, xmlPullParser, "scaleX", 3, this.f38612f);
            this.f38613g = C8594k.m35404f(typedArray, xmlPullParser, "scaleY", 4, this.f38613g);
            this.f38614h = C8594k.m35404f(typedArray, xmlPullParser, "translateX", 6, this.f38614h);
            this.f38615i = C8594k.m35404f(typedArray, xmlPullParser, "translateY", 7, this.f38615i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f38619m = string;
            }
            m41009d();
        }

        public String getGroupName() {
            return this.f38619m;
        }

        public Matrix getLocalMatrix() {
            return this.f38616j;
        }

        public float getPivotX() {
            return this.f38610d;
        }

        public float getPivotY() {
            return this.f38611e;
        }

        public float getRotation() {
            return this.f38609c;
        }

        public float getScaleX() {
            return this.f38612f;
        }

        public float getScaleY() {
            return this.f38613g;
        }

        public float getTranslateX() {
            return this.f38614h;
        }

        public float getTranslateY() {
            return this.f38615i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f38610d) {
                this.f38610d = f10;
                m41009d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f38611e) {
                this.f38611e = f10;
                m41009d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f38609c) {
                this.f38609c = f10;
                m41009d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f38612f) {
                this.f38612f = f10;
                m41009d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f38613g) {
                this.f38613g = f10;
                m41009d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f38614h) {
                this.f38614h = f10;
                m41009d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f38615i) {
                this.f38615i = f10;
                m41009d();
            }
        }

        public d() {
            super();
            this.f38607a = new Matrix();
            this.f38608b = new ArrayList<>();
            this.f38609c = 0.0f;
            this.f38610d = 0.0f;
            this.f38611e = 0.0f;
            this.f38612f = 1.0f;
            this.f38613g = 1.0f;
            this.f38614h = 0.0f;
            this.f38615i = 0.0f;
            this.f38616j = new Matrix();
            this.f38619m = null;
        }
    }
}
