package wf;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: wf.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12573a {

    /* JADX INFO: renamed from: a */
    public int f45923a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12576d.a f45924b = InterfaceC12576d.a.DEFAULT;

    /* JADX INFO: renamed from: wf.a$a */
    public static final class a implements InterfaceC12576d {

        /* JADX INFO: renamed from: a */
        public final int f45925a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC12576d.a f45926b;

        public a(int i10, InterfaceC12576d.a aVar) {
            this.f45925a = i10;
            this.f45926b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return InterfaceC12576d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterfaceC12576d)) {
                return false;
            }
            InterfaceC12576d interfaceC12576d = (InterfaceC12576d) obj;
            return this.f45925a == interfaceC12576d.tag() && this.f45926b.equals(interfaceC12576d.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f45925a) + (this.f45926b.hashCode() ^ 2041407134);
        }

        @Override // wf.InterfaceC12576d
        public InterfaceC12576d.a intEncoding() {
            return this.f45926b;
        }

        @Override // wf.InterfaceC12576d
        public int tag() {
            return this.f45925a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f45925a + "intEncoding=" + this.f45926b + ')';
        }
    }

    /* JADX INFO: renamed from: b */
    public static C12573a m48127b() {
        return new C12573a();
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC12576d m48128a() {
        return new a(this.f45923a, this.f45924b);
    }

    /* JADX INFO: renamed from: c */
    public C12573a m48129c(int i10) {
        this.f45923a = i10;
        return this;
    }
}
