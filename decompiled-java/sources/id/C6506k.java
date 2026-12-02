package id;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;
import p217jc.C6842k;

/* JADX INFO: renamed from: id.k */
/* JADX INFO: loaded from: classes2.dex */
public class C6506k {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC6498c f25196m = new C6504i(0.5f);

    /* JADX INFO: renamed from: a */
    public C6499d f25197a;

    /* JADX INFO: renamed from: b */
    public C6499d f25198b;

    /* JADX INFO: renamed from: c */
    public C6499d f25199c;

    /* JADX INFO: renamed from: d */
    public C6499d f25200d;

    /* JADX INFO: renamed from: e */
    public InterfaceC6498c f25201e;

    /* JADX INFO: renamed from: f */
    public InterfaceC6498c f25202f;

    /* JADX INFO: renamed from: g */
    public InterfaceC6498c f25203g;

    /* JADX INFO: renamed from: h */
    public InterfaceC6498c f25204h;

    /* JADX INFO: renamed from: i */
    public C6501f f25205i;

    /* JADX INFO: renamed from: j */
    public C6501f f25206j;

    /* JADX INFO: renamed from: k */
    public C6501f f25207k;

    /* JADX INFO: renamed from: l */
    public C6501f f25208l;

    /* JADX INFO: renamed from: id.k$c */
    public interface c {
        @NonNull
        /* JADX INFO: renamed from: a */
        InterfaceC6498c mo27729a(@NonNull InterfaceC6498c interfaceC6498c);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static b m27737a() {
        return new b();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static b m27738b(Context context, int i10, int i11) {
        return m27739c(context, i10, i11, 0);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static b m27739c(Context context, int i10, int i11, int i12) {
        return m27740d(context, i10, i11, new C6496a(i12));
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static b m27740d(Context context, int i10, int i11, @NonNull InterfaceC6498c interfaceC6498c) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C6842k.f26866i5);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(C6842k.f26875j5, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(C6842k.f26902m5, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(C6842k.f26911n5, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(C6842k.f26893l5, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(C6842k.f26884k5, i12);
            InterfaceC6498c interfaceC6498cM27744m = m27744m(typedArrayObtainStyledAttributes, C6842k.f26920o5, interfaceC6498c);
            InterfaceC6498c interfaceC6498cM27744m2 = m27744m(typedArrayObtainStyledAttributes, C6842k.f26947r5, interfaceC6498cM27744m);
            InterfaceC6498c interfaceC6498cM27744m3 = m27744m(typedArrayObtainStyledAttributes, C6842k.f26956s5, interfaceC6498cM27744m);
            InterfaceC6498c interfaceC6498cM27744m4 = m27744m(typedArrayObtainStyledAttributes, C6842k.f26938q5, interfaceC6498cM27744m);
            return new b().m27792y(i13, interfaceC6498cM27744m2).m27777C(i14, interfaceC6498cM27744m3).m27788u(i15, interfaceC6498cM27744m4).m27784q(i16, m27744m(typedArrayObtainStyledAttributes, C6842k.f26929p5, interfaceC6498cM27744m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static b m27741e(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        return m27742f(context, attributeSet, i10, i11, 0);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static b m27742f(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return m27743g(context, attributeSet, i10, i11, new C6496a(i12));
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static b m27743g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, @NonNull InterfaceC6498c interfaceC6498c) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26838f4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C6842k.f26847g4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C6842k.f26856h4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m27740d(context, resourceId, resourceId2, interfaceC6498c);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public static InterfaceC6498c m27744m(TypedArray typedArray, int i10, @NonNull InterfaceC6498c interfaceC6498c) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new C6496a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new C6504i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC6498c;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C6501f m27745h() {
        return this.f25207k;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C6499d m27746i() {
        return this.f25200d;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public InterfaceC6498c m27747j() {
        return this.f25204h;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C6499d m27748k() {
        return this.f25199c;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public InterfaceC6498c m27749l() {
        return this.f25203g;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C6501f m27750n() {
        return this.f25208l;
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C6501f m27751o() {
        return this.f25206j;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public C6501f m27752p() {
        return this.f25205i;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public C6499d m27753q() {
        return this.f25197a;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public InterfaceC6498c m27754r() {
        return this.f25201e;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public C6499d m27755s() {
        return this.f25198b;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public InterfaceC6498c m27756t() {
        return this.f25202f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m27757u(@NonNull RectF rectF) {
        boolean z10 = this.f25208l.getClass().equals(C6501f.class) && this.f25206j.getClass().equals(C6501f.class) && this.f25205i.getClass().equals(C6501f.class) && this.f25207k.getClass().equals(C6501f.class);
        float fMo27658a = this.f25201e.mo27658a(rectF);
        return z10 && ((this.f25202f.mo27658a(rectF) > fMo27658a ? 1 : (this.f25202f.mo27658a(rectF) == fMo27658a ? 0 : -1)) == 0 && (this.f25204h.mo27658a(rectF) > fMo27658a ? 1 : (this.f25204h.mo27658a(rectF) == fMo27658a ? 0 : -1)) == 0 && (this.f25203g.mo27658a(rectF) > fMo27658a ? 1 : (this.f25203g.mo27658a(rectF) == fMo27658a ? 0 : -1)) == 0) && ((this.f25198b instanceof C6505j) && (this.f25197a instanceof C6505j) && (this.f25199c instanceof C6505j) && (this.f25200d instanceof C6505j));
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public b m27758v() {
        return new b(this);
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public C6506k m27759w(float f10) {
        return m27758v().m27782o(f10).m27781m();
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public C6506k m27760x(@NonNull InterfaceC6498c interfaceC6498c) {
        return m27758v().m27783p(interfaceC6498c).m27781m();
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public C6506k m27761y(@NonNull c cVar) {
        return m27758v().m27776B(cVar.mo27729a(m27754r())).m27780F(cVar.mo27729a(m27756t())).m27787t(cVar.mo27729a(m27747j())).m27791x(cVar.mo27729a(m27749l())).m27781m();
    }

    public C6506k(@NonNull b bVar) {
        this.f25197a = bVar.f25209a;
        this.f25198b = bVar.f25210b;
        this.f25199c = bVar.f25211c;
        this.f25200d = bVar.f25212d;
        this.f25201e = bVar.f25213e;
        this.f25202f = bVar.f25214f;
        this.f25203g = bVar.f25215g;
        this.f25204h = bVar.f25216h;
        this.f25205i = bVar.f25217i;
        this.f25206j = bVar.f25218j;
        this.f25207k = bVar.f25219k;
        this.f25208l = bVar.f25220l;
    }

    /* JADX INFO: renamed from: id.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        public C6499d f25209a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public C6499d f25210b;

        /* JADX INFO: renamed from: c */
        @NonNull
        public C6499d f25211c;

        /* JADX INFO: renamed from: d */
        @NonNull
        public C6499d f25212d;

        /* JADX INFO: renamed from: e */
        @NonNull
        public InterfaceC6498c f25213e;

        /* JADX INFO: renamed from: f */
        @NonNull
        public InterfaceC6498c f25214f;

        /* JADX INFO: renamed from: g */
        @NonNull
        public InterfaceC6498c f25215g;

        /* JADX INFO: renamed from: h */
        @NonNull
        public InterfaceC6498c f25216h;

        /* JADX INFO: renamed from: i */
        @NonNull
        public C6501f f25217i;

        /* JADX INFO: renamed from: j */
        @NonNull
        public C6501f f25218j;

        /* JADX INFO: renamed from: k */
        @NonNull
        public C6501f f25219k;

        /* JADX INFO: renamed from: l */
        @NonNull
        public C6501f f25220l;

        public b() {
            this.f25209a = C6503h.m27731b();
            this.f25210b = C6503h.m27731b();
            this.f25211c = C6503h.m27731b();
            this.f25212d = C6503h.m27731b();
            this.f25213e = new C6496a(0.0f);
            this.f25214f = new C6496a(0.0f);
            this.f25215g = new C6496a(0.0f);
            this.f25216h = new C6496a(0.0f);
            this.f25217i = C6503h.m27732c();
            this.f25218j = C6503h.m27732c();
            this.f25219k = C6503h.m27732c();
            this.f25220l = C6503h.m27732c();
        }

        /* JADX INFO: renamed from: n */
        public static float m27774n(C6499d c6499d) {
            if (c6499d instanceof C6505j) {
                return ((C6505j) c6499d).f25195a;
            }
            if (c6499d instanceof C6500e) {
                return ((C6500e) c6499d).f25143a;
            }
            return -1.0f;
        }

        @NonNull
        /* JADX INFO: renamed from: A */
        public b m27775A(float f10) {
            this.f25213e = new C6496a(f10);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: B */
        public b m27776B(@NonNull InterfaceC6498c interfaceC6498c) {
            this.f25213e = interfaceC6498c;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: C */
        public b m27777C(int i10, @NonNull InterfaceC6498c interfaceC6498c) {
            return m27778D(C6503h.m27730a(i10)).m27780F(interfaceC6498c);
        }

        @NonNull
        /* JADX INFO: renamed from: D */
        public b m27778D(@NonNull C6499d c6499d) {
            this.f25210b = c6499d;
            float fM27774n = m27774n(c6499d);
            if (fM27774n != -1.0f) {
                m27779E(fM27774n);
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: E */
        public b m27779E(float f10) {
            this.f25214f = new C6496a(f10);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: F */
        public b m27780F(@NonNull InterfaceC6498c interfaceC6498c) {
            this.f25214f = interfaceC6498c;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: m */
        public C6506k m27781m() {
            return new C6506k(this);
        }

        @NonNull
        /* JADX INFO: renamed from: o */
        public b m27782o(float f10) {
            return m27775A(f10).m27779E(f10).m27790w(f10).m27786s(f10);
        }

        @NonNull
        /* JADX INFO: renamed from: p */
        public b m27783p(@NonNull InterfaceC6498c interfaceC6498c) {
            return m27776B(interfaceC6498c).m27780F(interfaceC6498c).m27791x(interfaceC6498c).m27787t(interfaceC6498c);
        }

        @NonNull
        /* JADX INFO: renamed from: q */
        public b m27784q(int i10, @NonNull InterfaceC6498c interfaceC6498c) {
            return m27785r(C6503h.m27730a(i10)).m27787t(interfaceC6498c);
        }

        @NonNull
        /* JADX INFO: renamed from: r */
        public b m27785r(@NonNull C6499d c6499d) {
            this.f25212d = c6499d;
            float fM27774n = m27774n(c6499d);
            if (fM27774n != -1.0f) {
                m27786s(fM27774n);
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: s */
        public b m27786s(float f10) {
            this.f25216h = new C6496a(f10);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: t */
        public b m27787t(@NonNull InterfaceC6498c interfaceC6498c) {
            this.f25216h = interfaceC6498c;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: u */
        public b m27788u(int i10, @NonNull InterfaceC6498c interfaceC6498c) {
            return m27789v(C6503h.m27730a(i10)).m27791x(interfaceC6498c);
        }

        @NonNull
        /* JADX INFO: renamed from: v */
        public b m27789v(@NonNull C6499d c6499d) {
            this.f25211c = c6499d;
            float fM27774n = m27774n(c6499d);
            if (fM27774n != -1.0f) {
                m27790w(fM27774n);
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: w */
        public b m27790w(float f10) {
            this.f25215g = new C6496a(f10);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: x */
        public b m27791x(@NonNull InterfaceC6498c interfaceC6498c) {
            this.f25215g = interfaceC6498c;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: y */
        public b m27792y(int i10, @NonNull InterfaceC6498c interfaceC6498c) {
            return m27793z(C6503h.m27730a(i10)).m27776B(interfaceC6498c);
        }

        @NonNull
        /* JADX INFO: renamed from: z */
        public b m27793z(@NonNull C6499d c6499d) {
            this.f25209a = c6499d;
            float fM27774n = m27774n(c6499d);
            if (fM27774n != -1.0f) {
                m27775A(fM27774n);
            }
            return this;
        }

        public b(@NonNull C6506k c6506k) {
            this.f25209a = C6503h.m27731b();
            this.f25210b = C6503h.m27731b();
            this.f25211c = C6503h.m27731b();
            this.f25212d = C6503h.m27731b();
            this.f25213e = new C6496a(0.0f);
            this.f25214f = new C6496a(0.0f);
            this.f25215g = new C6496a(0.0f);
            this.f25216h = new C6496a(0.0f);
            this.f25217i = C6503h.m27732c();
            this.f25218j = C6503h.m27732c();
            this.f25219k = C6503h.m27732c();
            this.f25220l = C6503h.m27732c();
            this.f25209a = c6506k.f25197a;
            this.f25210b = c6506k.f25198b;
            this.f25211c = c6506k.f25199c;
            this.f25212d = c6506k.f25200d;
            this.f25213e = c6506k.f25201e;
            this.f25214f = c6506k.f25202f;
            this.f25215g = c6506k.f25203g;
            this.f25216h = c6506k.f25204h;
            this.f25217i = c6506k.f25205i;
            this.f25218j = c6506k.f25206j;
            this.f25219k = c6506k.f25207k;
            this.f25220l = c6506k.f25208l;
        }
    }

    public C6506k() {
        this.f25197a = C6503h.m27731b();
        this.f25198b = C6503h.m27731b();
        this.f25199c = C6503h.m27731b();
        this.f25200d = C6503h.m27731b();
        this.f25201e = new C6496a(0.0f);
        this.f25202f = new C6496a(0.0f);
        this.f25203g = new C6496a(0.0f);
        this.f25204h = new C6496a(0.0f);
        this.f25205i = C6503h.m27732c();
        this.f25206j = C6503h.m27732c();
        this.f25207k = C6503h.m27732c();
        this.f25208l = C6503h.m27732c();
    }
}
