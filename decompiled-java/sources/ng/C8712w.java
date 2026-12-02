package ng;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mg.InterfaceC8059a;
import mg.InterfaceC8062d;
import mg.InterfaceC8063e;
import p272lg.AbstractC7542a0;
import p272lg.C7543b;
import p272lg.C7548f;
import p272lg.InterfaceC7541a;
import p272lg.InterfaceC7544b0;
import p386qg.C10275a;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;

/* JADX INFO: renamed from: ng.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C8712w implements InterfaceC7544b0, Cloneable {

    /* JADX INFO: renamed from: g */
    public static final C8712w f33181g = new C8712w();

    /* JADX INFO: renamed from: a */
    public double f33182a = -1.0d;

    /* JADX INFO: renamed from: b */
    public int f33183b = 136;

    /* JADX INFO: renamed from: c */
    public boolean f33184c = true;

    /* JADX INFO: renamed from: d */
    public boolean f33185d;

    /* JADX INFO: renamed from: e */
    public List<InterfaceC7541a> f33186e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC7541a> f33187f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ng.w$a */
    public class a<T> extends AbstractC7542a0<T> {

        /* JADX INFO: renamed from: a */
        public volatile AbstractC7542a0<T> f33188a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f33189b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f33190c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C7548f f33191d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10991a f33192e;

        public a(boolean z10, boolean z11, C7548f c7548f, C10991a c10991a) {
            this.f33189b = z10;
            this.f33190c = z11;
            this.f33191d = c7548f;
            this.f33192e = c10991a;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC7542a0<T> m35687a() {
            AbstractC7542a0<T> abstractC7542a0 = this.f33188a;
            if (abstractC7542a0 != null) {
                return abstractC7542a0;
            }
            AbstractC7542a0<T> abstractC7542a0M31299n = this.f33191d.m31299n(C8712w.this, this.f33192e);
            this.f33188a = abstractC7542a0M31299n;
            return abstractC7542a0M31299n;
        }

        @Override // p272lg.AbstractC7542a0
        public T read(C11375a c11375a) throws IOException {
            if (!this.f33189b) {
                return m35687a().read(c11375a);
            }
            c11375a.mo38753n0();
            return null;
        }

        @Override // p272lg.AbstractC7542a0
        public void write(C11377c c11377c, T t8) throws IOException {
            if (this.f33190c) {
                c11377c.mo38775s();
            } else {
                m35687a().write(c11377c, t8);
            }
        }
    }

    public C8712w() {
        List<InterfaceC7541a> list = Collections.EMPTY_LIST;
        this.f33186e = list;
        this.f33187f = list;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m35680e(Class<?> cls) {
        return cls.isMemberClass() && !C10275a.m41170n(cls);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8712w clone() {
        try {
            return (C8712w) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m35682b(Class<?> cls, boolean z10) {
        if (this.f33182a != -1.0d && !m35686k((InterfaceC8062d) cls.getAnnotation(InterfaceC8062d.class), (InterfaceC8063e) cls.getAnnotation(InterfaceC8063e.class))) {
            return true;
        }
        if (!this.f33184c && m35680e(cls)) {
            return true;
        }
        if (!z10 && !Enum.class.isAssignableFrom(cls) && C10275a.m41168l(cls)) {
            return true;
        }
        Iterator<InterfaceC7541a> it = (z10 ? this.f33186e : this.f33187f).iterator();
        while (it.hasNext()) {
            if (it.next().m31275a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m35683c(Field field, boolean z10) {
        InterfaceC8059a interfaceC8059a;
        if ((this.f33183b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f33182a != -1.0d && !m35686k((InterfaceC8062d) field.getAnnotation(InterfaceC8062d.class), (InterfaceC8063e) field.getAnnotation(InterfaceC8063e.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.f33185d && ((interfaceC8059a = (InterfaceC8059a) field.getAnnotation(InterfaceC8059a.class)) == null || (!z10 ? interfaceC8059a.deserialize() : interfaceC8059a.serialize()))) || m35682b(field.getType(), z10)) {
            return true;
        }
        List<InterfaceC7541a> list = z10 ? this.f33186e : this.f33187f;
        if (list.isEmpty()) {
            return false;
        }
        C7543b c7543b = new C7543b(field);
        Iterator<InterfaceC7541a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().m31276b(c7543b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        Class<? super T> clsM43302c = c10991a.m43302c();
        boolean zM35682b = m35682b(clsM43302c, true);
        boolean zM35682b2 = m35682b(clsM43302c, false);
        if (zM35682b || zM35682b2) {
            return new a(zM35682b2, zM35682b, c7548f, c10991a);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m35684f(InterfaceC8062d interfaceC8062d) {
        if (interfaceC8062d != null) {
            return this.f33182a >= interfaceC8062d.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m35685i(InterfaceC8063e interfaceC8063e) {
        if (interfaceC8063e != null) {
            return this.f33182a < interfaceC8063e.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m35686k(InterfaceC8062d interfaceC8062d, InterfaceC8063e interfaceC8063e) {
        return m35684f(interfaceC8062d) && m35685i(interfaceC8063e);
    }
}
