package p174hg;

import com.google.firebase.messaging.AbstractC2868i0;
import wf.InterfaceC12576d;

/* JADX INFO: renamed from: hg.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6196b {

    /* JADX INFO: renamed from: b */
    public static final C6196b f23643b = new a().m26881a();

    /* JADX INFO: renamed from: a */
    public final C6195a f23644a;

    /* JADX INFO: renamed from: hg.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C6195a f23645a = null;

        /* JADX INFO: renamed from: a */
        public C6196b m26881a() {
            return new C6196b(this.f23645a);
        }

        /* JADX INFO: renamed from: b */
        public a m26882b(C6195a c6195a) {
            this.f23645a = c6195a;
            return this;
        }
    }

    public C6196b(C6195a c6195a) {
        this.f23644a = c6195a;
    }

    /* JADX INFO: renamed from: b */
    public static a m26878b() {
        return new a();
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: a */
    public C6195a m26879a() {
        return this.f23644a;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m26880c() {
        return AbstractC2868i0.m14957a(this);
    }
}
