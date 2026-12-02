package hn;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import p115ew.C4722e;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p225jn.C6896a;
import p225jn.C6897b;

/* JADX INFO: renamed from: hn.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6234h<T> {

    /* JADX INFO: renamed from: hn.h$a */
    public class a extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6234h f23747a;

        public a(AbstractC6234h abstractC6234h) {
            this.f23747a = abstractC6234h;
        }

        @Override // hn.AbstractC6234h
        public T fromJson(AbstractC6239m abstractC6239m) {
            return (T) this.f23747a.fromJson(abstractC6239m);
        }

        @Override // hn.AbstractC6234h
        public boolean isLenient() {
            return this.f23747a.isLenient();
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            boolean zM27035k = abstractC6246t.m27035k();
            abstractC6246t.m27029E(true);
            try {
                this.f23747a.toJson(abstractC6246t, t8);
            } finally {
                abstractC6246t.m27029E(zM27035k);
            }
        }

        public String toString() {
            return this.f23747a + ".serializeNulls()";
        }
    }

    /* JADX INFO: renamed from: hn.h$b */
    public class b extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6234h f23749a;

        public b(AbstractC6234h abstractC6234h) {
            this.f23749a = abstractC6234h;
        }

        @Override // hn.AbstractC6234h
        public T fromJson(AbstractC6239m abstractC6239m) {
            boolean zM26964g = abstractC6239m.m26964g();
            abstractC6239m.m26953N(true);
            try {
                return (T) this.f23749a.fromJson(abstractC6239m);
            } finally {
                abstractC6239m.m26953N(zM26964g);
            }
        }

        @Override // hn.AbstractC6234h
        public boolean isLenient() {
            return true;
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            boolean zM27036m = abstractC6246t.m27036m();
            abstractC6246t.m27028A(true);
            try {
                this.f23749a.toJson(abstractC6246t, t8);
            } finally {
                abstractC6246t.m27028A(zM27036m);
            }
        }

        public String toString() {
            return this.f23749a + ".lenient()";
        }
    }

    /* JADX INFO: renamed from: hn.h$c */
    public class c extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6234h f23751a;

        public c(AbstractC6234h abstractC6234h) {
            this.f23751a = abstractC6234h;
        }

        @Override // hn.AbstractC6234h
        public T fromJson(AbstractC6239m abstractC6239m) {
            boolean zM26962e = abstractC6239m.m26962e();
            abstractC6239m.m26952L(true);
            try {
                return (T) this.f23751a.fromJson(abstractC6239m);
            } finally {
                abstractC6239m.m26952L(zM26962e);
            }
        }

        @Override // hn.AbstractC6234h
        public boolean isLenient() {
            return this.f23751a.isLenient();
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            this.f23751a.toJson(abstractC6246t, t8);
        }

        public String toString() {
            return this.f23751a + ".failOnUnknown()";
        }
    }

    /* JADX INFO: renamed from: hn.h$d */
    public class d extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6234h f23753a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f23754b;

        public d(AbstractC6234h abstractC6234h, String str) {
            this.f23753a = abstractC6234h;
            this.f23754b = str;
        }

        @Override // hn.AbstractC6234h
        public T fromJson(AbstractC6239m abstractC6239m) {
            return (T) this.f23753a.fromJson(abstractC6239m);
        }

        @Override // hn.AbstractC6234h
        public boolean isLenient() {
            return this.f23753a.isLenient();
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            String strM27034h = abstractC6246t.m27034h();
            abstractC6246t.mo27016z(this.f23754b);
            try {
                this.f23753a.toJson(abstractC6246t, t8);
            } finally {
                abstractC6246t.mo27016z(strM27034h);
            }
        }

        public String toString() {
            return this.f23753a + ".indent(\"" + this.f23754b + "\")";
        }
    }

    /* JADX INFO: renamed from: hn.h$e */
    public interface e {
        AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w);
    }

    public final AbstractC6234h<T> failOnUnknown() {
        return new c(this);
    }

    public final T fromJson(InterfaceC4726g interfaceC4726g) {
        return fromJson(AbstractC6239m.m26947u(interfaceC4726g));
    }

    public abstract T fromJson(AbstractC6239m abstractC6239m);

    public final T fromJsonValue(Object obj) {
        try {
            return fromJson(new C6243q(obj));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public AbstractC6234h<T> indent(String str) {
        if (str != null) {
            return new d(this, str);
        }
        throw new NullPointerException("indent == null");
    }

    public boolean isLenient() {
        return false;
    }

    public final AbstractC6234h<T> lenient() {
        return new b(this);
    }

    public final AbstractC6234h<T> nonNull() {
        return this instanceof C6896a ? this : new C6896a(this);
    }

    public final AbstractC6234h<T> nullSafe() {
        return this instanceof C6897b ? this : new C6897b(this);
    }

    public final AbstractC6234h<T> serializeNulls() {
        return new a(this);
    }

    public final void toJson(InterfaceC4724f interfaceC4724f, T t8) {
        toJson(AbstractC6246t.m27027r(interfaceC4724f), t8);
    }

    public abstract void toJson(AbstractC6246t abstractC6246t, T t8);

    public final Object toJsonValue(T t8) {
        C6245s c6245s = new C6245s();
        try {
            toJson(c6245s, t8);
            return c6245s.m27026d0();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final T fromJson(String str) {
        AbstractC6239m abstractC6239mM26947u = AbstractC6239m.m26947u(new C4722e().mo22363D0(str));
        T tFromJson = fromJson(abstractC6239mM26947u);
        if (isLenient() || abstractC6239mM26947u.mo26973w() == AbstractC6239m.c.END_DOCUMENT) {
            return tFromJson;
        }
        throw new C6236j("JSON document was not fully consumed.");
    }

    public final String toJson(T t8) {
        C4722e c4722e = new C4722e();
        try {
            toJson(c4722e, t8);
            return c4722e.mo22381V2();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
