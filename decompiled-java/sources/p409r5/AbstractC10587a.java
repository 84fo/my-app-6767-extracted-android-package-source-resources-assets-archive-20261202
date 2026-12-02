package p409r5;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p519w1.C12396a;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10587a {

    /* JADX INFO: renamed from: a */
    public final C12396a<String, Method> f39545a;

    /* JADX INFO: renamed from: b */
    public final C12396a<String, Method> f39546b;

    /* JADX INFO: renamed from: c */
    public final C12396a<String, Class> f39547c;

    public AbstractC10587a(C12396a<String, Method> c12396a, C12396a<String, Method> c12396a2, C12396a<String, Class> c12396a3) {
        this.f39545a = c12396a;
        this.f39546b = c12396a2;
        this.f39547c = c12396a3;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo41875A(byte[] bArr);

    /* JADX INFO: renamed from: B */
    public void m41876B(byte[] bArr, int i10) {
        mo41911w(i10);
        mo41875A(bArr);
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo41877C(CharSequence charSequence);

    /* JADX INFO: renamed from: D */
    public void m41878D(CharSequence charSequence, int i10) {
        mo41911w(i10);
        mo41877C(charSequence);
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo41879E(int i10);

    /* JADX INFO: renamed from: F */
    public void m41880F(int i10, int i11) {
        mo41911w(i11);
        mo41879E(i10);
    }

    /* JADX INFO: renamed from: G */
    public abstract void mo41881G(Parcelable parcelable);

    /* JADX INFO: renamed from: H */
    public void m41882H(Parcelable parcelable, int i10) {
        mo41911w(i10);
        mo41881G(parcelable);
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo41883I(String str);

    /* JADX INFO: renamed from: J */
    public void m41884J(String str, int i10) {
        mo41911w(i10);
        mo41883I(str);
    }

    /* JADX INFO: renamed from: K */
    public <T extends InterfaceC10589c> void m41885K(T t8, AbstractC10587a abstractC10587a) {
        try {
            m41893e(t8.getClass()).invoke(null, t8, abstractC10587a);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (!(e13.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
            }
            throw ((RuntimeException) e13.getCause());
        }
    }

    /* JADX INFO: renamed from: L */
    public void m41886L(InterfaceC10589c interfaceC10589c) {
        if (interfaceC10589c == null) {
            mo41883I(null);
            return;
        }
        m41888N(interfaceC10589c);
        AbstractC10587a abstractC10587aMo41890b = mo41890b();
        m41885K(interfaceC10589c, abstractC10587aMo41890b);
        abstractC10587aMo41890b.mo41889a();
    }

    /* JADX INFO: renamed from: M */
    public void m41887M(InterfaceC10589c interfaceC10589c, int i10) {
        mo41911w(i10);
        m41886L(interfaceC10589c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m41888N(InterfaceC10589c interfaceC10589c) {
        try {
            mo41883I(m41891c(interfaceC10589c.getClass()).getName());
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(interfaceC10589c.getClass().getSimpleName() + " does not have a Parcelizer", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo41889a();

    /* JADX INFO: renamed from: b */
    public abstract AbstractC10587a mo41890b();

    /* JADX INFO: renamed from: c */
    public final Class m41891c(Class<? extends InterfaceC10589c> cls) throws ClassNotFoundException {
        Class cls2 = this.f39547c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f39547c.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: d */
    public final Method m41892d(String str) throws NoSuchMethodException {
        Method method = this.f39545a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC10587a.class.getClassLoader()).getDeclaredMethod("read", AbstractC10587a.class);
        this.f39545a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public final Method m41893e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = this.f39546b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM41891c = m41891c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM41891c.getDeclaredMethod("write", cls, AbstractC10587a.class);
        this.f39546b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: f */
    public boolean m41894f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo41895g();

    /* JADX INFO: renamed from: h */
    public boolean m41896h(boolean z10, int i10) {
        return !mo41901m(i10) ? z10 : mo41895g();
    }

    /* JADX INFO: renamed from: i */
    public abstract byte[] mo41897i();

    /* JADX INFO: renamed from: j */
    public byte[] m41898j(byte[] bArr, int i10) {
        return !mo41901m(i10) ? bArr : mo41897i();
    }

    /* JADX INFO: renamed from: k */
    public abstract CharSequence mo41899k();

    /* JADX INFO: renamed from: l */
    public CharSequence m41900l(CharSequence charSequence, int i10) {
        return !mo41901m(i10) ? charSequence : mo41899k();
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo41901m(int i10);

    /* JADX INFO: renamed from: n */
    public <T extends InterfaceC10589c> T m41902n(String str, AbstractC10587a abstractC10587a) {
        try {
            return (T) m41892d(str).invoke(null, abstractC10587a);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo41903o();

    /* JADX INFO: renamed from: p */
    public int m41904p(int i10, int i11) {
        return !mo41901m(i11) ? i10 : mo41903o();
    }

    /* JADX INFO: renamed from: q */
    public abstract <T extends Parcelable> T mo41905q();

    /* JADX INFO: renamed from: r */
    public <T extends Parcelable> T m41906r(T t8, int i10) {
        return !mo41901m(i10) ? t8 : (T) mo41905q();
    }

    /* JADX INFO: renamed from: s */
    public abstract String mo41907s();

    /* JADX INFO: renamed from: t */
    public String m41908t(String str, int i10) {
        return !mo41901m(i10) ? str : mo41907s();
    }

    /* JADX INFO: renamed from: u */
    public <T extends InterfaceC10589c> T m41909u() {
        String strMo41907s = mo41907s();
        if (strMo41907s == null) {
            return null;
        }
        return (T) m41902n(strMo41907s, mo41890b());
    }

    /* JADX INFO: renamed from: v */
    public <T extends InterfaceC10589c> T m41910v(T t8, int i10) {
        return !mo41901m(i10) ? t8 : (T) m41909u();
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo41911w(int i10);

    /* JADX INFO: renamed from: x */
    public void m41912x(boolean z10, boolean z11) {
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo41913y(boolean z10);

    /* JADX INFO: renamed from: z */
    public void m41914z(boolean z10, int i10) {
        mo41911w(i10);
        mo41913y(z10);
    }
}
