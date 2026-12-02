package p371q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import p183i.C6366a;
import p183i.C6368c;
import p183i.C6369d;
import p183i.C6370e;
import p232k.C6936a;

/* JADX INFO: renamed from: q.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10178k {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f38256b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C10178k f38257c;

    /* JADX INFO: renamed from: a */
    public C10195s0 f38258a;

    /* JADX INFO: renamed from: q.k$a */
    public class a implements C10195s0.c {

        /* JADX INFO: renamed from: a */
        public final int[] f38259a = {C6370e.f24324R, C6370e.f24322P, C6370e.f24326a};

        /* JADX INFO: renamed from: b */
        public final int[] f38260b = {C6370e.f24340o, C6370e.f24308B, C6370e.f24345t, C6370e.f24341p, C6370e.f24342q, C6370e.f24344s, C6370e.f24343r};

        /* JADX INFO: renamed from: c */
        public final int[] f38261c = {C6370e.f24321O, C6370e.f24323Q, C6370e.f24336k, C6370e.f24317K, C6370e.f24318L, C6370e.f24319M, C6370e.f24320N};

        /* JADX INFO: renamed from: d */
        public final int[] f38262d = {C6370e.f24348w, C6370e.f24334i, C6370e.f24347v};

        /* JADX INFO: renamed from: e */
        public final int[] f38263e = {C6370e.f24316J, C6370e.f24325S};

        /* JADX INFO: renamed from: f */
        public final int[] f38264f = {C6370e.f24328c, C6370e.f24332g, C6370e.f24329d, C6370e.f24333h};

        @Override // p371q.C10195s0.c
        /* JADX INFO: renamed from: a */
        public Drawable mo40685a(@NonNull C10195s0 c10195s0, @NonNull Context context, int i10) {
            if (i10 == C6370e.f24335j) {
                return new LayerDrawable(new Drawable[]{c10195s0.m40826i(context, C6370e.f24334i), c10195s0.m40826i(context, C6370e.f24336k)});
            }
            if (i10 == C6370e.f24350y) {
                return m40696l(c10195s0, context, C6369d.f24304i);
            }
            if (i10 == C6370e.f24349x) {
                return m40696l(c10195s0, context, C6369d.f24305j);
            }
            if (i10 == C6370e.f24351z) {
                return m40696l(c10195s0, context, C6369d.f24306k);
            }
            return null;
        }

        @Override // p371q.C10195s0.c
        /* JADX INFO: renamed from: b */
        public ColorStateList mo40686b(@NonNull Context context, int i10) {
            if (i10 == C6370e.f24338m) {
                return C6936a.m29094a(context, C6368c.f24292e);
            }
            if (i10 == C6370e.f24315I) {
                return C6936a.m29094a(context, C6368c.f24295h);
            }
            if (i10 == C6370e.f24314H) {
                return m40695k(context);
            }
            if (i10 == C6370e.f24331f) {
                return m40694j(context);
            }
            if (i10 == C6370e.f24327b) {
                return m40691g(context);
            }
            if (i10 == C6370e.f24330e) {
                return m40693i(context);
            }
            if (i10 == C6370e.f24310D || i10 == C6370e.f24311E) {
                return C6936a.m29094a(context, C6368c.f24294g);
            }
            if (m40690f(this.f38260b, i10)) {
                return C10203w0.m40882e(context, C6366a.f24285y);
            }
            if (m40690f(this.f38263e, i10)) {
                return C6936a.m29094a(context, C6368c.f24291d);
            }
            if (m40690f(this.f38264f, i10)) {
                return C6936a.m29094a(context, C6368c.f24290c);
            }
            if (i10 == C6370e.f24307A) {
                return C6936a.m29094a(context, C6368c.f24293f);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // p371q.C10195s0.c
        /* JADX INFO: renamed from: c */
        public boolean mo40687c(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C10178k.f38256b;
            if (!m40690f(this.f38259a, i10)) {
                if (m40690f(this.f38261c, i10)) {
                    i11 = C6366a.f24283w;
                } else {
                    if (m40690f(this.f38262d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == C6370e.f24346u) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != C6370e.f24337l) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C10178k.m40678e(C10203w0.m40880c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = C6366a.f24285y;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C10178k.m40678e(C10203w0.m40880c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // p371q.C10195s0.c
        /* JADX INFO: renamed from: d */
        public PorterDuff.Mode mo40688d(int i10) {
            if (i10 == C6370e.f24314H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // p371q.C10195s0.c
        /* JADX INFO: renamed from: e */
        public boolean mo40689e(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            if (i10 == C6370e.f24309C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m40697m(layerDrawable.findDrawableByLayerId(R.id.background), C10203w0.m40880c(context, C6366a.f24285y), C10178k.f38256b);
                m40697m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C10203w0.m40880c(context, C6366a.f24285y), C10178k.f38256b);
                m40697m(layerDrawable.findDrawableByLayerId(R.id.progress), C10203w0.m40880c(context, C6366a.f24283w), C10178k.f38256b);
                return true;
            }
            if (i10 != C6370e.f24350y && i10 != C6370e.f24349x && i10 != C6370e.f24351z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m40697m(layerDrawable2.findDrawableByLayerId(R.id.background), C10203w0.m40879b(context, C6366a.f24285y), C10178k.f38256b);
            m40697m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), C10203w0.m40880c(context, C6366a.f24283w), C10178k.f38256b);
            m40697m(layerDrawable2.findDrawableByLayerId(R.id.progress), C10203w0.m40880c(context, C6366a.f24283w), C10178k.f38256b);
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m40690f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        public final ColorStateList m40691g(@NonNull Context context) {
            return m40692h(context, 0);
        }

        /* JADX INFO: renamed from: h */
        public final ColorStateList m40692h(@NonNull Context context, int i10) {
            int iM40880c = C10203w0.m40880c(context, C6366a.f24284x);
            return new ColorStateList(new int[][]{C10203w0.f38424b, C10203w0.f38427e, C10203w0.f38425c, C10203w0.f38431i}, new int[]{C10203w0.m40879b(context, C6366a.f24282v), C0339c.m1920h(iM40880c, i10), C0339c.m1920h(iM40880c, i10), i10});
        }

        /* JADX INFO: renamed from: i */
        public final ColorStateList m40693i(@NonNull Context context) {
            return m40692h(context, C10203w0.m40880c(context, C6366a.f24281u));
        }

        /* JADX INFO: renamed from: j */
        public final ColorStateList m40694j(@NonNull Context context) {
            return m40692h(context, C10203w0.m40880c(context, C6366a.f24282v));
        }

        /* JADX INFO: renamed from: k */
        public final ColorStateList m40695k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM40882e = C10203w0.m40882e(context, C6366a.f24244A);
            if (colorStateListM40882e == null || !colorStateListM40882e.isStateful()) {
                iArr[0] = C10203w0.f38424b;
                iArr2[0] = C10203w0.m40879b(context, C6366a.f24244A);
                iArr[1] = C10203w0.f38428f;
                iArr2[1] = C10203w0.m40880c(context, C6366a.f24283w);
                iArr[2] = C10203w0.f38431i;
                iArr2[2] = C10203w0.m40880c(context, C6366a.f24244A);
            } else {
                int[] iArr3 = C10203w0.f38424b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM40882e.getColorForState(iArr3, 0);
                iArr[1] = C10203w0.f38428f;
                iArr2[1] = C10203w0.m40880c(context, C6366a.f24283w);
                iArr[2] = C10203w0.f38431i;
                iArr2[2] = colorStateListM40882e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* JADX INFO: renamed from: l */
        public final LayerDrawable m40696l(@NonNull C10195s0 c10195s0, @NonNull Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableM40826i = c10195s0.m40826i(context, C6370e.f24312F);
            Drawable drawableM40826i2 = c10195s0.m40826i(context, C6370e.f24313G);
            if ((drawableM40826i instanceof BitmapDrawable) && drawableM40826i.getIntrinsicWidth() == dimensionPixelSize && drawableM40826i.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM40826i;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM40826i.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM40826i.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM40826i2 instanceof BitmapDrawable) && drawableM40826i2.getIntrinsicWidth() == dimensionPixelSize && drawableM40826i2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM40826i2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM40826i2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM40826i2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: m */
        public final void m40697m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C10178k.f38256b;
            }
            drawableMutate.setColorFilter(C10178k.m40678e(i10, mode));
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C10178k m40677b() {
        try {
            if (f38257c == null) {
                m40679h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38257c;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m40678e(int i10, PorterDuff.Mode mode) {
        return C10195s0.m40817k(i10, mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m40679h() {
        if (f38257c == null) {
            C10178k c10178k = new C10178k();
            f38257c = c10178k;
            c10178k.f38258a = C10195s0.m40816g();
            f38257c.f38258a.m40834t(new a());
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m40680i(Drawable drawable, C10209z0 c10209z0, int[] iArr) {
        C10195s0.m40820v(drawable, c10209z0, iArr);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Drawable m40681c(@NonNull Context context, int i10) {
        return this.f38258a.m40826i(context, i10);
    }

    /* JADX INFO: renamed from: d */
    public synchronized Drawable m40682d(@NonNull Context context, int i10, boolean z10) {
        return this.f38258a.m40827j(context, i10, z10);
    }

    /* JADX INFO: renamed from: f */
    public synchronized ColorStateList m40683f(@NonNull Context context, int i10) {
        return this.f38258a.m40828l(context, i10);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m40684g(@NonNull Context context) {
        this.f38258a.m40832r(context);
    }
}
