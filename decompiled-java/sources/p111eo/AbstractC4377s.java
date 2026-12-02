package p111eo;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: eo.s */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4377s {

    /* JADX INFO: renamed from: a */
    public AbstractC4377s f17853a = null;

    /* JADX INFO: renamed from: b */
    public AbstractC4377s f17854b = null;

    /* JADX INFO: renamed from: c */
    public AbstractC4377s f17855c = null;

    /* JADX INFO: renamed from: d */
    public AbstractC4377s f17856d = null;

    /* JADX INFO: renamed from: e */
    public AbstractC4377s f17857e = null;

    /* JADX INFO: renamed from: f */
    public List<C4383y> f17858f = null;

    /* JADX INFO: renamed from: a */
    public abstract void mo21286a(InterfaceC4362d0 interfaceC4362d0);

    /* JADX INFO: renamed from: b */
    public void m21347b(C4383y c4383y) {
        if (this.f17858f == null) {
            this.f17858f = new ArrayList();
        }
        this.f17858f.add(c4383y);
    }

    /* JADX INFO: renamed from: c */
    public void mo21344c(AbstractC4377s abstractC4377s) {
        abstractC4377s.m21355n();
        abstractC4377s.mo21284k(this);
        AbstractC4377s abstractC4377s2 = this.f17855c;
        if (abstractC4377s2 != null) {
            abstractC4377s2.f17857e = abstractC4377s;
            abstractC4377s.f17856d = abstractC4377s2;
        } else {
            this.f17854b = abstractC4377s;
        }
        this.f17855c = abstractC4377s;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC4377s m21348d() {
        return this.f17854b;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC4377s m21349e() {
        return this.f17855c;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC4377s m21350f() {
        return this.f17857e;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC4377s mo21283g() {
        return this.f17853a;
    }

    /* JADX INFO: renamed from: h */
    public List<C4383y> m21351h() {
        List<C4383y> list = this.f17858f;
        return list != null ? Collections.unmodifiableList(list) : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: i */
    public void m21352i(AbstractC4377s abstractC4377s) {
        abstractC4377s.m21355n();
        AbstractC4377s abstractC4377s2 = this.f17857e;
        abstractC4377s.f17857e = abstractC4377s2;
        if (abstractC4377s2 != null) {
            abstractC4377s2.f17856d = abstractC4377s;
        }
        abstractC4377s.f17856d = this;
        this.f17857e = abstractC4377s;
        AbstractC4377s abstractC4377s3 = this.f17853a;
        abstractC4377s.f17853a = abstractC4377s3;
        if (abstractC4377s.f17857e == null) {
            abstractC4377s3.f17855c = abstractC4377s;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m21353j(AbstractC4377s abstractC4377s) {
        abstractC4377s.m21355n();
        AbstractC4377s abstractC4377s2 = this.f17856d;
        abstractC4377s.f17856d = abstractC4377s2;
        if (abstractC4377s2 != null) {
            abstractC4377s2.f17857e = abstractC4377s;
        }
        abstractC4377s.f17857e = this;
        this.f17856d = abstractC4377s;
        AbstractC4377s abstractC4377s3 = this.f17853a;
        abstractC4377s.f17853a = abstractC4377s3;
        if (abstractC4377s.f17856d == null) {
            abstractC4377s3.f17854b = abstractC4377s;
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo21284k(AbstractC4377s abstractC4377s) {
        this.f17853a = abstractC4377s;
    }

    /* JADX INFO: renamed from: l */
    public void m21354l(List<C4383y> list) {
        if (list.isEmpty()) {
            this.f17858f = null;
        } else {
            this.f17858f = new ArrayList(list);
        }
    }

    /* JADX INFO: renamed from: m */
    public String mo21287m() {
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: n */
    public void m21355n() {
        AbstractC4377s abstractC4377s = this.f17856d;
        if (abstractC4377s != null) {
            abstractC4377s.f17857e = this.f17857e;
        } else {
            AbstractC4377s abstractC4377s2 = this.f17853a;
            if (abstractC4377s2 != null) {
                abstractC4377s2.f17854b = this.f17857e;
            }
        }
        AbstractC4377s abstractC4377s3 = this.f17857e;
        if (abstractC4377s3 != null) {
            abstractC4377s3.f17856d = abstractC4377s;
        } else {
            AbstractC4377s abstractC4377s4 = this.f17853a;
            if (abstractC4377s4 != null) {
                abstractC4377s4.f17855c = abstractC4377s;
            }
        }
        this.f17853a = null;
        this.f17857e = null;
        this.f17856d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + mo21287m() + "}";
    }
}
