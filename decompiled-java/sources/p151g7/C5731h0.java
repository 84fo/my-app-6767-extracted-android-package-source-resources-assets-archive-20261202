package p151g7;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p166h7.C6138a;
import p240k7.EnumC6986a;
import p266l7.C7476a;
import p266l7.C7477b;
import p289m7.C7892c;
import p289m7.C7894e;
import p289m7.C7897h;
import p360p7.C9968c;
import p411r7.C10629v;
import p454t7.C11196e;
import p454t7.C11201j;
import p454t7.C11204m;
import p454t7.ChoreographerFrameCallbackC11199h;
import p454t7.ThreadFactoryC11197f;
import p472u7.C11672c;

/* JADX INFO: renamed from: g7.h0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5731h0 extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: T */
    public static final boolean f22608T = false;

    /* JADX INFO: renamed from: U */
    public static final List<String> f22609U = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* JADX INFO: renamed from: V */
    public static final Executor f22610V = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC11197f());

    /* JADX INFO: renamed from: A */
    public Canvas f22611A;

    /* JADX INFO: renamed from: B */
    public Rect f22612B;

    /* JADX INFO: renamed from: C */
    public RectF f22613C;

    /* JADX INFO: renamed from: D */
    public Paint f22614D;

    /* JADX INFO: renamed from: E */
    public Rect f22615E;

    /* JADX INFO: renamed from: F */
    public Rect f22616F;

    /* JADX INFO: renamed from: G */
    public RectF f22617G;

    /* JADX INFO: renamed from: H */
    public RectF f22618H;

    /* JADX INFO: renamed from: I */
    public Matrix f22619I;

    /* JADX INFO: renamed from: J */
    public float[] f22620J;

    /* JADX INFO: renamed from: K */
    public Matrix f22621K;

    /* JADX INFO: renamed from: L */
    public boolean f22622L;

    /* JADX INFO: renamed from: M */
    public EnumC5716a f22623M;

    /* JADX INFO: renamed from: N */
    public final ValueAnimator.AnimatorUpdateListener f22624N;

    /* JADX INFO: renamed from: O */
    public final Semaphore f22625O;

    /* JADX INFO: renamed from: P */
    public Handler f22626P;

    /* JADX INFO: renamed from: Q */
    public Runnable f22627Q;

    /* JADX INFO: renamed from: R */
    public final Runnable f22628R;

    /* JADX INFO: renamed from: S */
    public float f22629S;

    /* JADX INFO: renamed from: a */
    public C5732i f22630a;

    /* JADX INFO: renamed from: b */
    public final ChoreographerFrameCallbackC11199h f22631b;

    /* JADX INFO: renamed from: c */
    public boolean f22632c;

    /* JADX INFO: renamed from: d */
    public boolean f22633d;

    /* JADX INFO: renamed from: e */
    public boolean f22634e;

    /* JADX INFO: renamed from: f */
    public b f22635f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<a> f22636g;

    /* JADX INFO: renamed from: h */
    public C7477b f22637h;

    /* JADX INFO: renamed from: i */
    public String f22638i;

    /* JADX INFO: renamed from: j */
    public C7476a f22639j;

    /* JADX INFO: renamed from: k */
    public Map<String, Typeface> f22640k;

    /* JADX INFO: renamed from: l */
    public String f22641l;

    /* JADX INFO: renamed from: m */
    public final C5735j0 f22642m;

    /* JADX INFO: renamed from: n */
    public boolean f22643n;

    /* JADX INFO: renamed from: o */
    public boolean f22644o;

    /* JADX INFO: renamed from: p */
    public C9968c f22645p;

    /* JADX INFO: renamed from: q */
    public int f22646q;

    /* JADX INFO: renamed from: r */
    public boolean f22647r;

    /* JADX INFO: renamed from: s */
    public boolean f22648s;

    /* JADX INFO: renamed from: t */
    public boolean f22649t;

    /* JADX INFO: renamed from: u */
    public boolean f22650u;

    /* JADX INFO: renamed from: v */
    public boolean f22651v;

    /* JADX INFO: renamed from: w */
    public EnumC5763x0 f22652w;

    /* JADX INFO: renamed from: x */
    public boolean f22653x;

    /* JADX INFO: renamed from: y */
    public final Matrix f22654y;

    /* JADX INFO: renamed from: z */
    public Bitmap f22655z;

    /* JADX INFO: renamed from: g7.h0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo25740a(C5732i c5732i);
    }

    /* JADX INFO: renamed from: g7.h0$b */
    public enum b {
        NONE,
        PLAY,
        RESUME
    }

    public C5731h0() {
        ChoreographerFrameCallbackC11199h choreographerFrameCallbackC11199h = new ChoreographerFrameCallbackC11199h();
        this.f22631b = choreographerFrameCallbackC11199h;
        this.f22632c = true;
        this.f22633d = false;
        this.f22634e = false;
        this.f22635f = b.NONE;
        this.f22636g = new ArrayList<>();
        this.f22642m = new C5735j0();
        this.f22643n = false;
        this.f22644o = true;
        this.f22646q = 255;
        this.f22651v = false;
        this.f22652w = EnumC5763x0.AUTOMATIC;
        this.f22653x = false;
        this.f22654y = new Matrix();
        this.f22620J = new float[9];
        this.f22622L = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: g7.b0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5731h0.m25758g(this.f22583a, valueAnimator);
            }
        };
        this.f22624N = animatorUpdateListener;
        this.f22625O = new Semaphore(1);
        this.f22628R = new Runnable() { // from class: g7.c0
            @Override // java.lang.Runnable
            public final void run() {
                C5731h0.m25762k(this.f22584a);
            }
        };
        this.f22629S = -3.4028235E38f;
        choreographerFrameCallbackC11199h.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m25758g(C5731h0 c5731h0, ValueAnimator valueAnimator) {
        if (c5731h0.m25778F()) {
            c5731h0.invalidateSelf();
            return;
        }
        C9968c c9968c = c5731h0.f22645p;
        if (c9968c != null) {
            c9968c.mo39806N(c5731h0.f22631b.m44076q());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m25762k(final C5731h0 c5731h0) {
        C9968c c9968c = c5731h0.f22645p;
        if (c9968c == null) {
            return;
        }
        try {
            c5731h0.f22625O.acquire();
            c9968c.mo39806N(c5731h0.f22631b.m44076q());
            if (f22608T && c5731h0.f22622L) {
                if (c5731h0.f22626P == null) {
                    c5731h0.f22626P = new Handler(Looper.getMainLooper());
                    c5731h0.f22627Q = new Runnable() { // from class: g7.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5731h0.m25765n(this.f22805a);
                        }
                    };
                }
                c5731h0.f22626P.post(c5731h0.f22627Q);
            }
        } catch (InterruptedException unused) {
        } finally {
            c5731h0.f22625O.release();
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m25765n(C5731h0 c5731h0) {
        Drawable.Callback callback = c5731h0.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(c5731h0);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m25768A(EnumC5733i0 enumC5733i0, boolean z10) {
        boolean zM25878a = this.f22642m.m25878a(enumC5733i0, z10);
        if (this.f22630a == null || !zM25878a) {
            return;
        }
        m25840t();
    }

    @Deprecated
    /* JADX INFO: renamed from: A0 */
    public void m25769A0(boolean z10) {
        this.f22633d = z10;
    }

    /* JADX INFO: renamed from: B */
    public void m25770B() {
        this.f22636g.clear();
        this.f22631b.m44075p();
        if (isVisible()) {
            return;
        }
        this.f22635f = b.NONE;
    }

    /* JADX INFO: renamed from: B0 */
    public void m25771B0(InterfaceC5720c interfaceC5720c) {
        C7477b c7477b = this.f22637h;
        if (c7477b != null) {
            c7477b.m31181d(interfaceC5720c);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m25772C(int i10, int i11) {
        Bitmap bitmap = this.f22655z;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f22655z.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f22655z = bitmapCreateBitmap;
            this.f22611A.setBitmap(bitmapCreateBitmap);
            this.f22622L = true;
            return;
        }
        if (this.f22655z.getWidth() > i10 || this.f22655z.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f22655z, 0, 0, i10, i11);
            this.f22655z = bitmapCreateBitmap2;
            this.f22611A.setBitmap(bitmapCreateBitmap2);
            this.f22622L = true;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m25773C0(String str) {
        this.f22638i = str;
    }

    /* JADX INFO: renamed from: D */
    public final void m25774D() {
        if (this.f22611A != null) {
            return;
        }
        this.f22611A = new Canvas();
        this.f22618H = new RectF();
        this.f22619I = new Matrix();
        this.f22621K = new Matrix();
        this.f22612B = new Rect();
        this.f22613C = new RectF();
        this.f22614D = new C6138a();
        this.f22615E = new Rect();
        this.f22616F = new Rect();
        this.f22617G = new RectF();
    }

    /* JADX INFO: renamed from: D0 */
    public void m25775D0(boolean z10) {
        this.f22643n = z10;
    }

    /* JADX INFO: renamed from: E */
    public EnumC5716a m25776E() {
        EnumC5716a enumC5716a = this.f22623M;
        return enumC5716a != null ? enumC5716a : C5724e.m25745d();
    }

    /* JADX INFO: renamed from: E0 */
    public void m25777E0(final int i10) {
        if (this.f22630a == null) {
            this.f22636g.add(new a() { // from class: g7.s
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22756a.m25777E0(i10);
                }
            });
        } else {
            this.f22631b.m44067M(i10 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m25778F() {
        return m25776E() == EnumC5716a.ENABLED;
    }

    /* JADX INFO: renamed from: F0 */
    public void m25779F0(final String str) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            this.f22636g.add(new a() { // from class: g7.z
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i2) {
                    this.f22811a.m25779F0(str);
                }
            });
            return;
        }
        C7897h c7897hM25866l = c5732i.m25866l(str);
        if (c7897hM25866l != null) {
            m25777E0((int) (c7897hM25866l.f29880b + c7897hM25866l.f29881c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: G */
    public Bitmap m25780G(String str) {
        C7477b c7477bM25794N = m25794N();
        if (c7477bM25794N != null) {
            return c7477bM25794N.m31178a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public void m25781G0(final float f10) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            this.f22636g.add(new a() { // from class: g7.v
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i2) {
                    this.f22775a.m25781G0(f10);
                }
            });
        } else {
            this.f22631b.m44067M(C11201j.m44094i(c5732i.m25870p(), this.f22630a.m25860f(), f10));
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m25782H() {
        return this.f22651v;
    }

    /* JADX INFO: renamed from: H0 */
    public void m25783H0(final int i10, final int i11) {
        if (this.f22630a == null) {
            this.f22636g.add(new a() { // from class: g7.w
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22778a.m25783H0(i10, i11);
                }
            });
        } else {
            this.f22631b.m44068O(i10, i11 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: I */
    public boolean m25784I() {
        return this.f22644o;
    }

    /* JADX INFO: renamed from: I0 */
    public void m25785I0(final String str) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            this.f22636g.add(new a() { // from class: g7.r
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i2) {
                    this.f22753a.m25785I0(str);
                }
            });
            return;
        }
        C7897h c7897hM25866l = c5732i.m25866l(str);
        if (c7897hM25866l != null) {
            int i10 = (int) c7897hM25866l.f29880b;
            m25783H0(i10, ((int) c7897hM25866l.f29881c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: J */
    public C5732i m25786J() {
        return this.f22630a;
    }

    /* JADX INFO: renamed from: J0 */
    public void m25787J0(final int i10) {
        if (this.f22630a == null) {
            this.f22636g.add(new a() { // from class: g7.t
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22764a.m25787J0(i10);
                }
            });
        } else {
            this.f22631b.m44069P(i10);
        }
    }

    /* JADX INFO: renamed from: K */
    public final Context m25788K() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public void m25789K0(final String str) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            this.f22636g.add(new a() { // from class: g7.a0
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i2) {
                    this.f22581a.m25789K0(str);
                }
            });
            return;
        }
        C7897h c7897hM25866l = c5732i.m25866l(str);
        if (c7897hM25866l != null) {
            m25787J0((int) c7897hM25866l.f29880b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: L */
    public final C7476a m25790L() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f22639j == null) {
            C7476a c7476a = new C7476a(getCallback(), null);
            this.f22639j = c7476a;
            String str = this.f22641l;
            if (str != null) {
                c7476a.m31175c(str);
            }
        }
        return this.f22639j;
    }

    /* JADX INFO: renamed from: L0 */
    public void m25791L0(final float f10) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            this.f22636g.add(new a() { // from class: g7.e0
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i2) {
                    this.f22598a.m25791L0(f10);
                }
            });
        } else {
            m25787J0((int) C11201j.m44094i(c5732i.m25870p(), this.f22630a.m25860f(), f10));
        }
    }

    /* JADX INFO: renamed from: M */
    public int m25792M() {
        return (int) this.f22631b.m44077r();
    }

    /* JADX INFO: renamed from: M0 */
    public void m25793M0(boolean z10) {
        if (this.f22648s == z10) {
            return;
        }
        this.f22648s = z10;
        C9968c c9968c = this.f22645p;
        if (c9968c != null) {
            c9968c.mo39804L(z10);
        }
    }

    /* JADX INFO: renamed from: N */
    public final C7477b m25794N() {
        C7477b c7477b = this.f22637h;
        if (c7477b != null && !c7477b.m31179b(m25788K())) {
            this.f22637h = null;
        }
        if (this.f22637h == null) {
            this.f22637h = new C7477b(getCallback(), this.f22638i, null, this.f22630a.m25864j());
        }
        return this.f22637h;
    }

    /* JADX INFO: renamed from: N0 */
    public void m25795N0(boolean z10) {
        this.f22647r = z10;
        C5732i c5732i = this.f22630a;
        if (c5732i != null) {
            c5732i.m25876v(z10);
        }
    }

    /* JADX INFO: renamed from: O */
    public String m25796O() {
        return this.f22638i;
    }

    /* JADX INFO: renamed from: O0 */
    public void m25797O0(final float f10) {
        if (this.f22630a == null) {
            this.f22636g.add(new a() { // from class: g7.f0
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22602a.m25797O0(f10);
                }
            });
            return;
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("Drawable#setProgress");
        }
        this.f22631b.m44066J(this.f22630a.m25862h(f10));
        if (C5724e.m25749h()) {
            C5724e.m25744c("Drawable#setProgress");
        }
    }

    /* JADX INFO: renamed from: P */
    public C5737k0 m25798P(String str) {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return null;
        }
        return c5732i.m25864j().get(str);
    }

    /* JADX INFO: renamed from: P0 */
    public void m25799P0(EnumC5763x0 enumC5763x0) {
        this.f22652w = enumC5763x0;
        m25846w();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m25800Q() {
        return this.f22643n;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m25801Q0(int i10) {
        this.f22631b.setRepeatCount(i10);
    }

    /* JADX INFO: renamed from: R */
    public C7897h m25802R() {
        Iterator<String> it = f22609U.iterator();
        C7897h c7897hM25866l = null;
        while (it.hasNext()) {
            c7897hM25866l = this.f22630a.m25866l(it.next());
            if (c7897hM25866l != null) {
                break;
            }
        }
        return c7897hM25866l;
    }

    /* JADX INFO: renamed from: R0 */
    public void m25803R0(int i10) {
        this.f22631b.setRepeatMode(i10);
    }

    /* JADX INFO: renamed from: S */
    public float m25804S() {
        return this.f22631b.m44079t();
    }

    /* JADX INFO: renamed from: S0 */
    public void m25805S0(boolean z10) {
        this.f22634e = z10;
    }

    /* JADX INFO: renamed from: T */
    public float m25806T() {
        return this.f22631b.m44080u();
    }

    /* JADX INFO: renamed from: T0 */
    public void m25807T0(float f10) {
        this.f22631b.m44070R(f10);
    }

    /* JADX INFO: renamed from: U */
    public C5757u0 m25808U() {
        C5732i c5732i = this.f22630a;
        if (c5732i != null) {
            return c5732i.m25868n();
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public void m25809U0(C5767z0 c5767z0) {
    }

    /* JADX INFO: renamed from: V */
    public float m25810V() {
        return this.f22631b.m44076q();
    }

    /* JADX INFO: renamed from: V0 */
    public void m25811V0(boolean z10) {
        this.f22631b.m44071S(z10);
    }

    /* JADX INFO: renamed from: W */
    public EnumC5763x0 m25812W() {
        return this.f22653x ? EnumC5763x0.SOFTWARE : EnumC5763x0.HARDWARE;
    }

    /* JADX INFO: renamed from: W0 */
    public final boolean m25813W0() {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return false;
        }
        float f10 = this.f22629S;
        float fM44076q = this.f22631b.m44076q();
        this.f22629S = fM44076q;
        return Math.abs(fM44076q - f10) * c5732i.m25858d() >= 50.0f;
    }

    /* JADX INFO: renamed from: X */
    public int m25814X() {
        return this.f22631b.getRepeatCount();
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m25815X0() {
        return this.f22640k == null && this.f22630a.m25857c().m47916l() > 0;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: Y */
    public int m25816Y() {
        return this.f22631b.getRepeatMode();
    }

    /* JADX INFO: renamed from: Z */
    public float m25817Z() {
        return this.f22631b.m44081v();
    }

    /* JADX INFO: renamed from: a0 */
    public C5767z0 m25818a0() {
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public Typeface m25819b0(C7892c c7892c) {
        Map<String, Typeface> map = this.f22640k;
        if (map != null) {
            String strM32380a = c7892c.m32380a();
            if (map.containsKey(strM32380a)) {
                return map.get(strM32380a);
            }
            String strM32381b = c7892c.m32381b();
            if (map.containsKey(strM32381b)) {
                return map.get(strM32381b);
            }
            String str = c7892c.m32380a() + "-" + c7892c.m32382c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C7476a c7476aM25790L = m25790L();
        if (c7476aM25790L != null) {
            return c7476aM25790L.m31174b(c7892c);
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m25820c0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m25821d0() {
        ChoreographerFrameCallbackC11199h choreographerFrameCallbackC11199h = this.f22631b;
        if (choreographerFrameCallbackC11199h == null) {
            return false;
        }
        return choreographerFrameCallbackC11199h.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float fM39824Q;
        float fM44076q;
        C9968c c9968c = this.f22645p;
        if (c9968c == null) {
            return;
        }
        boolean zM25778F = m25778F();
        if (zM25778F) {
            try {
                this.f22625O.acquire();
            } catch (InterruptedException unused) {
                if (!zM25778F) {
                    return;
                } else {
                    if ((fM39824Q > fM44076q ? 1 : (fM39824Q == fM44076q ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (C5724e.m25749h()) {
                    C5724e.m25744c("Drawable#draw");
                }
                if (zM25778F) {
                    this.f22625O.release();
                    if (c9968c.m39824Q() != this.f22631b.m44076q()) {
                        f22610V.execute(this.f22628R);
                    }
                }
            }
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("Drawable#draw");
        }
        if (zM25778F && m25813W0()) {
            m25797O0(this.f22631b.m44076q());
        }
        if (this.f22634e) {
            try {
                if (this.f22653x) {
                    m25830m0(canvas, c9968c);
                } else {
                    m25852z(canvas);
                }
            } catch (Throwable th2) {
                C11196e.m44055b("Lottie crashed in draw!", th2);
            }
        } else if (this.f22653x) {
            m25830m0(canvas, c9968c);
        } else {
            m25852z(canvas);
        }
        this.f22622L = false;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m25822e0() {
        if (isVisible()) {
            return this.f22631b.isRunning();
        }
        b bVar = this.f22635f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m25823f0() {
        return this.f22649t;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m25824g0() {
        return this.f22650u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22646q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return -1;
        }
        return c5732i.m25856b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return -1;
        }
        return c5732i.m25856b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m25825h0(EnumC5733i0 enumC5733i0) {
        return this.f22642m.m25879b(enumC5733i0);
    }

    /* JADX INFO: renamed from: i0 */
    public void m25826i0() {
        this.f22636g.clear();
        this.f22631b.m44083y();
        if (isVisible()) {
            return;
        }
        this.f22635f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f22622L) {
            return;
        }
        this.f22622L = true;
        if ((!f22608T || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m25821d0();
    }

    /* JADX INFO: renamed from: j0 */
    public void m25827j0() {
        if (this.f22645p == null) {
            this.f22636g.add(new a() { // from class: g7.d0
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22586a.m25827j0();
                }
            });
            return;
        }
        m25846w();
        if (m25838s(m25788K()) || m25814X() == 0) {
            if (isVisible()) {
                this.f22631b.m44084z();
                this.f22635f = b.NONE;
            } else {
                this.f22635f = b.PLAY;
            }
        }
        if (m25838s(m25788K())) {
            return;
        }
        C7897h c7897hM25802R = m25802R();
        if (c7897hM25802R != null) {
            m25853z0((int) c7897hM25802R.f29880b);
        } else {
            m25853z0((int) (m25817Z() < 0.0f ? m25806T() : m25804S()));
        }
        this.f22631b.m44075p();
        if (isVisible()) {
            return;
        }
        this.f22635f = b.NONE;
    }

    /* JADX INFO: renamed from: k0 */
    public void m25828k0() {
        this.f22631b.removeAllListeners();
    }

    /* JADX INFO: renamed from: l0 */
    public void m25829l0() {
        this.f22631b.removeAllUpdateListeners();
        this.f22631b.addUpdateListener(this.f22624N);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m25830m0(Canvas canvas, C9968c c9968c) {
        if (this.f22630a == null || c9968c == null) {
            return;
        }
        m25774D();
        canvas.getMatrix(this.f22619I);
        canvas.getClipBounds(this.f22612B);
        m25848x(this.f22612B, this.f22613C);
        this.f22619I.mapRect(this.f22613C);
        m25850y(this.f22613C, this.f22612B);
        if (this.f22644o) {
            this.f22618H.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c9968c.mo27551g(this.f22618H, null, false);
        }
        this.f22619I.mapRect(this.f22618H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m25833p0(this.f22618H, fWidth, fHeight);
        if (!m25820c0()) {
            RectF rectF = this.f22618H;
            Rect rect = this.f22612B;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f22618H.width());
        int iCeil2 = (int) Math.ceil(this.f22618H.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        m25772C(iCeil, iCeil2);
        if (this.f22622L) {
            this.f22619I.getValues(this.f22620J);
            float[] fArr = this.f22620J;
            float f10 = fArr[0];
            float f11 = fArr[4];
            this.f22654y.set(this.f22619I);
            this.f22654y.preScale(fWidth, fHeight);
            Matrix matrix = this.f22654y;
            RectF rectF2 = this.f22618H;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f22654y.postScale(1.0f / f10, 1.0f / f11);
            this.f22655z.eraseColor(0);
            this.f22611A.setMatrix(C11204m.f41541a);
            this.f22611A.scale(f10, f11);
            c9968c.mo27549d(this.f22611A, this.f22654y, this.f22646q, null);
            this.f22619I.invert(this.f22621K);
            this.f22621K.mapRect(this.f22617G, this.f22618H);
            m25850y(this.f22617G, this.f22616F);
        }
        this.f22615E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f22655z, this.f22615E, this.f22616F, this.f22614D);
    }

    /* JADX INFO: renamed from: n0 */
    public List<C7894e> m25831n0(C7894e c7894e) {
        if (this.f22645p == null) {
            C11196e.m44056c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f22645p.mo27548c(c7894e, 0, arrayList, new C7894e(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: o0 */
    public void m25832o0() {
        if (this.f22645p == null) {
            this.f22636g.add(new a() { // from class: g7.y
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22810a.m25832o0();
                }
            });
            return;
        }
        m25846w();
        if (m25838s(m25788K()) || m25814X() == 0) {
            if (isVisible()) {
                this.f22631b.m44063F();
                this.f22635f = b.NONE;
            } else {
                this.f22635f = b.RESUME;
            }
        }
        if (m25838s(m25788K())) {
            return;
        }
        m25853z0((int) (m25817Z() < 0.0f ? m25806T() : m25804S()));
        this.f22631b.m44075p();
        if (isVisible()) {
            return;
        }
        this.f22635f = b.NONE;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m25833p0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    /* JADX INFO: renamed from: q */
    public void m25834q(Animator.AnimatorListener animatorListener) {
        this.f22631b.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: q0 */
    public void m25835q0(boolean z10) {
        this.f22649t = z10;
    }

    /* JADX INFO: renamed from: r */
    public <T> void m25836r(final C7894e c7894e, final T t8, final C11672c<T> c11672c) {
        C9968c c9968c = this.f22645p;
        if (c9968c == null) {
            this.f22636g.add(new a() { // from class: g7.u
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22766a.m25836r(c7894e, t8, c11672c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c7894e == C7894e.f29874c) {
            c9968c.mo27550e(t8, c11672c);
        } else if (c7894e.m32391d() != null) {
            c7894e.m32391d().mo27550e(t8, c11672c);
        } else {
            List<C7894e> listM25831n0 = m25831n0(c7894e);
            for (int i10 = 0; i10 < listM25831n0.size(); i10++) {
                listM25831n0.get(i10).m32391d().mo27550e(t8, c11672c);
            }
            zIsEmpty = true ^ listM25831n0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t8 == InterfaceC5745o0.f22705E) {
                m25797O0(m25810V());
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m25837r0(boolean z10) {
        this.f22650u = z10;
    }

    /* JADX INFO: renamed from: s */
    public boolean m25838s(Context context) {
        if (this.f22633d) {
            return true;
        }
        return this.f22632c && C5724e.m25747f().mo29411a(context) == EnumC6986a.STANDARD_MOTION;
    }

    /* JADX INFO: renamed from: s0 */
    public void m25839s0(EnumC5716a enumC5716a) {
        this.f22623M = enumC5716a;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f22646q = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C11196e.m44056c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar = this.f22635f;
            if (bVar == b.PLAY) {
                m25827j0();
                return visible;
            }
            if (bVar == b.RESUME) {
                m25832o0();
                return visible;
            }
        } else {
            if (this.f22631b.isRunning()) {
                m25826i0();
                this.f22635f = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f22635f = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m25827j0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m25770B();
    }

    /* JADX INFO: renamed from: t */
    public final void m25840t() {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return;
        }
        C9968c c9968c = new C9968c(this, C10629v.m41997a(c5732i), c5732i.m25865k(), c5732i);
        this.f22645p = c9968c;
        if (this.f22648s) {
            c9968c.mo39804L(true);
        }
        this.f22645p.m39825R(this.f22644o);
    }

    /* JADX INFO: renamed from: t0 */
    public void m25841t0(boolean z10) {
        if (z10 != this.f22651v) {
            this.f22651v = z10;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m25842u() {
        this.f22636g.clear();
        this.f22631b.cancel();
        if (isVisible()) {
            return;
        }
        this.f22635f = b.NONE;
    }

    /* JADX INFO: renamed from: u0 */
    public void m25843u0(boolean z10) {
        if (z10 != this.f22644o) {
            this.f22644o = z10;
            C9968c c9968c = this.f22645p;
            if (c9968c != null) {
                c9968c.m39825R(z10);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v */
    public void m25844v() {
        if (this.f22631b.isRunning()) {
            this.f22631b.cancel();
            if (!isVisible()) {
                this.f22635f = b.NONE;
            }
        }
        this.f22630a = null;
        this.f22645p = null;
        this.f22637h = null;
        this.f22629S = -3.4028235E38f;
        this.f22631b.m44074o();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m25845v0(C5732i c5732i) {
        if (this.f22630a == c5732i) {
            return false;
        }
        this.f22622L = true;
        m25844v();
        this.f22630a = c5732i;
        m25840t();
        this.f22631b.m44065H(c5732i);
        m25797O0(this.f22631b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f22636g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.mo25740a(c5732i);
            }
            it.remove();
        }
        this.f22636g.clear();
        c5732i.m25876v(this.f22647r);
        m25846w();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m25846w() {
        C5732i c5732i = this.f22630a;
        if (c5732i == null) {
            return;
        }
        this.f22653x = this.f22652w.m25948b(Build.VERSION.SDK_INT, c5732i.m25871q(), c5732i.m25867m());
    }

    /* JADX INFO: renamed from: w0 */
    public void m25847w0(String str) {
        this.f22641l = str;
        C7476a c7476aM25790L = m25790L();
        if (c7476aM25790L != null) {
            c7476aM25790L.m31175c(str);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m25848x(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: x0 */
    public void m25849x0(C5718b c5718b) {
        C7476a c7476a = this.f22639j;
        if (c7476a != null) {
            c7476a.m31176d(c5718b);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m25850y(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: y0 */
    public void m25851y0(Map<String, Typeface> map) {
        if (map == this.f22640k) {
            return;
        }
        this.f22640k = map;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: z */
    public final void m25852z(Canvas canvas) {
        C9968c c9968c = this.f22645p;
        C5732i c5732i = this.f22630a;
        if (c9968c == null || c5732i == null) {
            return;
        }
        this.f22654y.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / c5732i.m25856b().width();
            float fHeight = bounds.height() / c5732i.m25856b().height();
            this.f22654y.preTranslate(bounds.left, bounds.top);
            this.f22654y.preScale(fWidth, fHeight);
        }
        c9968c.mo27549d(canvas, this.f22654y, this.f22646q, null);
    }

    /* JADX INFO: renamed from: z0 */
    public void m25853z0(final int i10) {
        if (this.f22630a == null) {
            this.f22636g.add(new a() { // from class: g7.g0
                @Override // p151g7.C5731h0.a
                /* JADX INFO: renamed from: a */
                public final void mo25740a(C5732i c5732i) {
                    this.f22604a.m25853z0(i10);
                }
            });
        } else {
            this.f22631b.m44066J(i10);
        }
    }
}
