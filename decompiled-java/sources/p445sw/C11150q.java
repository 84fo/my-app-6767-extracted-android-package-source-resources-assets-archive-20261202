package p445sw;

import java.io.IOException;
import java.util.Objects;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8394e;
import mv.InterfaceC8396f;
import p115ew.AbstractC4740n;
import p115ew.C4722e;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;

/* JADX INFO: renamed from: sw.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C11150q<T> implements InterfaceC11137d<T> {

    /* JADX INFO: renamed from: a */
    public final C11156w f41272a;

    /* JADX INFO: renamed from: b */
    public final Object f41273b;

    /* JADX INFO: renamed from: c */
    public final Object[] f41274c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8394e.a f41275d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC11141h<AbstractC8403i0, T> f41276e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f41277f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8394e f41278g;

    /* JADX INFO: renamed from: h */
    public Throwable f41279h;

    /* JADX INFO: renamed from: i */
    public boolean f41280i;

    /* JADX INFO: renamed from: sw.q$a */
    public class a implements InterfaceC8396f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11139f f41281a;

        public a(InterfaceC11139f interfaceC11139f) {
            this.f41281a = interfaceC11139f;
        }

        /* JADX INFO: renamed from: a */
        public final void m43878a(Throwable th2) {
            try {
                this.f41281a.mo654a(C11150q.this, th2);
            } catch (Throwable th3) {
                C11136c0.m43843t(th3);
                th3.printStackTrace();
            }
        }

        @Override // mv.InterfaceC8396f
        public void onFailure(InterfaceC8394e interfaceC8394e, IOException iOException) {
            m43878a(iOException);
        }

        @Override // mv.InterfaceC8396f
        public void onResponse(InterfaceC8394e interfaceC8394e, C8401h0 c8401h0) {
            try {
                try {
                    this.f41281a.mo655b(C11150q.this, C11150q.this.m43877e(c8401h0));
                } catch (Throwable th2) {
                    C11136c0.m43843t(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                C11136c0.m43843t(th3);
                m43878a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: sw.q$b */
    public static final class b extends AbstractC8403i0 {

        /* JADX INFO: renamed from: d */
        public final AbstractC8403i0 f41283d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC4726g f41284e;

        /* JADX INFO: renamed from: f */
        public IOException f41285f;

        /* JADX INFO: renamed from: sw.q$b$a */
        public class a extends AbstractC4740n {
            public a(InterfaceC4737l0 interfaceC4737l0) {
                super(interfaceC4737l0);
            }

            @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0
            /* JADX INFO: renamed from: f3 */
            public long mo22351f3(C4722e c4722e, long j10) throws IOException {
                try {
                    return super.mo22351f3(c4722e, j10);
                } catch (IOException e10) {
                    b.this.f41285f = e10;
                    throw e10;
                }
            }
        }

        public b(AbstractC8403i0 abstractC8403i0) {
            this.f41283d = abstractC8403i0;
            this.f41284e = C4751v.m22556c(new a(abstractC8403i0.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String()));
        }

        @Override // mv.AbstractC8403i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f41283d.close();
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: e */
        public long getContentLength() {
            return this.f41283d.getContentLength();
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: f */
        public C8389b0 getMediaType() {
            return this.f41283d.getMediaType();
        }

        /* JADX INFO: renamed from: k */
        public void m43879k() throws IOException {
            IOException iOException = this.f41285f;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: l3 */
        public InterfaceC4726g getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String() {
            return this.f41284e;
        }
    }

    /* JADX INFO: renamed from: sw.q$c */
    public static final class c extends AbstractC8403i0 {

        /* JADX INFO: renamed from: d */
        public final C8389b0 f41287d;

        /* JADX INFO: renamed from: e */
        public final long f41288e;

        public c(C8389b0 c8389b0, long j10) {
            this.f41287d = c8389b0;
            this.f41288e = j10;
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: e */
        public long getContentLength() {
            return this.f41288e;
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: f */
        public C8389b0 getMediaType() {
            return this.f41287d;
        }

        @Override // mv.AbstractC8403i0
        /* JADX INFO: renamed from: l3 */
        public InterfaceC4726g getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public C11150q(C11156w c11156w, Object obj, Object[] objArr, InterfaceC8394e.a aVar, InterfaceC11141h<AbstractC8403i0, T> interfaceC11141h) {
        this.f41272a = c11156w;
        this.f41273b = obj;
        this.f41274c = objArr;
        this.f41275d = aVar;
        this.f41276e = interfaceC11141h;
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: L */
    public void mo21261L(InterfaceC11139f<T> interfaceC11139f) {
        InterfaceC8394e interfaceC8394e;
        Throwable th2;
        Objects.requireNonNull(interfaceC11139f, "callback == null");
        synchronized (this) {
            try {
                if (this.f41280i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f41280i = true;
                interfaceC8394e = this.f41278g;
                th2 = this.f41279h;
                if (interfaceC8394e == null && th2 == null) {
                    try {
                        InterfaceC8394e interfaceC8394eM43875b = m43875b();
                        this.f41278g = interfaceC8394eM43875b;
                        interfaceC8394e = interfaceC8394eM43875b;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C11136c0.m43843t(th2);
                        this.f41279h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC11139f.mo654a(this, th2);
            return;
        }
        if (this.f41277f) {
            interfaceC8394e.cancel();
        }
        interfaceC8394e.mo34363b0(new a(interfaceC11139f));
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C11150q<T> clone() {
        return new C11150q<>(this.f41272a, this.f41273b, this.f41274c, this.f41275d, this.f41276e);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8394e m43875b() {
        InterfaceC8394e interfaceC8394eMo34289a = this.f41275d.mo34289a(this.f41272a.m43908a(this.f41273b, this.f41274c));
        if (interfaceC8394eMo34289a != null) {
            return interfaceC8394eMo34289a;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8394e m43876c() throws IOException {
        InterfaceC8394e interfaceC8394e = this.f41278g;
        if (interfaceC8394e != null) {
            return interfaceC8394e;
        }
        Throwable th2 = this.f41279h;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            InterfaceC8394e interfaceC8394eM43875b = m43875b();
            this.f41278g = interfaceC8394eM43875b;
            return interfaceC8394eM43875b;
        } catch (IOException | Error | RuntimeException e10) {
            C11136c0.m43843t(e10);
            this.f41279h = e10;
            throw e10;
        }
    }

    @Override // p445sw.InterfaceC11137d
    public void cancel() {
        InterfaceC8394e interfaceC8394e;
        this.f41277f = true;
        synchronized (this) {
            interfaceC8394e = this.f41278g;
        }
        if (interfaceC8394e != null) {
            interfaceC8394e.cancel();
        }
    }

    /* JADX INFO: renamed from: e */
    public C11157x<T> m43877e(C8401h0 c8401h0) throws IOException {
        AbstractC8403i0 body = c8401h0.getBody();
        C8401h0 c8401h0M34458c = c8401h0.m34451s().m34457b(new c(body.getMediaType(), body.getContentLength())).m34458c();
        int code = c8401h0M34458c.getCode();
        if (code < 200 || code >= 300) {
            try {
                return C11157x.m43920d(C11136c0.m43824a(body), c8401h0M34458c);
            } finally {
                body.close();
            }
        }
        if (code == 204 || code == 205) {
            body.close();
            return C11157x.m43922j(null, c8401h0M34458c);
        }
        b bVar = new b(body);
        try {
            return C11157x.m43922j(this.f41276e.mo43814a(bVar), c8401h0M34458c);
        } catch (RuntimeException e10) {
            bVar.m43879k();
            throw e10;
        }
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: h */
    public synchronized C8397f0 mo21262h() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return m43876c().getOriginalRequest();
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: j */
    public C11157x<T> mo21263j() {
        InterfaceC8394e interfaceC8394eM43876c;
        synchronized (this) {
            if (this.f41280i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f41280i = true;
            interfaceC8394eM43876c = m43876c();
        }
        if (this.f41277f) {
            interfaceC8394eM43876c.cancel();
        }
        return m43877e(interfaceC8394eM43876c.mo34365j());
    }

    @Override // p445sw.InterfaceC11137d
    /* JADX INFO: renamed from: m */
    public boolean mo21264m() {
        boolean z10 = true;
        if (this.f41277f) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC8394e interfaceC8394e = this.f41278g;
                if (interfaceC8394e == null || !interfaceC8394e.getCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }
}
