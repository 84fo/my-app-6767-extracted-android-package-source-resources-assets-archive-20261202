package p212j7;

import android.annotation.SuppressLint;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5724e;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6735a<K, A> {

    /* JADX INFO: renamed from: c */
    public final d<K> f26039c;

    /* JADX INFO: renamed from: e */
    public C11672c<A> f26041e;

    /* JADX INFO: renamed from: a */
    public final List<b> f26037a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    public boolean f26038b = false;

    /* JADX INFO: renamed from: d */
    public float f26040d = 0.0f;

    /* JADX INFO: renamed from: f */
    public A f26042f = null;

    /* JADX INFO: renamed from: g */
    public float f26043g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f26044h = -1.0f;

    /* JADX INFO: renamed from: j7.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo27546a();
    }

    /* JADX INFO: renamed from: j7.a$c */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: a */
        public boolean mo28619a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: b */
        public C11670a<T> mo28620b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: c */
        public boolean mo28621c(float f10) {
            return false;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: d */
        public float mo28622d() {
            return 0.0f;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: e */
        public float mo28623e() {
            return 1.0f;
        }

        @Override // p212j7.AbstractC6735a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: j7.a$d */
    public interface d<T> {
        /* JADX INFO: renamed from: a */
        boolean mo28619a(float f10);

        /* JADX INFO: renamed from: b */
        C11670a<T> mo28620b();

        /* JADX INFO: renamed from: c */
        boolean mo28621c(float f10);

        /* JADX INFO: renamed from: d */
        float mo28622d();

        /* JADX INFO: renamed from: e */
        float mo28623e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: j7.a$e */
    public static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        public final List<? extends C11670a<T>> f26045a;

        /* JADX INFO: renamed from: c */
        public C11670a<T> f26047c = null;

        /* JADX INFO: renamed from: d */
        public float f26048d = -1.0f;

        /* JADX INFO: renamed from: b */
        @NonNull
        public C11670a<T> f26046b = m28624f(0.0f);

        public e(List<? extends C11670a<T>> list) {
            this.f26045a = list;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: a */
        public boolean mo28619a(float f10) {
            C11670a<T> c11670a = this.f26047c;
            C11670a<T> c11670a2 = this.f26046b;
            if (c11670a == c11670a2 && this.f26048d == f10) {
                return true;
            }
            this.f26047c = c11670a2;
            this.f26048d = f10;
            return false;
        }

        @Override // p212j7.AbstractC6735a.d
        @NonNull
        /* JADX INFO: renamed from: b */
        public C11670a<T> mo28620b() {
            return this.f26046b;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: c */
        public boolean mo28621c(float f10) {
            if (this.f26046b.m45231a(f10)) {
                return !this.f26046b.m45239i();
            }
            this.f26046b = m28624f(f10);
            return true;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: d */
        public float mo28622d() {
            return this.f26045a.get(0).m45236f();
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: e */
        public float mo28623e() {
            List<? extends C11670a<T>> list = this.f26045a;
            return list.get(list.size() - 1).m45233c();
        }

        /* JADX INFO: renamed from: f */
        public final C11670a<T> m28624f(float f10) {
            List<? extends C11670a<T>> list = this.f26045a;
            C11670a<T> c11670a = list.get(list.size() - 1);
            if (f10 >= c11670a.m45236f()) {
                return c11670a;
            }
            for (int size = this.f26045a.size() - 2; size >= 1; size--) {
                C11670a<T> c11670a2 = this.f26045a.get(size);
                if (this.f26046b != c11670a2 && c11670a2.m45231a(f10)) {
                    return c11670a2;
                }
            }
            return this.f26045a.get(0);
        }

        @Override // p212j7.AbstractC6735a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: j7.a$f */
    public static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final C11670a<T> f26049a;

        /* JADX INFO: renamed from: b */
        public float f26050b = -1.0f;

        public f(List<? extends C11670a<T>> list) {
            this.f26049a = list.get(0);
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: a */
        public boolean mo28619a(float f10) {
            if (this.f26050b == f10) {
                return true;
            }
            this.f26050b = f10;
            return false;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: b */
        public C11670a<T> mo28620b() {
            return this.f26049a;
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: c */
        public boolean mo28621c(float f10) {
            return !this.f26049a.m45239i();
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: d */
        public float mo28622d() {
            return this.f26049a.m45236f();
        }

        @Override // p212j7.AbstractC6735a.d
        /* JADX INFO: renamed from: e */
        public float mo28623e() {
            return this.f26049a.m45233c();
        }

        @Override // p212j7.AbstractC6735a.d
        public boolean isEmpty() {
            return false;
        }
    }

    public AbstractC6735a(List<? extends C11670a<K>> list) {
        this.f26039c = m28602q(list);
    }

    /* JADX INFO: renamed from: q */
    public static <T> d<T> m28602q(List<? extends C11670a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m28603a(b bVar) {
        this.f26037a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public C11670a<K> m28604b() {
        if (C5724e.m25749h()) {
            C5724e.m25743b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C11670a<K> c11670aMo28620b = this.f26039c.mo28620b();
        if (C5724e.m25749h()) {
            C5724e.m25744c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c11670aMo28620b;
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: c */
    public float mo28605c() {
        if (this.f26044h == -1.0f) {
            this.f26044h = this.f26039c.mo28623e();
        }
        return this.f26044h;
    }

    /* JADX INFO: renamed from: d */
    public float m28606d() {
        Interpolator interpolator;
        C11670a<K> c11670aM28604b = m28604b();
        if (c11670aM28604b == null || c11670aM28604b.m45239i() || (interpolator = c11670aM28604b.f42778d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(m28607e());
    }

    /* JADX INFO: renamed from: e */
    public float m28607e() {
        if (this.f26038b) {
            return 0.0f;
        }
        C11670a<K> c11670aM28604b = m28604b();
        if (c11670aM28604b.m45239i()) {
            return 0.0f;
        }
        return (this.f26040d - c11670aM28604b.m45236f()) / (c11670aM28604b.m45233c() - c11670aM28604b.m45236f());
    }

    /* JADX INFO: renamed from: f */
    public float m28608f() {
        return this.f26040d;
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: g */
    public final float m28609g() {
        if (this.f26043g == -1.0f) {
            this.f26043g = this.f26039c.mo28622d();
        }
        return this.f26043g;
    }

    /* JADX INFO: renamed from: h */
    public A mo28610h() {
        float fM28607e = m28607e();
        if (this.f26041e == null && this.f26039c.mo28619a(fM28607e) && !mo28618p()) {
            return this.f26042f;
        }
        C11670a<K> c11670aM28604b = m28604b();
        Interpolator interpolator = c11670aM28604b.f42779e;
        A aMo28611i = (interpolator == null || c11670aM28604b.f42780f == null) ? mo28611i(c11670aM28604b, m28606d()) : mo28612j(c11670aM28604b, fM28607e, interpolator.getInterpolation(fM28607e), c11670aM28604b.f42780f.getInterpolation(fM28607e));
        this.f26042f = aMo28611i;
        return aMo28611i;
    }

    /* JADX INFO: renamed from: i */
    public abstract A mo28611i(C11670a<K> c11670a, float f10);

    /* JADX INFO: renamed from: j */
    public A mo28612j(C11670a<K> c11670a, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public boolean m28613k() {
        return this.f26041e != null;
    }

    /* JADX INFO: renamed from: l */
    public void mo28614l() {
        if (C5724e.m25749h()) {
            C5724e.m25743b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i10 = 0; i10 < this.f26037a.size(); i10++) {
            this.f26037a.get(i10).mo27546a();
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m28615m() {
        this.f26038b = true;
    }

    /* JADX INFO: renamed from: n */
    public void mo28616n(float f10) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f26039c.isEmpty()) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f10 < m28609g()) {
            f10 = m28609g();
        } else if (f10 > mo28605c()) {
            f10 = mo28605c();
        }
        if (f10 == this.f26040d) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f26040d = f10;
            if (this.f26039c.mo28621c(f10)) {
                mo28614l();
            }
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m28617o(C11672c<A> c11672c) {
        C11672c<A> c11672c2 = this.f26041e;
        if (c11672c2 != null) {
            c11672c2.m45249c(null);
        }
        this.f26041e = c11672c;
        if (c11672c != null) {
            c11672c.m45249c(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean mo28618p() {
        return false;
    }
}
