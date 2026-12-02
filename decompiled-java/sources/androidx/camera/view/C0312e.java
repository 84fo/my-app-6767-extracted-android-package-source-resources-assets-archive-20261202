package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.C0312e;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p261l2.C7418b;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.camera.view.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0312e extends AbstractC0310c {

    /* JADX INFO: renamed from: e */
    public TextureView f1599e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f1600f;

    /* JADX INFO: renamed from: g */
    public InterfaceFutureC10017x<C5572v2.g> f1601g;

    /* JADX INFO: renamed from: h */
    public C5572v2 f1602h;

    /* JADX INFO: renamed from: i */
    public boolean f1603i;

    /* JADX INFO: renamed from: j */
    public SurfaceTexture f1604j;

    /* JADX INFO: renamed from: k */
    public AtomicReference<C13018c.a<Void>> f1605k;

    /* JADX INFO: renamed from: l */
    public AbstractC0310c.a f1606l;

    /* JADX INFO: renamed from: m */
    public Executor f1607m;

    /* JADX INFO: renamed from: androidx.camera.view.e$a */
    public class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.e$a$a, reason: collision with other inner class name */
        public class C13975a implements InterfaceC10566c<C5572v2.g> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SurfaceTexture f1609a;

            public C13975a(SurfaceTexture surfaceTexture) {
                this.f1609a = surfaceTexture;
            }

            @Override // p404r0.InterfaceC10566c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(C5572v2.g gVar) {
                C12778g.m48590j(gVar.mo25227a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                C5555r1.m25289a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f1609a.release();
                C0312e c0312e = C0312e.this;
                if (c0312e.f1604j != null) {
                    c0312e.f1604j = null;
                }
            }

            @Override // p404r0.InterfaceC10566c
            public void onFailure(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }
        }

        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C5555r1.m25289a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            C0312e c0312e = C0312e.this;
            c0312e.f1600f = surfaceTexture;
            if (c0312e.f1601g == null) {
                c0312e.m1668q();
                return;
            }
            C12778g.m48587g(c0312e.f1602h);
            C5555r1.m25289a("TextureViewImpl", "Surface invalidated " + C0312e.this.f1602h);
            C0312e.this.f1602h.m25380n().mo35144d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C0312e c0312e = C0312e.this;
            c0312e.f1600f = null;
            InterfaceFutureC10017x<C5572v2.g> interfaceFutureC10017x = c0312e.f1601g;
            if (interfaceFutureC10017x == null) {
                C5555r1.m25289a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            C10577n.m41839j(interfaceFutureC10017x, new C13975a(surfaceTexture), C7418b.m30989i(C0312e.this.f1599e.getContext()));
            C0312e.this.f1604j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C5555r1.m25289a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            C13018c.a<Void> andSet = C0312e.this.f1605k.getAndSet(null);
            if (andSet != null) {
                andSet.m49680c(null);
            }
            C0312e.this.getClass();
            Executor executor = C0312e.this.f1607m;
        }
    }

    public C0312e(FrameLayout frameLayout, C0309b c0309b) {
        super(frameLayout, c0309b);
        this.f1603i = false;
        this.f1605k = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m1661j(C0312e c0312e, Surface surface, final C13018c.a aVar) {
        c0312e.getClass();
        C5555r1.m25289a("TextureViewImpl", "Surface set on Preview.");
        C5572v2 c5572v2 = c0312e.f1602h;
        Executor executorM40915b = C10212c.m40915b();
        Objects.requireNonNull(aVar);
        c5572v2.m25389w(surface, executorM40915b, new InterfaceC12772a() { // from class: p1.p0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                aVar.m49680c((C5572v2.g) obj);
            }
        });
        return "provideSurface[request=" + c0312e.f1602h + " surface=" + surface + "]";
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m1662k(C0312e c0312e, Surface surface, InterfaceFutureC10017x interfaceFutureC10017x, C5572v2 c5572v2) {
        c0312e.getClass();
        C5555r1.m25289a("TextureViewImpl", "Safe to release surface.");
        c0312e.m1666o();
        surface.release();
        if (c0312e.f1601g == interfaceFutureC10017x) {
            c0312e.f1601g = null;
        }
        if (c0312e.f1602h == c5572v2) {
            c0312e.f1602h = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m1663l(C0312e c0312e, C5572v2 c5572v2) {
        C5572v2 c5572v3 = c0312e.f1602h;
        if (c5572v3 != null && c5572v3 == c5572v2) {
            c0312e.f1602h = null;
            c0312e.f1601g = null;
        }
        c0312e.m1666o();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m1664m(C0312e c0312e, C13018c.a aVar) {
        c0312e.f1605k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: b */
    public View mo1641b() {
        return this.f1599e;
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: c */
    public Bitmap mo1642c() {
        TextureView textureView = this.f1599e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f1599e.getBitmap();
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: d */
    public void mo1643d() {
        m1667p();
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: e */
    public void mo1644e() {
        this.f1603i = true;
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: g */
    public void mo1646g(final C5572v2 c5572v2, AbstractC0310c.a aVar) {
        this.f1585a = c5572v2.m25383q();
        m1665n();
        C5572v2 c5572v3 = this.f1602h;
        if (c5572v3 != null && c5572v3.m25392z()) {
            m1666o();
        }
        this.f1602h = c5572v2;
        this.f1606l = aVar;
        c5572v2.m25377k(C7418b.m30989i(this.f1599e.getContext()), new Runnable() { // from class: p1.l0
            @Override // java.lang.Runnable
            public final void run() {
                C0312e.m1663l(this.f37131a, c5572v2);
            }
        });
        m1668q();
    }

    @Override // androidx.camera.view.AbstractC0310c
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC10017x<Void> mo1648i() {
        return C13018c.m49677a(new C13018c.c() { // from class: p1.m0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C0312e.m1664m(this.f37135a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public void m1665n() {
        C12778g.m48587g(this.f1586b);
        C12778g.m48587g(this.f1585a);
        TextureView textureView = new TextureView(this.f1586b.getContext());
        this.f1599e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f1585a.getWidth(), this.f1585a.getHeight()));
        this.f1599e.setSurfaceTextureListener(new a());
        this.f1586b.removeAllViews();
        this.f1586b.addView(this.f1599e);
    }

    /* JADX INFO: renamed from: o */
    public final void m1666o() {
        AbstractC0310c.a aVar = this.f1606l;
        if (aVar != null) {
            aVar.mo1649a();
            this.f1606l = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1667p() {
        if (!this.f1603i || this.f1604j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f1599e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f1604j;
        if (surfaceTexture != surfaceTexture2) {
            this.f1599e.setSurfaceTexture(surfaceTexture2);
            this.f1604j = null;
            this.f1603i = false;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1668q() {
        SurfaceTexture surfaceTexture;
        Size size = this.f1585a;
        if (size == null || (surfaceTexture = this.f1600f) == null || this.f1602h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f1585a.getHeight());
        final Surface surface = new Surface(this.f1600f);
        final C5572v2 c5572v2 = this.f1602h;
        final InterfaceFutureC10017x<C5572v2.g> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: p1.n0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C0312e.m1661j(this.f37137a, surface, aVar);
            }
        });
        this.f1601g = interfaceFutureC10017xM49677a;
        interfaceFutureC10017xM49677a.mo39979a(new Runnable() { // from class: p1.o0
            @Override // java.lang.Runnable
            public final void run() {
                C0312e.m1662k(this.f37140a, surface, interfaceFutureC10017xM49677a, c5572v2);
            }
        }, C7418b.m30989i(this.f1599e.getContext()));
        m1645f();
    }
}
