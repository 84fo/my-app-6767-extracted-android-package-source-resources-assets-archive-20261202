package p611z3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.C0400o0;
import java.util.ArrayList;
import p611z3.AbstractC13651b;

/* JADX INFO: renamed from: z3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13651b<T extends AbstractC13651b<T>> implements C13650a.b {

    /* JADX INFO: renamed from: m */
    public static final s f49890m = new g("translationX");

    /* JADX INFO: renamed from: n */
    public static final s f49891n = new h("translationY");

    /* JADX INFO: renamed from: o */
    public static final s f49892o = new i("translationZ");

    /* JADX INFO: renamed from: p */
    public static final s f49893p = new j("scaleX");

    /* JADX INFO: renamed from: q */
    public static final s f49894q = new k("scaleY");

    /* JADX INFO: renamed from: r */
    public static final s f49895r = new l("rotation");

    /* JADX INFO: renamed from: s */
    public static final s f49896s = new m("rotationX");

    /* JADX INFO: renamed from: t */
    public static final s f49897t = new n("rotationY");

    /* JADX INFO: renamed from: u */
    public static final s f49898u = new o("x");

    /* JADX INFO: renamed from: v */
    public static final s f49899v = new a("y");

    /* JADX INFO: renamed from: w */
    public static final s f49900w = new b("z");

    /* JADX INFO: renamed from: x */
    public static final s f49901x = new c("alpha");

    /* JADX INFO: renamed from: y */
    public static final s f49902y = new d("scrollX");

    /* JADX INFO: renamed from: z */
    public static final s f49903z = new e("scrollY");

    /* JADX INFO: renamed from: a */
    public float f49904a;

    /* JADX INFO: renamed from: b */
    public float f49905b;

    /* JADX INFO: renamed from: c */
    public boolean f49906c;

    /* JADX INFO: renamed from: d */
    public final Object f49907d;

    /* JADX INFO: renamed from: e */
    public final AbstractC13652c f49908e;

    /* JADX INFO: renamed from: f */
    public boolean f49909f;

    /* JADX INFO: renamed from: g */
    public float f49910g;

    /* JADX INFO: renamed from: h */
    public float f49911h;

    /* JADX INFO: renamed from: i */
    public long f49912i;

    /* JADX INFO: renamed from: j */
    public float f49913j;

    /* JADX INFO: renamed from: k */
    public final ArrayList<q> f49914k;

    /* JADX INFO: renamed from: l */
    public final ArrayList<r> f49915l;

    /* JADX INFO: renamed from: z3.b$a */
    public static class a extends s {
        public a(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getY();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$b */
    public static class b extends s {
        public b(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return C0400o0.m2243L(view);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            C0400o0.m2238I0(view, f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$c */
    public static class c extends s {
        public c(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getAlpha();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$d */
    public static class d extends s {
        public d(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getScrollX();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$e */
    public static class e extends s {
        public e(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getScrollY();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$f */
    public class f extends AbstractC13652c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13653d f49916b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, C13653d c13653d) {
            super(str);
            this.f49916b = c13653d;
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: a */
        public float mo20632a(Object obj) {
            return this.f49916b.m52071a();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: b */
        public void mo20633b(Object obj, float f10) {
            this.f49916b.m52072b(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$g */
    public static class g extends s {
        public g(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getTranslationX();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$h */
    public static class h extends s {
        public h(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getTranslationY();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$i */
    public static class i extends s {
        public i(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return C0400o0.m2237I(view);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            C0400o0.m2234G0(view, f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$j */
    public static class j extends s {
        public j(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getScaleX();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$k */
    public static class k extends s {
        public k(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getScaleY();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$l */
    public static class l extends s {
        public l(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getRotation();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$m */
    public static class m extends s {
        public m(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getRotationX();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$n */
    public static class n extends s {
        public n(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getRotationY();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$o */
    public static class o extends s {
        public o(String str) {
            super(str, null);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(View view) {
            return view.getX();
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$p */
    public static class p {

        /* JADX INFO: renamed from: a */
        public float f49918a;

        /* JADX INFO: renamed from: b */
        public float f49919b;
    }

    /* JADX INFO: renamed from: z3.b$q */
    public interface q {
        /* JADX INFO: renamed from: a */
        void mo39755a(AbstractC13651b abstractC13651b, boolean z10, float f10, float f11);
    }

    /* JADX INFO: renamed from: z3.b$r */
    public interface r {
        /* JADX INFO: renamed from: m */
        void mo39746m(AbstractC13651b abstractC13651b, float f10, float f11);
    }

    /* JADX INFO: renamed from: z3.b$s */
    public static abstract class s extends AbstractC13652c<View> {
        public /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        public s(String str) {
            super(str);
        }
    }

    public AbstractC13651b(C13653d c13653d) {
        this.f49904a = 0.0f;
        this.f49905b = Float.MAX_VALUE;
        this.f49906c = false;
        this.f49909f = false;
        this.f49910g = Float.MAX_VALUE;
        this.f49911h = -Float.MAX_VALUE;
        this.f49912i = 0L;
        this.f49914k = new ArrayList<>();
        this.f49915l = new ArrayList<>();
        this.f49907d = null;
        this.f49908e = new f("FloatValueHolder", c13653d);
        this.f49913j = 1.0f;
    }

    /* JADX INFO: renamed from: h */
    public static <T> void m52026h(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // p611z3.C13650a.b
    /* JADX INFO: renamed from: a */
    public boolean mo52024a(long j10) {
        long j11 = this.f49912i;
        if (j11 == 0) {
            this.f49912i = j10;
            m52036l(this.f49905b);
            return false;
        }
        this.f49912i = j10;
        boolean zMo52042r = mo52042r(j10 - j11);
        float fMin = Math.min(this.f49905b, this.f49910g);
        this.f49905b = fMin;
        float fMax = Math.max(fMin, this.f49911h);
        this.f49905b = fMax;
        m52036l(fMax);
        if (zMo52042r) {
            m52029d(false);
        }
        return zMo52042r;
    }

    /* JADX INFO: renamed from: b */
    public T m52027b(q qVar) {
        if (!this.f49914k.contains(qVar)) {
            this.f49914k.add(qVar);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public T m52028c(r rVar) {
        if (m52032g()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f49915l.contains(rVar)) {
            this.f49915l.add(rVar);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final void m52029d(boolean z10) {
        this.f49909f = false;
        C13650a.m52016d().m52022g(this);
        this.f49912i = 0L;
        this.f49906c = false;
        for (int i10 = 0; i10 < this.f49914k.size(); i10++) {
            if (this.f49914k.get(i10) != null) {
                this.f49914k.get(i10).mo39755a(this, z10, this.f49905b, this.f49904a);
            }
        }
        m52026h(this.f49914k);
    }

    /* JADX INFO: renamed from: e */
    public final float m52030e() {
        return this.f49908e.mo20632a(this.f49907d);
    }

    /* JADX INFO: renamed from: f */
    public float m52031f() {
        return this.f49913j * 0.75f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m52032g() {
        return this.f49909f;
    }

    /* JADX INFO: renamed from: i */
    public T m52033i(float f10) {
        this.f49910g = f10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public T m52034j(float f10) {
        this.f49911h = f10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public T m52035k(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f49913j = f10;
        mo52039o(f10 * 0.75f);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void m52036l(float f10) {
        this.f49908e.mo20633b(this.f49907d, f10);
        for (int i10 = 0; i10 < this.f49915l.size(); i10++) {
            if (this.f49915l.get(i10) != null) {
                this.f49915l.get(i10).mo39746m(this, this.f49905b, this.f49904a);
            }
        }
        m52026h(this.f49915l);
    }

    /* JADX INFO: renamed from: m */
    public T m52037m(float f10) {
        this.f49905b = f10;
        this.f49906c = true;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public T m52038n(float f10) {
        this.f49904a = f10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo52039o(float f10);

    /* JADX INFO: renamed from: p */
    public void mo52040p() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f49909f) {
            return;
        }
        m52041q();
    }

    /* JADX INFO: renamed from: q */
    public final void m52041q() {
        if (this.f49909f) {
            return;
        }
        this.f49909f = true;
        if (!this.f49906c) {
            this.f49905b = m52030e();
        }
        float f10 = this.f49905b;
        if (f10 > this.f49910g || f10 < this.f49911h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C13650a.m52016d().m52017a(this, 0L);
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo52042r(long j10);

    public <K> AbstractC13651b(K k10, AbstractC13652c<K> abstractC13652c) {
        this.f49904a = 0.0f;
        this.f49905b = Float.MAX_VALUE;
        this.f49906c = false;
        this.f49909f = false;
        this.f49910g = Float.MAX_VALUE;
        this.f49911h = -Float.MAX_VALUE;
        this.f49912i = 0L;
        this.f49914k = new ArrayList<>();
        this.f49915l = new ArrayList<>();
        this.f49907d = k10;
        this.f49908e = abstractC13652c;
        if (abstractC13652c != f49895r && abstractC13652c != f49896s && abstractC13652c != f49897t) {
            if (abstractC13652c == f49901x) {
                this.f49913j = 0.00390625f;
                return;
            } else if (abstractC13652c != f49893p && abstractC13652c != f49894q) {
                this.f49913j = 1.0f;
                return;
            } else {
                this.f49913j = 0.00390625f;
                return;
            }
        }
        this.f49913j = 0.1f;
    }
}
