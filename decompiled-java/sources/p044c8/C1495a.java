package p044c8;

import p125f8.C4978a;
import p125f8.C4979b;
import p125f8.C4980c;
import p125f8.C4981d;
import p125f8.C4982e;
import p125f8.C4983f;
import p477uf.InterfaceC11687a;
import p477uf.InterfaceC11688b;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import wf.C12573a;

/* JADX INFO: renamed from: c8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1495a implements InterfaceC11687a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC11687a f6318a = new C1495a();

    /* JADX INFO: renamed from: c8.a$a */
    public static final class a implements InterfaceC11371e<C4978a> {

        /* JADX INFO: renamed from: a */
        public static final a f6319a = new a();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6320b = C11370d.m44445a("window").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f6321c = C11370d.m44445a("logSourceMetrics").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

        /* JADX INFO: renamed from: d */
        public static final C11370d f6322d = C11370d.m44445a("globalMetrics").m44450b(C12573a.m48127b().m48129c(3).m48128a()).m44449a();

        /* JADX INFO: renamed from: e */
        public static final C11370d f6323e = C11370d.m44445a("appNamespace").m44450b(C12573a.m48127b().m48129c(4).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4978a c4978a, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6320b, c4978a.m23810d());
            interfaceC11372f.add(f6321c, c4978a.m23809c());
            interfaceC11372f.add(f6322d, c4978a.m23808b());
            interfaceC11372f.add(f6323e, c4978a.m23807a());
        }
    }

    /* JADX INFO: renamed from: c8.a$b */
    public static final class b implements InterfaceC11371e<C4979b> {

        /* JADX INFO: renamed from: a */
        public static final b f6324a = new b();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6325b = C11370d.m44445a("storageMetrics").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4979b c4979b, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6325b, c4979b.m23818a());
        }
    }

    /* JADX INFO: renamed from: c8.a$c */
    public static final class c implements InterfaceC11371e<C4980c> {

        /* JADX INFO: renamed from: a */
        public static final c f6326a = new c();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6327b = C11370d.m44445a("eventsDroppedCount").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f6328c = C11370d.m44445a("reason").m44450b(C12573a.m48127b().m48129c(3).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4980c c4980c, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6327b, c4980c.m23822a());
            interfaceC11372f.add(f6328c, c4980c.m23823b());
        }
    }

    /* JADX INFO: renamed from: c8.a$d */
    public static final class d implements InterfaceC11371e<C4981d> {

        /* JADX INFO: renamed from: a */
        public static final d f6329a = new d();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6330b = C11370d.m44445a("logSource").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f6331c = C11370d.m44445a("logEventDropped").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4981d c4981d, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6330b, c4981d.m23829b());
            interfaceC11372f.add(f6331c, c4981d.m23828a());
        }
    }

    /* JADX INFO: renamed from: c8.a$e */
    public static final class e implements InterfaceC11371e<AbstractC1506l> {

        /* JADX INFO: renamed from: a */
        public static final e f6332a = new e();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6333b = C11370d.m44446d("clientMetrics");

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC1506l abstractC1506l, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6333b, abstractC1506l.m8216b());
        }
    }

    /* JADX INFO: renamed from: c8.a$f */
    public static final class f implements InterfaceC11371e<C4982e> {

        /* JADX INFO: renamed from: a */
        public static final f f6334a = new f();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6335b = C11370d.m44445a("currentCacheSizeBytes").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f6336c = C11370d.m44445a("maxCacheSizeBytes").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4982e c4982e, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6335b, c4982e.m23834a());
            interfaceC11372f.add(f6336c, c4982e.m23835b());
        }
    }

    /* JADX INFO: renamed from: c8.a$g */
    public static final class g implements InterfaceC11371e<C4983f> {

        /* JADX INFO: renamed from: a */
        public static final g f6337a = new g();

        /* JADX INFO: renamed from: b */
        public static final C11370d f6338b = C11370d.m44445a("startMs").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f6339c = C11370d.m44445a("endMs").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C4983f c4983f, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f6338b, c4983f.m23841b());
            interfaceC11372f.add(f6339c, c4983f.m23840a());
        }
    }

    @Override // p477uf.InterfaceC11687a
    public void configure(InterfaceC11688b<?> interfaceC11688b) {
        interfaceC11688b.registerEncoder(AbstractC1506l.class, e.f6332a);
        interfaceC11688b.registerEncoder(C4978a.class, a.f6319a);
        interfaceC11688b.registerEncoder(C4983f.class, g.f6337a);
        interfaceC11688b.registerEncoder(C4981d.class, d.f6329a);
        interfaceC11688b.registerEncoder(C4980c.class, c.f6326a);
        interfaceC11688b.registerEncoder(C4979b.class, b.f6324a);
        interfaceC11688b.registerEncoder(C4982e.class, f.f6334a);
    }
}
