package mw;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: renamed from: mw.l */
/* JADX INFO: loaded from: classes2.dex */
public class C8435l {

    /* JADX INFO: renamed from: a */
    public final Method f32272a;

    /* JADX INFO: renamed from: b */
    public final ThreadMode f32273b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f32274c;

    /* JADX INFO: renamed from: d */
    public final int f32275d;

    /* JADX INFO: renamed from: e */
    public final boolean f32276e;

    /* JADX INFO: renamed from: f */
    public String f32277f;

    public C8435l(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f32272a = method;
        this.f32273b = threadMode;
        this.f32274c = cls;
        this.f32275d = i10;
        this.f32276e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m34675a() {
        if (this.f32277f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f32272a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f32272a.getName());
            sb2.append('(');
            sb2.append(this.f32274c.getName());
            this.f32277f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8435l)) {
            return false;
        }
        m34675a();
        C8435l c8435l = (C8435l) obj;
        c8435l.m34675a();
        return this.f32277f.equals(c8435l.f32277f);
    }

    public int hashCode() {
        return this.f32272a.hashCode();
    }
}
