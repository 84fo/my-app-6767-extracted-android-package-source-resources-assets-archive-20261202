package p336og;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p272lg.AbstractC7554l;
import p272lg.C7551i;
import p272lg.C7556n;
import p272lg.C7557o;
import p272lg.C7560r;
import tg.C11377c;

/* JADX INFO: renamed from: og.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9678h extends C11377c {

    /* JADX INFO: renamed from: r */
    public static final Writer f36365r = new a();

    /* JADX INFO: renamed from: s */
    public static final C7560r f36366s = new C7560r("closed");

    /* JADX INFO: renamed from: o */
    public final List<AbstractC7554l> f36367o;

    /* JADX INFO: renamed from: p */
    public String f36368p;

    /* JADX INFO: renamed from: q */
    public AbstractC7554l f36369q;

    /* JADX INFO: renamed from: og.h$a */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public C9678h() {
        super(f36365r);
        this.f36367o = new ArrayList();
        this.f36369q = C7556n.f28860a;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: N */
    public C11377c mo38761N(double d10) {
        if (m44490o() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            m38771f0(new C7560r(Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: O */
    public C11377c mo38762O(long j10) {
        m38771f0(new C7560r(Long.valueOf(j10)));
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: Q */
    public C11377c mo38763Q(Boolean bool) {
        if (bool == null) {
            return mo38775s();
        }
        m38771f0(new C7560r(bool));
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: T */
    public C11377c mo38764T(Number number) {
        if (number == null) {
            return mo38775s();
        }
        if (!m44490o()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m38771f0(new C7560r(number));
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: Y */
    public C11377c mo38765Y(String str) {
        if (str == null) {
            return mo38775s();
        }
        m38771f0(new C7560r(str));
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: b0 */
    public C11377c mo38766b0(boolean z10) {
        m38771f0(new C7560r(Boolean.valueOf(z10)));
        return this;
    }

    @Override // tg.C11377c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f36367o.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f36367o.add(f36366s);
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: d */
    public C11377c mo38767d() {
        C7551i c7551i = new C7551i();
        m38771f0(c7551i);
        this.f36367o.add(c7551i);
        return this;
    }

    /* JADX INFO: renamed from: d0 */
    public AbstractC7554l m38768d0() {
        if (this.f36367o.isEmpty()) {
            return this.f36369q;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f36367o);
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: e */
    public C11377c mo38769e() {
        C7557o c7557o = new C7557o();
        m38771f0(c7557o);
        this.f36367o.add(c7557o);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public final AbstractC7554l m38770e0() {
        List<AbstractC7554l> list = this.f36367o;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m38771f0(AbstractC7554l abstractC7554l) {
        if (this.f36368p != null) {
            if (!abstractC7554l.m31351n() || m44487k()) {
                ((C7557o) m38770e0()).m31365v(this.f36368p, abstractC7554l);
            }
            this.f36368p = null;
            return;
        }
        if (this.f36367o.isEmpty()) {
            this.f36369q = abstractC7554l;
            return;
        }
        AbstractC7554l abstractC7554lM38770e0 = m38770e0();
        if (!(abstractC7554lM38770e0 instanceof C7551i)) {
            throw new IllegalStateException();
        }
        ((C7551i) abstractC7554lM38770e0).m31344w(abstractC7554l);
    }

    @Override // tg.C11377c, java.io.Flushable
    public void flush() {
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: g */
    public C11377c mo38772g() {
        if (this.f36367o.isEmpty() || this.f36368p != null) {
            throw new IllegalStateException();
        }
        if (!(m38770e0() instanceof C7551i)) {
            throw new IllegalStateException();
        }
        List<AbstractC7554l> list = this.f36367o;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: h */
    public C11377c mo38773h() {
        if (this.f36367o.isEmpty() || this.f36368p != null) {
            throw new IllegalStateException();
        }
        if (!(m38770e0() instanceof C7557o)) {
            throw new IllegalStateException();
        }
        List<AbstractC7554l> list = this.f36367o;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: p */
    public C11377c mo38774p(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f36367o.isEmpty() || this.f36368p != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(m38770e0() instanceof C7557o)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f36368p = str;
        return this;
    }

    @Override // tg.C11377c
    /* JADX INFO: renamed from: s */
    public C11377c mo38775s() {
        m38771f0(C7556n.f28860a);
        return this;
    }
}
