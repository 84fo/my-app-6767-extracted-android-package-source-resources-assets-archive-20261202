package p118f1;

import java.io.File;
import p549x2.C12778g;

/* JADX INFO: renamed from: f1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C4824r extends AbstractC4833u {

    /* JADX INFO: renamed from: b */
    public final b f19296b;

    /* JADX INFO: renamed from: f1.r$a */
    public static final class a extends AbstractC4833u.a<C4824r, a> {

        /* JADX INFO: renamed from: b */
        public final b.a f19297b;

        public a(File file) {
            super(new C4788f.b());
            C12778g.m48588h(file, "File can't be null.");
            b.a aVar = (b.a) this.f19442a;
            this.f19297b = aVar;
            aVar.mo22696d(file);
        }

        /* JADX INFO: renamed from: a */
        public C4824r m22833a() {
            return new C4824r(this.f19297b.mo22695c());
        }
    }

    /* JADX INFO: renamed from: f1.r$b */
    public static abstract class b extends AbstractC4833u.b {

        /* JADX INFO: renamed from: f1.r$b$a */
        public static abstract class a extends AbstractC4833u.b.a<a> {
            /* JADX INFO: renamed from: c */
            public abstract b mo22695c();

            /* JADX INFO: renamed from: d */
            public abstract a mo22696d(File file);
        }

        /* JADX INFO: renamed from: d */
        public abstract File mo22692d();
    }

    public C4824r(b bVar) {
        super(bVar);
        this.f19296b = bVar;
    }

    /* JADX INFO: renamed from: d */
    public File m22832d() {
        return this.f19296b.mo22692d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4824r) {
            return this.f19296b.equals(((C4824r) obj).f19296b);
        }
        return false;
    }

    public int hashCode() {
        return this.f19296b.hashCode();
    }

    public String toString() {
        return this.f19296b.toString().replaceFirst("FileOutputOptionsInternal", "FileOutputOptions");
    }
}
