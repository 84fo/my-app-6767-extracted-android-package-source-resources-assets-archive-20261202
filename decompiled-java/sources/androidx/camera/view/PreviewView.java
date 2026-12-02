package androidx.camera.view;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.view.C0400o0;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.AbstractC5571v1;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.C5584y2;
import p261l2.C7418b;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p353p0.C9844z;
import p354p1.AbstractC9861i;
import p354p1.C9846a0;
import p354p1.C9856f0;
import p354p1.C9880t;
import p354p1.C9884x;
import p373q1.C10219a;
import p405r1.C10580a;
import p434s1.C10873b;
import p448t1.C11166b;

/* JADX INFO: loaded from: classes.dex */
public final class PreviewView extends FrameLayout {

    /* JADX INFO: renamed from: p */
    public static final EnumC0305c f1530p = EnumC0305c.PERFORMANCE;

    /* JADX INFO: renamed from: a */
    public EnumC0305c f1531a;

    /* JADX INFO: renamed from: b */
    public AbstractC0310c f1532b;

    /* JADX INFO: renamed from: c */
    public final C9856f0 f1533c;

    /* JADX INFO: renamed from: d */
    public final C0309b f1534d;

    /* JADX INFO: renamed from: e */
    public boolean f1535e;

    /* JADX INFO: renamed from: f */
    public final C0685d0<EnumC0307e> f1536f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference<C0308a> f1537g;

    /* JADX INFO: renamed from: h */
    public AbstractC9861i f1538h;

    /* JADX INFO: renamed from: i */
    public C9884x f1539i;

    /* JADX INFO: renamed from: j */
    public final C10219a f1540j;

    /* JADX INFO: renamed from: k */
    public InterfaceC8520o0 f1541k;

    /* JADX INFO: renamed from: l */
    public MotionEvent f1542l;

    /* JADX INFO: renamed from: m */
    public final C0304b f1543m;

    /* JADX INFO: renamed from: n */
    public final View.OnLayoutChangeListener f1544n;

    /* JADX INFO: renamed from: o */
    public final C5488a2.c f1545o;

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$a */
    public class C0303a implements C5488a2.c {
        public C0303a() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m1600c(C0303a c0303a, C0308a c0308a, InterfaceC8525p0 interfaceC8525p0) {
            if (C9880t.m39450a(PreviewView.this.f1537g, c0308a, null)) {
                c0308a.m1618i(EnumC0307e.IDLE);
            }
            c0308a.m1615f();
            interfaceC8525p0.mo6145b().mo32255d(c0308a);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m1601d(C0303a c0303a, InterfaceC8525p0 interfaceC8525p0, C5572v2 c5572v2, C5572v2.h hVar) {
            PreviewView previewView;
            AbstractC0310c abstractC0310c;
            c0303a.getClass();
            C5555r1.m25289a("PreviewView", "Preview transformation info updated. " + hVar);
            PreviewView.this.f1534d.m1638r(hVar, c5572v2.m25383q(), interfaceC8525p0.mo6150k().mo25311i() == 0);
            if (hVar.mo25240d() == -1 || ((abstractC0310c = (previewView = PreviewView.this).f1532b) != null && (abstractC0310c instanceof C0311d))) {
                PreviewView.this.f1535e = true;
            } else {
                previewView.f1535e = false;
            }
            PreviewView.this.m1595e();
        }

        @Override // p144g0.C5488a2.c
        /* JADX INFO: renamed from: a */
        public void mo1602a(final C5572v2 c5572v2) {
            AbstractC0310c c0311d;
            if (!C9844z.m39375d()) {
                C7418b.m30989i(PreviewView.this.getContext()).execute(new Runnable() { // from class: p1.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.f1545o.mo1602a(c5572v2);
                    }
                });
                return;
            }
            C5555r1.m25289a("PreviewView", "Surface requested by Preview.");
            final InterfaceC8525p0 interfaceC8525p0M25379m = c5572v2.m25379m();
            PreviewView.this.f1541k = interfaceC8525p0M25379m.mo6150k();
            PreviewView.this.f1539i.m39452g(interfaceC8525p0M25379m.mo6150k().mo34760h());
            c5572v2.m25390x(C7418b.m30989i(PreviewView.this.getContext()), new C5572v2.i() { // from class: p1.v
                @Override // p144g0.C5572v2.i
                /* JADX INFO: renamed from: a */
                public final void mo22742a(C5572v2.h hVar) {
                    PreviewView.C0303a.m1601d(this.f37153a, interfaceC8525p0M25379m, c5572v2, hVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.m1591f(previewView.f1532b, c5572v2, previewView.f1531a)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.m1592g(c5572v2, previewView2.f1531a)) {
                    PreviewView previewView3 = PreviewView.this;
                    c0311d = new C0312e(previewView3, previewView3.f1534d);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    c0311d = new C0311d(previewView4, previewView4.f1534d);
                }
                previewView2.f1532b = c0311d;
            }
            InterfaceC8520o0 interfaceC8520o0Mo6150k = interfaceC8525p0M25379m.mo6150k();
            PreviewView previewView5 = PreviewView.this;
            final C0308a c0308a = new C0308a(interfaceC8520o0Mo6150k, previewView5.f1536f, previewView5.f1532b);
            PreviewView.this.f1537g.set(c0308a);
            interfaceC8525p0M25379m.mo6145b().mo32254c(C7418b.m30989i(PreviewView.this.getContext()), c0308a);
            PreviewView.this.f1532b.mo1646g(c5572v2, new AbstractC0310c.a() { // from class: p1.w
                @Override // androidx.camera.view.AbstractC0310c.a
                /* JADX INFO: renamed from: a */
                public final void mo1649a() {
                    PreviewView.C0303a.m1600c(this.f37156a, c0308a, interfaceC8525p0M25379m);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.f1533c) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.f1533c);
            }
            PreviewView.this.getClass();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$b */
    public class C0304b implements DisplayManager.DisplayListener {
        public C0304b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            Display defaultDisplay = PreviewView.this.getDefaultDisplay();
            if (defaultDisplay == null || defaultDisplay.getDisplayId() != i10) {
                return;
            }
            PreviewView.this.m1595e();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$c */
    public enum EnumC0305c {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: a */
        public final int f1551a;

        EnumC0305c(int i10) {
            this.f1551a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC0305c m1604b(int i10) {
            for (EnumC0305c enumC0305c : values()) {
                if (enumC0305c.f1551a == i10) {
                    return enumC0305c;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        /* JADX INFO: renamed from: c */
        public int m1605c() {
            return this.f1551a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$d */
    public enum EnumC0306d {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);


        /* JADX INFO: renamed from: a */
        public final int f1559a;

        EnumC0306d(int i10) {
            this.f1559a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC0306d m1607b(int i10) {
            for (EnumC0306d enumC0306d : values()) {
                if (enumC0306d.f1559a == i10) {
                    return enumC0306d;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        /* JADX INFO: renamed from: c */
        public int m1608c() {
            return this.f1559a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$e */
    public enum EnumC0307e {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m1589a(PreviewView previewView, C10219a.c cVar) {
        if (!(cVar instanceof C10219a.c.C14207c)) {
            previewView.getClass();
            return true;
        }
        AbstractC9861i abstractC9861i = previewView.f1538h;
        if (abstractC9861i == null) {
            return true;
        }
        abstractC9861i.m39393A(((C10219a.c.C14207c) cVar).getIncrementalScaleFactor());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m1590b(PreviewView previewView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        previewView.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        previewView.m1595e();
        previewView.m1593c(true);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m1591f(AbstractC0310c abstractC0310c, C5572v2 c5572v2, EnumC0305c enumC0305c) {
        return (abstractC0310c instanceof C0311d) && !m1592g(c5572v2, enumC0305c);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1592g(C5572v2 c5572v2, EnumC0305c enumC0305c) {
        boolean zEquals = c5572v2.m25379m().mo6150k().mo25313u().equals("androidx.camera.camera2.legacy");
        boolean z10 = (C10873b.m42893b(SurfaceViewStretchedQuirk.class) == null && C10873b.m42893b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z10) {
            return true;
        }
        int iOrdinal = enumC0305c.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + enumC0305c);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private C5507f1.j getScreenFlashInternal() {
        return this.f1533c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i10;
    }

    private void setScreenFlashUiInfo(C5507f1.j jVar) {
        AbstractC9861i abstractC9861i = this.f1538h;
        if (abstractC9861i == null) {
            C5555r1.m25289a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            abstractC9861i.m39400H(new C10580a(C10580a.a.PREVIEW_VIEW, jVar));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1593c(boolean z10) {
        C9844z.m39373b();
        C5584y2 viewPort = getViewPort();
        if (this.f1538h == null || viewPort == null || !isAttachedToWindow()) {
            return;
        }
        try {
            this.f1538h.m39416c(getSurfaceProvider(), viewPort);
        } catch (IllegalStateException e10) {
            if (!z10) {
                throw e10;
            }
            C5555r1.m25292d("PreviewView", e10.toString(), e10);
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: d */
    public C5584y2 m1594d(int i10) {
        C9844z.m39373b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new C5584y2.a(new Rational(getWidth(), getHeight()), i10).m25485c(getViewPortScaleType()).m25484b(getLayoutDirection()).m25483a();
    }

    /* JADX INFO: renamed from: e */
    public void m1595e() {
        C9844z.m39373b();
        if (this.f1532b != null) {
            m1598j();
            this.f1532b.m1647h();
        }
        this.f1539i.m39451f(new Size(getWidth(), getHeight()), getLayoutDirection());
        AbstractC9861i abstractC9861i = this.f1538h;
        if (abstractC9861i != null) {
            abstractC9861i.m39414V(getSensorToViewTransform());
        }
    }

    public Bitmap getBitmap() {
        C9844z.m39373b();
        AbstractC0310c abstractC0310c = this.f1532b;
        if (abstractC0310c == null) {
            return null;
        }
        return abstractC0310c.m1640a();
    }

    public AbstractC9861i getController() {
        C9844z.m39373b();
        return this.f1538h;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public EnumC0305c getImplementationMode() {
        C9844z.m39373b();
        return this.f1531a;
    }

    public AbstractC5571v1 getMeteringPointFactory() {
        C9844z.m39373b();
        return this.f1539i;
    }

    public C11166b getOutputTransform() {
        Matrix matrixM1631j;
        C9844z.m39373b();
        try {
            matrixM1631j = this.f1534d.m1631j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixM1631j = null;
        }
        Rect rectM1630i = this.f1534d.m1630i();
        if (matrixM1631j == null || rectM1630i == null) {
            C5555r1.m25289a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixM1631j.preConcat(C9819a0.m39239b(rectM1630i));
        if (this.f1532b instanceof C0312e) {
            matrixM1631j.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            C5555r1.m25300l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new C11166b(matrixM1631j, new Size(rectM1630i.width(), rectM1630i.height()));
    }

    public AbstractC0676a0<EnumC0307e> getPreviewStreamState() {
        return this.f1536f;
    }

    public EnumC0306d getScaleType() {
        C9844z.m39373b();
        return this.f1534d.m1628g();
    }

    public C5507f1.j getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        C9844z.m39373b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f1534d.m1629h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public C5488a2.c getSurfaceProvider() {
        C9844z.m39373b();
        return this.f1545o;
    }

    public C5584y2 getViewPort() {
        C9844z.m39373b();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        return m1594d(defaultDisplay.getRotation());
    }

    /* JADX INFO: renamed from: h */
    public void m1596h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f1543m, new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: renamed from: i */
    public void m1597i() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f1543m);
    }

    /* JADX INFO: renamed from: j */
    public void m1598j() {
        Display defaultDisplay;
        InterfaceC8520o0 interfaceC8520o0;
        if (!this.f1535e || (defaultDisplay = getDefaultDisplay()) == null || (interfaceC8520o0 = this.f1541k) == null) {
            return;
        }
        this.f1534d.m1636o(interfaceC8520o0.mo6203w(defaultDisplay.getRotation()), defaultDisplay.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            m1596h();
        }
        addOnLayoutChangeListener(this.f1544n);
        AbstractC0310c abstractC0310c = this.f1532b;
        if (abstractC0310c != null) {
            abstractC0310c.mo1643d();
        }
        m1593c(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f1544n);
        AbstractC0310c abstractC0310c = this.f1532b;
        if (abstractC0310c != null) {
            abstractC0310c.mo1644e();
        }
        AbstractC9861i abstractC9861i = this.f1538h;
        if (abstractC9861i != null) {
            abstractC9861i.m39417d();
        }
        if (isInEditMode()) {
            return;
        }
        m1597i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f1538h == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z10 = motionEvent.getPointerCount() == 1;
        boolean z11 = motionEvent.getAction() == 1;
        boolean z12 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z10 || !z11 || !z12) {
            return this.f1540j.m40936f(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.f1542l = motionEvent;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f1538h != null) {
            MotionEvent motionEvent = this.f1542l;
            float x5 = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.f1542l;
            this.f1538h.m39394B(this.f1539i, x5, motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f);
        }
        this.f1542l = null;
        return super.performClick();
    }

    public void setController(AbstractC9861i abstractC9861i) {
        C9844z.m39373b();
        AbstractC9861i abstractC9861i2 = this.f1538h;
        if (abstractC9861i2 != null && abstractC9861i2 != abstractC9861i) {
            abstractC9861i2.m39417d();
            setScreenFlashUiInfo(null);
        }
        this.f1538h = abstractC9861i;
        m1593c(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(EnumC0305c enumC0305c) {
        C9844z.m39373b();
        this.f1531a = enumC0305c;
        EnumC0305c enumC0305c2 = EnumC0305c.PERFORMANCE;
    }

    public void setScaleType(EnumC0306d enumC0306d) {
        C9844z.m39373b();
        this.f1534d.m1637q(enumC0306d);
        m1595e();
        m1593c(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.f1533c.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        C9844z.m39373b();
        this.f1533c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        EnumC0305c enumC0305c = f1530p;
        this.f1531a = enumC0305c;
        C0309b c0309b = new C0309b();
        this.f1534d = c0309b;
        this.f1535e = true;
        this.f1536f = new C0685d0<>(EnumC0307e.IDLE);
        this.f1537g = new AtomicReference<>();
        this.f1539i = new C9884x(c0309b);
        this.f1543m = new C0304b();
        this.f1544n = new View.OnLayoutChangeListener() { // from class: p1.r
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                PreviewView.m1590b(this.f37149a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f1545o = new C0303a();
        C9844z.m39373b();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C9846a0.f37044a, i10, i11);
        C0400o0.m2279k0(this, context, C9846a0.f37044a, attributeSet, typedArrayObtainStyledAttributes, i10, i11);
        try {
            setScaleType(EnumC0306d.m1607b(typedArrayObtainStyledAttributes.getInteger(C9846a0.f37046c, c0309b.m1628g().m1608c())));
            setImplementationMode(EnumC0305c.m1604b(typedArrayObtainStyledAttributes.getInteger(C9846a0.f37045b, enumC0305c.m1605c())));
            typedArrayObtainStyledAttributes.recycle();
            this.f1540j = new C10219a(context, new C10219a.b() { // from class: p1.s
                @Override // p373q1.C10219a.b
                /* JADX INFO: renamed from: a */
                public final boolean mo39449a(C10219a.c cVar) {
                    return PreviewView.m1589a(this.f37150a, cVar);
                }
            });
            if (getBackground() == null) {
                setBackgroundColor(C7418b.m30983c(getContext(), R.color.black));
            }
            C9856f0 c9856f0 = new C9856f0(context);
            this.f1533c = c9856f0;
            c9856f0.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
